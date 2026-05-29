using System;
using UnityEngine;

namespace VirtualSocialUnity.Bridge
{
    [Serializable]
    public sealed class BridgeResponse
    {
        public string requestId;
        public string method;
        public bool success;
        public string code;
        public string message;
        public string payloadJson;

        public static BridgeResponse FromJson(string json)
        {
            if (string.IsNullOrWhiteSpace(json))
            {
                return new BridgeResponse
                {
                    requestId = string.Empty,
                    method = string.Empty,
                    success = false,
                    code = "EMPTY_CALLBACK",
                    message = "callback json is empty",
                    payloadJson = "{}"
                };
            }

            return JsonUtility.FromJson<BridgeResponse>(json);
        }

        public string ToJson()
        {
            return JsonUtility.ToJson(this);
        }
    }
}
