package com.virtualsocial.bridge.auth

import com.virtualsocial.bridge.core.BridgeRegistry

object AuthBridgeRegistration {
    fun register(registry: BridgeRegistry): BridgeRegistry {
        val service = AuthBridgeService()
        return registry.register("auth.login.oneKey") { request ->
            service.handleMockLogin(request)
        }
    }
}
