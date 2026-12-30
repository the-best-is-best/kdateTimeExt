package org.github.tbib.tdatetimeext.extensions

import kotlin.time.Instant
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertNull
import kotlin.test.assertTrue
import kotlinx.datetime.LocalDate
import kotlinx.datetime.LocalDateTime
import kotlinx.datetime.LocalTime
import kotlinx.datetime.TimeZone

class DateTimeExtTest {
    @Test
    fun leapYearClampsDate() {
        assertEquals(LocalDate(2024, 2, 29), LocalDate(2024, 1, 31).withMonth(2))
        assertEquals(LocalDate(2023, 2, 28), LocalDate(2024, 2, 29).withYear(2023))
        assertTrue(LocalDate(2024, 2, 29).isLeapYear)
    }

    @Test
    fun dateFormattingAndParsingRoundTrip() {
        val date = LocalDate(2024, 2, 29)
        assertEquals("29-02-2024", date.formatLocalDate())
        assertEquals("2024-02-29", date.formatLocalDateToServer())
        assertEquals(date, LocalDate.safeParse(date.formatLocalDate()))
        assertEquals(date, LocalDate.safeParse(date.formatLocalDateToServer()))
        assertNull(LocalDate.safeParse("31-02-2024"))
    }

    @Test
    fun timePreservesSubsecondsAndHandlesNoonMidnight() {
        val time = LocalTime(23, 59, 45, 123456789)
        assertEquals(LocalTime(8, 59, 45, 123456789), time.withHour(8))
        assertEquals(LocalTime(23, 1, 45, 123456789), time.withMinute(1))
        assertEquals(LocalTime(12, 30), LocalTime.parseFromCustomFormat("12:30 PM"))
        assertEquals(LocalTime(0, 30), LocalTime.parseFromCustomFormat("12:30 AM"))
    }

    @Test
    fun instantUtcConversionsAndOffset() {
        val instant = Instant.parse("2024-02-29T23:30:00Z")
        val utc = instant.toLocalDateTimeWithTimeZone(TimeZone.UTC)
        assertEquals(LocalDateTime(2024, 2, 29, 23, 30), utc)
        assertEquals(instant, utc.toInstantWithZone(TimeZone.UTC))
        assertEquals("2024-02-29T23:30:00+00:00", utc.toIsoStringWithOffset(TimeZone.UTC))
        assertEquals(LocalDate(2024, 3, 1), instant.toLocalDate(TimeZone.of("UTC+2")))
    }
}
