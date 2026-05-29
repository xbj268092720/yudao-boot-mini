using VirtualSocialUnity.App;
using VirtualSocialUnity.Prototype;

namespace VirtualSocialUnity.UI
{
    public sealed class PrototypeScreenPresentationAssembler
    {
        public PrototypeScreenPresentationSnapshot BuildSnapshot(
            bool isLoginRoute,
            LoginShellSnapshot loginShell,
            HomeShellSnapshot homeShell,
            AppRuntimePresentationSnapshot runtimePresentation)
        {
            return new PrototypeScreenPresentationSnapshot
            {
                IsLoginRoute = isLoginRoute,
                LoginShell = loginShell,
                HomeShell = homeShell,
                RuntimePresentation = runtimePresentation
            };
        }
    }
}
