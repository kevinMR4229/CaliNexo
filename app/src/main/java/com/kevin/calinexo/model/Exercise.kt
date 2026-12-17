package com.kevin.calinexo.model

import androidx.annotation.StringRes

data class Exercise (
    val id: String,
    val image: Int,
    @StringRes val nameRes: Int,
    val difficulty: DifficultyLevel,
    val muscles: List<Muscle>,
    val instructions: List<Instruction>
)