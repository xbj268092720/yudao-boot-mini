package com.virtualsocial.bridge.core

data class BridgeResponse(
    val requestId: String,
    val method: String,
    val success: Boolean,
    val code: String,
    val message: String,
    val payloadJson: String
)
