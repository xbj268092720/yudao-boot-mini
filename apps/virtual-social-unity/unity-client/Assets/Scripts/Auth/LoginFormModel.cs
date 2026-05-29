namespace VirtualSocialUnity.Auth
{
    public sealed class LoginFormModel
    {
        public string Nickname { get; set; } = string.Empty;
        public string Password { get; set; } = string.Empty;

        public string NormalizedNickname()
        {
            return string.IsNullOrWhiteSpace(Nickname) ? "Guest" : Nickname.Trim();
        }
    }
}
