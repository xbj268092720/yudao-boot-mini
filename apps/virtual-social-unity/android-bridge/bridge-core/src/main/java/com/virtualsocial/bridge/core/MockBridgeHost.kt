package com.virtualsocial.bridge.core

class MockBridgeHost {
    private val entry = BridgeBootstrap.buildDefaultEntry()

    fun handle(request: BridgeRequest): BridgeResponse {
        return entry.dispatch(request)
    }
}
