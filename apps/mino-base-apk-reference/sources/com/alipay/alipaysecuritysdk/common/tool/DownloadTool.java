package com.alipay.alipaysecuritysdk.common.tool;

import java.io.InputStream;
import java2jni_do_not_delete_this.java2jni_do_not_delete_this_library_APSE_1J;

/* loaded from: classes.dex */
public class DownloadTool {
    static {
        java2jni_do_not_delete_this_library_APSE_1J.loadLibrary();
    }

    private static native byte[] getBytesByInputStream(InputStream inputStream);

    public static native byte[] readFileFromUrl(String str);
}
