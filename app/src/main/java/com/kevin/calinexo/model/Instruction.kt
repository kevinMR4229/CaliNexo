package com.kevin.calinexo.model

import androidx.annotation.StringRes

data class Instruction(
    @StringRes val titleRes: Int,
    @StringRes val textRes: Int
)