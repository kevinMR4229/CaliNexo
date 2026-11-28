package com.kevin.calinexo.ui.paraExamen

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExposedDropdownMenuBox
import androidx.compose.material3.ExposedDropdownMenuDefaults
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun FormExampleScreen(
    onModelCreated: () -> Unit = {},
    modifier: Modifier = Modifier,
    vm: FormExampleScreenVM = viewModel()
) {

    val state = vm.uiState.collectAsState()

    Column(
        modifier = modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {

        OutlinedTextField(
            value = state.value.name,
            onValueChange = vm::onNameChange,
            modifier = Modifier.fillMaxWidth(),
            label = {
                Text("Nombre")
            },
            singleLine = true
        )

        ExposedDropdownMenuBox(
            expanded = state.value.isExpanded,
            onExpandedChange = vm::onExpandedChange
        ) {

            OutlinedTextField(
                value = state.value.selectedTipe.name,
                onValueChange = {},
                readOnly = true,
                label = {
                    Text("Tipo")
                },
                trailingIcon = {
                    ExposedDropdownMenuDefaults.TrailingIcon(
                        expanded = state.value.isExpanded
                    )
                },
                modifier = Modifier.menuAnchor()
            )

            ExposedDropdownMenu(
                expanded = state.value.isExpanded,
                onDismissRequest = {
                    vm.onExpandedChange(false)
                }
            ) {

                Tipe.entries.forEach { tipe ->
                    DropdownMenuItem(
                        text = {
                            Text(tipe.name)
                        },
                        onClick = {
                            vm.onTipeChanged(tipe)
                            vm.onExpandedChange(false)
                        }
                    )
                }
            }
        }

        Button(
            onClick = {
                if (vm.create()) {
                    onModelCreated()
                }
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Crear modelo")
        }

        if (state.value.createdModel != null) {
            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = "Creado: ${state.value.createdModel}"
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
fun FormExampleScreenPreview() {
    FormExampleScreen()
}
