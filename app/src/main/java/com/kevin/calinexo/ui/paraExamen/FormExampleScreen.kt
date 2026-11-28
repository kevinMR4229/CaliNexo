package com.kevin.calinexo.ui.paraExamen

import androidx.compose.foundation.layout.Column
import androidx.compose.material3.Button
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExposedDropdownMenuBox
import androidx.compose.material3.ExposedDropdownMenuDefaults
import androidx.compose.material3.OutlinedTextField
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.material3.Text
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.tooling.preview.Preview
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.compose.material3.ExposedDropdownMenuAnchorType


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun FormExampleScreen(
    onValueChange: (String) -> Unit,
    modifier: Modifier = Modifier,
    vm: FormExampleScreenVM = viewModel()
) {

    val state = vm.uiState.collectAsState()

    Column() {
        OutlinedTextField(
            value = state.value.name,
            onValueChange = vm::onNameChange,
            label = {Text("Nombre")},
            singleLine = true
        )

        ExposedDropdownMenuBox(
            expanded = state.value.isExpanded,
            onExpandedChange = vm::onExpandedChange,

        ) {
            OutlinedTextField(
                value = state.value.selectedTipe.name,
                onValueChange = {},
                readOnly = true,
                label = {Text("Tipo")},
                trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = state.value.isExpanded)},
                modifier = Modifier.menuAnchor(type = ExposedDropdownMenuAnchorType.PrimaryNotEditable)
            )

            ExposedDropdownMenu(
                expanded = state.value.isExpanded,
                onDismissRequest = {vm.onExpandedChange(false)}
            ) {
                Tipe.entries.forEach {
                    DropdownMenuItem(
                        text = {Text(it.name)},
                        onClick = {
                            vm.onTipeChanged(it)
                            vm.onExpandedChange(false)
                        }
                    )
                }
            }

            Button(
                onClick = vm::create
            ) { }
        }
    }
}

@Preview
@Composable
fun FormExampleScreenPreview(){
    FormExampleScreen(
        onValueChange = {}
    )
}