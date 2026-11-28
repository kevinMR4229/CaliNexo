package com.kevin.calinexo.model

enum class DifficultyLevel(val displayName: String) {
    BEGINNER("Principiante"),
    INTERMEDIATE("Intermedio"),
    ADVANCED("Avanzado"),
    PRO("Pro");

    companion object {
        fun getStringList(): List<String>{
            return DifficultyLevel.entries.map { it.displayName }
        }
    }
}


