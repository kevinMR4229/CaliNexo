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
    val levels: List<String> = DifficultyLevel.getStringList(),
    val selectedLevel: String = DifficultyLevel.BEGINNER.displayName,
    val exercises: List<Exercise> = emptyList()
)

class ExerciseScreenVM : ViewModel() {
    private val _uiState = MutableStateFlow(ExerciseScreenUIState())

    val uiState = _uiState.asStateFlow()

    fun load() {

        _uiState.value = _uiState.value.copy(
            exercises = Seeder.getAllExercises()
                .filter { exercise ->
                    exercise.difficulty.displayName.equals(_uiState.value.selectedLevel)
                }
        )
    }

    fun onFilterChange(filter: String) {
        _uiState.update {
            it.copy(
                filter = filter,
                exercises = Seeder.getExercisesFilterNameLevel(filter, _uiState.value.selectedLevel)
            )
        }

    }

    fun onLevelSelected(level: String) {

        _uiState.update {
            it.copy(
                selectedLevel = level,
                exercises = Seeder.getExercisesFilterNameLevel(_uiState.value.filter, level)
            )
        }
    }


}