package org.amper.ridercom.map.ui.component

import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.EditNote
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import org.amper.ridercom.theme.BloodRed
import org.amper.ridercom.theme.noSpacing


@Composable
fun SummaryTitleItem(
    text: String,
    isEditVisible: Boolean = true,
    onEditClick: () -> Unit = {}
){
    Row(
        modifier = Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(
            text = text,
            style = MaterialTheme.typography.titleLarge.copy(
                color = MaterialTheme.colorScheme.onBackground
            )
        )
        if(isEditVisible){
            Spacer(
                modifier = Modifier.weight(1f)
                    .height(noSpacing)
            )
            IconButton(
                onClick = onEditClick,
            ){
                Icon(
                    imageVector = Icons.Default.EditNote,
                    contentDescription = null,
                    tint = BloodRed
                )
            }
        }
    }
}