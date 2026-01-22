package com.codewhere.janitri.data.repository

import com.codewhere.janitri.data.local.dao.VitalDao
import com.codewhere.janitri.data.local.entity.VitalEntity
import com.codewhere.janitri.data.mapper.toVitalEntity
import com.codewhere.janitri.data.mapper.toVitalModel
import com.codewhere.janitri.domain.model.VitalModel
import com.codewhere.janitri.domain.repository.VitalRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class VitalRepoImpl(
    private val vitalDao: VitalDao
): VitalRepository {
    override suspend fun insertVital(vital: VitalModel) {
        vitalDao.insertVital(vital.toVitalEntity())
    }

    override fun getAllVitals(): Flow<List<VitalModel>> {
        return vitalDao.getVitals()
            .map { vitals ->
                vitals.map { it.toVitalModel() }
            }
    }
}