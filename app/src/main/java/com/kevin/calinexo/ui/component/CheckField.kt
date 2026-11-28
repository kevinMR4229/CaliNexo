package com.kevin.calinexo.ui.component

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Row
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.material3.Checkbox
import androidx.compose.material3.Text
import androidx.compose.ui.Alignment
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import com.kevin.calinexo.ui.theme.CalinexoTheme
import com.kevin.testapplication.R

data class CheckFieldData(
    val text: String,
    val checked: Boolean,
    val onCheckedChange: (Boolean) -> Unit
)

@Composable
fun CheckField(data: CheckFieldData, modifier: Modifier = Modifier){
    Row(
        modifier = modifier,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Checkbox(
            //modifier = Modifier
            //    .background(color = ),
            checked = data.checked,
            onCheckedChange = data.onCheckedChange
        )

        Text(
            text = data.text
        )
    }
}

@Preview
@Composable
fun CheckFieldPreview(){
    CalinexoTheme() {
        CheckField(
            CheckFieldData(
                text = stringResource(R.string.LoginCheckField),
                checked = false,
                onCheckedChange = {}
            )
        )
    }
}