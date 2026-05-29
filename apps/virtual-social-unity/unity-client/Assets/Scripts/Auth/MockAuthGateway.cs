namespace VirtualSocialUnity.Auth
{
    public sealed class MockAuthGateway
    {
        public string Exchange(LoginFormModel form)
        {
            return form.NormalizedNickname();
        }
    }
}
