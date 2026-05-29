package com.alipay.zoloz.toyger.blob;

/* loaded from: classes.dex */
public class FaceDataFrameInfo {
    public static String info_cache;
    public static String info_cache_bak;
    public boolean dataUpdated = false;
    public static FaceDataFrameInfo mInstance = new FaceDataFrameInfo();
    public static boolean info_got = false;

    public static FaceDataFrameInfo getmInstance() {
        return mInstance;
    }
}
