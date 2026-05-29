namespace VirtualSocialUnity.Foundation
{
    public sealed class ResourceUpdateService
    {
        public ResourceUpdatePlan BuildStartupPlan(AppBootstrapConfig config)
        {
            return new ResourceUpdatePlan
            {
                PackageVersion = config.ResourcePackageVersion,
                DeliveryMode = config.HotUpdateMode,
                ManifestSource = config.ApiBaseUrl + "/client/bootstrap/ping",
                StartupPolicy = "check-bootstrap-then-enter-shell"
            };
        }
    }
}
