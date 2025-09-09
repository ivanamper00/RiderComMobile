package org.amper.ridercom.app.data.local

import androidx.datastore.preferences.core.stringPreferencesKey

object AppKeys {
    val USER_TOKEN = stringPreferencesKey("user_token")
    val USER = stringPreferencesKey("user")
}