package com.ugo.profile.presentation

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.ugo.core.presentation.designsystem.SmartStepsTheme
import com.ugo.core.presentation.designsystem.bodyLargeRegular
import com.ugo.core.presentation.designsystem.components.*
import com.ugo.core.presentation.designsystem.extended
import com.ugo.core.presentation.ui.profileutils.*
import org.koin.androidx.compose.koinViewModel


@Composable
fun ProfileScreenRoot(
    viewModel: ProfileViewModel  = koinViewModel(),
    onSkipClick: () -> Unit,
    onNextClick: () -> Unit
) {


    ProfileScreen(
        state = viewModel.state,
        onAction = {action ->
            when(action) {
                is ProfileAction.OnSkipClick -> onSkipClick()
                is ProfileAction.OnStartClick -> onNextClick()
                else -> {}
            }
            viewModel.onAction(action)

        }
    )
}

@Composable

private fun ProfileScreen(
    state: ProfileState,
    onAction: (ProfileAction) -> Unit
) {
    var selectedUnit by remember { mutableStateOf(0) }
    var selectedCmItem by remember { mutableStateOf(heightInCm.firstOrNull()?.toString() ?: "") }
    var selectedFtInItem by remember { mutableStateOf("${heightInFt.firstOrNull()} ft ${inches.firstOrNull()} in") }
    var selectedKgItem by remember { mutableStateOf(weightInKg.firstOrNull()?.toString() ?: "") }
    var selectedPoundsItem by remember { mutableStateOf(weightInLbs.firstOrNull()?.toString() ?: "") }
    val heightSuffix = if (selectedUnit == 0) " cm" else " ft"
    val weightSuffix = if (selectedUnit == 0) " kg" else " lbs"

    if (state.canShowHeightDialog) {
        // Current selected item based on active tab
        val currentSelectedItem = if (selectedUnit == 0) selectedCmItem else selectedFtInItem
        SegmentedDialog(
            options = heightTabLabels,
            dialogTitle = stringResource(R.string.height),
            dialogSubtitle = stringResource(R.string.used_to_calculate_distance),
            selectedTabIndex = selectedUnit,
            onSelectedTabChange = {
                selectedUnit = it
            },
            selectedItem = currentSelectedItem ,
            onItemSelected = { selectedItem ->
                // Parse and dispatch action when OK is clicked
                if (selectedUnit == 0) {
                    val height = selectedItem.split(" ")[0].toIntOrNull() ?: 0
                    onAction(ProfileAction.OnHeightItemSelected(height))
                } else {
                    // Handle ft/in parsing
                    val parts = selectedItem.split(" ")
                    val ft = parts.getOrNull(0)?.toIntOrNull() ?: 0
                    val inch = parts.getOrNull(2)?.toIntOrNull() ?: 0
                    val totalCm = (ft * 30.48 + inch * 2.54).toInt()
                    onAction(ProfileAction.OnHeightItemSelected(totalCm))
                }
            },
            onDismiss = {
                onAction(ProfileAction.OnHeightDialogDismiss)
            },
            content = {
                HeightMeasurementList(
                    selectedIndex = it,
                    selectedHeight = state.height.toString(),
                    onHeightSelected = { heightString ->
                        val height = heightString.split(" ")[0].toIntOrNull() ?: 0
                        onAction(ProfileAction.OnHeightItemSelected(height))
                    }
                )
            },
            cancelText = stringResource(R.string.cancel),
            okText = stringResource(R.string.ok),
        )
    }

    if (state.canShowWeightDialog) {
        // Current selected item based on active tab
        val currentSelectedItem = if (selectedUnit == 0) selectedKgItem else selectedPoundsItem
        SegmentedDialog(
            options = weightTabLabels,
            dialogTitle = stringResource(R.string.weight),
            dialogSubtitle = stringResource(R.string.used_to_calculate_calories),
            selectedTabIndex = selectedUnit,
            onSelectedTabChange = {
                selectedUnit = it
            },
            selectedItem = currentSelectedItem ,
            onItemSelected = { selectedItem ->
                // Parse and dispatch action when OK is clicked
                if (selectedUnit == 0) {
                    val weight = selectedItem.split(" ")[0].toIntOrNull() ?: 0
                    onAction(ProfileAction.OnWeightItemSelected(weight))
                } else {
                    // Handle ft/in parsing
                    val parts = selectedItem.split(" ")
                    val ft = parts.getOrNull(0)?.toIntOrNull() ?: 0
                    val inch = parts.getOrNull(2)?.toIntOrNull() ?: 0
                    val totalCm = (ft * 30.48 + inch * 2.54).toInt()
                    onAction(ProfileAction.OnWeightItemSelected(totalCm))
                }
            },
            onDismiss = {
                onAction(ProfileAction.OnWeightDialogDismiss)
            },
            content = {
                WeightMeasurementList(
                    selectedIndex = it,
                    selectedWeight = state.weight.toString(),
                    onWeightSelected = { weightString ->
                        val weight = weightString.split(" ")[0].toIntOrNull() ?: 0
                        onAction(ProfileAction.OnWeightItemSelected(weight))
                    }
                )
            },
            cancelText = stringResource(R.string.cancel),
            okText = stringResource(R.string.ok),
        )
    }

    ProfileBackground {
        Column {
            MyProfileTopBar(
                titleText = stringResource(R.string.my_profile),
                skipText = stringResource(R.string.skip),
                onSkipClick = {

                }
            )
            Text(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 36.dp)
                    .padding(horizontal = 36.dp),
                text = stringResource(R.string.profile_title),
                style = MaterialTheme.typography.bodyLargeRegular,
                textAlign = TextAlign.Center,
            )
            Spacer(modifier = Modifier.height(16.dp))
            AppSelectionFieldContainer {
                Column {
                    Box {
                        AppSelectionField(
                            label = stringResource(R.string.gender),
                            value = state.gender.trim(),
                            onClick = {
                                onAction(ProfileAction.OnGenderItemClick)
                            }
                        )
                        SelectionDropDown(
                            options = genderOptions,
                            expanded = state.canShowGenderDialog,
                            onDismissRequest = {
                                onAction(ProfileAction.OnGenderDialogDismiss)
                            },
                            onGenderSelected = { selectedGender ->
                                onAction(ProfileAction.OnGenderItemSelected(selectedGender))
                            },
                            selectedGender = state.gender
                        )
                    }
                    Spacer(modifier = Modifier.size(8.dp))
                    AppSelectionField(
                        label = stringResource(R.string.height),
                        value = "${state.height}$heightSuffix",
                        onClick = {
                            onAction(ProfileAction.OnHeightItemClick)
                        }
                    )

                    Spacer(modifier = Modifier.size(8.dp))
                    AppSelectionField(
                        label = stringResource(R.string.weight),
                        value = "${state.weight}$weightSuffix",
                        onClick = {
                            onAction(ProfileAction.OnWeightItemClick)
                        }
                    )
                }
            }
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .weight(1f)
                    .padding(bottom = 24.dp)
                    .padding(horizontal = 16.dp),
                contentAlignment = Alignment.BottomCenter
            ) {
                ProfileActionButton(
                    text = stringResource(R.string.start),
                    modifier = Modifier
                        .fillMaxWidth(),
                    onClick = {

                    }
                )
            }
        }
    }
}

@Composable
fun HeightMeasurementList(
    selectedIndex: Int,
    selectedHeight: String,
    onHeightSelected: (String) -> Unit
) {
    val items = remember(selectedIndex) {
        if (selectedIndex == 0)
            heightInCm.map { "$it" }
        else
            heightInFt.flatMap { ft ->
                inches.map { inch -> "$ft ft $inch in" }
            }
    }
    LazyColumn(
        modifier = Modifier
            .height(250.dp)
            .fillMaxWidth()
    ) {

        items(items) { item ->
            val isSelected = item.startsWith(selectedHeight)

            if (selectedIndex == 0) {
                // CM mode
                CmListItem(
                    value = item,
                    isSelected = isSelected,
                    onSelected = { onHeightSelected(item) }
                )
            } else {
                // FT/IN mode
                val parts = item.split(" ")
                val feet = parts[0]
                val inches = parts[2]

                FtInListItem(
                    feet = feet,
                    inches = inches,
                    isSelected = isSelected,
                    onSelected = { onHeightSelected(item) }
                )
            }
        }
    }
}

@Composable
fun WeightMeasurementList(
    selectedIndex: Int,
    selectedWeight: String,
    onWeightSelected: (String) -> Unit
) {
    val items = remember(selectedIndex) {
        if (selectedIndex == 0)
            weightInKg.map { "$it" }
        else
            weightInLbs.map { "$it"}
    }
    LazyColumn(
        modifier = Modifier
            .height(250.dp)
            .fillMaxWidth()
    ) {

        items(items) { item ->
            val isSelected = item.startsWith(selectedWeight)

            if (selectedIndex == 0) {
                // CM mode
                CmListItem(
                    value = item,
                    isSelected = isSelected,
                    onSelected = { onWeightSelected(item) }
                )
            } else {
                CmListItem(
                    value = item,
                    isSelected = isSelected,
                    onSelected = { onWeightSelected(item) }
                )
            }
        }
    }
}

