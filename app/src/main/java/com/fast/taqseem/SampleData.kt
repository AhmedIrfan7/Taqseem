package com.fast.taqseem

import android.content.Context

fun getSampleFamilies(): ArrayList<Family> {
    var ls = ArrayList<Family>()
    ls.add(Family("042", "Zubaida Bibi", "35302-1234567-4", "Basti Malana", 7, "critical", "waiting", false))
    ls.add(Family("041", "Muhammad Aslam", "35302-1234567-1", "Basti Malana", 6, "high", "partly", true))
    ls.add(Family("040", "Ghulam Rasool", "35302-7654321-8", "Basti Jhok", 4, "normal", "waiting", false))
    ls.add(Family("039", "Nasreen Akhtar", "35302-4455667-2", "Basti Jhok", 5, "high", "waiting", true))
    ls.add(Family("038", "Allah Ditta", "35302-9988776-5", "Kot Addu city", 9, "normal", "served", true))
    ls.add(Family("037", "Rukhsana Parveen", "35302-1122334-6", "Basti Malana", 3, "normal", "partly", true))
    ls.add(Family("036", "Muhammad Riaz", "35302-5566778-3", "Basti Jhok", 6, "critical", "partly", true))
    ls.add(Family("035", "Kaneez Fatima", "35302-6677889-0", "Kot Addu city", 5, "normal", "served", true))
    ls.add(Family("034", "Ghulam Fareed", "35302-3344556-7", "Basti Malana", 8, "high", "waiting", true))
    ls.add(Family("029", "Shazia Bibi", "35302-2233445-9", "Basti Jhok", 5, "high", "waiting", true))
    ls.add(Family("017", "Sakina Bibi", "35302-8899001-5", "Basti Malana", 8, "critical", "waiting", true))
    return ls
}

fun areaName(c: Context, area: String): String {
    if (area == "Basti Malana") {
        return c.getString(R.string.basti_malana)
    } else if (area == "Basti Jhok") {
        return c.getString(R.string.basti_jhok)
    } else if (area == "Kot Addu city") {
        return c.getString(R.string.kot_addu_city)
    }
    return area
}
