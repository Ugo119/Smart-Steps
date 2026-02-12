package com.ugo.core.presentation.designsystem.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Dialog
import com.ugo.core.presentation.designsystem.bodyLargeMedium
import com.ugo.core.presentation.designsystem.bodyMediumRegular
import com.ugo.core.presentation.designsystem.extended


@Composable
fun SegmentedDialog(
    options: List<String>,
    dialogTitle: String,
    dialogSubtitle: String,
    cancelText: String,
    okText: String,
    selectedTabIndex: Int,
    onSelectedTabChange: (Int) -> Unit,
    selectedItem: String,
    onDismiss: () -> Unit,
    onItemSelected: (String) -> Unit,
    modifier: Modifier = Modifier,
    content: @Composable (Int) -> Unit
) {
    Dialog(onDismissRequest = onDismiss) {
        Column(
            modifier = modifier
                .clip(RoundedCornerShape(16.dp))
                .background(Color.White)
                .padding(16.dp)
//                .width(IntrinsicSize.Min)
        ) {
            Text(
                text = dialogTitle,
                style = MaterialTheme.typography.titleMedium
            )
            Spacer(Modifier.height(4.dp))
            Text(
                text = dialogSubtitle,
                style = MaterialTheme.typography.bodyMediumRegular,
                color = MaterialTheme.colorScheme.extended.textSecondary
            )
            Spacer(Modifier.height(16.dp))
            SegmentedToggle(
                options = options,
                selectedIndex = selectedTabIndex,
                onSelected = onSelectedTabChange,
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(Modifier.height(24.dp))

            // content gets the current selection (cm or ft/in)
            content(selectedTabIndex)

            Box(
                modifier = Modifier
                    .fillMaxWidth(),
                contentAlignment = Alignment.BottomEnd
            ){
                Row(){
                    TextButton(
                        onClick = onDismiss,
                    ) {
                        Text(
                            text = cancelText,
                            style = MaterialTheme.typography.bodyLargeMedium,
                            color = MaterialTheme.colorScheme.extended.buttonPrimary
                        )
                    }
                    Spacer(modifier = Modifier.width(8.dp))
                    TextButton(
                        onClick = onDismiss
                    ) {
                        Text(
                            text = okText,
                            style = MaterialTheme.typography.bodyLargeMedium,
                            color = MaterialTheme.colorScheme.extended.buttonPrimary
                        )
                    }
                }
            }
        }
    }
}