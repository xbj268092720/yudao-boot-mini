using System.Collections.Generic;
using VirtualSocialUnity.Home;

namespace VirtualSocialUnity.Prototype
{
    public sealed class PrototypeHomeShellCoordinator
    {
        public string SelectTab(string currentTab, string requestedTab)
        {
            return string.IsNullOrWhiteSpace(requestedTab) ? currentTab : requestedTab;
        }

        public string TriggerMockPingBackend(HomeDashboardModel dashboard, List<HomeFeedItem> feedItems)
        {
            dashboard.BridgeStatus = "Ping OK";
            UpsertFeed(feedItems, "System", "Mock bootstrap ping returned 200 and kept the current shell alive.");
            return "Simulated backend ping finished successfully.";
        }

        public string TriggerMockOpenWallet(HomeDashboardModel dashboard, List<HomeFeedItem> feedItems)
        {
            dashboard.Coins += 8;
            UpsertFeed(feedItems, "Wallet", "Wallet drawer mock opened and added 8 demo coins for visible feedback.");
            return "Wallet mock opened and balance increased by 8 demo coins.";
        }

        public string TriggerMockJoinFeaturedRoom(HomeDashboardModel dashboard, List<HomeFeedItem> feedItems)
        {
            dashboard.ActiveRooms += 1;
            dashboard.UnreadMessages += 1;
            dashboard.OnlineFriends += 2;
            UpsertFeed(feedItems, "Room", "Joined Orbit Lounge mock flow and refreshed active room counters.");
            return "Featured room mock joined and lobby counters refreshed.";
        }

        private static void UpsertFeed(List<HomeFeedItem> feedItems, string category, string message)
        {
            if (feedItems.Count == 0)
            {
                feedItems.Add(new HomeFeedItem
                {
                    Category = category,
                    Message = message
                });
                return;
            }

            feedItems.Insert(0, new HomeFeedItem
            {
                Category = category,
                Message = message
            });

            while (feedItems.Count > 3)
            {
                feedItems.RemoveAt(feedItems.Count - 1);
            }
        }
    }
}
