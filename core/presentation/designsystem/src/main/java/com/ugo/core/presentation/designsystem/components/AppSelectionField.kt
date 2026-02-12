package com.ugo.core.presentation.designsystem.components

import android.widget.Space
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.KeyboardArrowDown
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color.Companion.White
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.ugo.core.presentation.designsystem.BackgroundSecondary
import com.ugo.core.presentation.designsystem.ChevronDownIcon
import com.ugo.core.presentation.designsystem.StrokeMain
import com.ugo.core.presentation.designsystem.TextPrimary
import com.ugo.core.presentation.designsystem.TextSecondary
import com.ugo.core.presentation.designsystem.bodyLargeRegular
import com.ugo.core.presentation.designsystem.bodySmallRegular

@Composable
fun AppSelectionField(
    label: String,
    value: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Surface(
        onClick = onClick,
        modifier = modifier.fillMaxWidth(),
        shape = RoundedCornerShape(10.dp),
        color = BackgroundSecondary, // Background/White
        border = BorderStroke(1.dp, StrokeMain) // Stroke/Main
    ) {
        Row(
            modifier = Modifier
                .padding(horizontal = 16.dp, vertical = 12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = label,
                    style = MaterialTheme.typography.bodySmallRegular,
                    color = TextSecondary // Text/Secondary
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = value,
                    style = MaterialTheme.typography.bodyLargeRegular,
                    color = TextPrimary, // Text/Primary
                )
            }
            Icon(
                imageVector = ChevronDownIcon,
                contentDescription = null,
                tint = TextPrimary // Matching the dark chevron in your UI
            )
        }
    }
}