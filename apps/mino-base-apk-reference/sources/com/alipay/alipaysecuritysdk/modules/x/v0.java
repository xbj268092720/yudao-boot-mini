package com.alipay.alipaysecuritysdk.modules.x;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.wifi.WifiInfo;
import android.net.wifi.WifiManager;
import android.util.Base64;

/* compiled from: LocationInfo.java */
/* loaded from: classes.dex */
public class v0 {
    public String a;
    public String b;
    public String c;
    public String d;

    public static v0 a(Context context) {
        WifiManager wifiManager;
        v0 v0Var = new v0();
        try {
            if (h.c(context, "android.permission.ACCESS_NETWORK_STATE")) {
                v0Var.c = "" + ((ConnectivityManager) context.getSystemService("connectivity")).getNetworkInfo(1).isConnected();
            }
            if (h.c(context, "android.permission.ACCESS_WIFI_STATE") && (wifiManager = (WifiManager) context.getSystemService("wifi")) != null && wifiManager.isWifiEnabled()) {
                WifiInfo connectionInfo = wifiManager.getConnectionInfo();
                v0Var.a = connectionInfo.getBSSID();
                v0Var.b = Base64.encodeToString(connectionInfo.getSSID().getBytes(), 8);
                v0Var.d = "" + connectionInfo.getRssi();
            }
        } catch (Exception e) {
            z.a.e("SEC_SDK-tool", e);
        }
        return v0Var;
    }

    public String b() {
        return this.c;
    }

    public String c() {
        return this.b;
    }

    public String d() {
        return this.d;
    }

    public String a() {
        return this.a;
    }
}
