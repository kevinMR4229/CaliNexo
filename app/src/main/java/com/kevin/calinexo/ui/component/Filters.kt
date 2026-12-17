package com.kevin.calinexo.ui.component

import androidx.compose.ui.res.stringResource
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.kevin.calinexo.model.DifficultyLevel

data class FiltersData<T>(
    val filters: List<T>,
    val labelRes: (T) -> Int,
    val selectedFilter: T,
    val onFilterSelected: (T) -> Unit
)

@Composable
fun <T> Filters(
    data: FiltersData<T>,
    modifier: Modifier = Modifier
) {

    Row(
        modifier = modifier.background(
            color = MaterialTheme.colorScheme.surfaceContainer,
            shape = RoundedCornerShape(50.dp)
        )
    ) {

        for (option in data.filters) {

            FilterCategory(
                data = FilterCategoryData(
                    filter = stringResource(data.labelRes(option)),
                    selected = option == data.selectedFilter
                ),
                onClick = {
                    data.onFilterSelected(option)
                }
            )
        }
    }
}

@Preview
@Composable
fun FiltersPreview() {

    Filters(
        data = FiltersData(
            filters = DifficultyLevel.entries,
            labelRes = { it.displayNameRes },
            selectedFilter = DifficultyLevel.BEGINNER,
            onFilterSelected = {}
        )
    )
}