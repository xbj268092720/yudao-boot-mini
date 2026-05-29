using UnityEngine;

namespace VirtualSocialUnity.Bridge
{
    public sealed class AuthBridgeFacade
    {
        private const string OneKeyLoginMethod = "auth.login.oneKey";
        private readonly NativeBridge _nativeBridge;

        public AuthBridgeFacade(NativeBridge nativeBridge)
        {
            _nativeBridge = nativeBridge;
        }

        public AuthNativeLoginResult LoginOneKey(string fallbackName)
        {
            var payload = new AuthLoginOneKeyRequestPayload
            {
                scene = "login",
                traceSource = "unity-client",
                mockUserName = string.IsNullOrWhiteSpace(fallbackName) ? "Guest" : fallbackName.Trim()
            };

            var response = _nativeBridge.Call(OneKeyLoginMethod, JsonUtility.ToJson(payload));
            if (!response.success)
            {
                return new AuthNativeLoginResult
                {
                    DisplayName = payload.mockUserName
                };
            }

            var callbackPayload = JsonUtility.FromJson<AuthLoginOneKeyResponsePayload>(response.payloadJson);
            return new AuthNativeLoginResult
            {
                Channel = string.IsNullOrWhiteSpace(callbackPayload.channel) ? "mock-one-key" : callbackPayload.channel,
                SdkCode = callbackPayload.sdkCode ?? string.Empty,
                DeviceId = callbackPayload.deviceId ?? string.Empty,
                DisplayName = payload.mockUserName
            };
        }

        public string LoginOneKeyAsync(string fallbackName, System.Action<AuthNativeLoginResult> onCompleted)
        {
            var payload = new AuthLoginOneKeyRequestPayload
            {
                scene = "login",
                traceSource = "unity-client",
                mockUserName = string.IsNullOrWhiteSpace(fallbackName) ? "Guest" : fallbackName.Trim()
            };

            return _nativeBridge.CallWithCallback(
                OneKeyLoginMethod,
                JsonUtility.ToJson(payload),
                response =>
                {
                    if (onCompleted == null)
                    {
                        return;
                    }

                    if (response == null || !response.success)
                    {
                        onCompleted(new AuthNativeLoginResult
                        {
                            DisplayName = payload.mockUserName
                        });
                        return;
                    }

                    var callbackPayload = JsonUtility.FromJson<AuthLoginOneKeyResponsePayload>(response.payloadJson);
                    onCompleted(new AuthNativeLoginResult
                    {
                        Channel = string.IsNullOrWhiteSpace(callbackPayload.channel) ? "mock-one-key" : callbackPayload.channel,
                        SdkCode = callbackPayload.sdkCode ?? string.Empty,
                        DeviceId = callbackPayload.deviceId ?? string.Empty,
                        DisplayName = payload.mockUserName
                    });
                });
        }
    }
}