@Composable
private fun CmListItem(
    value: String,
    isSelected: Boolean,
    onSelected: () -> Unit,
    modifier: Modifier = Modifier
) {
    Text(
        text = value,
        modifier = modifier
            .fillMaxWidth()
            .clickable { onSelected() }
            .background(
                if (isSelected) MaterialTheme.colorScheme.extended.backgroundTertiary else Color.Transparent,
                shape = RoundedCornerShape(8.dp)
            )
            .padding(vertical = 16.dp, horizontal = 12.dp),
        style = MaterialTheme.typography.titleMedium,
        textAlign = TextAlign.Center,
        color = if (isSelected) MaterialTheme.colorScheme.extended.textPrimary else MaterialTheme.colorScheme.extended.textSecondary,
    )
}

@Composable
private fun FtInListItem(
    feet: String,
    inches: String,
    isSelected: Boolean,
    onSelected: () -> Unit,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .clickable { onSelected() }
            .background(
                if (isSelected) MaterialTheme.colorScheme.extended.backgroundTertiary else Color.Transparent,
                shape = RoundedCornerShape(8.dp)
            )
            .padding(vertical = 16.dp, horizontal = 48.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        // Left side - feet value
        Text(
            text = feet,
            style = MaterialTheme.typography.titleMedium,
            color = if (isSelected) MaterialTheme.colorScheme.extended.textPrimary else MaterialTheme.colorScheme.extended.textSecondary,
        )
        Text(
            text = "ft",
            style = MaterialTheme.typography.titleMedium,
            color = if (isSelected) MaterialTheme.colorScheme.extended.textPrimary else MaterialTheme.colorScheme.extended.textSecondary,
        )
        Text(
            text = inches,
            style = MaterialTheme.typography.titleMedium,
            color = if (isSelected) MaterialTheme.colorScheme.extended.textPrimary else MaterialTheme.colorScheme.extended.textSecondary,
        )
        Text(
            text = "in",
            style = MaterialTheme.typography.titleMedium,
            color = if (isSelected) MaterialTheme.colorScheme.extended.textPrimary else MaterialTheme.colorScheme.extended.textSecondary,
        )

        // Right side - inches value
        /*Row(
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = inches,
                fontSize = 20.sp,
                color = Color(0xFF4A4A4A),
                fontWeight = if (isSelected) FontWeight.Medium else FontWeight.Normal
            )
            Text(
                text = "in",
                fontSize = 16.sp,
                color = Color(0xFF4A4A4A),
                fontWeight = FontWeight.Normal
            )
        }*/
    }
}

@Preview
@Composable
private fun ProfileScreenPreview() {
    SmartStepsTheme(){
        ProfileScreen(
            state = ProfileState(),
            onAction = {}
        )
    }
}