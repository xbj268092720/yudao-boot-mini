package com.virtualsocial.host;

import android.app.Application;

import com.virtualsocial.bridge.BridgeSdkRegistry;

public class HostApplication extends Application {

    @Override
    public void onCreate() {
        super.onCreate();
        BridgeSdkRegistry.initialize(this);
    }
}
