package com.nulltri.patient.schedule

import android.content.Context
import com.nulltri.patient.R
import java.time.DayOfWeek
import java.time.LocalDate
import java.time.LocalTime
import java.time.ZoneId

internal const val SHOW_DEMO_LABEL = true

internal fun initialSchedule(context: Context): MealSchedule {
    val daily = DayOfWeek.entries.toSet()
    val weekdays = daily - setOf(DayOfWeek.SATURDAY, DayOfWeek.SUNDAY)
    val meals = listOf(
        ScheduledMeal(
            slotId = "breakfast",
            weekdays = daily,
            time = LocalTime.of(7, 30),
            kind = MealKind.Breakfast,
            name = context.getString(R.string.demo_breakfast),
            instructions = context.getString(R.string.demo_breakfast_instructions),
        ),
        ScheduledMeal(
            slotId = "lunch",
            weekdays = daily,
            time = LocalTime.of(12, 30),
            kind = MealKind.Lunch,
            name = context.getString(R.string.demo_lunch),
            instructions = context.getString(R.string.demo_lunch_instructions),
            explanation = context.getString(R.string.demo_lunch_explanation),
            alternatives = listOf(
                MealAlternative(
                    name = context.getString(R.string.demo_alternative_wrap),
                    instructions = context.getString(R.string.demo_alternative_wrap_instructions),
                    whenToUse = context.getString(R.string.demo_alternative_wrap_when),
                ),
                MealAlternative(
                    name = context.getString(R.string.demo_alternative_buffet),
                    instructions = context.getString(R.string.demo_alternative_buffet_instructions),
                    whenToUse = context.getString(R.string.demo_alternative_buffet_when),
                ),
            ),
            isPriority = true,
        ),
        ScheduledMeal(
            slotId = "snack",
            weekdays = weekdays,
            time = LocalTime.of(16, 0),
            kind = MealKind.Snack,
            name = context.getString(R.string.demo_snack),
            instructions = context.getString(R.string.demo_snack_instructions),
        ),
        ScheduledMeal(
            slotId = "dinner",
            weekdays = daily,
            time = LocalTime.of(19, 0),
            kind = MealKind.Dinner,
            name = context.getString(R.string.demo_dinner),
            instructions = context.getString(R.string.demo_dinner_instructions),
        ),
    )
    return MealSchedule(
        zone = ZoneId.of("America/Sao_Paulo"),
        plans = listOf(PublishedPlan("demo-v1", LocalDate.of(2020, 1, 1), meals)),
    )
}
