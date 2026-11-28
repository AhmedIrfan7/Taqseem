package com.fast.taqseem

import android.content.Context
import android.os.Handler
import android.os.Looper
import com.android.volley.Request
import com.android.volley.Response
import com.android.volley.toolbox.StringRequest
import org.json.JSONArray
import org.json.JSONObject

var syncing = false
var online = true
var syncHandler = Handler(Looper.getMainLooper())
var syncLoop: Runnable? = null

fun startAutoSync(c: Context) {
    if (syncLoop == null) {
        var app = c.applicationContext
        var loop = object : Runnable {
            override fun run() {
                syncNow(app)
                syncHandler.postDelayed(this, 10000)
            }
        }
        syncLoop = loop
        syncHandler.post(loop)
    }
}

fun syncNow(c: Context) {
    var prefs = c.getSharedPreferences("taqseem", Context.MODE_PRIVATE)
    if (syncing || !prefs.getBoolean("loggedIn", false)) {
        return
    }
    syncing = true
    uploadFamilies(c.applicationContext)
}

fun stopSync(reached: Boolean) {
    syncing = false
    online = reached
}

fun finishSync(c: Context) {
    var prefs = c.getSharedPreferences("taqseem", Context.MODE_PRIVATE)
    var editor = prefs.edit()
    editor.putLong("lastSync", System.currentTimeMillis())
    editor.commit()
    stopSync(true)
}

fun uploadFamilies(c: Context) {
    var db = MyDBHelper(c)
    var family = db.getPendingFamily()
    db.close()
    if (family == null) {
        uploadHandovers(c)
        return
    }
    var pending: Family = family

    var request = object : StringRequest(
        Request.Method.POST,
        serverUrl(c, "upload_family.php"),
        Response.Listener { response ->
            try {
                var obj = JSONObject(response)
                if (obj.getInt("status") == 1) {
                    var db2 = MyDBHelper(c)
                    db2.markFamilySynced(pending.uid, obj.getString("photo_url"))
                    db2.close()
                    uploadFamilies(c)
                } else {
                    stopSync(true)
                }
            } catch (e: Exception) {
                stopSync(true)
            }
        },
        Response.ErrorListener { error ->
            stopSync(false)
        }
    ) {
        override fun getParams(): MutableMap<String, String> {
            var params = HashMap<String, String>()
            params["uid"] = pending.uid
            params["drive_id"] = pending.driveId.toString()
            params["token"] = pending.token
            params["name"] = pending.name
            params["cnic"] = pending.cnic
            params["phone"] = pending.phone
            params["area"] = pending.area
            params["members"] = pending.members.toString()
            params["needs"] = pending.needs
            params["urgency"] = pending.urgency
            params["added_by"] = pending.addedBy.toString()
            params["created_at"] = pending.createdAt.toString()
            if (pending.photoUrl.isEmpty()) {
                params["photo"] = pending.photo
            } else {
                params["photo"] = ""
            }
            return params
        }
    }
    sendRequest(c, request)
}

fun downloadFamilies(c: Context) {
    var prefs = c.getSharedPreferences("taqseem", Context.MODE_PRIVATE)
    var driveId = prefs.getInt("driveId", 0)
    if (driveId == 0) {
        finishSync(c)
        return
    }

    var request = object : StringRequest(
        Request.Method.POST,
        serverUrl(c, "get_families.php"),
        Response.Listener { response ->
            try {
                var obj = JSONObject(response)
                var list = obj.getJSONArray("families")
                var families = ArrayList<Family>()
                for (i in 0 until list.length()) {
                    var one = list.getJSONObject(i)
                    var family = Family()
                    family.uid = one.getString("uid")
                    family.driveId = driveId
                    family.token = showToken(one.getInt("token"))
                    family.name = one.getString("name")
                    family.cnic = one.getString("cnic")
                    family.phone = one.getString("phone")
                    family.area = one.getString("area")
                    family.members = one.getInt("members")
                    family.needs = one.getString("needs")
                    family.urgency = one.getString("urgency")
                    family.photoUrl = one.getString("photo")
                    family.addedBy = one.getInt("added_by")
                    family.addedByName = one.getString("added_by_name")
                    family.createdAt = one.getLong("created_at")
                    family.uploaded = true
                    families.add(family)
                }
                var db = MyDBHelper(c)
                db.saveServerFamilies(driveId, families)
                db.close()
                downloadHandovers(c)
            } catch (e: Exception) {
                stopSync(true)
            }
        },
        Response.ErrorListener { error ->
            stopSync(false)
        }
    ) {
        override fun getParams(): MutableMap<String, String> {
            var params = HashMap<String, String>()
            params["drive_id"] = driveId.toString()
            return params
        }
    }
    sendRequest(c, request)
}

