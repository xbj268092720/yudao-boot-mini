using VirtualSocialUnity.Foundation;
using VirtualSocialUnity.Network;

namespace VirtualSocialUnity.App
{
    public sealed class AppStartupOrchestrator
    {
        public AppStartupSnapshot BuildSnapshot(
            AppBootstrapConfig bootstrapConfig,
            ResourceUpdatePlan resourceUpdatePlan,
            NetworkRuntimeProfile networkProfile)
        {
            return new AppStartupSnapshot
            {
                EntryPolicy = "boot-config -> bootstrap-ping -> login-shell",
                FirstRemoteCall = networkProfile.BootstrapPingPath,
                ResourcePolicy = resourceUpdatePlan.StartupPolicy + " / " + resourceUpdatePlan.PackageVersion,
                NativeBridgePolicy = bootstrapConfig.NativeBridgeMode
            };
        }
    }
}
