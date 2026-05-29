namespace VirtualSocialUnity.Foundation
{
    public sealed class AppBootstrapConfig
    {
        public string EnvironmentName { get; set; } = "local-prototype";
        public string ApiBaseUrl { get; set; } = "https://mock.virtual-social.local/app-api";
        public string ResourcePackageVersion { get; set; } = "mock-shell-20260529";
        public string HotUpdateMode { get; set; } = "local-mock";
        public string NativeBridgeMode { get; set; } = "mock-dispatch";
    }
}
