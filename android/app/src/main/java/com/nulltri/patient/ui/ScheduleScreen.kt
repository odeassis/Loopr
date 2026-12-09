package com.nulltri.patient.ui

import android.text.format.DateFormat
import androidx.annotation.DrawableRes
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.selection.selectable
import androidx.compose.foundation.selection.selectableGroup
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.clearAndSetSemantics
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.heading
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.unit.dp
import com.nulltri.patient.R
import com.nulltri.patient.schedule.MealKind
import com.nulltri.patient.schedule.MealOccurrence
import com.nulltri.patient.schedule.SHOW_DEMO_LABEL
import com.nulltri.patient.schedule.ScheduleDay
import java.time.DayOfWeek
import java.time.LocalDate
import java.time.LocalTime
import java.time.format.DateTimeFormatter
import java.time.temporal.TemporalAdjusters

@Composable
internal fun ScheduleScreen(today: LocalDate, day: ScheduleDay, onDate: (LocalDate) -> Unit, onMeal: (MealOccurrence) -> Unit) {
    SchedulePage {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(12.dp),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Text(
                text = stringResource(R.string.app_name),
                modifier = Modifier.weight(1f),
                style = MaterialTheme.typography.titleMedium,
                color = MaterialTheme.colorScheme.primary,
            )
            if (SHOW_DEMO_LABEL) DemoLabel()
        }
        Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
            Text(
                text = stringResource(if (day.date == today) R.string.today else R.string.meal_plan),
                modifier = Modifier.semantics { heading() },
                style = MaterialTheme.typography.displaySmall,
            )
            Text(dateLabel(day.date, today.year), color = MaterialTheme.colorScheme.onSurfaceVariant)
        }

        WeekPicker(day.date, today, onDate)

        if (day.meals.isEmpty()) {
            Text(stringResource(if (day.hasPlan) R.string.no_meals else R.string.no_published_plan))
        } else {
            Text(
                text = stringResource(R.string.meal_schedule),
                modifier = Modifier.semantics { heading() },
                style = MaterialTheme.typography.titleLarge,
            )
            Column {
                day.meals.forEachIndexed { index, occurrence ->
                    MealRow(
                        occurrence = occurrence,
                        hasPrevious = index > 0,
                        hasNext = index < day.meals.lastIndex,
                        onClick = { onMeal(occurrence) },
                    )
                }
            }
        }
    }
}

@Composable
private fun WeekPicker(date: LocalDate, today: LocalDate, onDate: (LocalDate) -> Unit) {
    val weekStart = date.with(TemporalAdjusters.previousOrSame(DayOfWeek.MONDAY))
    val compactText = LocalDensity.current.fontScale <= 1.25f
    Surface(shape = RoundedCornerShape(24.dp), color = MaterialTheme.colorScheme.surfaceContainer) {
        Column(Modifier.fillMaxWidth().padding(8.dp)) {
            BoxWithConstraints(Modifier.fillMaxWidth()) {
                val showWeek = maxWidth >= 336.dp && compactText
                Row(verticalAlignment = Alignment.CenterVertically) {
                    ArrowButton(
                        icon = R.drawable.ic_previous,
                        label = stringResource(if (showWeek) R.string.previous_week else R.string.previous_day),
                        onClick = { onDate(date.minusDays(if (showWeek) 7 else 1)) },
                    )
                    Text(
                        text = if (showWeek) formattedDate(date, "yMMMM") else dateLabel(date, today.year),
                        modifier = Modifier.weight(1f).padding(horizontal = 4.dp),
                        style = MaterialTheme.typography.titleMedium,
                    )
                    ArrowButton(
                        icon = R.drawable.ic_next,
                        label = stringResource(if (showWeek) R.string.next_week else R.string.next_day),
                        onClick = { onDate(date.plusDays(if (showWeek) 7 else 1)) },
                    )
                }
            }
            BoxWithConstraints(Modifier.fillMaxWidth()) {
                if (maxWidth >= 336.dp && compactText) {
                    Row(
                        modifier = Modifier.fillMaxWidth().selectableGroup(),
                    ) {
                        repeat(7) { offset ->
                            val item = weekStart.plusDays(offset.toLong())
                            val selected = item == date
                            val description = if (item == today) {
                                stringResource(R.string.today_date, dateLabel(item, today.year))
                            } else {
                                dateLabel(item, today.year)
                            }
                            Column(
                                modifier = Modifier.weight(1f).heightIn(min = 56.dp)
                                    .clip(RoundedCornerShape(16.dp))
                                    .background(if (selected) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.surfaceContainer)
                                    .selectable(selected = selected, role = Role.Tab) { onDate(item) }
                                    .semantics { contentDescription = description }
                                    .padding(vertical = 6.dp),
                                horizontalAlignment = Alignment.CenterHorizontally,
                                verticalArrangement = Arrangement.Center,
                            ) {
                                val color = if (selected) MaterialTheme.colorScheme.onPrimary else MaterialTheme.colorScheme.onSurface
                                val shortDay = item.dayOfWeek.getDisplayName(java.time.format.TextStyle.SHORT, LocalConfiguration.current.locales[0])
                                    .trimEnd('.')
                                Text(shortDay, Modifier.clearAndSetSemantics {}, color = color, style = MaterialTheme.typography.labelSmall)
                                Text(formattedDate(item, "d"), Modifier.clearAndSetSemantics {}, color = color, style = MaterialTheme.typography.titleMedium)
                            }
                        }
                    }
                }
            }
            if (date != today) {
                TextButton(onClick = { onDate(today) }, modifier = Modifier.align(Alignment.CenterHorizontally)) {
                    Text(stringResource(R.string.back_to_today))
                }
            }
        }
    }
}

