package com.kevin.calinexo.ui.viewModel

import com.kevin.testapplication.R
import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

data class LoginScreenUIState(
    val options: List<Int> = listOf(R.string.login_option_sign_in, R.string.login_option_register),
    val mailText: String = "",
    val passText: String = "",
    val remember: Boolean = false
)

class LoginScreenVM : ViewModel(){
    private val _uiState = MutableStateFlow(LoginScreenUIState())

    val uiState = _uiState.asStateFlow()

    fun onRememberClick(remember: Boolean){
        _uiState.update {
            it.copy(
                remember = remember
            )
        }
    }

    fun onMailTextChange(mail: String){
        _uiState.update {
            it.copy(
                mailText = mail
            )
        }
    }

    fun onPassTextChange(pass: String){
        _uiState.update {
            it.copy(
                passText = pass
            )
        }
    }


    fun onButtonClick(){

    }


}