using VirtualSocialUnity.Navigation;
using VirtualSocialUnity.Bridge;
using VirtualSocialUnity.Foundation;

namespace VirtualSocialUnity.Auth
{
    public sealed class AuthFlowService
    {
        private readonly AppNavigator _navigator;
        private readonly MockAuthGateway _gateway;
        private readonly AuthBridgeFacade _authBridgeFacade;
        private readonly SessionService _sessionService;

        public AuthFlowService(
            AppNavigator navigator,
            MockAuthGateway gateway,
            AuthBridgeFacade authBridgeFacade,
            SessionService sessionService)
        {
            _navigator = navigator;
            _gateway = gateway;
            _authBridgeFacade = authBridgeFacade;
            _sessionService = sessionService;
        }

        public string Login(LoginFormModel form)
        {
            var displayName = _gateway.Exchange(form);
            _sessionService.ActivateMockFormLogin(displayName);
            _navigator.Go(Routes.Home);
            return displayName;
        }

        public AuthNativeLoginResult LoginWithNativeBridge(LoginFormModel form)
        {
            var nativeLoginResult = _authBridgeFacade.LoginOneKey(form.NormalizedNickname());
            _sessionService.ActivateNativeLogin(
                nativeLoginResult.DisplayName,
                nativeLoginResult.Channel,
                nativeLoginResult.DeviceId);
            _navigator.Go(Routes.Home);
            return nativeLoginResult;
        }

        public void Logout()
        {
            _sessionService.ActivateGuest();
            _navigator.Go(Routes.Login);
        }
    }
}
