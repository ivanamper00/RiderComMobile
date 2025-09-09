package org.amper.ridercom.map.domain.model

data class Member(
    val memberId: String,
    val memberName: String,
    val memberColorHue: Float = 0F,
    val profilePic: String,
)
