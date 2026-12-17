package com.kevin.calinexo.model

import com.kevin.testapplication.R
import androidx.annotation.StringRes

enum class DifficultyLevel(@StringRes val displayNameRes: Int) {
    BEGINNER(R.string.difficulty_beginner),
    INTERMEDIATE(R.string.difficulty_intermediate),
    ADVANCED(R.string.difficulty_advanced),
    PRO(R.string.difficulty_pro)
}
