package com.nulltri.patient.schedule

import android.content.Context
import java.time.ZoneId

internal const val SHOW_DEMO_LABEL = false

@Suppress("UNUSED_PARAMETER")
internal fun initialSchedule(context: Context): MealSchedule =
    MealSchedule(ZoneId.systemDefault(), emptyList())
