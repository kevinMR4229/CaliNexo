package com.kevin.calinexo.ui.paraExamen

object SeederExample {

    private val models = mutableListOf(
        ModelExample(
            id = 1,
            nombre = "Pepe",
            tipo = Tipe.TIPE1
        )
    )

    fun crear(nombre: String, tipo: Tipe): ModelExample {
        val nuevoModelo = ModelExample(
            id = (models.maxOfOrNull { it.id } ?: 0) + 1,
            nombre = nombre,
            tipo = tipo
        )

        models.add(nuevoModelo)
        return nuevoModelo
    }

    fun getAllModels(): List<ModelExample> {
        return models.toList()
    }
}
