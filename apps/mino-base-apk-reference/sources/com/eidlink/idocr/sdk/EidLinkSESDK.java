package com.eidlink.idocr.sdk;

import com.eidlink.jni.EIDReadCardJNI;
import com.eidlink.lib_norm_aar.BuildConfig;

/* loaded from: classes.dex */
public class EidLinkSESDK {
    public static String getSDKVersion() {
        return BuildConfig.VERSION_NAME;
    }

    public static String getSoVersion() {
        return EIDReadCardJNI.getInstance().getSoVersion();
    }
}
