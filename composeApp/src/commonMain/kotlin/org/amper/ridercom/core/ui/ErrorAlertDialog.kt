package org.amper.ridercom.core.ui

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import org.amper.ridercom.core.domain.model.AlertButtonData
import org.amper.ridercom.core.domain.model.AlertData
import org.amper.ridercom.theme.RiderComTheme
import org.amper.ridercom.theme.spacing24dp
import org.amper.ridercom.theme.spacing8dp
import org.jetbrains.compose.ui.tooling.preview.Preview

@Preview
@Composable
private fun ErrorAlertDialogPreview(){
    RiderComTheme {
        ErrorAlertDialog(
            alertData = AlertData(
                message = "Something went wrong!",
                positiveButton = AlertButtonData(
                    label = "OK",
                    onClick = {}
                ),
                negativeButton = AlertButtonData(
                    label = "Cancel",
                    onClick = {}
                )
            )
        )
    }
}

@Composable
fun ErrorAlertDialog(
    modifier: Modifier = Modifier,
    onDismissRequest: () -> Unit = {},
    alertData: AlertData? = null
) {
    alertData?.apply {
        CustomAlertDialog(
            modifier = modifier,
            onDismiss = onDismissRequest,
            title = {
                title?.let {
                    Text(
                        modifier = Modifier.fillMaxWidth().padding(top = spacing8dp),
                        text = it,
                        style = MaterialTheme.typography.titleMedium,
                        textAlign = TextAlign.Center
                    )
                }
            },
            message = {
                Text(
                    modifier = Modifier.fillMaxWidth()
                        .padding(vertical = spacing24dp),
                    text = message,
                    style = MaterialTheme.typography.bodySmall,
                    textAlign = TextAlign.Center
                )
            },
            positiveButton = {
                positiveButton?.let {
                    AlertButtonView(it, onDismissRequest)
                }
            },
            negativeButton = {
                negativeButton?.let {
                    AlertButtonView(it, onDismissRequest)
                }
            }
        )
    }
}

@Composable
private fun AlertButtonView(
    alertButton: AlertButtonData,
    onDismissRequest: () -> Unit,
){
    TextButton(
        onClick = {
            alertButton.onClick()
            onDismissRequest()
        }
    ) {
        Text(
            text = alertButton.label,
            style = MaterialTheme.typography.bodySmall,
            textAlign = TextAlign.Center
        )
    }
}