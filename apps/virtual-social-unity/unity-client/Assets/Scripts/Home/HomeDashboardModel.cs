namespace VirtualSocialUnity.Home
{
    public sealed class HomeDashboardModel
    {
        public int OnlineFriends { get; set; } = 12;
        public int ActiveRooms { get; set; } = 3;
        public int UnreadMessages { get; set; } = 5;
        public int Coins { get; set; } = 128;
        public string BridgeStatus { get; set; } = "Bridge Ready";
    }
}
