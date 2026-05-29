using System;
using System.Collections.Generic;

namespace VirtualSocialUnity.Home
{
    [Serializable]
    public sealed class MockFeedDto
    {
        public MockFeedItemDto[] items = Array.Empty<MockFeedItemDto>();

        public List<HomeFeedItem> ToModels()
        {
            var list = new List<HomeFeedItem>(items.Length);
            foreach (var item in items)
            {
                list.Add(item.ToModel());
            }

            return list;
        }
    }
}
