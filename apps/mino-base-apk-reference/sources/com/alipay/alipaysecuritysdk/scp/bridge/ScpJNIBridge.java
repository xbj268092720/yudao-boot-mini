package com.alipay.alipaysecuritysdk.scp.bridge;

import android.content.Context;

/* loaded from: classes.dex */
public class ScpJNIBridge {
    public static native int scpInitialize(Context context, String str, String str2, byte[] bArr);

    public static native byte[] scpSendEvent(String str, String str2, byte[] bArr, int i);
}
