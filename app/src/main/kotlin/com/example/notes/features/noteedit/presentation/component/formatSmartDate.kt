package com.example.notes.features.noteedit.presentation.component

import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Date
import java.util.Locale
fun formatSmartDate(date: Date): String {
    val now = Calendar.getInstance()
    val target = Calendar.getInstance().apply { time = date }

    val diffDays = ((now.timeInMillis - target.timeInMillis) / (24 * 60 * 60 * 1000)).toInt()

    return when (diffDays) {
        0 -> "Сегодня, ${SimpleDateFormat("HH:mm", Locale("ru")).format(date)}"
        1 -> "Вчера, ${SimpleDateFormat("HH:mm", Locale("ru")).format(date)}"
        2 -> "Позавчера, ${SimpleDateFormat("HH:mm", Locale("ru")).format(date)}"
        else -> SimpleDateFormat("dd MMM yyyy 'г.', HH:mm", Locale("ru")).format(date)
    }
}
