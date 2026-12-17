package com.kevin.calinexo.ui.page

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.material3.Text
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import com.kevin.calinexo.ui.component.Filters
import com.kevin.calinexo.ui.component.FiltersData
import com.kevin.calinexo.ui.component.MyTextField
import com.kevin.calinexo.ui.component.MyTextFieldData
import com.kevin.calinexo.ui.theme.CalinexoTheme
import com.kevin.testapplication.R
import androidx.compose.ui.Alignment
import androidx.lifecycle.viewmodel.compose.viewModel
import com.kevin.calinexo.ui.component.CheckField
import com.kevin.calinexo.ui.component.CheckFieldData
import com.kevin.calinexo.ui.component.MyButton
import com.kevin.calinexo.ui.component.MyButtonData
import com.kevin.calinexo.ui.viewModel.LoginScreenVM

@Composable
fun LoginScreen(
    modifier: Modifier = Modifier,
    vm: LoginScreenVM = viewModel()
) {

    val state = vm.uiState.collectAsState()

    Column(
        modifier = modifier
            .padding(horizontal = 15.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Spacer(modifier = Modifier.height(60.dp))

        Text(
            modifier = Modifier,
            text = stringResource(R.string.login),
            color = MaterialTheme.colorScheme.onSurface,
            style = MaterialTheme.typography.bodyMedium
        )

        Spacer(modifier = Modifier.height(5.dp))

        Image(
            painter = painterResource(R.drawable.logo_mejorado),
            contentDescription = stringResource(R.string.app_logo_description),
            modifier = Modifier.size(120.dp)
        )

        Spacer(modifier = Modifier.height(5.dp))

        Text(
            modifier = Modifier,
            text = stringResource(R.string.AppName),
            color = MaterialTheme.colorScheme.onSurface,
            style = MaterialTheme.typography.titleLarge
        )

        Spacer(modifier = Modifier.height(2.dp))

        Text(
            modifier = Modifier,
            text = stringResource(R.string.LoginMessage),
            color = MaterialTheme.colorScheme.onSurface,
            style = MaterialTheme.typography.labelLarge
        )

        Spacer(modifier = Modifier.height(30.dp))


        Filters(
            FiltersData(
                filters = state.value.options,
                labelRes = { it },
                selectedFilter = state.value.options.get(0),
                onFilterSelected = {}
            )
        )

        Spacer(modifier = Modifier.height(30.dp))

        Text(
            modifier = Modifier,
            text = stringResource(R.string.correo),
            color = MaterialTheme.colorScheme.onSurface,
            style = MaterialTheme.typography.bodyLarge
        )

        Spacer(modifier = Modifier.height(10.dp))

        MyTextField(
            MyTextFieldData(
                icon = R.drawable.mail,
                text = state.value.mailText,
                placeHolder = stringResource(R.string.MailPlaceHolder),
                onTextChange = vm::onMailTextChange
            )
        )

        Spacer(modifier = Modifier.height(20.dp))

        Text(
            modifier = Modifier,
            text = stringResource(R.string.contrasenia),
            color = MaterialTheme.colorScheme.onSurface,
            style = MaterialTheme.typography.bodyLarge
        )

        Spacer(modifier = Modifier.height(10.dp))

        MyTextField(
            MyTextFieldData(
                icon = R.drawable.lock,
                text = state.value.passText,
                placeHolder = stringResource(R.string.ContraseniaPlaceHolder),
                onTextChange = vm::onPassTextChange
            )
        )

        Spacer(modifier = Modifier.height(20.dp))

        Row(
            verticalAlignment = Alignment.CenterVertically
        ) {
            CheckField(
                data = CheckFieldData(
                    text = stringResource(R.string.LoginCheckField),
                    checked = state.value.remember,
                    onCheckedChange = vm::onRememberClick
                )
            )

            Spacer(modifier = Modifier.weight(1f))

            Text(stringResource(R.string.LoginContraseniaOlvidada))
        }

        Spacer(modifier = Modifier.height(20.dp))

        MyButton(
            onClick = vm::onButtonClick,
            MyButtonData(
                text = stringResource(R.string.LoginButtonText),
                endIcon = R.drawable.arrow_right24
            )
        )

    }
}

@Preview
@Composable
fun LoginScreenPreview(){
    CalinexoTheme() {
        Surface(
            color = MaterialTheme.colorScheme.background
        ){
            LoginScreen()
        }

    }
}