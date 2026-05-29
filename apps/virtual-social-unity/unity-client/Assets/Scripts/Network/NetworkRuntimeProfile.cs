namespace VirtualSocialUnity.Network
{
    public sealed class NetworkRuntimeProfile
    {
        public string ApiBaseUrl { get; set; } = string.Empty;
        public string Transport { get; set; } = "HTTP JSON";
        public string BootstrapPingPath { get; set; } = string.Empty;
        public string LoginExchangePath { get; set; } = string.Empty;
        public string TokenPolicy { get; set; } = "guest-before-login";
        public string AuthHeaderPreview { get; set; } = "Authorization: Bearer <mock>";
    }
}
