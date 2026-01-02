package com.example.soccertrainingmvp.data.db

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.example.soccertrainingmvp.data.model.Drill
import kotlinx.coroutines.flow.Flow

@Dao
interface DrillDao {

    @Query("SELECT * FROM drills ORDER BY name ASC")
    fun observeAll(): Flow<List<Drill>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(drill: Drill)

    @Query("DELETE FROM drills WHERE id = :id")
    suspend fun deleteById(id: Long)
}
