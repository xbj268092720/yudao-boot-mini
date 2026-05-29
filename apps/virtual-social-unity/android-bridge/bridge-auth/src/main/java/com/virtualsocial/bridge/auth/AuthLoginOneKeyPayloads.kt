package com.virtualsocial.bridge.auth

data class AuthLoginOneKeyRequestPayload(
    val scene: String,
    val traceSource: String,
    val mockUserName: String
)

data class AuthLoginOneKeyResponsePayload(
    val channel: String,
    val sdkCode: String,
    val deviceId: String
)
