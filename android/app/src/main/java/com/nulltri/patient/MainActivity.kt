package com.nulltri.patient

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.nulltri.patient.schedule.initialSchedule
import com.nulltri.patient.ui.NulltriApp
import com.nulltri.patient.ui.NulltriTheme
import java.time.Clock

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        val schedule = initialSchedule(this)
        val clock = Clock.systemUTC()
        setContent {
            NulltriTheme {
                NulltriApp(schedule, clock)
            }
        }
    }
}
