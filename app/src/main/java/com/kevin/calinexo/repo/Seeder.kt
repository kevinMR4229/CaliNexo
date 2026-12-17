package com.kevin.calinexo.repo

import com.kevin.calinexo.model.DifficultyLevel
import com.kevin.calinexo.model.Effort
import com.kevin.calinexo.model.Exercise
import com.kevin.calinexo.model.Instruction
import com.kevin.calinexo.model.Muscle
import com.kevin.testapplication.R

object Seeder {

    private val exercises: List<Exercise> = listOf(
        //Dominadas
        Exercise(
            id = "pull_up",
            image = R.drawable.imagen_dominadas_prueba,
            nameRes = R.string.exercise_pull_up_name,
            difficulty = DifficultyLevel.INTERMEDIATE,

            muscles = listOf(
                Muscle(
                    nameRes = R.string.muscle_biceps,
                    effort = Effort.HIGH
                ),
                Muscle(
                    nameRes = R.string.muscle_core,
                    effort = Effort.MEDIUM
                )
            ),

            instructions = listOf(
                Instruction(
                    titleRes = R.string.pull_up_grip_title,
                    textRes = R.string.pull_up_grip_description
                ),
                Instruction(
                    titleRes = R.string.pull_up_pull_title,
                    textRes = R.string.pull_up_pull_description
                )
            )
        ),

        //Flexiones
        Exercise(
            id = "push_up",
            image = R.drawable.imagen_flexiones,
            nameRes = R.string.exercise_push_up_name,
            difficulty = DifficultyLevel.BEGINNER,

            muscles = listOf(
                Muscle(
                    nameRes = R.string.muscle_chest,
                    effort = Effort.HIGH
                ),
                Muscle(
                    nameRes = R.string.muscle_back,
                    effort = Effort.LOW
                ),
                Muscle(
                    nameRes = R.string.muscle_biceps,
                    effort = Effort.LOW
                )
            ),

            instructions = listOf(
                Instruction(
                    titleRes = R.string.push_up_setup_title,
                    textRes = R.string.push_up_setup_description
                ),
                Instruction(
                    titleRes = R.string.push_up_lower_title,
                    textRes = R.string.push_up_lower_description
                ),
                Instruction(
                    titleRes = R.string.push_up_raise_title,
                    textRes = R.string.push_up_raise_description
                )
            )
        )
    )


    fun getExerciseById(id: String): Exercise {
        val exercise = exercises.find { it.id == id }

        if (exercise == null) {
            throw IllegalArgumentException("Ejercicio no encontrado")
        }

        return exercise
    }

    fun getAllExercises(): List<Exercise> {
        return exercises.stream().toList()
    }
}
