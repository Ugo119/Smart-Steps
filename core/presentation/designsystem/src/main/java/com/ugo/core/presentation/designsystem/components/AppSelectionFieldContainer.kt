package com.ugo.core.presentation.designsystem.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color.Companion.White
import androidx.compose.ui.unit.dp
import com.ugo.core.presentation.designsystem.StrokeMain

@Composable
fun AppSelectionFieldContainer(
    content: @Composable ColumnScope.() -> Unit
) {
    // Outer Shape/Container
    Surface(
        modifier = Modifier.padding(16.dp),
        shape = RoundedCornerShape(24.dp),
        color = White,
        border = BorderStroke(1.dp, StrokeMain)
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp) // Gap between buttons
        ) {
            content()
        }
    }
}