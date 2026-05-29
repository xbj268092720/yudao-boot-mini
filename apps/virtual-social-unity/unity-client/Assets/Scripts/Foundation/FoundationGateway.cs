namespace VirtualSocialUnity.Foundation
{
    public sealed class FoundationGateway
    {
        private readonly MockFoundationAssetLoader _assetLoader = new MockFoundationAssetLoader();

        public string BootstrapConfigAssetPath => FoundationAssetPaths.BootstrapConfigJson;

        public AppBootstrapConfig LoadBootstrapConfig()
        {
            if (_assetLoader.TryLoadBootstrapConfig(BootstrapConfigAssetPath, out var config))
            {
                return config;
            }

            return new AppBootstrapConfig();
        }
    }
}
