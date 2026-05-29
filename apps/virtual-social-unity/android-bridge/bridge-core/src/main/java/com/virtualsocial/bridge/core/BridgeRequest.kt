package com.virtualsocial.bridge.core

data class BridgeRequest(
    val requestId: String,
    val method: String,
    val payloadJson: String
)
