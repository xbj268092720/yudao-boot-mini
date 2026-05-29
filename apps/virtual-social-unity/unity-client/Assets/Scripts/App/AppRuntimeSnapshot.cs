using System.Collections.Generic;
using VirtualSocialUnity.Network;

namespace VirtualSocialUnity.App
{
    public sealed class AppRuntimeSnapshot
    {
        public AppStartupSnapshot StartupSnapshot { get; set; } = new AppStartupSnapshot();
        public NetworkRuntimeProfile NetworkRuntimeProfile { get; set; } = new NetworkRuntimeProfile();
        public List<RequestBlueprint> RequestBlueprints { get; set; } = new List<RequestBlueprint>();
        public RuntimeDiagnosticsSnapshot DiagnosticsSnapshot { get; set; } = new RuntimeDiagnosticsSnapshot();
        public AppRuntimePresentationSnapshot PresentationSnapshot { get; set; } = new AppRuntimePresentationSnapshot();
    }
}
