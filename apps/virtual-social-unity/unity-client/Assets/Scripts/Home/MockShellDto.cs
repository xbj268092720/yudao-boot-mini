using System;
using System.Collections.Generic;

namespace VirtualSocialUnity.Home
{
    [Serializable]
    public sealed class MockShellDto
    {
        public MockBootstrapPingEnvelopeDto bootstrapPing = new MockBootstrapPingEnvelopeDto();
        public MockShellDashboardDto dashboard = new MockShellDashboardDto();
        public MockShellFeedItemDto[] feed = Array.Empty<MockShellFeedItemDto>();
        public MockMessageItemDto[] messages = Array.Empty<MockMessageItemDto>();
        public MockRoomItemDto[] rooms = Array.Empty<MockRoomItemDto>();
        public MockProfileDto profile = new MockProfileDto();

        public BootstrapPingModel ToBootstrapPingModel()
        {
            return new BootstrapPingModel
            {
                ServerTime = bootstrapPing.data.serverTime,
                ResourcePackageVersion = bootstrapPing.data.resourcePackageVersion,
                ClientMinimumVersion = bootstrapPing.data.clientMinimumVersion
            };
        }

        public HomeDashboardModel ToDashboardModel()
        {
            return new HomeDashboardModel
            {
                OnlineFriends = dashboard.onlineFriends,
                ActiveRooms = dashboard.activeRooms,
                UnreadMessages = dashboard.unreadMessages,
                Coins = dashboard.coins,
                BridgeStatus = dashboard.bridgeStatus
            };
        }

        public List<HomeFeedItem> ToFeedModels()
        {
            var list = new List<HomeFeedItem>(feed.Length);
            foreach (var item in feed)
            {
                list.Add(new HomeFeedItem
                {
                    Category = item.category,
                    Message = item.message
                });
            }

            return list;
        }

        public List<MessageListItemModel> ToMessageModels()
        {
            var list = new List<MessageListItemModel>(messages.Length);
            foreach (var item in messages)
            {
                list.Add(new MessageListItemModel
                {
                    Title = item.title,
                    Summary = item.summary
                });
            }

            return list;
        }

        public List<RoomListItemModel> ToRoomModels()
        {
            var list = new List<RoomListItemModel>(rooms.Length);
            foreach (var item in rooms)
            {
                list.Add(new RoomListItemModel
                {
                    Tag = item.tag,
                    Name = item.name,
                    Description = item.description,
                    Meta = item.meta
                });
            }

            return list;
        }

        public ProfileSummaryModel ToProfileModel()
        {
            return new ProfileSummaryModel
            {
                RoomsJoined = profile.roomsJoined,
                Friends = profile.friends,
                SavedLooks = profile.savedLooks
            };
        }
    }

    [Serializable]
    public sealed class MockBootstrapPingEnvelopeDto
    {
        public int code;
        public MockBootstrapPingDto data = new MockBootstrapPingDto();
    }

    [Serializable]
    public sealed class MockBootstrapPingDto
    {
        public string serverTime = string.Empty;
        public string clientMinimumVersion = string.Empty;
        public string resourcePackageVersion = string.Empty;
    }

    [Serializable]
    public sealed class MockShellDashboardDto
    {
        public int onlineFriends;
        public int activeRooms;
        public int unreadMessages;
        public int coins;
        public string bridgeStatus = string.Empty;
    }

    [Serializable]
    public sealed class MockShellFeedItemDto
    {
        public string category = string.Empty;
        public string message = string.Empty;
    }

    [Serializable]
    public sealed class MockMessageItemDto
    {
        public string title = string.Empty;
        public string summary = string.Empty;
    }

    [Serializable]
    public sealed class MockRoomItemDto
    {
        public string tag = string.Empty;
        public string name = string.Empty;
        public string description = string.Empty;
        public string meta = string.Empty;
    }

    [Serializable]
    public sealed class MockProfileDto
    {
        public int roomsJoined;
        public int friends;
        public int savedLooks;
    }
}
