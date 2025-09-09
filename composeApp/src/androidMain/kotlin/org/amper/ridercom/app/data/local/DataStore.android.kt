package org.amper.ridercom.app.data.local

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.preferencesDataStore
import org.amper.ridercom.app.domain.local.DataStoreConstant.DATASTORE_FILE_NAME

private lateinit var applicationContext: Context

fun initAndroidAppContext(context: Context) {
    applicationContext = context.applicationContext
}

private val Context.dataStoreInstance: DataStore<Preferences> by preferencesDataStore(
    name = DATASTORE_FILE_NAME
)

actual fun createDataStore(): DataStore<Preferences> {
    check (::applicationContext.isInitialized) {
        throw IllegalStateException(
            "Android application context has not been initialized. " +
                    "Call initAndroidAppContext(context) in your Application.onCreate()."
        )
    }
    return applicationContext.dataStoreInstance
}