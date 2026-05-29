package com.alipay.alipaysecuritysdk.modules.x;

import android.content.Context;
import android.os.Build;
import androidx.media3.exoplayer.rtsp.RtpPayloadFormat;
import com.alipay.alipaysecuritysdk.apdid.bridge.ApdidJNIBridge;
import com.alipay.alipaysecuritysdk.common.config.Constant;
import java.io.BufferedReader;
import java.io.FileReader;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.TreeMap;
import java.util.concurrent.ConcurrentHashMap;

/* compiled from: StaticInfoModel.java */
/* loaded from: classes.dex */
public class m {
    public static Map<String, Map<String, String>> a = new ConcurrentHashMap();
    public static final String[] b = {"AD1", "AD2", "AD3", "AD8", "AD9", "AD10", "AD11", "AD12", "AD14", "AD15", "AD16", "AD18", "AD20", "AD23", "AD24", "AD27", "AD28", "AD29", "AD30", "AD31", "AD34", "AA1", "AA2", "AA3", "AA4", "AC4", "AC10", "AE1", "AE2", "AE3", "AE4", "AE5", "AE6", "AE7", "AE8", "AE9", "AE10", "AE11", "AE12", "AE13", "AE14", "AE15"};

    public static synchronized String a(Context context, String str, Map<String, String> map) {
        String string;
        Map<String, String> map2 = a.get(str);
        if (map2 == null) {
            b(context, str, map);
            map2 = a.get(str);
        }
        TreeMap treeMap = new TreeMap();
        int i = 0;
        for (String str2 : b) {
            if (map2.containsKey(str2)) {
                treeMap.put(str2, map2.get(str2));
            }
        }
        StringBuffer stringBuffer = new StringBuffer();
        ArrayList arrayList = new ArrayList(treeMap.keySet());
        Collections.sort(arrayList);
        while (i < arrayList.size()) {
            String str3 = (String) arrayList.get(i);
            String str4 = (String) treeMap.get(str3);
            if (str4 == null) {
                str4 = "";
            }
            stringBuffer.append((i == 0 ? "" : com.alipay.sdk.m.w.a.p) + str3 + "=" + str4);
            i++;
        }
        string = stringBuffer.toString();
        String str5 = "orderedContent: " + string;
        return h.g(string);
    }

    public static synchronized void b(Context context, String str, Map<String, String> map) {
        HashMap map2;
        HashMap map3;
        String str2;
        HashMap map4;
        TreeMap treeMap = new TreeMap();
        synchronized (j.class) {
            map2 = new HashMap(10);
            String strA = h.a(map, "tid");
            String strA2 = h.a(map, "utdid");
            String strA3 = h.a(map, "userId");
            String strA4 = h.a(map, Constant.IN_KEY_APP_KEY);
            String strA5 = h.a(map, Constant.IN_KEY_TMX_SESSION_ID);
            String strA6 = h.a(map, Constant.IN_KEY_SESSION_ID);
            String strA7 = h.a(map, Constant.IN_KEY_ENCODE_UMID);
            String strA8 = h.a(map, Constant.IN_KEY_FORCE_REPORT);
            String strA9 = r.a(context);
            map2.put("AC1", strA);
            map2.put("AC2", strA2);
            map2.put(RtpPayloadFormat.RTP_MEDIA_AC3, "");
            map2.put("AC4", strA9);
            map2.put("AC5", strA3);
            map2.put("AC6", strA5);
            map2.put("AC7", f.a(context));
            map2.put("AC8", str);
            map2.put("AC9", strA4);
            map2.put("AC10", strA6);
            map2.put("AC13", strA8);
            map2.put("AC14", strA7);
        }
        treeMap.putAll(map2);
        synchronized (l.class) {
            map3 = new HashMap(18);
            map3.put("AE1", Constant.SDK_OS);
            map3.put("AE2", d.r() ? "1" : "0");
            map3.put("AE3", d.q() ? "1" : "0");
            map3.put("AE4", Build.BOARD);
            map3.put("AE5", Build.BRAND);
            map3.put("AE6", Build.DEVICE);
            map3.put("AE7", Build.DISPLAY);
            map3.put("AE8", Build.VERSION.INCREMENTAL);
            map3.put("AE9", Build.MANUFACTURER);
            map3.put("AE10", Build.MODEL);
            map3.put("AE11", Build.PRODUCT);
            map3.put("AE12", Build.VERSION.RELEASE);
            map3.put("AE13", Build.VERSION.SDK);
            map3.put("AE14", Build.TAGS);
            map3.put("AE15", d.a("ro.kernel.qemu", "0"));
            map3.put("AE18", h.a(map, Constant.IN_KEY_REASON));
            map3.put("AE20", ApdidJNIBridge.getNativeProp(context, "AE20", null));
            str2 = "";
            try {
                FileReader fileReader = new FileReader("/proc/cpuinfo");
                BufferedReader bufferedReader = new BufferedReader(fileReader);
                String[] strArrSplit = bufferedReader.readLine().split(":\\s+", 2);
                str2 = strArrSplit.length > 1 ? strArrSplit[1] : "";
                fileReader.close();
                bufferedReader.close();
            } catch (Throwable th) {
                z.a.e("SEC_SDK-tool", th);
            }
            map3.put("AE21", str2);
            map3.put("AE39", h.a(map, "location"));
        }
        treeMap.putAll(map3);
        treeMap.putAll(k.a(context));
        synchronized (h.class) {
            String strA10 = h.a(map, Constant.IN_KEY_APP_CHANNEL);
            String strA11 = h.a(map, Constant.IN_KEY_FACE_TRACEID);
            String strA12 = h.a(map, Constant.IN_KEY_FACE_MD5);
            map4 = new HashMap(5);
            map4.put("AA1", context.getPackageName());
            map4.put("AA2", h.a(context));
            map4.put("AA3", "APPSecuritySDK-DeepSec");
            map4.put("AA4", Constant.SDK_VERSION);
            map4.put("AA6", strA10);
            map4.put("AA13", ApdidJNIBridge.getNativeProp(context, "AA13", null));
            map4.put("AA20", strA12);
            map4.put("AA21", strA11);
        }
        treeMap.putAll(map4);
        a.put(str, treeMap);
    }
}
