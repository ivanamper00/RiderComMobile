package org.amper.ridercom.core.util

import android.content.pm.PackageManager
import androidx.activity.ComponentActivity
import androidx.activity.result.contract.ActivityResultContracts
import androidx.core.content.ContextCompat


private lateinit var activity: ComponentActivity

fun setCurrentActivity(act: ComponentActivity){
    activity = act
}
actual class PermissionManager {
    val permissions = arrayOf(
        android.Manifest.permission.CAMERA,
        android.Manifest.permission.ACCESS_COARSE_LOCATION,
        android.Manifest.permission.ACCESS_FINE_LOCATION,
    )

    actual fun checkPermissionStatus(): PermissionStatus {
        val permission = android.Manifest.permission.ACCESS_COARSE_LOCATION
        return when (ContextCompat.checkSelfPermission(activity, permission)) {
            PackageManager.PERMISSION_GRANTED -> PermissionStatus.Granted
            else -> PermissionStatus.Denied
        }
    }

    actual suspend fun requestPermission(): PermissionStatus {
        var result: PermissionStatus = PermissionStatus.NotDetermined
        activity.registerForActivityResult(
            ActivityResultContracts.RequestMultiplePermissions(),
        ) { permission ->
            result = if(permission.all { it.value }){
                PermissionStatus.Granted
            } else {
                PermissionStatus.Denied
            }
        }.launch(permissions)

        return result
    }
}