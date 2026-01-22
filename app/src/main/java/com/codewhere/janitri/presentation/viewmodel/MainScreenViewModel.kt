package com.codewhere.janitri.presentation.viewmodel

import androidx.compose.runtime.collectAsState
import androidx.compose.ui.platform.LocalContext
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.codewhere.janitri.JanitriApp
import com.codewhere.janitri.common.uiEvents.UiEvents
import com.codewhere.janitri.domain.model.VitalModel
import com.codewhere.janitri.domain.repository.VitalRepository
import com.codewhere.janitri.presentation.ui.state.MainScreenState
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.launchIn
import kotlinx.coroutines.flow.onEach
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class MainScreenViewModel(
    private val repository: VitalRepository
) : ViewModel() {

    private val _state = MutableStateFlow(MainScreenState())
    val state = _state.asStateFlow()

    private val _vitalLists = MutableStateFlow<List<VitalModel>>(emptyList())
    val vitalLists = _vitalLists.asStateFlow()

    private val _uiEvents = Channel<UiEvents>()
    val uiEvents = _uiEvents.receiveAsFlow()

    init {
        observeVitals()
    }

    private fun observeVitals() {
        repository.getAllVitals()
            .onEach { vitals ->
                _vitalLists.value = vitals
            }
            .launchIn(viewModelScope)

    }

    fun onSystolicChange(value: String) {
        _state.update { it.copy(systolic = value) }
    }

    fun onDiastolicChange(value: String) {
        _state.update { it.copy(diastolic = value) }
    }

    fun onHeartRateChange(value: String) {
        _state.update { it.copy(heartRate = value) }
    }

    fun onWeightChange(value: String) {
        _state.update { it.copy(weight = value) }
    }

    fun onBabyKicksChange(value: String) {
        _state.update { it.copy(babyKicks = value) }
    }

    fun addVital() {
        viewModelScope.launch {
            runCatching {
                repository.insertVital(
                    VitalModel(
                        id = 0,
                        systolic = state.value.systolic.toInt(),
                        diastolic = state.value.diastolic.toInt(),
                        heartRate = state.value.heartRate.toInt(),
                        weight = state.value.weight.toFloat(),
                        babyKicks = state.value.babyKicks.toInt(),
                        timestamp = System.currentTimeMillis()
                    )
                )
            }.onSuccess {
                _uiEvents.send(UiEvents.ShowToast("Vital Added Successfully"))
                onDismiss()
            }.onFailure {
                _uiEvents.send(UiEvents.ShowToast("Invalid Input: Please enter valid values"))
            }
        }
    }

    fun onAddVitalDialog() {
        _state.update { it.copy(isAddVitalDialogVisible = true) }
    }

    fun onDismiss() {
        _state.update { it.copy(isAddVitalDialogVisible = false) }
        clearForm()
    }

    private fun clearForm() {
        _state.update {
            it.copy(
                systolic = "",
                diastolic = "",
                heartRate = "",
                weight = "",
                babyKicks = ""
            )
        }
    }
}
