package com.virtualsocial.bridge.pay

import com.virtualsocial.bridge.core.BridgeRegistry

object PayBridgeRegistration {
    fun register(registry: BridgeRegistry): BridgeRegistry {
        val service = PayBridgeService()
        return registry.register("pay.weixin.start") { request ->
            service.handleMockWeChatPay(request)
        }
    }
}
