using System;

namespace VirtualSocialUnity.Home
{
    [Serializable]
    public sealed class MockFeedItemDto
    {
        public string category = string.Empty;
        public string message = string.Empty;

        public HomeFeedItem ToModel()
        {
            return new HomeFeedItem
            {
                Category = category,
                Message = message
            };
        }
    }
}
