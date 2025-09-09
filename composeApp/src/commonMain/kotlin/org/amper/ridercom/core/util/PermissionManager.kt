package org.amper.ridercom.core.util


expect class PermissionManager {
    fun checkPermissionStatus(): PermissionStatus
    suspend fun requestPermission(): PermissionStatus
}

sealed interface PermissionStatus {
    data object Granted: PermissionStatus
    data object Denied: PermissionStatus
    data object NotDetermined: PermissionStatus
}
