package org.amper.ridercom.messaging.domain.model

data class Sender(
    val senderId: String? = null,
    val name: String = "",
    val profilePic: String = "",
)
