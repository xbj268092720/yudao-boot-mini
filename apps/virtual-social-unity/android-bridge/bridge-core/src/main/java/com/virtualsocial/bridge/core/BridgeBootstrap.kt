package com.virtualsocial.bridge.core

import com.virtualsocial.bridge.auth.AuthBridgeRegistration
import com.virtualsocial.bridge.media.MediaBridgeRegistration
import com.virtualsocial.bridge.pay.PayBridgeRegistration
import com.virtualsocial.bridge.push.PushBridgeRegistration
import com.virtualsocial.bridge.upload.UploadBridgeRegistration
import com.virtualsocial.bridge.webview.WebViewBridgeRegistration

object BridgeBootstrap {
    fun buildDefaultEntry(): BridgeEntry {
        val registry = BridgeRegistry()
        AuthBridgeRegistration.register(registry)
        MediaBridgeRegistration.register(registry)
        PayBridgeRegistration.register(registry)
        WebViewBridgeRegistration.register(registry)
        PushBridgeRegistration.register(registry)
        UploadBridgeRegistration.register(registry)
        return registry.build()
    }
}
