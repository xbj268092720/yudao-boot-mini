namespace VirtualSocialUnity.Network
{
    public sealed class RequestBlueprint
    {
        public string Name { get; set; } = string.Empty;
        public string Method { get; set; } = "GET";
        public string Path { get; set; } = string.Empty;
        public string Purpose { get; set; } = string.Empty;
    }
}
