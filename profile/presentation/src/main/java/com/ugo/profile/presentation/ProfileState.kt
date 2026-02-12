package com.ugo.profile.presentation

import com.ugo.core.presentation.ui.UiText

data class ProfileState(
    val gender: String = "Female",
    val height: Int = 175,
    val weight: Int = 55,
    val canShowGenderDialog: Boolean = false,
    val canShowHeightDialog: Boolean = false,
    val canShowWeightDialog: Boolean = false,
)
