package com.virtualsocial.bridge.upload

import com.virtualsocial.bridge.core.BridgeRequest
import com.virtualsocial.bridge.core.BridgeResponse

class UploadBridgeService {
    fun handleMockUpload(request: BridgeRequest): BridgeResponse {
        return BridgeResponse(
            requestId = request.requestId,
            method = request.method,
            success = true,
            code = "0",
            message = "mock-upload-ok",
            payloadJson = """{"url":"https://example.com/mock/avatar.png"}"""
        )
    }
}
