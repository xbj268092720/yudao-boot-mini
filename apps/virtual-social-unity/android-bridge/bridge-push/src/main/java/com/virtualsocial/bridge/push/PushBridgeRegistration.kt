package com.virtualsocial.bridge.push

import com.virtualsocial.bridge.core.BridgeRegistry

object PushBridgeRegistration {
    fun register(registry: BridgeRegistry): BridgeRegistry {
        val service = PushBridgeService()
        return registry.register("push.register") { request ->
            service.handleMockRegister(request)
        }
    }
}
