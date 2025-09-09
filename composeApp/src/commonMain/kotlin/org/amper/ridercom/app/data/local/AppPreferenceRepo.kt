package org.amper.ridercom.app.data.local

import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.edit
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import org.amper.ridercom.app.domain.local.AppPreferenceRepository
import org.amper.ridercom.core.util.JsonSerializer

class AppPreferenceRepo(
    private val dataStore: DataStore<Preferences>
): AppPreferenceRepository {

    override suspend fun <T> save(
        key: Preferences.Key<T>,
        value: T
    ) {
        dataStore.edit {
            it[key] = value
        }
    }

    override fun <T> get(key: Preferences.Key<T>): Flow<T?> = dataStore.data.map { preferences ->
        preferences[key]
    }

    override suspend fun <T> clear(key: Preferences.Key<T>) {
        dataStore.edit { preferences ->
            preferences.remove(key)
        }
    }

}