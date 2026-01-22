package com.codewhere.janitri.common.shared

import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

fun getFormattedDate(timestamp: Long): String {
    val sdf = SimpleDateFormat("EEE, d MMM yyyy hh:mm a", Locale.getDefault())
    return sdf.format(Date(timestamp))
}