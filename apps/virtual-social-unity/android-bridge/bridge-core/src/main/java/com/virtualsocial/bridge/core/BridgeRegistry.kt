package com.virtualsocial.bridge.core

class BridgeRegistry {
    private val handlers = linkedMapOf<String, BridgeHandler>()

    fun register(method: String, handler: BridgeHandler): BridgeRegistry {
        handlers[method] = handler
        return this
    }

    fun build(): BridgeEntry {
        return BridgeEntry(handlers.toMap())
    }
}
