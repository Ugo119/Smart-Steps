package com.ugo.profile.presentation

import com.ugo.core.presentation.ui.UiText

sealed interface ProfileAction {
    data object OnSkipClick: ProfileAction
    data object OnGenderItemClick: ProfileAction
    data class OnGenderItemSelected(val gender: String): ProfileAction
    data object OnGenderDialogDismiss: ProfileAction
    data object OnHeightItemClick: ProfileAction
    data class OnHeightItemSelected(val height: Int): ProfileAction

    data object OnHeightDialogDismiss: ProfileAction
    data object OnWeightDialogDismiss: ProfileAction
    data object OnWeightItemClick: ProfileAction
    data class OnWeightItemSelected(val weight: Int): ProfileAction
    data object OnStartClick: ProfileAction
}