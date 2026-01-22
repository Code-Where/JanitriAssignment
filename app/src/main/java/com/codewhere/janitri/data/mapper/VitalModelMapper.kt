package com.codewhere.janitri.data.mapper

import com.codewhere.janitri.data.local.entity.VitalEntity
import com.codewhere.janitri.domain.model.VitalModel

fun VitalModel.toVitalEntity(): VitalEntity{
    return VitalEntity(
        systolic = systolic,
        diastolic = diastolic,
        heartRate = heartRate,
        weight = weight,
        babyKicks = babyKicks,
    )
}

fun VitalEntity.toVitalModel(): VitalModel {
    return VitalModel(
        id = id,
        systolic = systolic,
        diastolic = diastolic,
        heartRate = heartRate,
        weight = weight,
        babyKicks = babyKicks,
        timestamp = timestamp
    )
}