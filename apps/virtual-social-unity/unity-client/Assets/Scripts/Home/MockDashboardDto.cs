using System;

namespace VirtualSocialUnity.Home
{
    [Serializable]
    public sealed class MockDashboardDto
    {
        public int onlineFriends;
        public int activeRooms;
        public int unreadMessages;
        public int coins;
        public string bridgeStatus = string.Empty;

        public HomeDashboardModel ToModel()
        {
            return new HomeDashboardModel
            {
                OnlineFriends = onlineFriends,
                ActiveRooms = activeRooms,
                UnreadMessages = unreadMessages,
                Coins = coins,
                BridgeStatus = bridgeStatus
            };
        }
    }
}
