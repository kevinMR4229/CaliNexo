package com.kevin.calinexo.ui.component

import androidx.compose.ui.res.stringResource
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.kevin.calinexo.model.DifficultyLevel
import com.kevin.calinexo.ui.theme.CalinexoTheme
import com.kevin.testapplication.R

data class HorizontalCardData(
    val id: String,
    val tittle: String,
    val subTittle: DifficultyLevel,
    val image: Int,
    val subtittleColor: Color
)

@Composable
fun HorizontalCard(
    onCardClick: (String) -> Unit = {},
    data: HorizontalCardData,
    modifier: Modifier = Modifier
) {

    Row(
        modifier = modifier
            .fillMaxWidth()
            .background(
                color = MaterialTheme.colorScheme.surfaceContainerLow,
                shape = RoundedCornerShape(20.dp)
            )
            .padding(10.dp)
            .clickable(onClick = {onCardClick(data.id)}),
        verticalAlignment = Alignment.CenterVertically
    ) {

        Box(
            modifier = Modifier
                .size(65.dp)
                .clip(CircleShape),
            contentAlignment = Alignment.Center
        ) {
            Image(
                modifier = Modifier.fillMaxSize(),
                painter = painterResource(data.image),
                contentDescription = data.tittle,
                contentScale = ContentScale.Crop
            )
        }

        Spacer(modifier = Modifier.width(10.dp))

        Column(
            modifier = Modifier.padding(vertical = 5.dp)
        ) {

            Text(
                text = data.tittle,
                color = MaterialTheme.colorScheme.onSurface,
                style = MaterialTheme.typography.labelLarge
            )

            Text(
                text = stringResource(data.subTittle.displayNameRes),
                color = data.subtittleColor,
                style = MaterialTheme.typography.labelSmall
            )
        }
    }

}

@Preview
@Composable
fun HorizontalCardPreview() {
    CalinexoTheme() {
        HorizontalCard(
            data = HorizontalCardData(
                id = "Push_up",
                tittle = stringResource(R.string.exercise_pull_up_name),
                subTittle = DifficultyLevel.INTERMEDIATE,
                image = R.drawable.imagen_dominadas_prueba,
                subtittleColor = Color.Yellow
            )
        )
    }

}