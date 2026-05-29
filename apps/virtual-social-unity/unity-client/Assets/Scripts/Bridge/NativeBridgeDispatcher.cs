using UnityEngine;

namespace VirtualSocialUnity.Bridge
{
    /// <summary>
    /// Single callback receiver from Android native bridge.
    /// Keep one callback entry to reduce future bridge sprawl.
    /// </summary>
    public sealed class NativeBridgeDispatcher : MonoBehaviour
    {
        public string LastCallbackJson { get; private set; } = string.Empty;

        public void OnNativeCallback(string callbackJson)
        {
            LastCallbackJson = callbackJson ?? string.Empty;
            Debug.Log("[NativeBridgeDispatcher] callback => " + LastCallbackJson);
            NativeBridgeCallbacks.Publish(BridgeResponse.FromJson(LastCallbackJson));
        }
    }
}
