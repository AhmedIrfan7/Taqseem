package com.fast.taqseem

import android.content.Context
import java.text.SimpleDateFormat
import java.util.Locale

fun dateMillis(date: String): Long {
    try {
        var format = SimpleDateFormat("yyyy-MM-dd", Locale.US)
        var d = format.parse(date)
        if (d != null) {
            return d.time
        }
    } catch (e: Exception) {
    }
    return 0
}

fun showDate(c: Context, date: String): String {
    var millis = dateMillis(date)
    if (millis == 0L) {
        return date
    }
    var format = SimpleDateFormat("d MMM yyyy", c.resources.configuration.locales.get(0))
    return format.format(millis)
}
