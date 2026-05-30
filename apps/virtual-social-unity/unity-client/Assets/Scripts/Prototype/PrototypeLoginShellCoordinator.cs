using VirtualSocialUnity.Auth;

namespace VirtualSocialUnity.Prototype
{
    public sealed class PrototypeLoginShellCoordinator
    {
        private readonly AuthFlowService _authFlowService;

        public PrototypeLoginShellCoordinator(AuthFlowService authFlowService)
        {
            _authFlowService = authFlowService;
        }

        public PrototypeLoginResult Login(string userName, string password)
        {
            var form = new LoginFormModel
            {
                Nickname = userName,
                Password = password
            };

            return new PrototypeLoginResult
            {
                UserName = _authFlowService.Login(form),
                ActionMessage = "Entered lobby through the frontend-only login form.",
                CurrentTab = PrototypeTabs.Plaza
            };
        }

        public PrototypeLoginResult LoginThroughNativeBridge(string userName)
        {
            var form = new LoginFormModel
            {
                Nickname = userName
            };
            var nativeLogin = _authFlowService.LoginWithNativeBridge(form);

            return new PrototypeLoginResult
            {
                UserName = nativeLogin.DisplayName,
                ActionMessage = "Native login mock completed through the bridge-ready path.",
                CurrentTab = PrototypeTabs.Plaza
            };
        }

        public PrototypeLoginResult Logout()
        {
            _authFlowService.Logout();
            return new PrototypeLoginResult
            {
                UserName = "Guest",
                ActionMessage = "Returned to login shell and cleared the prototype session.",
                CurrentTab = PrototypeTabs.Plaza
            };
        }
    }
}

