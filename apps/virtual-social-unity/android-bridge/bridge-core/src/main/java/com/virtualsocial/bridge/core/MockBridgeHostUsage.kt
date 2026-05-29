package com.virtualsocial.bridge.core

object MockBridgeHostUsage {
    fun sampleAuthLoginRequest(): BridgeRequest {
        return BridgeRequest(
            requestId = "login-20260529-0001",
            method = "auth.login.oneKey",
            payloadJson = """{"scene":"login","traceSource":"unity-client","mockUserName":"guest-demo"}"""
        )
    }
}
