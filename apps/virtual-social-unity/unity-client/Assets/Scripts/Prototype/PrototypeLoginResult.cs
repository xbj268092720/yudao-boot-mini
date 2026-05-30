namespace VirtualSocialUnity.Prototype
{
    public sealed class PrototypeLoginResult
    {
        public string UserName { get; set; } = "Guest";
        public string ActionMessage { get; set; } = string.Empty;
        public string CurrentTab { get; set; } = PrototypeTabs.Plaza;
    }
}

