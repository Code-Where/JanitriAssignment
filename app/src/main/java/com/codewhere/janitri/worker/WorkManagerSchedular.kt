package com.codewhere.janitri.worker

import android.content.Context
import androidx.work.ExistingPeriodicWorkPolicy
import androidx.work.PeriodicWorkRequestBuilder
import androidx.work.WorkManager
import java.util.concurrent.TimeUnit

object WorkManagerScheduler {
    fun scheduleVitalsReminder(context: Context) {
        val workRequest =
            PeriodicWorkRequestBuilder<VitalReminderWorker>(
                5, TimeUnit.HOURS
            ).build()

        WorkManager.getInstance(context).enqueueUniquePeriodicWork(
            "VitalsReminderWork",
            ExistingPeriodicWorkPolicy.KEEP,
            workRequest
        )
    }
}
