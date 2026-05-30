using System.Collections.Generic;
using VirtualSocialUnity.Home;

namespace VirtualSocialUnity.Prototype
{
    public sealed class HomeShellSnapshot
    {
        public string UserName { get; set; } = "Guest";
        public string AvatarText { get; set; } = "G";
        public string Greeting { get; set; } = "Welcome back, Guest";
        public string CurrentTab { get; set; } = PrototypeTabs.Plaza;
        public BootstrapPingModel BootstrapPing { get; set; } = new BootstrapPingModel();
        public HomeDashboardModel Dashboard { get; set; } = new HomeDashboardModel();
        public IReadOnlyList<HomeFeedItem> FeedItems { get; set; } = new List<HomeFeedItem>();
        public IReadOnlyList<LoginChainStageModel> LoginChainStages { get; set; } = new List<LoginChainStageModel>();
        public IReadOnlyList<MessageListItemModel> Messages { get; set; } = new List<MessageListItemModel>();
        public IReadOnlyList<RoomListItemModel> Rooms { get; set; } = new List<RoomListItemModel>();
        public ProfileSummaryModel ProfileSummary { get; set; } = new ProfileSummaryModel();
        public string LastActionMessage { get; set; } = string.Empty;
    }
}

