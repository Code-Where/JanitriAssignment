package com.codewhere.janitri.presentation.ui.state

import com.codewhere.janitri.domain.model.VitalModel

data class MainScreenState(
    val isAddVitalDialogVisible: Boolean = false,
    val systolic: String = "",
    val diastolic: String = "",
    val heartRate: String = "",
    val weight: String = "",
    val babyKicks: String = ""
)
