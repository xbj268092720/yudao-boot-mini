using System.Collections.Generic;
using VirtualSocialUnity.Foundation;
using VirtualSocialUnity.Network;

namespace VirtualSocialUnity.App
{
    public sealed class AppRuntimePresentationAssembler
    {
        public AppRuntimePresentationSnapshot BuildSnapshot(
            AppBootstrapConfig bootstrapConfig,
            ResourceUpdatePlan resourceUpdatePlan,
            SessionSnapshot sessionSnapshot,
            AppStartupSnapshot startupSnapshot,
            NetworkRuntimeProfile networkRuntimeProfile,
            IReadOnlyList<RequestBlueprint> requestBlueprints,
            RuntimeDiagnosticsSnapshot diagnosticsSnapshot)
        {
            return new AppRuntimePresentationSnapshot
            {
                BootstrapEnvironmentLine = "env: " + bootstrapConfig.EnvironmentName,
                BootstrapApiBaseLine = "api: " + bootstrapConfig.ApiBaseUrl,
                BootstrapResourceLine = "resource: " + resourceUpdatePlan.PackageVersion + " / " + resourceUpdatePlan.DeliveryMode,
                BootstrapLoginLine = "loginPath: " + sessionSnapshot.LoginChannel + " / device: " + sessionSnapshot.DeviceId,
                RuntimeEntryLine = "entry: " + startupSnapshot.EntryPolicy,
                RuntimeFirstCallLine = "firstCall: " + startupSnapshot.FirstRemoteCall,
                RuntimeResourceLine = "resourcePolicy: " + startupSnapshot.ResourcePolicy,
                RuntimeTokenLine = "network: " + networkRuntimeProfile.Transport + " / token: " + networkRuntimeProfile.TokenPolicy,
                RequestBlueprint1Name = BuildRequestBlueprintName(requestBlueprints, 0),
                RequestBlueprint1Purpose = BuildRequestBlueprintPurpose(requestBlueprints, 0),
                RequestBlueprint2Name = BuildRequestBlueprintName(requestBlueprints, 1),
                RequestBlueprint2Purpose = BuildRequestBlueprintPurpose(requestBlueprints, 1),
                DiagnosticsSessionLine = "session: " + diagnosticsSnapshot.SessionState,
                DiagnosticsBridgeLine = "bridge: " + diagnosticsSnapshot.BridgeMode,
                DiagnosticsResourceLine = "resource: " + diagnosticsSnapshot.ResourceMode,
                DiagnosticsHeaderLine = diagnosticsSnapshot.NetworkHeaderPreview
            };
        }

        private static string BuildRequestBlueprintName(IReadOnlyList<RequestBlueprint> requestBlueprints, int index)
        {
            if (requestBlueprints == null || requestBlueprints.Count <= index)
            {
                return string.Empty;
            }

            var item = requestBlueprints[index];
            return item.Method + " " + item.Path;
        }

        private static string BuildRequestBlueprintPurpose(IReadOnlyList<RequestBlueprint> requestBlueprints, int index)
        {
            if (requestBlueprints == null || requestBlueprints.Count <= index)
            {
                return string.Empty;
            }

            var item = requestBlueprints[index];
            return item.Name + ": " + item.Purpose;
        }
    }
}
