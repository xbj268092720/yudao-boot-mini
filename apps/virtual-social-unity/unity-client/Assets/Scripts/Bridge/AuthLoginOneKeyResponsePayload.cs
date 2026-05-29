using System;

namespace VirtualSocialUnity.Bridge
{
    [Serializable]
    public sealed class AuthLoginOneKeyResponsePayload
    {
        public string channel;
        public string sdkCode;
        public string deviceId;
    }
}