@Composable
private fun MealRow(occurrence: MealOccurrence, hasPrevious: Boolean, hasNext: Boolean, onClick: () -> Unit) {
    val meal = occurrence.meal
    val rail = MaterialTheme.colorScheme.outlineVariant
    val shape = RoundedCornerShape(20.dp)
    Row(
        modifier = Modifier.fillMaxWidth().drawBehind {
            val x = if (layoutDirection == androidx.compose.ui.unit.LayoutDirection.Ltr) 26.dp.toPx() else size.width - 26.dp.toPx()
            if (hasPrevious || hasNext) {
                drawLine(
                    color = rail,
                    start = Offset(x, if (hasPrevious) 0f else center.y),
                    end = Offset(x, if (hasNext) size.height else center.y),
                    strokeWidth = 1.dp.toPx(),
                )
            }
        }.padding(vertical = 5.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Surface(
            onClick = onClick,
            modifier = Modifier.fillMaxWidth(),
            shape = shape,
            color = if (meal.isPriority) MaterialTheme.colorScheme.primaryContainer else MaterialTheme.colorScheme.surfaceContainerLow,
            contentColor = if (meal.isPriority) MaterialTheme.colorScheme.onPrimaryContainer else MaterialTheme.colorScheme.onSurface,
        ) {
            Row(
                Modifier.padding(start = 7.dp, end = 14.dp, top = 12.dp, bottom = 12.dp),
                horizontalArrangement = Arrangement.spacedBy(12.dp),
                verticalAlignment = Alignment.CenterVertically,
            ) {
                MealIcon(meal.kind)
                Column(Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(2.dp)) {
                    Text(meal.name, style = MaterialTheme.typography.titleMedium)
                    Text(timeLabel(meal.time), style = MaterialTheme.typography.bodyMedium)
                    if (meal.isPriority) Text(stringResource(R.string.priority_meal), style = MaterialTheme.typography.labelMedium)
                }
                Icon(painterResource(R.drawable.ic_next), contentDescription = null, modifier = Modifier.size(20.dp))
            }
        }
    }
}

@Composable
internal fun MealDetailScreen(occurrence: MealOccurrence?, onBack: () -> Unit) {
    SchedulePage {
        Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            ArrowButton(R.drawable.ic_previous, stringResource(R.string.back_to_schedule), onBack)
            Text(stringResource(R.string.meal_schedule), Modifier.weight(1f), style = MaterialTheme.typography.titleMedium)
            if (SHOW_DEMO_LABEL) DemoLabel()
        }
        if (occurrence == null) {
            Text(stringResource(R.string.meal_unavailable))
        } else {
            val meal = occurrence.meal
            var showAlternatives by rememberSaveable { mutableStateOf(false) }
            Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                MealIcon(meal.kind)
                Text(meal.name, Modifier.semantics { heading() }, style = MaterialTheme.typography.displaySmall)
                Text(
                    stringResource(R.string.meal_date_time, formattedDate(occurrence.date, "yEEEEMMMMd"), timeLabel(meal.time)),
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
                if (meal.isPriority) Text(stringResource(R.string.priority_meal), color = MaterialTheme.colorScheme.primary)
            }
            MealSection(stringResource(R.string.meal_instructions), meal.instructions)
            meal.explanation?.let { MealSection(stringResource(R.string.nutritionist_guidance), it) }

            if (meal.alternatives.isNotEmpty()) {
                Button(onClick = { showAlternatives = !showAlternatives }) {
                    Text(stringResource(if (showAlternatives) R.string.hide_alternatives else R.string.view_alternatives))
                }
                if (showAlternatives) {
                    meal.alternatives.forEach { alternative ->
                        Surface(shape = RoundedCornerShape(20.dp), color = MaterialTheme.colorScheme.surfaceContainer) {
                            Column(Modifier.fillMaxWidth().padding(18.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                                MealSection(alternative.name, alternative.instructions)
                                HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant)
                                Text(stringResource(R.string.when_to_use), style = MaterialTheme.typography.labelLarge)
                                Text(alternative.whenToUse)
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun SchedulePage(content: @Composable () -> Unit) {
    Box(Modifier.fillMaxSize(), contentAlignment = Alignment.TopCenter) {
        Column(
            modifier = Modifier.widthIn(max = 680.dp).fillMaxWidth().verticalScroll(rememberScrollState())
                .padding(horizontal = 16.dp, vertical = 20.dp),
            verticalArrangement = Arrangement.spacedBy(20.dp),
        ) { content() }
    }
}

@Composable
private fun MealSection(title: String, body: String) {
    Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
        Text(title, Modifier.semantics { heading() }, style = MaterialTheme.typography.titleLarge)
        Text(body, style = MaterialTheme.typography.bodyLarge)
    }
}

@Composable
private fun MealIcon(kind: MealKind) {
    val icon = when (kind) {
        MealKind.Breakfast -> R.drawable.ic_breakfast
        MealKind.Lunch, MealKind.Dinner -> R.drawable.ic_meal
        MealKind.Snack -> R.drawable.ic_snack
    }
    Box(
        modifier = Modifier.size(38.dp).clip(RoundedCornerShape(13.dp)).background(MaterialTheme.colorScheme.surfaceVariant),
        contentAlignment = Alignment.Center,
    ) {
        Icon(painterResource(icon), contentDescription = null, tint = MaterialTheme.colorScheme.primary)
    }
}

@Composable
private fun DemoLabel() {
    Surface(shape = RoundedCornerShape(12.dp), color = MaterialTheme.colorScheme.surfaceVariant) {
        Text(stringResource(R.string.demo_plan), Modifier.padding(horizontal = 10.dp, vertical = 6.dp), style = MaterialTheme.typography.labelMedium)
    }
}

@Composable
private fun ArrowButton(@DrawableRes icon: Int, label: String, onClick: () -> Unit) {
    IconButton(onClick = onClick) { Icon(painterResource(icon), contentDescription = label) }
}

@Composable
private fun dateLabel(date: LocalDate, currentYear: Int): String =
    formattedDate(date, if (date.year == currentYear) "EEEEMMMMd" else "yEEEEMMMMd")

@Composable
private fun formattedDate(date: LocalDate, skeleton: String): String {
    val locale = LocalConfiguration.current.locales[0]
    return date.format(DateTimeFormatter.ofPattern(DateFormat.getBestDateTimePattern(locale, skeleton), locale))
}

@Composable
private fun timeLabel(time: LocalTime): String {
    val locale = LocalConfiguration.current.locales[0]
    val skeleton = if (DateFormat.is24HourFormat(LocalContext.current)) "Hm" else "hm"
    return time.format(DateTimeFormatter.ofPattern(DateFormat.getBestDateTimePattern(locale, skeleton), locale))
}
