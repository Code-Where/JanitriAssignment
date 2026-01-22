package com.codewhere.janitri.domain.model

data class VitalModel(
    val id: Int,
    val systolic: Int,
    val diastolic: Int,
    val heartRate: Int,
    val weight: Float,
    val babyKicks: Int,
    val timestamp: Long
)