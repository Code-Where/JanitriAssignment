package com.codewhere.janitri.domain.repository

import com.codewhere.janitri.domain.model.VitalModel
import kotlinx.coroutines.flow.Flow

interface VitalRepository {
    suspend fun insertVital(vital: VitalModel)
    fun getAllVitals(): Flow<List<VitalModel>>
}