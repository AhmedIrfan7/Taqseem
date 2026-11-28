package com.fast.taqseem

data class Family(
    var token: String = "",
    var name: String = "",
    var cnic: String = "",
    var area: String = "",
    var members: Int = 0,
    var urgency: String = "normal",
    var status: String = "waiting",
    var uploaded: Boolean = false,
    var id: Int = 0,
    var uid: String = "",
    var driveId: Int = 0,
    var phone: String = "",
    var needs: String = "",
    var photo: String = "",
    var photoUrl: String = "",
    var addedBy: Int = 0,
    var addedByName: String = "",
    var createdAt: Long = 0
)

fun showToken(token: Int): String {
    return token.toString().padStart(3, '0')
}
