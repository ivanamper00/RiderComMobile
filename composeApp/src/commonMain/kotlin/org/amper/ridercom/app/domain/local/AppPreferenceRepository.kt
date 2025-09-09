package org.amper.ridercom.app.domain.local

import androidx.datastore.preferences.core.Preferences
import kotlinx.coroutines.flow.Flow
import kotlinx.serialization.json.Json
import org.amper.ridercom.core.util.JsonSerializer

interface AppPreferenceRepository {

    suspend fun <T> save(key: Preferences.Key<T>, value: T)

    fun <T> get(key:  Preferences.Key<T>): Flow<T?>

    suspend fun <T> clear(key: Preferences.Key<T>)
}


suspend inline fun <reified T> AppPreferenceRepository.saveObject(key: Preferences.Key<String>, value: T){
    save(key, JsonSerializer.toString(value))
}