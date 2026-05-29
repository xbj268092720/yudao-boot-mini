using VirtualSocialUnity.Foundation;
using VirtualSocialUnity.Network;

namespace VirtualSocialUnity.App
{
    public sealed class RuntimeDiagnosticsService
    {
        public RuntimeDiagnosticsSnapshot BuildSnapshot(
            AppBootstrapConfig bootstrapConfig,
            ResourceUpdatePlan resourceUpdatePlan,
            SessionSnapshot sessionSnapshot,
            NetworkRuntimeProfile networkRuntimeProfile)
        {
            var sessionState = sessionSnapshot.IsLoggedIn
                ? "logged-in / " + sessionSnapshot.UserName
                : "guest / " + sessionSnapshot.UserName;

            return new RuntimeDiagnosticsSnapshot
            {
                SessionState = sessionState,
                BridgeMode = bootstrapConfig.NativeBridgeMode + " / " + sessionSnapshot.LoginChannel,
                ResourceMode = resourceUpdatePlan.DeliveryMode + " / " + resourceUpdatePlan.PackageVersion,
                NetworkHeaderPreview = networkRuntimeProfile.AuthHeaderPreview
            };
        }
    }
}
