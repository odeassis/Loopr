package com.nulltri.patient.schedule

import java.time.Clock
import java.time.DayOfWeek
import java.time.Instant
import java.time.LocalDate
import java.time.LocalTime
import java.time.ZoneId
import java.time.ZoneOffset
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test

class MealScheduleTest {
    private val monday = LocalDate.of(2026, 12, 7)
    private val zone = ZoneId.of("America/Sao_Paulo")

    @Test
    fun `uses the scheduled zone for the day boundary`() {
        val schedule = MealSchedule(zone, emptyList())
        val beforeMidnight = Clock.fixed(Instant.parse("2026-12-08T02:59:59Z"), ZoneOffset.UTC)
        val midnight = Clock.fixed(Instant.parse("2026-12-08T03:00:00Z"), ZoneOffset.UTC)

        assertEquals(monday, schedule.today(beforeMidnight))
        assertEquals(monday.plusDays(1), schedule.today(midnight))
    }

    @Test
    fun `filters recurrence and orders meals without discarding equal times`() {
        val schedule = MealSchedule(zone, listOf(PublishedPlan("v1", monday, listOf(
            meal("dinner", 19), meal("lunch", 12), meal("backup", 12), meal("breakfast", 7),
        ))))

        assertEquals(listOf("breakfast", "backup", "lunch", "dinner"), schedule.day(monday).meals.map { it.meal.slotId })
        assertTrue(schedule.day(monday.plusDays(1)).hasPlan)
        assertTrue(schedule.day(monday.plusDays(1)).meals.isEmpty())
        assertFalse(schedule.day(monday.minusDays(1)).hasPlan)
    }

    @Test
    fun `future revisions preserve dated details and reject a mismatched version`() {
        val nextMonday = monday.plusWeeks(1)
        val updatedLunch = meal("lunch", 13).copy(instructions = "Updated instructions")
        val schedule = MealSchedule(zone, listOf(
            PublishedPlan("v2", nextMonday, listOf(updatedLunch)),
            PublishedPlan("v1", monday, listOf(meal("lunch", 12))),
        ))

        assertEquals(LocalTime.NOON, schedule.occurrence(monday, "v1", "lunch")?.meal?.time)
        assertEquals(updatedLunch, schedule.occurrence(nextMonday, "v2", "lunch")?.meal)
        assertNull(schedule.occurrence(nextMonday, "v1", "lunch"))
        assertNull(schedule.occurrence(monday, "v1", "missing-meal"))
    }

    private fun meal(id: String, hour: Int) = ScheduledMeal(
        slotId = id,
        weekdays = setOf(DayOfWeek.MONDAY),
        time = LocalTime.of(hour, 0),
        kind = MealKind.Lunch,
        name = id,
        instructions = "Original instructions",
    )
}
