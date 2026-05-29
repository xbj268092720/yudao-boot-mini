package com.virtualsocial.bridge.media

import com.virtualsocial.bridge.core.BridgeRegistry

object MediaBridgeRegistration {
    fun register(registry: BridgeRegistry): BridgeRegistry {
        val service = MediaBridgeService()
        return registry.register("media.pickImage") { request ->
            service.handleMockPickImage(request)
        }
    }
}
