namespace VirtualSocialUnity.Foundation
{
    public sealed class SessionService
    {
        public SessionSnapshot CurrentSnapshot { get; private set; } = new SessionSnapshot();

        public void ActivateGuest()
        {
            CurrentSnapshot = new SessionSnapshot
            {
                IsLoggedIn = false,
                UserName = "Guest",
                LoginChannel = "frontend-form",
                DeviceId = "-",
                AccessToken = "mock-access-token"
            };
        }

        public void ActivateMockFormLogin(string userName)
        {
            CurrentSnapshot = new SessionSnapshot
            {
                IsLoggedIn = true,
                UserName = string.IsNullOrWhiteSpace(userName) ? "Guest" : userName,
                LoginChannel = "frontend-form",
                DeviceId = "-",
                AccessToken = "mock-form-token"
            };
        }

        public void ActivateNativeLogin(string userName, string channel, string deviceId)
        {
            CurrentSnapshot = new SessionSnapshot
            {
                IsLoggedIn = true,
                UserName = string.IsNullOrWhiteSpace(userName) ? "Guest" : userName,
                LoginChannel = string.IsNullOrWhiteSpace(channel) ? "mock-one-key" : channel,
                DeviceId = string.IsNullOrWhiteSpace(deviceId) ? "mock-android-id" : deviceId,
                AccessToken = "mock-native-token"
            };
        }
    }
}
