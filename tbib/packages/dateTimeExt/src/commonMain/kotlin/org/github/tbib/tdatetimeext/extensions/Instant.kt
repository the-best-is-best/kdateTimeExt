package org.github.tbib.tdatetimeext.extensions


import kotlin.time.Clock
import kotlin.time.ExperimentalTime
import kotlin.time.Instant
import kotlinx.datetime.LocalDate
import kotlinx.datetime.LocalDateTime
import kotlinx.datetime.TimeZone
import kotlinx.datetime.format
import kotlinx.datetime.format.DateTimeFormat
import kotlinx.datetime.toInstant
import kotlinx.datetime.toLocalDateTime

fun Instant.nowInstant(): Instant {
    return Clock.System.now()
}

@OptIn(ExperimentalTime::class)
fun Instant.toLocalDate(timeZone: TimeZone = TimeZone.currentSystemDefault()): LocalDate =
    this.toLocalDateTime(timeZone).date


@OptIn(ExperimentalTime::class)
fun Instant.toLocalDateTimeWithTimeZone(timeZone: TimeZone = TimeZone.currentSystemDefault()): LocalDateTime {
    return this.toLocalDateTime(timeZone)
}


fun Instant.format(
    format: DateTimeFormat<LocalDateTime>,
    timeZone: TimeZone = TimeZone.currentSystemDefault(),
): String = this.toLocalDateTime(timeZone).format(format)

fun String.toInstantFromRequestFormat(
    format: DateTimeFormat<LocalDateTime>,

    ): Instant {
    // Trim and parse using the single source of truth
    val localDateTime = LocalDateTime.parse(this.trim(), format)

    // Convert to Instant using UTC
    return localDateTime.toInstant(TimeZone.UTC)
}
