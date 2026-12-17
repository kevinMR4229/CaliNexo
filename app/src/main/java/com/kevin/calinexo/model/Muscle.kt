package com.kevin.calinexo.model

import androidx.annotation.StringRes

data class Muscle(
    @StringRes val nameRes: Int,
    val effort: Effort
)