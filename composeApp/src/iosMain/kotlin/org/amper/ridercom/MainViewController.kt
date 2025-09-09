package org.amper.ridercom

import androidx.compose.ui.window.ComposeUIViewController
import org.amper.ridercom.app.App
import org.amper.ridercom.core.di.initKoin
import platform.UIKit.UIViewController

fun MainViewController(
    mapUiViewController: () -> UIViewController
) = ComposeUIViewController(
    configure = {
        initKoin()
    }
) {
    mapViewController = mapUiViewController
    App()
}

lateinit var mapViewController: () -> UIViewController