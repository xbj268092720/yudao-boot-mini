package com.virtualsocial.bridge.webview

import com.virtualsocial.bridge.core.BridgeRegistry

object WebViewBridgeRegistration {
    fun register(registry: BridgeRegistry): BridgeRegistry {
        val service = WebViewBridgeService()
        return registry.register("webview.open") { request ->
            service.handleMockOpen(request)
        }
    }
}
