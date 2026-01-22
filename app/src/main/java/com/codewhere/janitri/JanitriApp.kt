package com.codewhere.janitri

import android.app.Application
import com.codewhere.janitri.common.notifications.NotificationUtil
import com.codewhere.janitri.data.local.AppDatabase
import com.codewhere.janitri.data.repository.VitalRepoImpl
import com.codewhere.janitri.domain.repository.VitalRepository
import com.codewhere.janitri.worker.WorkManagerScheduler

class JanitriApp: Application() {
    lateinit var repository: VitalRepository
        private set

    override fun onCreate() {
        super.onCreate()
        val database = AppDatabase.getInstance(this)
        repository = VitalRepoImpl(database.vitalDao())
        NotificationUtil.createChannel(this)
        WorkManagerScheduler.scheduleVitalsReminder(this)

    }
}