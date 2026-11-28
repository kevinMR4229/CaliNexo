package com.kevin.calinexo.ui.page

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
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
import com.kevin.calinexo.ui.component.InstructionStepZone
import com.kevin.calinexo.ui.component.MuscleGroupSection
import com.kevin.calinexo.ui.component.MuscleGroupSectionData
import com.kevin.calinexo.ui.component.PageTitleData
import com.kevin.calinexo.ui.component.pageTitle
import com.kevin.calinexo.ui.theme.CalinexoTheme
import com.kevin.calinexo.ui.viewModel.ExerciseDetailScreenVM
import com.kevin.testapplication.R
import androidx.compose.material3.Surface
import com.kevin.calinexo.model.DifficultyLevel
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
            pageTitle(
                data = PageTitleData(
                    pageTittle = exercise.name,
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
                        level = exercise.difficulty.displayName,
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

                MuscleGroupSection(
                    data = MuscleGroupSectionData(
                        title = "Musculos Principales",
                        muscles = exercise.muscles
                    ),
                    modifier = Modifier
                        .padding(top = 5.dp)
                )

                Spacer(
                    modifier = Modifier.height(20.dp)
                )

                Text(
                    modifier = Modifier,
                    text = "Como realizarlo",
                    color = MaterialTheme.colorScheme.onSurface,
                    style = MaterialTheme.typography.bodyMedium
                )

                Spacer(
                    modifier = Modifier.height(16.dp)
                )

                InstructionStepZone(
                    data = exercise.instructions
                )


                Spacer(
                    modifier = Modifier.height(16.dp)
                )

                MyButton(
                    onClick = vm::onEnterClick,
                    data = MyButtonData(
                        text = "Entrar",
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