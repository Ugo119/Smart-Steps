package com.ugo.core.presentation.ui.profileutils

import androidx.compose.ui.res.stringResource
import com.ugo.core.presentation.ui.R


fun Int.toFeetInches(): String {
    val totalInches = this / 2.54
    val feet = (totalInches / 12).toInt()
    val inches = (totalInches % 12).toInt()
    return "$feet  ft   $inches  in"
}

val genderOptions = listOf("Male", "Female")
val heightInCm = (150..199).toList()
val heightInFt = (4..7).toList()
val inches = (0..11).toList()

val weightInKg = (55..120).toList()
val weightInLbs = (55..120).map { (it * 2.20462).toInt() }
val heightTabLabels = listOf("cm", "ft/in")
val weightTabLabels = listOf("kg", "lbs")
