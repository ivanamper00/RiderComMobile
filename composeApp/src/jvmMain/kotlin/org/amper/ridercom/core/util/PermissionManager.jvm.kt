package org.amper.ridercom.core.util

actual class PermissionManager {
    actual fun checkPermissionStatus(): PermissionStatus {
        return PermissionStatus.NotDetermined
    }

    actual suspend fun requestPermission(): PermissionStatus {
        return PermissionStatus.NotDetermined
    }
}