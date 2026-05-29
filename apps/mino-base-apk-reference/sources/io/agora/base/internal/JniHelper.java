package io.agora.base.internal;

import java.io.UnsupportedEncodingException;
import java.util.Map;

/* loaded from: classes2.dex */
class JniHelper {
    JniHelper() {
    }

    static byte[] getStringBytes(String str) {
        try {
            return str.getBytes("UTF-8");
        } catch (UnsupportedEncodingException unused) {
            throw new RuntimeException("UTF-8 is unsupported");
        }
    }

    static Object getStringClass() {
        return String.class;
    }

    static Object getKey(Map.Entry entry) {
        return entry.getKey();
    }

    static Object getValue(Map.Entry entry) {
        return entry.getValue();
    }
}
