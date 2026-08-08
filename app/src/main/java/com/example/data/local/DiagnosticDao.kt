package com.example.data.local

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface DiagnosticDao {
    @Query("SELECT * FROM diagnostic_logs ORDER BY timestamp DESC")
    fun getAllLogs(): Flow<List<DiagnosticEntity>>

    @Query("SELECT * FROM diagnostic_logs WHERE id = :id")
    suspend fun getLogById(id: Long): DiagnosticEntity?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertLog(log: DiagnosticEntity): Long

    @Query("DELETE FROM diagnostic_logs WHERE id = :id")
    suspend fun deleteLogById(id: Long)

    @Query("DELETE FROM diagnostic_logs")
    suspend fun deleteAllLogs()
}
