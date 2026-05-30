using System.Collections.Generic;
using VirtualSocialUnity.Home;

namespace VirtualSocialUnity.Prototype
{
    public sealed class PrototypeShellSnapshotAssembler
    {
        public LoginShellSnapshot BuildLoginShellSnapshot()
        {
            return new LoginShellSnapshot();
        }

        public HomeShellSnapshot BuildHomeShellSnapshot(
            string userName,
            string currentTab,
            BootstrapPingModel bootstrapPing,
            HomeDashboardModel dashboard,
            IReadOnlyList<HomeFeedItem> feedItems,
            IReadOnlyList<LoginChainStageModel> loginChainStages,
            IReadOnlyList<MessageListItemModel> messages,
            IReadOnlyList<RoomListItemModel> rooms,
            ProfileSummaryModel profileSummary,
            string lastActionMessage)
        {
            var resolvedUserName = string.IsNullOrWhiteSpace(userName) ? "Guest" : userName;

            return new HomeShellSnapshot
            {
                UserName = resolvedUserName,
                AvatarText = resolvedUserName.Substring(0, 1).ToUpperInvariant(),
                Greeting = "Welcome back, " + resolvedUserName,
                CurrentTab = string.IsNullOrWhiteSpace(currentTab) ? PrototypeTabs.Plaza : currentTab,
                BootstrapPing = bootstrapPing,
                Dashboard = dashboard,
                FeedItems = feedItems,
                LoginChainStages = loginChainStages,
                Messages = messages,
                Rooms = rooms,
                ProfileSummary = profileSummary,
                LastActionMessage = lastActionMessage
            };
        }
    }
}

