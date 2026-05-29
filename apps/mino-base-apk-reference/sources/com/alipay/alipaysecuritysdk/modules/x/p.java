package com.alipay.alipaysecuritysdk.modules.x;

import com.alipay.alipaysecuritysdk.common.config.GlobalConfig;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* compiled from: DeviceInfoCache.java */
/* loaded from: classes.dex */
public class p {
    public static final Map<String, a> a = new ConcurrentHashMap();

    /* compiled from: DeviceInfoCache.java */
    public static class a {
        public String a;
        public long b;
        public long c;
    }

    public static void a(String str, String str2) {
        long globalSwitchInt = GlobalConfig.getGlobalSwitchInt("edge_device_info_cache_threshold", 600000);
        if (globalSwitchInt <= 0) {
            return;
        }
        if (str2 == null) {
            str2 = "";
        }
        Map<String, a> map = a;
        a aVar = map.get(str);
        if (aVar == null) {
            aVar = new a();
        }
        aVar.a = str2;
        aVar.c = globalSwitchInt;
        aVar.b = System.currentTimeMillis();
        map.put(str, aVar);
    }

    public static String a(String str) {
        a aVar;
        String str2;
        Map<String, a> map = a;
        if (map == null || (aVar = map.get(str)) == null) {
            return "";
        }
        if ((System.currentTimeMillis() - aVar.b < aVar.c) && (str2 = aVar.a) != null) {
            return str2;
        }
        map.remove(str);
        return "";
    }
}
