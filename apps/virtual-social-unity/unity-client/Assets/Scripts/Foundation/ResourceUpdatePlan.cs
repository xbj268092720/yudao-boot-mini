namespace VirtualSocialUnity.Foundation
{
    public sealed class ResourceUpdatePlan
    {
        public string PackageVersion { get; set; } = string.Empty;
        public string DeliveryMode { get; set; } = string.Empty;
        public string ManifestSource { get; set; } = string.Empty;
        public string StartupPolicy { get; set; } = string.Empty;
    }
}
