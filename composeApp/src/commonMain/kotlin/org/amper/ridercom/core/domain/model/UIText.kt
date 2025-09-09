package org.amper.ridercom.core.domain.model

import androidx.compose.runtime.Composable
import org.jetbrains.compose.resources.StringResource
import org.jetbrains.compose.resources.stringResource


sealed interface UIText {

    data class DynamicText(val data: String): UIText

    data class StringRes(val data: StringResource, val args: List<Any> = emptyList()): UIText
}

@Composable
fun UIText.asString(): String {
    return when(this){
        is UIText.DynamicText -> this.data
        is UIText.StringRes -> stringResource(this.data, args)
    }
}