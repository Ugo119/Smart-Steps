package com.ugo.core.presentation.designsystem.components

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.IntrinsicSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.ugo.core.presentation.designsystem.Typography
import com.ugo.core.presentation.designsystem.bodyLargeMedium
import com.ugo.core.presentation.designsystem.bodyMediumRegular
import com.ugo.core.presentation.designsystem.extended

@Composable
fun VibePlayerActionButton(
    text: String,
    isLoading: Boolean,
    modifier: Modifier = Modifier,
    isEnabled: Boolean = true,
    onClick: () -> Unit
) {
    Button(
        onClick = onClick,
        enabled = isEnabled,
        colors = ButtonDefaults.buttonColors(
            containerColor = MaterialTheme.colorScheme.extended.buttonPrimary,
            contentColor = MaterialTheme.colorScheme.extended.textPrimary,
            disabledContainerColor = MaterialTheme.colorScheme.extended.textPrimary,
            disabledContentColor = MaterialTheme.colorScheme.extended.textSecondary
        ),
        shape = RoundedCornerShape(100f),
        modifier = modifier
            .height(IntrinsicSize.Min)
    ) {
        Box(
            modifier = Modifier
                .padding(horizontal = 24.dp, vertical = 12.dp),
            contentAlignment = Alignment.Center
        ) {
            CircularProgressIndicator(
                modifier = Modifier
                    .size(15.dp)
                    .alpha(if(isLoading) 1f else 0f),
                strokeWidth = 1.5.dp,
                color = MaterialTheme.colorScheme.extended.textPrimary
            )
            Text(
                text = text,
                style = Typography.bodyLargeMedium,
                modifier = Modifier
                    .alpha(if(isLoading) 0f else 1f),
            )
        }
    }
}