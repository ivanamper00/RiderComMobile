package org.amper.ridercom

import androidx.compose.ui.window.Window
import androidx.compose.ui.window.application
import org.amper.ridercom.app.App
import org.amper.ridercom.core.di.initKoin

fun main() = application {
    initKoin()
    Window(
        onCloseRequest = ::exitApplication,
        title = "RiderCom",
    ) {
        App()
    }
}