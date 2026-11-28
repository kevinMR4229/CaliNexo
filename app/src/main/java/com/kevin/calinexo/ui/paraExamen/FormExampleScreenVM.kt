package com.kevin.calinexo.ui.paraExamen

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

data class FormExampleScreenUIState(
    val name: String = "",
    val isExpanded: Boolean = false,
    val selectedTipe: Tipe = Tipe.TIPE1
)

class FormExampleScreenVM : ViewModel() {
    private val _uiState = MutableStateFlow(FormExampleScreenUIState())
    val uiState = _uiState.asStateFlow()


    fun onNameChange(text: String) {
        _uiState.update {
            it.copy(
                name = text
            )
        }
    }

    fun onExpandedChange(isExpanded: Boolean) {
        _uiState.update {
            it.copy(
                isExpanded = isExpanded
            )
        }
    }

    fun onTipeChanged(tipe: Tipe) {
        _uiState.update {
            it.copy(
                selectedTipe = tipe
            )
        }
    }

    fun create(){
        //LLamo a la funcion de crear un nuevo modelo que tendria en el seeder
    }
}