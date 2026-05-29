package com.virtualsocial.bridge.media

import com.virtualsocial.bridge.core.BridgeRequest
import com.virtualsocial.bridge.core.BridgeResponse

class MediaBridgeService {
    fun handleMockPickImage(request: BridgeRequest): BridgeResponse {
        return BridgeResponse(
            requestId = request.requestId,
            method = request.method,
            success = true,
            code = "0",
            message = "mock-pick-image-ok",
            payloadJson = """{"path":"/mock/path/avatar.png"}"""
        )
    }
}
