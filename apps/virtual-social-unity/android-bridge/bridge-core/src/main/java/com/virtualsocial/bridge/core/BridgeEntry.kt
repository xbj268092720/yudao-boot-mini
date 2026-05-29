package com.virtualsocial.bridge.core

class BridgeEntry(
    private val handlers: Map<String, BridgeHandler>
) {
    fun dispatch(request: BridgeRequest): BridgeResponse {
        val handler = handlers[request.method]
        if (handler == null) {
            return BridgeResponse(
                requestId = request.requestId,
                method = request.method,
                success = false,
                code = "METHOD_NOT_FOUND",
                message = "No bridge handler registered for ${request.method}",
                payloadJson = "{}"
            )
        }

        return handler.handle(request)
    }
}
