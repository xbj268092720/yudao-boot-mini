package com.virtualsocial.bridge.core

fun interface BridgeHandler {
    fun handle(request: BridgeRequest): BridgeResponse
}
