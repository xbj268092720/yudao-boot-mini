package com.virtualsocial.bridge;

import android.content.Context;

public final class BridgeSdkRegistry {

    private static boolean initialized;

    private BridgeSdkRegistry() {
    }

    public static synchronized void initialize(Context context) {
        if (initialized) {
            return;
        }
        // TODO: Initialize commercial SDKs here.
        initialized = true;
    }
}
