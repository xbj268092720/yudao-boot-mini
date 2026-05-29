using System.Collections.Generic;

namespace VirtualSocialUnity.Home
{
    public sealed class LoginChainStageModel
    {
        public string StageName { get; set; } = string.Empty;
        public string FileName { get; set; } = string.Empty;
        public List<string> Lines { get; set; } = new List<string>();
    }
}
