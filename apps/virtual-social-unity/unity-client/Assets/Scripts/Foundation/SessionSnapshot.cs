namespace VirtualSocialUnity.Foundation
{
    public sealed class SessionSnapshot
    {
        public bool IsLoggedIn { get; set; }
        public string UserName { get; set; } = "Guest";
        public string LoginChannel { get; set; } = "frontend-form";
        public string DeviceId { get; set; } = "-";
        public string AccessToken { get; set; } = "mock-access-token";
    }
}
