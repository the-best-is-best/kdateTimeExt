package org.github.tbib.tdatetimeext.extensions

import kotlin.time.Clock
import kotlin.time.ExperimentalTime
import kotlinx.datetime.LocalTime
import kotlinx.datetime.TimeZone
import kotlinx.datetime.toLocalDateTime


@OptIn(ExperimentalTime::class)
fun LocalTime.Companion.now(timeZone: TimeZone = TimeZone.currentSystemDefault()): LocalTime {
    return Clock.System.now().toLocalDateTime(timeZone).time
}

val LocalTime.Companion.MIN: LocalTime
    get() = LocalTime(0, 0, 0, 0)

val LocalTime.Companion.MAX: LocalTime
    get() = LocalTime(23, 59, 59, 999_999_999)

fun LocalTime.withMinute(minute: Int): LocalTime {
    return if (this.minute == minute) {
        this
    } else {
        LocalTime(this.hour, minute, this.second, this.nanosecond)
    }
}

fun LocalTime.withHour(hour: Int): LocalTime {
    return if (this.hour == hour) {
        this
    } else {
        LocalTime(hour, this.minute, this.second, this.nanosecond)
    }
}

fun LocalTime.isBefore(other: LocalTime): Boolean {
    return this < other
}

fun LocalTime.isAfter(other: LocalTime): Boolean {
    return this > other
}

fun LocalTime.formatLocalTime(
    withoutSeconds: Boolean = true,
    use24HourFormat: Boolean = false
): String {
    val hourStr = if (use24HourFormat) {
        this.hour.toString().padStart(2, '0')
    } else {
        val h = if (this.hour % 12 == 0) 12 else this.hour % 12
        h.toString().padStart(2, '0')
    }

    val amPm = if (use24HourFormat) "" else if (this.hour < 12) " AM" else " PM"
    val minuteStr = this.minute.toString().padStart(2, '0')
    val secondStr = if (withoutSeconds) "" else ":${this.second.toString().padStart(2, '0')}"

    return "$hourStr : $minuteStr$secondStr$amPm"
}

fun LocalTime.Companion.parseFromCustomFormat(value: String): LocalTime? {
    return try {
        val amPm = if (value.contains("PM", ignoreCase = true)) "PM" else "AM"
        val cleanValue =
            value.replace("AM", "", ignoreCase = true).replace("PM", "", ignoreCase = true).trim()
        val parts = cleanValue.split(":").map { it.trim() }
        val hourPart = parts[0].toInt()
        val minute = parts[1].toInt()
        val second = if (parts.size > 2) parts[2].toInt() else 0

        var hour = hourPart
        if (amPm == "PM" && hour < 12) hour += 12
        if (amPm == "AM" && hour == 12) hour = 0

        LocalTime(hour, minute, second)
    } catch (e: Exception) {
        null
    }
}
