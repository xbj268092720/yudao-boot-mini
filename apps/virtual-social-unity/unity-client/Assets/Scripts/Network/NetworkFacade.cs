using System.Collections.Generic;
using VirtualSocialUnity.Foundation;

namespace VirtualSocialUnity.Network
{
    public sealed class NetworkFacade
    {
        public NetworkRuntimeProfile BuildRuntimeProfile(AppBootstrapConfig config, SessionSnapshot sessionSnapshot)
        {
            var tokenPolicy = sessionSnapshot.IsLoggedIn
                ? "attached-after-login"
                : "guest-before-login";

            return new NetworkRuntimeProfile
            {
                ApiBaseUrl = config.ApiBaseUrl,
                Transport = "HTTP JSON",
                BootstrapPingPath = "/client/bootstrap/ping",
                LoginExchangePath = "/client/auth/login/exchange",
                TokenPolicy = tokenPolicy,
                AuthHeaderPreview = sessionSnapshot.IsLoggedIn
                    ? "Authorization: Bearer " + sessionSnapshot.AccessToken
                    : "Authorization: none"
            };
        }

        public List<RequestBlueprint> BuildInitialBlueprints(NetworkRuntimeProfile profile)
        {
            return new List<RequestBlueprint>
            {
                new RequestBlueprint
                {
                    Name = "Bootstrap Ping",
                    Method = "GET",
                    Path = profile.BootstrapPingPath,
                    Purpose = "load startup constraints and resource package version"
                },
                new RequestBlueprint
                {
                    Name = "Login Exchange",
                    Method = "POST",
                    Path = profile.LoginExchangePath,
                    Purpose = "exchange native or guest login result for backend session"
                }
            };
        }
    }
}
