package com.ugo.profile.presentation

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.compose.ui.res.stringResource
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.ugo.core.presentation.ui.UiText
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.launchIn

class ProfileViewModel: ViewModel() {
    var state by mutableStateOf(ProfileState())
        private set

    init {
        state = state.copy(
            gender = "Female",
            height = 150,
            weight = 55
        )
    }

    fun onAction(action: ProfileAction) {
        when (action) {
            is ProfileAction.OnGenderItemClick -> {
                state = state.copy(canShowGenderDialog = true)
            }
            is ProfileAction.OnGenderDialogDismiss -> {
                state = state.copy(canShowGenderDialog = false)
            }
            is ProfileAction.OnGenderItemSelected -> {
                state = state.copy(
                    gender = action.gender,
                )
            }
            is ProfileAction.OnHeightItemClick -> {
                state = state.copy(canShowHeightDialog = true)
            }
            is ProfileAction.OnHeightItemSelected -> {
                state = state.copy(
                    height = action.height,
//                    canShowHeightDialog = false
                )
            }
            is ProfileAction.OnHeightDialogDismiss -> {
                state = state.copy(
                    canShowHeightDialog = false
                )
            }
            is ProfileAction.OnWeightItemClick -> {
                state = state.copy(canShowWeightDialog = true)
            }
            is ProfileAction.OnWeightItemSelected -> {
                state = state.copy(
                    weight = action.weight,
//                    canShowWeightDialog = false
                )
            }
            is ProfileAction.OnWeightDialogDismiss -> {
                state = state.copy(
                    canShowWeightDialog = false
                )
            }
            else -> {}
        }
    }

}