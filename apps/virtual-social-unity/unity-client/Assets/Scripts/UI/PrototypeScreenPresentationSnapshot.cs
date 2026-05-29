using VirtualSocialUnity.App;
using VirtualSocialUnity.Prototype;

namespace VirtualSocialUnity.UI
{
    public sealed class PrototypeScreenPresentationSnapshot
    {
        public bool IsLoginRoute { get; set; }
        public LoginShellSnapshot LoginShell { get; set; } = new LoginShellSnapshot();
        public HomeShellSnapshot HomeShell { get; set; } = new HomeShellSnapshot();
        public AppRuntimePresentationSnapshot RuntimePresentation { get; set; } = new AppRuntimePresentationSnapshot();
    }
}
