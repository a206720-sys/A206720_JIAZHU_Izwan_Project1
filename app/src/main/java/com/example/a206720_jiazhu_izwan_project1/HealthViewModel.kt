package com.example.a206720_jiazhu_izwan_project1

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel

class HealthViewModel : ViewModel() {
    var currentName by mutableStateOf("")
    var currentWater by mutableStateOf("")
    var currentSleep by mutableStateOf("")
    var currentExercise by mutableStateOf("")

    var records by mutableStateOf(listOf<HealthRecord>())
        private set

    var selectedRecord by mutableStateOf(HealthRecord())
        private set

    fun updateCurrentInput(
        name: String,
        water: String,
        sleep: String,
        exercise: String
    ) {
        currentName = name
        currentWater = water
        currentSleep = sleep
        currentExercise = exercise
    }

    fun addRecord() {
        val newRecord = HealthRecord(
            name = currentName,
            water = currentWater,
            sleep = currentSleep,
            exercise = currentExercise
        )
        records = records + newRecord
        selectedRecord = newRecord
    }

    fun selectRecord(record: HealthRecord) {
        selectedRecord = record
    }

    fun calculateHealthStatus(): String {
        return if (currentWater.isNotBlank() && currentSleep.isNotBlank() && currentExercise.isNotBlank()) {
            "Good progress"
        } else {
            "Need more input"
        }
    }
}