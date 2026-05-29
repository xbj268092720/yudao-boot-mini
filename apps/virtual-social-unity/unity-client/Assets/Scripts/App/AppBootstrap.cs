using VirtualSocialUnity.Navigation;
using VirtualSocialUnity.Prototype;
using VirtualSocialUnity.Foundation;

namespace VirtualSocialUnity.App
{
    /// <summary>
    /// Entry point placeholder for the Unity-first client architecture.
    /// Wire this to the first runtime scene after the editor project is opened.
    /// </summary>
    public static class AppBootstrap
    {
        private static AppContext _cachedContext;

        public static AppContext CreateAppContext()
        {
            return GetOrCreateAppContext();
        }

        public static PrototypeState CreatePrototypeState()
        {
            return GetOrCreateAppContext().PrototypeState;
        }

        public static AppBootstrapConfig CreateBootstrapConfig()
        {
            return GetOrCreateAppContext().BootstrapConfig;
        }

        public static AppContext GetOrCreateAppContext()
        {
            if (_cachedContext == null)
            {
                _cachedContext = AppServiceRegistry.Build();
            }

            return _cachedContext;
        }

        public static AppRuntimeSnapshot CreateRuntimeSnapshot()
        {
            var context = GetOrCreateAppContext();
            var runtimeProfile = context.NetworkFacade.BuildRuntimeProfile(
                context.BootstrapConfig,
                context.SessionService.CurrentSnapshot);
            var diagnosticsService = new RuntimeDiagnosticsService();
            var requestBlueprints = context.NetworkFacade.BuildInitialBlueprints(runtimeProfile);
            var diagnosticsSnapshot = diagnosticsService.BuildSnapshot(
                context.BootstrapConfig,
                context.ResourceUpdatePlan,
                context.SessionService.CurrentSnapshot,
                runtimeProfile);
            var presentationAssembler = new AppRuntimePresentationAssembler();

            return new AppRuntimeSnapshot
            {
                StartupSnapshot = context.StartupSnapshot,
                NetworkRuntimeProfile = runtimeProfile,
                RequestBlueprints = requestBlueprints,
                DiagnosticsSnapshot = diagnosticsSnapshot,
                PresentationSnapshot = presentationAssembler.BuildSnapshot(
                    context.BootstrapConfig,
                    context.ResourceUpdatePlan,
                    context.SessionService.CurrentSnapshot,
                    context.StartupSnapshot,
                    runtimeProfile,
                    requestBlueprints,
                    diagnosticsSnapshot)
            };
        }

        public static void ResetAppContext()
        {
            _cachedContext = null;
        }
    }
}
