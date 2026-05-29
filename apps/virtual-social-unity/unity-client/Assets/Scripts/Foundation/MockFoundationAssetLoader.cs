using System;
using System.IO;
using System.Text;
using UnityEngine;

namespace VirtualSocialUnity.Foundation
{
    public sealed class MockFoundationAssetLoader
    {
        public bool TryLoadBootstrapConfig(string assetPath, out AppBootstrapConfig config)
        {
            config = null;
            if (!TryReadAllText(assetPath, out var json))
            {
                return false;
            }

            var dto = JsonUtility.FromJson<MockAppBootstrapConfigDto>(json);
            if (dto == null)
            {
                return false;
            }

            config = dto.ToModel();
            return true;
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
                Debug.LogWarning("[MockFoundationAssetLoader] read failed: " + ex.Message);
                return false;
            }
        }
    }
}
