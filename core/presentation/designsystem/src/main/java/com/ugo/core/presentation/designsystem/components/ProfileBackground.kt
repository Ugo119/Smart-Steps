package com.ugo.core.presentation.designsystem.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.systemBarsPadding
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.ugo.core.presentation.designsystem.BackgroundSecondary
import com.ugo.core.presentation.designsystem.BackgroundTertiary
import com.ugo.core.presentation.designsystem.SmartStepsTheme

@Composable
fun ProfileBackground(
    modifier: Modifier = Modifier,
    hasToolbar: Boolean = true,
    content: @Composable ColumnScope.() -> Unit
) {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(BackgroundTertiary)
            .then(modifier)
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                /*.then(
                    if(hasToolbar) {
                        Modifier
                    } else {
                        Modifier.systemBarsPadding()
                    }
                )*/
        ) {
            content()
        }
    }

}

@Preview
@Composable
private fun GradientBackgroundPreview() {
    SmartStepsTheme {
        ProfileBackground(
            modifier = Modifier.fillMaxSize()
        ) {

        }
    }
}