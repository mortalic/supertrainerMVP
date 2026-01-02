package com.example.soccertrainingmvp.ui.vm

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.soccertrainingmvp.data.db.AppDb
import com.example.soccertrainingmvp.data.model.Drill
import com.example.soccertrainingmvp.data.repo.DrillRepository
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class DrillViewModel(app: Application) : AndroidViewModel(app) {

    private val repo = DrillRepository(AppDb.get(app).drillDao())

    val drills: StateFlow<List<Drill>> =
        repo.observeAll().stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5_000),
            initialValue = emptyList()
        )

    fun seedIfEmpty() {
        viewModelScope.launch { repo.seedIfEmpty(drills.value) }
    }

    fun add(name: String) {
        viewModelScope.launch { repo.add(name) }
    }

    fun delete(id: Long) {
        viewModelScope.launch { repo.delete(id) }
    }
}
