package org.amper.ridercom.app.data.local

import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.PreferenceDataStoreFactory
import androidx.datastore.preferences.core.Preferences
import kotlinx.cinterop.ExperimentalForeignApi
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.IO
import kotlinx.coroutines.SupervisorJob
import okio.Path.Companion.toPath
import org.amper.ridercom.app.domain.local.DataStoreConstant.DATASTORE_FILE_NAME
import platform.Foundation.NSDocumentDirectory
import platform.Foundation.NSFileManager
import platform.Foundation.NSURL
import platform.Foundation.NSUserDomainMask

@OptIn(ExperimentalForeignApi::class)
actual fun createDataStore(): DataStore<Preferences> {
        return PreferenceDataStoreFactory.createWithPath(
                corruptionHandler = null, // Or provide a CorruptionHandler
                migrations = emptyList(), // Or provide migrations
                scope = CoroutineScope(Dispatchers.IO + SupervisorJob()),
                produceFile = {
                        val documentDirectory = NSFileManager.defaultManager.URLForDirectory(NSDocumentDirectory, NSUserDomainMask, null, true, null)
                        documentDirectory?.path?.let {
                                NSURL.fileURLWithPath(it).URLByAppendingPathComponent(DATASTORE_FILE_NAME)?.path
                        }?.toPath() ?: (documentDirectory?.path + "/$DATASTORE_FILE_NAME").toPath()
                }
        )
}