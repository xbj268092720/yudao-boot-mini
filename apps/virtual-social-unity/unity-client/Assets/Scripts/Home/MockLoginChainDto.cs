using System;
using System.Collections.Generic;

namespace VirtualSocialUnity.Home
{
    [Serializable]
    public sealed class MockLoginChainDto
    {
        public MockUnityRequestDto unityRequest = new MockUnityRequestDto();
        public MockAndroidCallbackDto androidCallback = new MockAndroidCallbackDto();
        public MockBackendExchangeRequestDto backendExchangeRequest = new MockBackendExchangeRequestDto();
        public MockBackendExchangeSuccessDto backendExchangeSuccess = new MockBackendExchangeSuccessDto();

        public List<LoginChainStageModel> ToStages()
        {
            return new List<LoginChainStageModel>
            {
                new LoginChainStageModel
                {
                    StageName = "Unity Request",
                    FileName = "phase1-auth-login-onekey-unity-request.json",
                    Lines = new List<string>
                    {
                        "method: " + unityRequest.method,
                        "requestId: " + unityRequest.requestId,
                        "traceSource: " + unityRequest.payload.traceSource
                    }
                },
                new LoginChainStageModel
                {
                    StageName = "Android Callback",
                    FileName = "phase1-auth-login-onekey-android-callback.json",
                    Lines = new List<string>
                    {
                        "channel: " + androidCallback.payload.channel,
                        "sdkCode: " + androidCallback.payload.sdkCode,
                        "deviceId: " + androidCallback.payload.deviceId
                    }
                },
                new LoginChainStageModel
                {
                    StageName = "Backend Exchange",
                    FileName = "phase1-auth-login-exchange-request.json",
                    Lines = new List<string>
                    {
                        "channel: " + backendExchangeRequest.channel,
                        "sdkCode: " + backendExchangeRequest.sdkCode,
                        "deviceInfo.platform: " + backendExchangeRequest.deviceInfo.platform
                    }
                },
                new LoginChainStageModel
                {
                    StageName = "Backend Success",
                    FileName = "phase1-auth-login-exchange-success-response.json",
                    Lines = new List<string>
                    {
                        "accessToken: " + backendExchangeSuccess.data.accessToken,
                        "nickname: " + backendExchangeSuccess.data.user.nickname,
                        "isNewUser: " + backendExchangeSuccess.data.isNewUser.ToString().ToLowerInvariant()
                    }
                }
            };
        }
    }

    [Serializable]
    public sealed class MockUnityRequestDto
    {
        public string requestId = string.Empty;
        public string method = string.Empty;
        public MockUnityRequestPayloadDto payload = new MockUnityRequestPayloadDto();
    }

    [Serializable]
    public sealed class MockUnityRequestPayloadDto
    {
        public string scene = string.Empty;
        public string traceSource = string.Empty;
        public string mockUserName = string.Empty;
    }

    [Serializable]
    public sealed class MockAndroidCallbackDto
    {
        public string requestId = string.Empty;
        public string method = string.Empty;
        public bool success;
        public string code = string.Empty;
        public string message = string.Empty;
        public MockAndroidCallbackPayloadDto payload = new MockAndroidCallbackPayloadDto();
    }

    [Serializable]
    public sealed class MockAndroidCallbackPayloadDto
    {
        public string channel = string.Empty;
        public string sdkCode = string.Empty;
        public string deviceId = string.Empty;
        public string echoUserName = string.Empty;
    }

    [Serializable]
    public sealed class MockBackendExchangeRequestDto
    {
        public string channel = string.Empty;
        public string sdkCode = string.Empty;
        public string deviceId = string.Empty;
        public MockBackendDeviceInfoDto deviceInfo = new MockBackendDeviceInfoDto();
    }

    [Serializable]
    public sealed class MockBackendDeviceInfoDto
    {
        public string platform = string.Empty;
        public string appVersion = string.Empty;
        public string osVersion = string.Empty;
        public string brand = string.Empty;
        public string model = string.Empty;
    }

    [Serializable]
    public sealed class MockBackendExchangeSuccessDto
    {
        public int code;
        public string msg = string.Empty;
        public MockBackendExchangeSuccessDataDto data = new MockBackendExchangeSuccessDataDto();
    }

    [Serializable]
    public sealed class MockBackendExchangeSuccessDataDto
    {
        public string accessToken = string.Empty;
        public string refreshToken = string.Empty;
        public long expiresTime;
        public bool isNewUser;
        public MockBackendUserDto user = new MockBackendUserDto();
    }

    [Serializable]
    public sealed class MockBackendUserDto
    {
        public int id;
        public string nickname = string.Empty;
        public string avatar = string.Empty;
        public int gender;
    }
}
