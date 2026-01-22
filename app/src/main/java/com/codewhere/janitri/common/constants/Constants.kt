package com.codewhere.janitri.common.constants

import com.codewhere.janitri.domain.model.VitalModel

object Constants {
    val sampleVitalsList = listOf(
        VitalModel(
            id = 1,
            systolic = 120,
            diastolic = 80,
            heartRate = 72,
            weight = 60.5f,
            babyKicks = 15,
            timestamp = System.currentTimeMillis() - 3600000
        ),
        VitalModel(
            id = 2,
            systolic = 118,
            diastolic = 78,
            heartRate = 75,
            weight = 60.8f,
            babyKicks = 18,
            timestamp = System.currentTimeMillis() - 7200000
        ),
        VitalModel(
            id = 3,
            systolic = 122,
            diastolic = 82,
            heartRate = 70,
            weight = 61.0f,
            babyKicks = 20,
            timestamp = System.currentTimeMillis() - 10800000
        ),
        VitalModel(
            id = 4,
            systolic = 116,
            diastolic = 76,
            heartRate = 74,
            weight = 61.2f,
            babyKicks = 17,
            timestamp = System.currentTimeMillis() - 14400000
        )
    )

}