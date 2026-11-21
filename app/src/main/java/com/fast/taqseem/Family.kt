package com.fast.taqseem

data class Family(
    var token: String = "",
    var name: String = "",
    var cnic: String = "",
    var area: String = "",
    var members: Int = 0,
    var urgency: String = "normal",
    var status: String = "waiting",
    var uploaded: Boolean = false
)
