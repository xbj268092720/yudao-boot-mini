using VirtualSocialUnity.Auth;
using VirtualSocialUnity.Bridge;
using VirtualSocialUnity.Foundation;
using VirtualSocialUnity.Home;
using VirtualSocialUnity.Navigation;
using VirtualSocialUnity.Network;
using VirtualSocialUnity.Prototype;
using System.Collections.Generic;

namespace VirtualSocialUnity.App
{
    public sealed class AppContext
    {
        public AppNavigator Navigator { get; }
        public NativeBridge NativeBridge { get; }
        public AuthBridgeFacade AuthBridgeFacade { get; }
        public AuthFlowService AuthFlowService { get; }
        public AppBootstrapConfig BootstrapConfig { get; }
        public ResourceUpdatePlan ResourceUpdatePlan { get; }
        public SessionService SessionService { get; }
        public NetworkFacade NetworkFacade { get; }
        public NetworkRuntimeProfile NetworkRuntimeProfile { get; }
        public AppStartupSnapshot StartupSnapshot { get; }
        public List<RequestBlueprint> InitialRequestBlueprints { get; }
        public HomeDashboardModel HomeDashboard { get; }
        public PrototypeState PrototypeState { get; }

        public AppContext(
            AppNavigator navigator,
            NativeBridge nativeBridge,
            AuthBridgeFacade authBridgeFacade,
            AuthFlowService authFlowService,
            AppBootstrapConfig bootstrapConfig,
            ResourceUpdatePlan resourceUpdatePlan,
            SessionService sessionService,
            NetworkFacade networkFacade,
            NetworkRuntimeProfile networkRuntimeProfile,
            AppStartupSnapshot startupSnapshot,
            List<RequestBlueprint> initialRequestBlueprints,
            HomeDashboardModel homeDashboard,
            PrototypeState prototypeState)
        {
            Navigator = navigator;
            NativeBridge = nativeBridge;
            AuthBridgeFacade = authBridgeFacade;
            AuthFlowService = authFlowService;
            BootstrapConfig = bootstrapConfig;
            ResourceUpdatePlan = resourceUpdatePlan;
            SessionService = sessionService;
            NetworkFacade = networkFacade;
            NetworkRuntimeProfile = networkRuntimeProfile;
            StartupSnapshot = startupSnapshot;
            InitialRequestBlueprints = initialRequestBlueprints;
            HomeDashboard = homeDashboard;
            PrototypeState = prototypeState;
        }
    }
}
