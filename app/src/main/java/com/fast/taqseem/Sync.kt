package com.fast.taqseem

import android.content.Context
import android.os.Handler
import android.os.Looper
import com.android.volley.Request
import com.android.volley.Response
import com.android.volley.toolbox.StringRequest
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
        downloadFamilies(c)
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
