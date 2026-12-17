package com.kevin.calinexo.ui.page

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.kevin.calinexo.ui.component.MyButton
import com.kevin.calinexo.ui.component.MyButtonData
import com.kevin.calinexo.ui.component.MediaCard
import com.kevin.calinexo.ui.component.MediaCardData
import com.kevin.calinexo.ui.component.PageTitleData
import com.kevin.calinexo.ui.component.PageTitle
import com.kevin.calinexo.ui.theme.CalinexoTheme
import com.kevin.calinexo.ui.viewModel.ExerciseDetailScreenVM
import com.kevin.testapplication.R
import androidx.compose.material3.Surface
import androidx.compose.ui.res.stringResource
import com.kevin.calinexo.model.DifficultyLevel
import com.kevin.calinexo.model.Effort
import com.kevin.calinexo.ui.component.InfoChip
import com.kevin.calinexo.ui.component.InfoChipData
import com.kevin.calinexo.ui.component.InstructionStepCard
import com.kevin.calinexo.ui.component.InstructionStepCardData
import com.kevin.calinexo.ui.theme.AdvancedLevel
import com.kevin.calinexo.ui.theme.BeginnerLevel
import com.kevin.calinexo.ui.theme.IntermediateLevel
import com.kevin.calinexo.ui.theme.ProLevel


@Composable
fun ExerciseDetailScreen(
    id: String,
    modifier: Modifier = Modifier,
    vm: ExerciseDetailScreenVM = viewModel()
) {

    LaunchedEffect(Unit) {
        vm.load(id)
    }

    val state = vm.uiState.collectAsState()

    val exercise = state.value.exercise


    if (exercise != null) {

        Column(
            modifier = modifier
                .padding(horizontal = 15.dp)
        ) {
            PageTitle(
                data = PageTitleData(
                    pageTittle = stringResource(exercise.nameRes),
                    arrowBack = R.drawable.arrow_back,
                    heart = R.drawable.ic_favorite_border,
                    onIconoIzq = {},
                    onIconoDer = {}
                ),
                modifier = Modifier
                    .padding(bottom = 5.dp)
            )
            Column(
                modifier = modifier
                    .padding(horizontal = 15.dp)
                    .verticalScroll(rememberScrollState())
            ) {



                MediaCard(
                    data = MediaCardData(
                        image = exercise.image,
                        level = stringResource(exercise.difficulty.displayNameRes),
                        chipColor = when (exercise.difficulty) {
                            DifficultyLevel.BEGINNER ->
                                BeginnerLevel

                            DifficultyLevel.INTERMEDIATE ->
                                IntermediateLevel

                            DifficultyLevel.ADVANCED ->
                                AdvancedLevel

                            DifficultyLevel.PRO ->
                                ProLevel
                        }
                    )
                )

                Spacer(
                    modifier = Modifier.height(16.dp)
                )

                val muscles = exercise.muscles

                Column(
                    modifier = modifier
                ) {

                    Text(
                        text = stringResource(R.string.MuscleGroupTittle),
                        color = MaterialTheme.colorScheme.onSurface,
                        style = MaterialTheme.typography.bodyMedium
                    )

                    Spacer(
                        modifier = Modifier.height(4.dp)
                    )

                    Row {

                        for (muscle in muscles) {

                            InfoChip(
                                data = InfoChipData(
                                    text = stringResource(muscle.nameRes),
                                    textColor = MaterialTheme.colorScheme.onSurface,
                                    boxColor = MaterialTheme.colorScheme.surfaceContainer,
                                    icon = R.drawable.full_circle_24,
                                    iconColor = when (muscle.effort) {
                                        Effort.LOW -> BeginnerLevel
                                        Effort.MEDIUM -> IntermediateLevel
                                        Effort.HIGH -> AdvancedLevel
                                    },
                                    roundedCorner = 20
                                )
                            )

                            Spacer(
                                modifier = Modifier.width(4.dp)
                            )
                        }
                    }
                }

                Spacer(
                    modifier = Modifier.height(20.dp)
                )

                Text(
                    modifier = Modifier,
                    text = stringResource(R.string.InstructionZoneTittle),
                    color = MaterialTheme.colorScheme.onSurface,
                    style = MaterialTheme.typography.bodyMedium
                )

                Spacer(
                    modifier = Modifier.height(16.dp)
                )

                val instructions = exercise.instructions

                Column(
                    modifier = modifier
                ) {

                    for ((index, instruction) in instructions.withIndex()) {

                        InstructionStepCard(
                            data = InstructionStepCardData(
                                stepNumber = index + 1,
                                title = stringResource(instruction.titleRes),
                                description = stringResource(instruction.textRes)
                            )
                        )

                        Spacer(
                            modifier = Modifier.height(10.dp)
                        )
                    }
                }


                Spacer(
                    modifier = Modifier.height(16.dp)
                )

                MyButton(
                    onClick = vm::onEnterClick,
                    data = MyButtonData(
                        text = stringResource(R.string.DetailScreenButtonText),
                        endIcon = R.drawable.arrow_back
                    )
                )
            }
        }
    }


}


@Preview
@Composable
fun ExerciseDetailScreenPreview() {
    CalinexoTheme {
        Surface(
            color = MaterialTheme.colorScheme.background
        ) {
            ExerciseDetailScreen(id = "pull_up")
        }
    }
}