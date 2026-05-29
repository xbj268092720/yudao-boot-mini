using System;

namespace VirtualSocialUnity.Bridge
{
    [Serializable]
    public sealed class AuthLoginOneKeyRequestPayload
    {
        public string scene;
        public string traceSource;
        public string mockUserName;
    }
}