fun uploadHandovers(c: Context) {
    var db = MyDBHelper(c)
    var handover = db.getPendingHandover()
    var items = ArrayList<HandoverItem>()
    if (handover != null) {
        items = db.getHandoverItems(handover.uid)
    }
    db.close()
    if (handover == null) {
        downloadFamilies(c)
        return
    }
    var pending: Handover = handover

    var list = JSONArray()
    for (item in items) {
        var obj = JSONObject()
        obj.put("item_id", item.itemId)
        obj.put("qty", item.qty)
        obj.put("reason", item.reason)
        list.put(obj)
    }

    var request = object : StringRequest(
        Request.Method.POST,
        serverUrl(c, "upload_handover.php"),
        Response.Listener { response ->
            try {
                var obj = JSONObject(response)
                if (obj.getInt("status") == 1) {
                    var db2 = MyDBHelper(c)
                    db2.markHandoverSynced(pending.uid, obj.getString("photo_url"))
                    db2.close()
                    uploadHandovers(c)
                } else {
                    stopSync(true)
                }
            } catch (e: Exception) {
                stopSync(true)
            }
        },
        Response.ErrorListener { error ->
            stopSync(false)
        }
    ) {
        override fun getParams(): MutableMap<String, String> {
            var params = HashMap<String, String>()
            params["uid"] = pending.uid
            params["drive_id"] = pending.driveId.toString()
            params["family_uid"] = pending.familyUid
            params["given_by"] = pending.givenBy.toString()
            params["created_at"] = pending.createdAt.toString()
            params["items"] = list.toString()
            if (pending.photoUrl.isEmpty()) {
                params["photo"] = pending.photo
            } else {
                params["photo"] = ""
            }
            return params
        }
    }
    sendRequest(c, request)
}

fun downloadHandovers(c: Context) {
    var prefs = c.getSharedPreferences("taqseem", Context.MODE_PRIVATE)
    var driveId = prefs.getInt("driveId", 0)

    var request = object : StringRequest(
        Request.Method.POST,
        serverUrl(c, "get_handovers.php"),
        Response.Listener { response ->
            try {
                var obj = JSONObject(response)
                var list = obj.getJSONArray("handovers")
                var handovers = ArrayList<Handover>()
                var items = ArrayList<HandoverItem>()
                for (i in 0 until list.length()) {
                    var one = list.getJSONObject(i)
                    var handover = Handover()
                    handover.uid = one.getString("uid")
                    handover.driveId = driveId
                    handover.familyUid = one.getString("family_uid")
                    handover.photoUrl = one.getString("photo")
                    handover.givenBy = one.getInt("given_by")
                    handover.givenByName = one.getString("given_by_name")
                    handover.createdAt = one.getLong("created_at")
                    handover.uploaded = true
                    handovers.add(handover)

                    var given = one.getJSONArray("items")
                    for (j in 0 until given.length()) {
                        var g = given.getJSONObject(j)
                        items.add(HandoverItem(handover.uid, g.getInt("item_id"), g.getInt("qty"), g.getString("reason")))
                    }
                }
                var db = MyDBHelper(c)
                db.saveServerHandovers(driveId, handovers, items)
                db.close()
                checkTokens(c)
            } catch (e: Exception) {
                stopSync(true)
            }
        },
        Response.ErrorListener { error ->
            stopSync(false)
        }
    ) {
        override fun getParams(): MutableMap<String, String> {
            var params = HashMap<String, String>()
            params["drive_id"] = driveId.toString()
            return params
        }
    }
    sendRequest(c, request)
}

fun checkTokens(c: Context) {
    var prefs = c.getSharedPreferences("taqseem", Context.MODE_PRIVATE)
    var driveId = prefs.getInt("driveId", 0)
    var db = MyDBHelper(c)
    var drive = db.getDrive(driveId)
    var next = 0
    if (drive != null) {
        next = db.nextToken(driveId, drive.tokenStart, drive.tokenEnd)
    }
    db.close()
    if (drive == null || drive.tokenStart == 0 || drive.tokenEnd - next >= 10) {
        finishSync(c)
        return
    }

    var request = object : StringRequest(
        Request.Method.POST,
        serverUrl(c, "new_block.php"),
        Response.Listener { response ->
            try {
                var obj = JSONObject(response)
                if (obj.getInt("status") == 1) {
                    var db2 = MyDBHelper(c)
                    db2.updateTokens(driveId, obj.getInt("token_start"), obj.getInt("token_end"))
                    db2.close()
                }
            } catch (e: Exception) {
            }
            finishSync(c)
        },
        Response.ErrorListener { error ->
            stopSync(false)
        }
    ) {
        override fun getParams(): MutableMap<String, String> {
            var params = HashMap<String, String>()
            params["drive_id"] = driveId.toString()
            params["user_id"] = prefs.getInt("userId", 0).toString()
            return params
        }
    }
    sendRequest(c, request)
}
