package com.example.soccertrainingmvp.data.repo

import com.example.soccertrainingmvp.data.db.DrillDao
import com.example.soccertrainingmvp.data.model.Drill
import kotlinx.coroutines.flow.Flow

class DrillRepository(private val dao: DrillDao) {

    fun observeAll(): Flow<List<Drill>> = dao.observeAll()

    suspend fun add(name: String) {
        dao.insert(Drill(name = name.trim()))
    }

    suspend fun delete(id: Long) {
        dao.deleteById(id)
    }

    suspend fun seedIfEmpty(current: List<Drill>) {
        if (current.isNotEmpty()) return

        dao.insert(Drill(name = "1v1 Gate Dribble", durationMin = 12, notes = "Feints + burst"))
        dao.insert(Drill(name = "Passing Lanes", durationMin = 10, notes = "Scanning + first touch"))
    }
}
