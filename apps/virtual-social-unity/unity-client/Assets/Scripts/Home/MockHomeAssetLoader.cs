using System;
using System.Collections.Generic;
using System.IO;
using System.Text;
using UnityEngine;

namespace VirtualSocialUnity.Home
{
    public sealed class MockHomeAssetLoader
    {
        public bool TryLoadDashboard(string assetPath, out HomeDashboardModel model)
        {
            model = null;
            if (!TryReadAllText(assetPath, out var json))
            {
                return false;
            }

            var dto = JsonUtility.FromJson<MockDashboardDto>(json);
            if (dto == null)
            {
                return false;
            }

            model = dto.ToModel();
            return true;
        }

        public bool TryLoadFeed(string assetPath, out List<HomeFeedItem> items)
        {
            items = null;
            if (!TryReadAllText(assetPath, out var json))
            {
                return false;
            }

            var dto = JsonUtility.FromJson<MockFeedDto>(json);
            if (dto == null)
            {
                return false;
            }

            items = dto.ToModels();
            return true;
        }

        public bool TryLoadLoginChainStages(string assetPath, out List<LoginChainStageModel> stages)
        {
            stages = null;
            if (!TryReadAllText(assetPath, out var json))
            {
                return false;
            }

            var dto = JsonUtility.FromJson<MockLoginChainDto>(json);
            if (dto == null)
            {
                return false;
            }

            stages = dto.ToStages();
            return true;
        }

        public bool TryLoadShell(string assetPath, out MockShellDto dto)
        {
            dto = null;
            if (!TryReadAllText(assetPath, out var json))
            {
                return false;
            }

            dto = JsonUtility.FromJson<MockShellDto>(json);
            return dto != null;
        }

        private static bool TryReadAllText(string assetPath, out string text)
        {
            text = string.Empty;

            try
            {
                if (!File.Exists(assetPath))
                {
                    return false;
                }

                text = File.ReadAllText(assetPath, Encoding.UTF8);
                return !string.IsNullOrWhiteSpace(text);
            }
            catch (Exception ex)
            {
                Debug.LogWarning("[MockHomeAssetLoader] read failed: " + ex.Message);
                return false;
            }
        }
    }
}
