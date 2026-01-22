package com.codewhere.janitri.data.local.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.codewhere.janitri.data.local.entity.VitalEntity
import com.codewhere.janitri.domain.model.VitalModel
import kotlinx.coroutines.flow.Flow

@Dao
interface VitalDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertVital(vital: VitalEntity)

    @Query("SELECT * FROM vitals ORDER BY timestamp DESC")
    fun getVitals(): Flow<List<VitalEntity>>

}