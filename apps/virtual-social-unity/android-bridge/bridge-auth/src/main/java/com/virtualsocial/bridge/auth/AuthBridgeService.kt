package com.virtualsocial.bridge.auth

import com.virtualsocial.bridge.core.BridgeRequest
import com.virtualsocial.bridge.core.BridgeResponse

class AuthBridgeService {
    fun handleMockLogin(request: BridgeRequest): BridgeResponse {
        val mockUserName = extractJsonValue(request.payloadJson, "mockUserName") ?: "guest-demo"
        val payload = AuthLoginOneKeyResponsePayload(
            channel = "mock-one-key",
            sdkCode = "mock-sdk-auth-code",
            deviceId = "mock-android-id"
        )

        return BridgeResponse(
            requestId = request.requestId,
            method = request.method,
            success = true,
            code = "0",
            message = "mock-login-ok",
            payloadJson = """
                {
                  "channel":"${payload.channel}",
                  "sdkCode":"${payload.sdkCode}",
                  "deviceId":"${payload.deviceId}",
                  "echoUserName":"$mockUserName"
                }
            """.trimIndent().replace("\r", "").replace("\n", "")
        )
    }

    private fun extractJsonValue(json: String, key: String): String? {
        val pattern = """"$key"\s*:\s*"([^"]*)"""".toRegex()
        return pattern.find(json)?.groupValues?.getOrNull(1)
    }
}
