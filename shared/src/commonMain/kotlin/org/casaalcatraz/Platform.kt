package org.casaalcatraz

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform