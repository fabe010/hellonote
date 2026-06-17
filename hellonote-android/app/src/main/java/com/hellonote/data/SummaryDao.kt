package com.hellonote.data

import androidx.room.*
import kotlinx.coroutines.flow.Flow

@Dao
interface SummaryDao {
    @Query("SELECT * FROM summaries ORDER BY createdAt DESC")
    fun getAll(): Flow<List<SummaryEntity>>

    @Query("SELECT * FROM summaries ORDER BY createdAt DESC LIMIT 1")
    suspend fun getLatest(): SummaryEntity?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(summary: SummaryEntity)

    @Query("DELETE FROM summaries WHERE id = :id")
    suspend fun deleteById(id: String)

    @Query("DELETE FROM summaries")
    suspend fun deleteAll()

    @Query("SELECT COUNT(*) FROM summaries WHERE createdAt > :since")
    suspend fun countSince(since: Long): Int
}
