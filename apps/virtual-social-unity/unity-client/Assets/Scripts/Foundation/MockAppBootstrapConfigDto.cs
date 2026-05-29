using System;

namespace VirtualSocialUnity.Foundation
{
    [Serializable]
    public sealed class MockAppBootstrapConfigDto
    {
        public string environmentName = "local-prototype";
        public string apiBaseUrl = "https://mock.virtual-social.local/app-api";
        public string resourcePackageVersion = "mock-shell-20260529";
        public string hotUpdateMode = "local-mock";
        public string nativeBridgeMode = "mock-dispatch";

        public AppBootstrapConfig ToModel()
        {
            return new AppBootstrapConfig
            {
                EnvironmentName = environmentName,
                ApiBaseUrl = apiBaseUrl,
                ResourcePackageVersion = resourcePackageVersion,
                HotUpdateMode = hotUpdateMode,
                NativeBridgeMode = nativeBridgeMode
            };
        }
    }
}
