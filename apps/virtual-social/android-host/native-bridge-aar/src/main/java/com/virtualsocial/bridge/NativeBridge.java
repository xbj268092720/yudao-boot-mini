package com.virtualsocial.bridge;

public final class NativeBridge {

    private NativeBridge() {
    }

    public static void dispatchNative(String funcTag, String paramsJson) {
        NativeDispatcher.dispatch(funcTag, paramsJson);
    }
}
