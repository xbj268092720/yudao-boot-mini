package com.virtualsocial.bridge.push

import com.virtualsocial.bridge.core.BridgeRequest
import com.virtualsocial.bridge.core.BridgeResponse

class PushBridgeService {
    fun handleMockRegister(request: BridgeRequest): BridgeResponse {
        return BridgeResponse(
            requestId = request.requestId,
            method = request.method,
            success = true,
            code = "0",
            message = "mock-push-register-ok",
            payloadJson = """{"pushToken":"mock-push-token"}"""
        )
    }
}
