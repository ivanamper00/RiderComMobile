package org.amper.ridercom.core.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.IntrinsicSize
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material3.BasicAlertDialog
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ElevatedCard
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.VerticalDivider
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.DialogProperties
import org.amper.ridercom.theme.spacing16dp
import org.amper.ridercom.theme.spacing24dp
import org.amper.ridercom.theme.spacing8dp

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CustomAlertDialog(
    modifier: Modifier = Modifier,
    onDismiss: () -> Unit = {},
    title: @Composable () -> Unit = {},
    message: @Composable () -> Unit = {},
    positiveButton: @Composable () -> Unit = {},
    negativeButton: @Composable () -> Unit = {}
) {
    BasicAlertDialog(
        modifier = modifier,
        properties = DialogProperties(),
        onDismissRequest = onDismiss,
    ) {
        ElevatedCard(
            colors = CardDefaults.cardColors(
                containerColor = MaterialTheme.colorScheme.background
            )
        ){
            title()
            message()
            HorizontalDivider(Modifier.height(1.dp))
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceEvenly
            ) {
                positiveButton()
                negativeButton()
            }
        }
    }
}