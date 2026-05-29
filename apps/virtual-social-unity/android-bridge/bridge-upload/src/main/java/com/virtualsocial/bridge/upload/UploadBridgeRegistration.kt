package com.virtualsocial.bridge.upload

import com.virtualsocial.bridge.core.BridgeRegistry

object UploadBridgeRegistration {
    fun register(registry: BridgeRegistry): BridgeRegistry {
        val service = UploadBridgeService()
        return registry.register("upload.file") { request ->
            service.handleMockUpload(request)
        }
    }
}
