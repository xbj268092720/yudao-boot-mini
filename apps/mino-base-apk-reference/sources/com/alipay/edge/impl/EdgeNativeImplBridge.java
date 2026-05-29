package com.alipay.edge.impl;

import android.content.Context;
import com.alipay.edge.face.EdgeException;

/* loaded from: classes.dex */
public class EdgeNativeImplBridge {
    private static final int CALLBACK_REPORT_DEVICE_DATA = 2;
    private static a mDeviceDataComingListener;

    public interface a {
        void a(byte[] bArr);
    }

    public static void getDeviceDataAsync(int i, a aVar) {
        mDeviceDataComingListener = aVar;
        getDeviceDataAsync(i);
    }

    private static native byte[] getDeviceDataAsync(int i);

    public static native byte[] getDeviceDataSync(int i, byte[] bArr);

    public static native int getRiskResult(String str, String str2, Object obj, int i);

    public static native int getRiskResultAR(String str, String str2, Object obj, int i);

    public static native boolean getSync(int i, String str, int i2);

    public static native int initSI(Context context, String str);

    public static native int initialize(Object obj, byte[] bArr, String str, int i, int i2);

    public static native int loadDLmodel();

    public static native String needUpload(String str, int i);

    private static void onCallbackFromNativeWorld(byte[] bArr, int i) {
        a aVar;
        if (i == 2 && (aVar = mDeviceDataComingListener) != null) {
            aVar.a(bArr);
        }
    }

    public static native int patchResource(byte[] bArr, int i);

    public static native int postUserAction(String str, String str2);

    public static native <T> T scpInvokeEvent(int i, Object... objArr) throws EdgeException;

    public static native int updateResource(byte[] bArr, int i, int i2);
}
