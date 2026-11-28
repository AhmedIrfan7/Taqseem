package com.fast.taqseem

fun showCode(code: String): String {
    if (code.length == 6) {
        return code.substring(0, 3) + "-" + code.substring(3)
    }
    return code
}
