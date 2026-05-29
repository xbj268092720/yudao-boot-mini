package com.dtf.face.utils;

import com.alibaba.fastjson.JSONObject;
import java.util.LinkedHashMap;
import java.util.List;
import java2jni_do_not_delete_this.java2jni_do_not_delete_this_library_zkfv_1tj;

/* loaded from: classes.dex */
public class LogUtils {
    private static boolean sLog = false;
    private static LinkedHashMap<String, List<JSONObject>> sLogMap;

    static {
        java2jni_do_not_delete_this_library_zkfv_1tj.loadLibrary();
    }

    public static native Object get(String str);

    public static native void init(String str);

    public static boolean needLog() {
        return sLog && sLogMap != null;
    }

    public static native void save(String str, String str2, String str3);
}
