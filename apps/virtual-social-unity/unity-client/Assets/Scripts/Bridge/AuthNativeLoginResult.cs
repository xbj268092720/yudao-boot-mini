namespace VirtualSocialUnity.Bridge
{
    public sealed class AuthNativeLoginResult
    {
        public string Channel { get; set; } = "mock-one-key";
        public string SdkCode { get; set; } = string.Empty;
        public string DeviceId { get; set; } = string.Empty;
        public string DisplayName { get; set; } = "Guest";
    }
}
