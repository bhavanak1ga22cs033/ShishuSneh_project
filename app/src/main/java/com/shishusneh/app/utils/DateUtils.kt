package com.shishusneh.app.utils

import java.time.LocalDate
import java.time.Period
import java.time.format.DateTimeFormatter
import java.time.temporal.ChronoUnit
import java.util.Locale

object DateUtils {
    private val displayFormatter: DateTimeFormatter = DateTimeFormatter.ofPattern("dd MMM yyyy", Locale.getDefault())

    fun parseDate(input: String): LocalDate? =
        runCatching { LocalDate.parse(input.trim()) }.getOrNull()

    fun format(epochDay: Long): String =
        LocalDate.ofEpochDay(epochDay).format(displayFormatter)

    fun babyAgeText(dobEpochDay: Long, today: LocalDate = LocalDate.now()): String {
        val dob = LocalDate.ofEpochDay(dobEpochDay)
        val weeks = ChronoUnit.WEEKS.between(dob, today).coerceAtLeast(0)
        val months = Period.between(dob, today).months + Period.between(dob, today).years * 12
        return if (months > 0) "$months months, ${weeks % 4} weeks" else "$weeks weeks"
    }

    fun ageInWeeks(dobEpochDay: Long, today: LocalDate = LocalDate.now()): Int =
        ChronoUnit.WEEKS.between(LocalDate.ofEpochDay(dobEpochDay), today).coerceAtLeast(0).toInt()
}
