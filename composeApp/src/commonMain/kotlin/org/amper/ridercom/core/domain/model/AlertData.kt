package org.amper.ridercom.core.domain.model

data class AlertData(
    val title: String? = null,
    val message: String,
    val positiveButton: AlertButtonData? = null,
    val negativeButton: AlertButtonData? = null,
)

data class AlertButtonData(
    val label: String,
    val onClick: () -> Unit = {},
)
