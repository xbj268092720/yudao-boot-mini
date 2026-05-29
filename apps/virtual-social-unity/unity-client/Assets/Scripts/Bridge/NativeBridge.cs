using System;
using System.Collections.Generic;
using UnityEngine;

namespace VirtualSocialUnity.Bridge
{
    /// <summary>
    /// Placeholder for the Android bridge facade.
    /// Replace mock implementations after the Android AAR layer is ready.
    /// </summary>
    public sealed class NativeBridge
    {
        private readonly Dictionary<string, Action<BridgeResponse>> _pendingCallbacks =
            new Dictionary<string, Action<BridgeResponse>>();

        public NativeBridge()
        {
            NativeBridgeCallbacks.CallbackReceived += HandleCallback;
        }

        public BridgeResponse Call(string method, string payloadJson)
        {
            var request = BridgeRequest.Create(method, payloadJson);
            return ExecuteMockResponse(request);
        }

        public string CallWithCallback(string method, string payloadJson, Action<BridgeResponse> onCallback)
        {
            var request = BridgeRequest.Create(method, payloadJson);
            if (onCallback != null)
            {
                _pendingCallbacks[request.requestId] = onCallback;
            }

            var response = ExecuteMockResponse(request);
            HandleCallback(response);
            return request.requestId;
        }

        private BridgeResponse ExecuteMockResponse(BridgeRequest request)
        {
            Debug.Log("[NativeBridge] mock call => " + request.method + " / " + request.requestId);

            if (request.method == "auth.login.oneKey")
            {
                var callbackPayload = new AuthLoginOneKeyResponsePayload
                {
                    channel = "mock-one-key",
                    sdkCode = "mock-sdk-auth-code",
                    deviceId = "mock-android-id"
                };

                return new BridgeResponse
                {
                    requestId = request.requestId,
                    method = request.method,
                    success = true,
                    code = "0",
                    message = "mock-ok",
                    payloadJson = JsonUtility.ToJson(callbackPayload)
                };
            }

            return new BridgeResponse
            {
                requestId = request.requestId,
                method = request.method,
                success = true,
                code = "0",
                message = "mock-ok",
                payloadJson = request.payloadJson
            };
        }

        private void HandleCallback(BridgeResponse response)
        {
            if (response == null || string.IsNullOrWhiteSpace(response.requestId))
            {
                return;
            }

            if (_pendingCallbacks.TryGetValue(response.requestId, out var handler))
            {
                _pendingCallbacks.Remove(response.requestId);
                handler?.Invoke(response);
            }
        }
    }
}
