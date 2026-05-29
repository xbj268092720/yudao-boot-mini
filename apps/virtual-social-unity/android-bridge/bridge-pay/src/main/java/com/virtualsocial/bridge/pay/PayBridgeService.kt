package com.virtualsocial.bridge.pay

import com.virtualsocial.bridge.core.BridgeRequest
import com.virtualsocial.bridge.core.BridgeResponse

class PayBridgeService {
    fun handleMockWeChatPay(request: BridgeRequest): BridgeResponse {
        return BridgeResponse(
            requestId = request.requestId,
            method = request.method,
            success = true,
            code = "0",
            message = "mock-wechat-pay-ok",
            payloadJson = """{"orderId":"P202605290001","result":"success"}"""
        )
    }
}
