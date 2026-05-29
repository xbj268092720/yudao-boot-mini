using System;
using UnityEngine;

namespace VirtualSocialUnity.Bridge
{
    [Serializable]
    public sealed class BridgeRequest
    {
        public string requestId;
        public string method;
        public string payloadJson;

        public static BridgeRequest Create(string method, string payloadJson)
        {
            return new BridgeRequest
            {
                requestId = Guid.NewGuid().ToString("N"),
                method = method,
                payloadJson = payloadJson ?? "{}"
            };
        }

        public string ToJson()
        {
            return JsonUtility.ToJson(this);
        }
    }
}
