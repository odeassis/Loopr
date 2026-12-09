package com.nulltri.patient.ui

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.safeDrawingPadding
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.produceState
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.compose.LocalLifecycleOwner
import androidx.lifecycle.repeatOnLifecycle
import androidx.navigation3.runtime.NavEntry
import androidx.navigation3.runtime.NavKey
import androidx.navigation3.runtime.rememberNavBackStack
import androidx.navigation3.runtime.rememberSaveableStateHolderNavEntryDecorator
import androidx.navigation3.ui.NavDisplay
import com.nulltri.patient.schedule.MealSchedule
import java.time.Clock
import java.time.Duration
import java.time.LocalDate
import kotlinx.coroutines.delay
import kotlinx.coroutines.isActive
import kotlinx.serialization.Serializable
import kotlin.time.Duration.Companion.milliseconds

@Serializable
private data object ScheduleRoute : NavKey

@Serializable
private data class MealRoute(val epochDay: Long, val planId: String, val slotId: String) : NavKey

@Composable
internal fun NulltriApp(schedule: MealSchedule, clock: Clock) {
    val backStack = rememberNavBackStack(ScheduleRoute)
    val lifecycle = LocalLifecycleOwner.current.lifecycle
    val today by produceState(schedule.today(clock), schedule, clock, lifecycle) {
        lifecycle.repeatOnLifecycle(Lifecycle.State.STARTED) {
            while (isActive) {
                val now = clock.instant()
                value = now.atZone(schedule.zone).toLocalDate()
                val nextDay = value.plusDays(1).atStartOfDay(schedule.zone).toInstant()
                delay(Duration.between(now, nextDay).toMillis().coerceIn(1L, 60_000L).milliseconds)
            }
        }
    }

    Surface(Modifier.fillMaxSize()) {
        NavDisplay(
            backStack = backStack,
            modifier = Modifier.fillMaxSize().safeDrawingPadding(),
            onBack = { if (backStack.size > 1) backStack.removeLastOrNull() },
            entryDecorators = listOf(rememberSaveableStateHolderNavEntryDecorator()),
            entryProvider = { route ->
                when (route) {
                    ScheduleRoute -> NavEntry(route) {
                        var selectedDay by rememberSaveable { mutableStateOf<Long?>(null) }
                        val date = selectedDay?.let(LocalDate::ofEpochDay) ?: today
                        ScheduleScreen(
                            today = today,
                            day = schedule.day(date),
                            onDate = { selected ->
                                selectedDay = selected.takeUnless { it == today }?.toEpochDay()
                            },
                            onMeal = { occurrence ->
                                if (backStack.lastOrNull() == ScheduleRoute) {
                                    backStack.add(
                                        MealRoute(occurrence.date.toEpochDay(), occurrence.planId, occurrence.meal.slotId),
                                    )
                                }
                            },
                        )
                    }
                    is MealRoute -> NavEntry(route) {
                        MealDetailScreen(
                            occurrence = schedule.occurrence(
                                LocalDate.ofEpochDay(route.epochDay), route.planId, route.slotId,
                            ),
                            onBack = { if (backStack.lastOrNull() == route) backStack.removeLastOrNull() },
                        )
                    }
                    else -> error("Unexpected Nulltri route: $route")
                }
            },
        )
    }
}
