package com.nulltri.patient.schedule

import java.time.Clock
import java.time.DayOfWeek
import java.time.LocalDate
import java.time.LocalTime
import java.time.ZoneId

enum class MealKind { Breakfast, Lunch, Snack, Dinner }

data class MealAlternative(
    val name: String,
    val instructions: String,
    val whenToUse: String,
)

data class ScheduledMeal(
    val slotId: String,
    val weekdays: Set<DayOfWeek>,
    val time: LocalTime,
    val kind: MealKind,
    val name: String,
    val instructions: String,
    val explanation: String? = null,
    val alternatives: List<MealAlternative> = emptyList(),
    val isPriority: Boolean = false,
)

data class PublishedPlan(
    val id: String,
    val startsOn: LocalDate,
    val meals: List<ScheduledMeal>,
) {
    init {
        require(meals.map { it.slotId }.toSet().size == meals.size)
    }
}

data class MealOccurrence(
    val date: LocalDate,
    val planId: String,
    val meal: ScheduledMeal,
)

data class ScheduleDay(val date: LocalDate, val hasPlan: Boolean, val meals: List<MealOccurrence>)

class MealSchedule(val zone: ZoneId, plans: List<PublishedPlan>) {
    private val versions = plans.sortedBy { it.startsOn }

    init {
        require(versions.map { it.id }.toSet().size == versions.size)
        require(versions.map { it.startsOn }.toSet().size == versions.size)
    }

    fun today(clock: Clock): LocalDate = clock.instant().atZone(zone).toLocalDate()

    fun day(date: LocalDate): ScheduleDay {
        val plan = versions.lastOrNull { !it.startsOn.isAfter(date) }
            ?: return ScheduleDay(date, hasPlan = false, meals = emptyList())

        val meals = plan.meals
            .filter { date.dayOfWeek in it.weekdays }
            .sortedWith(compareBy(ScheduledMeal::time, ScheduledMeal::slotId))
            .map { MealOccurrence(date, plan.id, it) }
        return ScheduleDay(date, hasPlan = true, meals = meals)
    }

    fun occurrence(date: LocalDate, planId: String, slotId: String): MealOccurrence? =
        day(date).meals.firstOrNull { it.planId == planId && it.meal.slotId == slotId }
}
