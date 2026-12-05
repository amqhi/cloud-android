
package com.amqhi.cloud

import java.text.DateFormat
import java.util.Locale

fun Long.formatted() : String {
    return DateFormat.getDateTimeInstance(
        DateFormat.MEDIUM,
        DateFormat.SHORT,
        Locale.getDefault()
    ).format(this)
}