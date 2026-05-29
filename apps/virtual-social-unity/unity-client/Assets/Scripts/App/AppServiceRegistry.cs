using VirtualSocialUnity.Auth;
using VirtualSocialUnity.Bridge;
using VirtualSocialUnity.Foundation;
using VirtualSocialUnity.Home;
using VirtualSocialUnity.Navigation;
using VirtualSocialUnity.Network;
using VirtualSocialUnity.Prototype;

namespace VirtualSocialUnity.App
{
    public static class AppServiceRegistry
    {
        public static AppContext Build()
        {
            var navigator = new AppNavigator();
            var nativeBridge = new NativeBridge();
            var authBridgeFacade = new AuthBridgeFacade(nativeBridge);
            var foundationGateway = new FoundationGateway();
            var bootstrapConfig = foundationGateway.LoadBootstrapConfig();
            var resourceUpdateService = new ResourceUpdateService();
            var resourceUpdatePlan = resourceUpdateService.BuildStartupPlan(bootstrapConfig);
            var sessionService = new SessionService();
            sessionService.ActivateGuest();
            var networkFacade = new NetworkFacade();
            var networkRuntimeProfile = networkFacade.BuildRuntimeProfile(bootstrapConfig, sessionService.CurrentSnapshot);
            var initialRequestBlueprints = networkFacade.BuildInitialBlueprints(networkRuntimeProfile);
            var startupOrchestrator = new AppStartupOrchestrator();
            var startupSnapshot = startupOrchestrator.BuildSnapshot(
                bootstrapConfig,
                resourceUpdatePlan,
                networkRuntimeProfile);
            var authGateway = new MockAuthGateway();
            var homeGateway = new MockHomeGateway();
            var authFlowService = new AuthFlowService(navigator, authGateway, authBridgeFacade, sessionService);
            var loginShellCoordinator = new PrototypeLoginShellCoordinator(authFlowService);
            var homeShellCoordinator = new PrototypeHomeShellCoordinator();
            var shellSnapshotAssembler = new PrototypeShellSnapshotAssembler();
            var bootstrapPing = homeGateway.LoadBootstrapPing();
            var homeDashboard = homeGateway.LoadDashboard();
            var prototypeState = new PrototypeState(
                navigator,
                loginShellCoordinator,
                homeShellCoordinator,
                shellSnapshotAssembler,
                bootstrapPing,
                homeDashboard,
                homeGateway.LoadFeed(),
                homeGateway.LoadLoginChainStages(),
                homeGateway.LoadMessages(),
                homeGateway.LoadRooms(),
                homeGateway.LoadProfileSummary());

            return new AppContext(
                navigator,
                nativeBridge,
                authBridgeFacade,
                authFlowService,
                bootstrapConfig,
                resourceUpdatePlan,
                sessionService,
                networkFacade,
                networkRuntimeProfile,
                startupSnapshot,
                initialRequestBlueprints,
                homeDashboard,
                prototypeState);
        }
    }
}
