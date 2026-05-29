package com.virtualsocial.bridge.webview

import com.virtualsocial.bridge.core.BridgeRequest
import com.virtualsocial.bridge.core.BridgeResponse

class WebViewBridgeService {
    fun handleMockOpen(request: BridgeRequest): BridgeResponse {
        return BridgeResponse(
            requestId = request.requestId,
            method = request.method,
            success = true,
            code = "0",
            message = "mock-webview-open-ok",
            payloadJson = """{"status":"opened"}"""
        )
    }
}
