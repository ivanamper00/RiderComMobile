package org.amper.ridercom

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform