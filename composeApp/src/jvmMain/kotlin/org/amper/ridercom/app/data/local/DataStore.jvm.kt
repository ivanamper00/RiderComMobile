package org.amper.ridercom.app.data.local

import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.PreferenceDataStoreFactory
import androidx.datastore.preferences.core.Preferences
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.SupervisorJob
import okio.Path.Companion.toPath
import org.amper.ridercom.app.domain.local.DataStoreConstant.DATASTORE_FILE_NAME
import java.io.File

actual fun createDataStore(): DataStore<Preferences> {
    return PreferenceDataStoreFactory.createWithPath(
        produceFile = {
            val homeDir = System.getProperty("user.home")
            File(homeDir, ".my_app_settings/$DATASTORE_FILE_NAME").absolutePath.toPath()
        }
    )
}