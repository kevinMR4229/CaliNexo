package com.kevin.calinexo.ui.viewModel

import androidx.lifecycle.ViewModel
import com.kevin.calinexo.model.DifficultyLevel
import com.kevin.calinexo.model.Exercise
import com.kevin.calinexo.repo.Seeder
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

data class ExerciseScreenUIState(
    val filter: String = "",
    val levels: List<DifficultyLevel> = DifficultyLevel.entries,
    val selectedLevel: DifficultyLevel = DifficultyLevel.BEGINNER,
    val exercises: List<Exercise> = Seeder.getAllExercises()
)

class ExerciseScreenVM : ViewModel() {
    private val _uiState = MutableStateFlow(ExerciseScreenUIState())
    val uiState = _uiState.asStateFlow()

    fun onFilterChange(filter: String) {
        _uiState.update { it.copy(filter = filter) }
    }

    fun onLevelSelected(level: DifficultyLevel) {
        _uiState.update { it.copy(selectedLevel = level) }
    }
}
