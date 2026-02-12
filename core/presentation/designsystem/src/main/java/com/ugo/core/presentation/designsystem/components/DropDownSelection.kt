package com.ugo.core.presentation.designsystem.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.DpOffset
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.ugo.core.presentation.designsystem.BackgroundSecondary
import com.ugo.core.presentation.designsystem.StrokeMain
import com.ugo.core.presentation.designsystem.TickIcon
import com.ugo.core.presentation.designsystem.bodyLargeRegular
import com.ugo.core.presentation.designsystem.extended


@Composable

fun SelectionDropDown(
    options: List<String>,
    expanded: Boolean,
    onDismissRequest: () -> Unit,
    onGenderSelected: (String) -> Unit,
    selectedGender: String
) {
    DropdownMenu(
        expanded = expanded,
        onDismissRequest = onDismissRequest,
        modifier = Modifier
            .fillMaxWidth(0.9f)
            .background(Color.White, RoundedCornerShape(12.dp)),
        offset = DpOffset(0.dp, 8.dp)
    ) {
        options.forEach { gender ->
            DropdownMenuItem(
                text = {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = gender,
                            style = MaterialTheme.typography.bodyLargeRegular,
                            color = Color.Black,
                        )
                        if (gender == selectedGender) {
                            Icon(
                                imageVector = TickIcon,
                                contentDescription = "Selected",
                                tint = MaterialTheme.colorScheme.primary
                            )
                        }
                    }

                },
                onClick = {
                    onGenderSelected(gender)
                    onDismissRequest()
                },
                contentPadding = PaddingValues(horizontal = 20.dp, vertical = 16.dp),
                modifier = Modifier
                    .background(
                        color =
                            if (gender == selectedGender) MaterialTheme.colorScheme.extended.backgroundTertiary
                            else Color.Transparent,
                        shape = RoundedCornerShape(10.dp)
                    )
            )
        }
    }

}
