package org.amper.ridercom.core.util

import kotlinx.serialization.json.Json

object JsonSerializer {
    inline fun <reified T> toString(value: T): String {
        return Json.encodeToString(value)
    }

    inline fun <reified T> toObject(value: String): T {
        return Json.decodeFromString(value)
    }
}