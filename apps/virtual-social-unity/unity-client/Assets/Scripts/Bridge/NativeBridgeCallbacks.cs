using System;

namespace VirtualSocialUnity.Bridge
{
    public static class NativeBridgeCallbacks
    {
        public static event Action<BridgeResponse> CallbackReceived;

        public static void Publish(BridgeResponse response)
        {
            if (response == null)
            {
                return;
            }

            CallbackReceived?.Invoke(response);
        }
    }
}
