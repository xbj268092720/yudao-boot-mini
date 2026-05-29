package com.alipay.alipaysecuritysdk.modules.x;

import android.app.KeyguardManager;
import android.content.Context;
import android.hardware.Sensor;
import android.hardware.SensorManager;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Build;
import android.os.Environment;
import android.os.StatFs;
import android.provider.Settings;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import android.util.Base64;
import androidx.media3.exoplayer.ExoPlayer;
import com.alipay.alipaysecuritysdk.apdid.bridge.ApdidJNIBridge;
import com.alipay.alipaysecuritysdk.common.config.GlobalConfig;
import com.dtf.face.config.IConstValues;
import com.dtf.face.utils.MobileUtil;
import com.mobile.auth.gatewayauth.Constant;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.LineNumberReader;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.TimeZone;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import java.util.zip.GZIPOutputStream;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: DeviceInfoModel.java */
/* loaded from: classes.dex */
public class k {

    /* compiled from: DeviceInfoModel.java */
    public static class a implements Runnable {
        public final /* synthetic */ Context a;
        public final /* synthetic */ Map b;
        public final /* synthetic */ CountDownLatch c;

        public a(Context context, Map map, CountDownLatch countDownLatch) {
            this.a = context;
            this.b = map;
            this.c = countDownLatch;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                String nativeProp = ApdidJNIBridge.getNativeProp(this.a, "AD111", null);
                this.b.put("AD111", nativeProp);
                p.a("ca59e3", nativeProp);
            } catch (Throwable unused) {
            }
            this.c.countDown();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:100:0x0240, code lost:
    
        r5 = r15.substring(r15.indexOf(":") + 1).trim();
     */
    /* JADX WARN: Code restructure failed: missing block: B:104:0x0248, code lost:
    
        r14.close();
     */
    /* JADX WARN: Removed duplicated region for block: B:123:0x026d A[Catch: all -> 0x0270, TRY_ENTER, TRY_LEAVE, TryCatch #7 {all -> 0x0270, blocks: (B:106:0x024e, B:123:0x026d), top: B:406:0x0208 }] */
    /* JADX WARN: Removed duplicated region for block: B:192:0x0435 A[Catch: all -> 0x0455, TryCatch #32 {all -> 0x0455, blocks: (B:190:0x0412, B:192:0x0435, B:194:0x0442, B:196:0x044d, B:195:0x0448, B:197:0x0450), top: B:456:0x0412 }] */
    /* JADX WARN: Removed duplicated region for block: B:204:0x0495  */
    /* JADX WARN: Removed duplicated region for block: B:223:0x0533  */
    /* JADX WARN: Removed duplicated region for block: B:237:0x05c9  */
    /* JADX WARN: Removed duplicated region for block: B:263:0x0639 A[Catch: all -> 0x068c, TryCatch #22 {all -> 0x068c, blocks: (B:261:0x062f, B:263:0x0639, B:266:0x0640, B:268:0x0653, B:274:0x066c, B:273:0x0664, B:275:0x0675, B:269:0x0655), top: B:436:0x062f, inners: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:277:0x0689  */
    /* JADX WARN: Removed duplicated region for block: B:334:0x0725  */
    /* JADX WARN: Removed duplicated region for block: B:357:0x078d  */
    /* JADX WARN: Removed duplicated region for block: B:365:0x0827  */
    /* JADX WARN: Removed duplicated region for block: B:366:0x082d  */
    /* JADX WARN: Removed duplicated region for block: B:393:0x0317 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:395:0x0263 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:401:0x0268 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:403:0x03e1 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:424:0x0223 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:440:0x02b8 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:461:0x0385 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:466:0x06b4 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:474:0x04d6 A[EDGE_INSN: B:474:0x04d6->B:220:0x04d6 BREAK  A[LOOP:2: B:202:0x048d->B:219:0x04d4], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0019  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x01c7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Map<String, String> a(Context context) throws JSONException, IOException {
        u uVar;
        String strB;
        String strB2;
        String strG;
        String strB3;
        FileInputStream fileInputStream;
        InputStreamReader inputStreamReader;
        LineNumberReader lineNumberReader;
        String strA;
        String strA2;
        List<Sensor> sensorList;
        String strA3;
        String string;
        Iterator it;
        StringBuilder sb;
        String str;
        String string2;
        long blockSize;
        String strA4;
        String str2;
        KeyguardManager keyguardManager;
        long jLastModified;
        LineNumberReader lineNumberReader2;
        char c;
        int i;
        int i2;
        List<Sensor> sensorList2;
        ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap();
        if (context == null) {
            uVar = null;
        } else {
            String strA5 = n0.a(context, "device_feature_prefs_name", "device_feature_prefs_key");
            if (!h.d(strA5)) {
                try {
                    JSONObject jSONObject = new JSONObject(strA5);
                    u uVar2 = new u();
                    uVar2.a = jSONObject.getString("imei");
                    uVar2.b = jSONObject.getString("imsi");
                    uVar2.c = jSONObject.getString("mac");
                    uVar2.d = jSONObject.getString("bluetoothmac");
                    uVar2.e = jSONObject.getString("gsi");
                    uVar = uVar2;
                } catch (Exception e) {
                    z.a.e("SEC_SDK-apdid", e);
                }
            }
        }
        c cVar = c.a;
        String strB4 = h.b("");
        String strB5 = h.b("");
        h.c(context, "android.permission.ACCESS_WIFI_STATE");
        strB = "";
        strB2 = "";
        String strA6 = p.a("4f6df0");
        if (!h.e(strA6)) {
            synchronized (c.c) {
                String strA7 = p.a("4f6df0");
                if (h.e(strA7)) {
                    strA6 = strA7;
                } else {
                    try {
                        strA7 = Settings.Secure.getString(context.getContentResolver(), "android_id");
                    } catch (Throwable th) {
                        z.a.e("SEC_SDK-tool", th);
                    }
                    p.a("4f6df0", strA7);
                    strA6 = h.b(strA7);
                }
            }
        }
        String nativeProp = ApdidJNIBridge.getNativeProp(context, "AD102", null);
        String nativeProp2 = ApdidJNIBridge.getNativeProp(context, "AD104", "");
        String nativeProp3 = ApdidJNIBridge.getNativeProp(context, "AD108", GlobalConfig.getGlobalSwitch("device_info_collect_config"));
        if (uVar != null) {
            if (h.d(strB4)) {
                strB4 = h.b(uVar.a);
            }
            if (h.d(strB5)) {
                strB5 = h.b(uVar.b);
            }
            strB = h.d("") ? h.b(uVar.c) : "";
            strB2 = h.d("") ? h.b(uVar.d) : "";
            if (h.d(strA6)) {
                strA6 = h.b(uVar.e);
            }
        }
        String str3 = strA6;
        try {
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("imei", h.b(strB4));
            jSONObject2.put("imsi", h.b(strB5));
            jSONObject2.put("mac", h.b(strB));
            jSONObject2.put("bluetoothmac", h.b(strB2));
            jSONObject2.put("gsi", h.b(str3));
            n0.a(context, "device_feature_prefs_name", "device_feature_prefs_key", jSONObject2.toString());
        } catch (Exception e2) {
            z.a.e("SEC_SDK-apdid", e2);
        }
        concurrentHashMap.put("AD1", strB4);
        concurrentHashMap.put("AD2", strB5);
        try {
            strB3 = p.a("abfed9");
        } catch (Throwable th2) {
            th = th2;
            strG = null;
        }
        if (h.e(strB3)) {
            concurrentHashMap.put("AD3", strB3);
            concurrentHashMap.put("AD5", c.f(context));
            concurrentHashMap.put("AD6", c.g(context));
            concurrentHashMap.put("AD7", c.e(context));
            concurrentHashMap.put("AD8", strB);
            c cVar2 = c.a;
            concurrentHashMap.put("AD9", "");
            concurrentHashMap.put("AD10", str3);
            String strTrim = "0000000000000000";
            fileInputStream = new FileInputStream(new File("/proc/cpuinfo"));
            inputStreamReader = new InputStreamReader(fileInputStream);
            lineNumberReader = new LineNumberReader(inputStreamReader);
            i2 = 1;
            while (true) {
                if (i2 < 100) {
                }
                i2++;
            }
            concurrentHashMap.put("AD11", h.b(strTrim));
            concurrentHashMap.put("AD12", c.c());
            concurrentHashMap.put("AD13", c.d());
            concurrentHashMap.put("AD14", c.i());
            concurrentHashMap.put("AD15", c.m());
            concurrentHashMap.put("AD16", c.j());
            concurrentHashMap.put("AD18", strB2);
            strA = p.a("6bea51");
            if (!h.e(strA)) {
            }
            concurrentHashMap.put("AD19", strA);
            String strA8 = "";
            strA8 = c.a("gsm.version.baseband", "no message");
            concurrentHashMap.put("AD20", h.b(strA8));
            concurrentHashMap.put("AD23", h.b(""));
            JSONArray jSONArray = new JSONArray();
            strA2 = p.a("bfe166");
            if (!h.e(strA2)) {
            }
            String str4 = "";
            if (!h.d(strA2)) {
            }
            concurrentHashMap.put("AD24", str4);
            strA3 = p.a("473de8");
            if (!h.e(strA3)) {
            }
            concurrentHashMap.put("AD26", strA3);
            StringBuilder sb2 = new StringBuilder();
            String[] strArr = {"/dev/qemu_pipe", "/dev/socket/qemud", "/system/lib/libc_malloc_debug_qemu.so", "/sys/qemu_trace", "/system/bin/qemu-props", "/dev/socket/genyd", "/dev/socket/baseband_genyd"};
            sb2.append("00").append(":");
            while (i < 7) {
            }
            string = sb2.toString();
            concurrentHashMap.put("AD27", string);
            StringBuilder sb3 = new StringBuilder("00:");
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("/system/build.prop", "ro.product.name=sdk");
            linkedHashMap.put("/proc/tty/drivers", "goldfish");
            linkedHashMap.put("/proc/cpuinfo", "goldfish");
            it = linkedHashMap.keySet().iterator();
            while (true) {
                if (it.hasNext()) {
                }
            }
            concurrentHashMap.put("AD28", sb3.toString());
            StringBuilder sb4 = new StringBuilder("00:");
            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
            linkedHashMap2.put("ro.hardware", "goldfish");
            linkedHashMap2.put("ro.kernel.qemu", "1");
            linkedHashMap2.put("ro.product.device", "generic");
            linkedHashMap2.put("ro.product.model", "sdk");
            linkedHashMap2.put("ro.product.brand", "generic");
            linkedHashMap2.put("ro.product.name", "sdk");
            linkedHashMap2.put("ro.build.fingerprint", "test-keys");
            linkedHashMap2.put("ro.product.manufacturer", "unknow");
            while (r5.hasNext()) {
            }
            concurrentHashMap.put("AD29", sb4.toString());
            sb = new StringBuilder("00:");
            Class.forName(new String[]{"dalvik.system.Taint"}[0]);
            sb.append("1");
            concurrentHashMap.put("AD30", sb.toString());
            sb3 = new StringBuilder("00:");
            LinkedHashMap linkedHashMap3 = new LinkedHashMap();
            linkedHashMap3.put("BRAND", "generic");
            linkedHashMap3.put("BOARD", "unknown");
            linkedHashMap3.put("DEVICE", "generic");
            linkedHashMap3.put("HARDWARE", "goldfish");
            linkedHashMap3.put("PRODUCT", "sdk");
            linkedHashMap3.put("MODEL", "sdk");
            while (r6.hasNext()) {
            }
            concurrentHashMap.put("AD31", sb3.toString());
            concurrentHashMap.put("AD32", String.valueOf(c.k()));
            concurrentHashMap.put("AD33", c.l());
            keyguardManager = (KeyguardManager) context.getSystemService("keyguard");
            if (keyguardManager == null) {
                str = "0:0";
            }
            concurrentHashMap.put("AD34", str);
            concurrentHashMap.put("AD35", c.b(context));
            String str5 = "";
            if (!h.c(context, "android.permission.ACCESS_NETWORK_STATE")) {
            }
            concurrentHashMap.put("AD36", str5);
            String displayName = "";
            displayName = TimeZone.getDefault().getDisplayName(false, 0);
            concurrentHashMap.put("AD37", h.b(displayName));
            string2 = "";
            string2 = Locale.getDefault().toString();
            if (string2 == null) {
            }
            concurrentHashMap.put("AD38", string2);
            concurrentHashMap.put("AD39", c.a(context));
            concurrentHashMap.put("AD40", c.h(context));
            StatFs statFs = new StatFs(Environment.getDataDirectory().getPath());
            blockSize = statFs.getBlockSize() * statFs.getAvailableBlocks();
            concurrentHashMap.put("AD41", "" + blockSize);
            concurrentHashMap.put("AD42", c.a());
            concurrentHashMap.put("AD100", c.b());
            concurrentHashMap.put("AD108", nativeProp3);
            concurrentHashMap.put("AD104", nativeProp2);
            concurrentHashMap.put("AD107", "0");
            concurrentHashMap.put("AD102", nativeProp);
            concurrentHashMap.put("AD49", String.valueOf(c.i(context)));
            concurrentHashMap.put("AL3", h.b(""));
            strA4 = p.a("ca59e3");
            if (TextUtils.isEmpty(strA4)) {
            }
            return concurrentHashMap;
        }
        SensorManager sensorManager = (SensorManager) context.getSystemService(faceverify.g0.BLOB_ELEM_TYPE_SENSOR);
        if (sensorManager == null || (sensorList2 = sensorManager.getSensorList(-1)) == null || sensorList2.size() <= 0) {
            strG = null;
        } else {
            StringBuilder sb5 = new StringBuilder();
            for (Sensor sensor : sensorList2) {
                sb5.append(sensor.getName());
                sb5.append(sensor.getVersion());
                sb5.append(sensor.getVendor());
            }
            strG = h.g(sb5.toString());
            try {
                p.a("abfed9", strG);
            } catch (Throwable th3) {
                th = th3;
                z.a.e("SEC_SDK-tool", th);
                if (h.d(strG)) {
                }
                strB3 = h.b(strG);
                concurrentHashMap.put("AD3", strB3);
                concurrentHashMap.put("AD5", c.f(context));
                concurrentHashMap.put("AD6", c.g(context));
                concurrentHashMap.put("AD7", c.e(context));
                concurrentHashMap.put("AD8", strB);
                c cVar22 = c.a;
                concurrentHashMap.put("AD9", "");
                concurrentHashMap.put("AD10", str3);
                String strTrim2 = "0000000000000000";
                try {
                    fileInputStream = new FileInputStream(new File("/proc/cpuinfo"));
                } catch (Throwable unused) {
                }
                try {
                    inputStreamReader = new InputStreamReader(fileInputStream);
                    try {
                        lineNumberReader = new LineNumberReader(inputStreamReader);
                        i2 = 1;
                        while (true) {
                            if (i2 < 100) {
                            }
                            i2++;
                        }
                    } catch (Throwable th4) {
                        th = th4;
                        lineNumberReader = null;
                        try {
                            z.a.e("SEC_SDK-tool", th);
                            if (lineNumberReader != null) {
                            }
                            if (inputStreamReader != null) {
                            }
                            if (fileInputStream != null) {
                            }
                            concurrentHashMap.put("AD11", h.b(strTrim2));
                            concurrentHashMap.put("AD12", c.c());
                            concurrentHashMap.put("AD13", c.d());
                            concurrentHashMap.put("AD14", c.i());
                            concurrentHashMap.put("AD15", c.m());
                            concurrentHashMap.put("AD16", c.j());
                            concurrentHashMap.put("AD18", strB2);
                            strA = p.a("6bea51");
                            if (!h.e(strA)) {
                            }
                            concurrentHashMap.put("AD19", strA);
                            String strA82 = "";
                            strA82 = c.a("gsm.version.baseband", "no message");
                            concurrentHashMap.put("AD20", h.b(strA82));
                            concurrentHashMap.put("AD23", h.b(""));
                            JSONArray jSONArray2 = new JSONArray();
                            strA2 = p.a("bfe166");
                            if (!h.e(strA2)) {
                            }
                            String str42 = "";
                            if (!h.d(strA2)) {
                            }
                            concurrentHashMap.put("AD24", str42);
                            strA3 = p.a("473de8");
                            if (!h.e(strA3)) {
                            }
                            concurrentHashMap.put("AD26", strA3);
                            StringBuilder sb22 = new StringBuilder();
                            String[] strArr2 = {"/dev/qemu_pipe", "/dev/socket/qemud", "/system/lib/libc_malloc_debug_qemu.so", "/sys/qemu_trace", "/system/bin/qemu-props", "/dev/socket/genyd", "/dev/socket/baseband_genyd"};
                            sb22.append("00").append(":");
                            while (i < 7) {
                            }
                            string = sb22.toString();
                            concurrentHashMap.put("AD27", string);
                            StringBuilder sb32 = new StringBuilder("00:");
                            LinkedHashMap linkedHashMap4 = new LinkedHashMap();
                            linkedHashMap4.put("/system/build.prop", "ro.product.name=sdk");
                            linkedHashMap4.put("/proc/tty/drivers", "goldfish");
                            linkedHashMap4.put("/proc/cpuinfo", "goldfish");
                            it = linkedHashMap4.keySet().iterator();
                            while (true) {
                                if (it.hasNext()) {
                                }
                            }
                            concurrentHashMap.put("AD28", sb32.toString());
                            StringBuilder sb42 = new StringBuilder("00:");
                            LinkedHashMap linkedHashMap22 = new LinkedHashMap();
                            linkedHashMap22.put("ro.hardware", "goldfish");
                            linkedHashMap22.put("ro.kernel.qemu", "1");
                            linkedHashMap22.put("ro.product.device", "generic");
                            linkedHashMap22.put("ro.product.model", "sdk");
                            linkedHashMap22.put("ro.product.brand", "generic");
                            linkedHashMap22.put("ro.product.name", "sdk");
                            linkedHashMap22.put("ro.build.fingerprint", "test-keys");
                            linkedHashMap22.put("ro.product.manufacturer", "unknow");
                            while (r5.hasNext()) {
                            }
                            concurrentHashMap.put("AD29", sb42.toString());
                            sb = new StringBuilder("00:");
                            Class.forName(new String[]{"dalvik.system.Taint"}[0]);
                            sb.append("1");
                            concurrentHashMap.put("AD30", sb.toString());
                            sb32 = new StringBuilder("00:");
                            LinkedHashMap linkedHashMap32 = new LinkedHashMap();
                            linkedHashMap32.put("BRAND", "generic");
                            linkedHashMap32.put("BOARD", "unknown");
                            linkedHashMap32.put("DEVICE", "generic");
                            linkedHashMap32.put("HARDWARE", "goldfish");
                            linkedHashMap32.put("PRODUCT", "sdk");
                            linkedHashMap32.put("MODEL", "sdk");
                            while (r6.hasNext()) {
                            }
                            concurrentHashMap.put("AD31", sb32.toString());
                            concurrentHashMap.put("AD32", String.valueOf(c.k()));
                            concurrentHashMap.put("AD33", c.l());
                            keyguardManager = (KeyguardManager) context.getSystemService("keyguard");
                            if (keyguardManager == null) {
                            }
                            concurrentHashMap.put("AD34", str);
                            concurrentHashMap.put("AD35", c.b(context));
                            String str52 = "";
                            if (!h.c(context, "android.permission.ACCESS_NETWORK_STATE")) {
                            }
                            concurrentHashMap.put("AD36", str52);
                            String displayName2 = "";
                            displayName2 = TimeZone.getDefault().getDisplayName(false, 0);
                            concurrentHashMap.put("AD37", h.b(displayName2));
                            string2 = "";
                            string2 = Locale.getDefault().toString();
                            if (string2 == null) {
                            }
                            concurrentHashMap.put("AD38", string2);
                            concurrentHashMap.put("AD39", c.a(context));
                            concurrentHashMap.put("AD40", c.h(context));
                            StatFs statFs2 = new StatFs(Environment.getDataDirectory().getPath());
                            blockSize = statFs2.getBlockSize() * statFs2.getAvailableBlocks();
                            concurrentHashMap.put("AD41", "" + blockSize);
                            concurrentHashMap.put("AD42", c.a());
                            concurrentHashMap.put("AD100", c.b());
                            concurrentHashMap.put("AD108", nativeProp3);
                            concurrentHashMap.put("AD104", nativeProp2);
                            concurrentHashMap.put("AD107", "0");
                            concurrentHashMap.put("AD102", nativeProp);
                            concurrentHashMap.put("AD49", String.valueOf(c.i(context)));
                            concurrentHashMap.put("AL3", h.b(""));
                            strA4 = p.a("ca59e3");
                            if (TextUtils.isEmpty(strA4)) {
                            }
                            return concurrentHashMap;
                        } finally {
                        }
                    }
                } catch (Throwable th5) {
                    th = th5;
                    inputStreamReader = null;
                    lineNumberReader = null;
                    z.a.e("SEC_SDK-tool", th);
                    if (lineNumberReader != null) {
                    }
                    if (inputStreamReader != null) {
                    }
                    if (fileInputStream != null) {
                    }
                    concurrentHashMap.put("AD11", h.b(strTrim2));
                    concurrentHashMap.put("AD12", c.c());
                    concurrentHashMap.put("AD13", c.d());
                    concurrentHashMap.put("AD14", c.i());
                    concurrentHashMap.put("AD15", c.m());
                    concurrentHashMap.put("AD16", c.j());
                    concurrentHashMap.put("AD18", strB2);
                    strA = p.a("6bea51");
                    if (!h.e(strA)) {
                    }
                    concurrentHashMap.put("AD19", strA);
                    String strA822 = "";
                    strA822 = c.a("gsm.version.baseband", "no message");
                    concurrentHashMap.put("AD20", h.b(strA822));
                    concurrentHashMap.put("AD23", h.b(""));
                    JSONArray jSONArray22 = new JSONArray();
                    strA2 = p.a("bfe166");
                    if (!h.e(strA2)) {
                    }
                    String str422 = "";
                    if (!h.d(strA2)) {
                    }
                    concurrentHashMap.put("AD24", str422);
                    strA3 = p.a("473de8");
                    if (!h.e(strA3)) {
                    }
                    concurrentHashMap.put("AD26", strA3);
                    StringBuilder sb222 = new StringBuilder();
                    String[] strArr22 = {"/dev/qemu_pipe", "/dev/socket/qemud", "/system/lib/libc_malloc_debug_qemu.so", "/sys/qemu_trace", "/system/bin/qemu-props", "/dev/socket/genyd", "/dev/socket/baseband_genyd"};
                    sb222.append("00").append(":");
                    while (i < 7) {
                    }
                    string = sb222.toString();
                    concurrentHashMap.put("AD27", string);
                    StringBuilder sb322 = new StringBuilder("00:");
                    LinkedHashMap linkedHashMap42 = new LinkedHashMap();
                    linkedHashMap42.put("/system/build.prop", "ro.product.name=sdk");
                    linkedHashMap42.put("/proc/tty/drivers", "goldfish");
                    linkedHashMap42.put("/proc/cpuinfo", "goldfish");
                    it = linkedHashMap42.keySet().iterator();
                    while (true) {
                        if (it.hasNext()) {
                        }
                    }
                    concurrentHashMap.put("AD28", sb322.toString());
                    StringBuilder sb422 = new StringBuilder("00:");
                    LinkedHashMap linkedHashMap222 = new LinkedHashMap();
                    linkedHashMap222.put("ro.hardware", "goldfish");
                    linkedHashMap222.put("ro.kernel.qemu", "1");
                    linkedHashMap222.put("ro.product.device", "generic");
                    linkedHashMap222.put("ro.product.model", "sdk");
                    linkedHashMap222.put("ro.product.brand", "generic");
                    linkedHashMap222.put("ro.product.name", "sdk");
                    linkedHashMap222.put("ro.build.fingerprint", "test-keys");
                    linkedHashMap222.put("ro.product.manufacturer", "unknow");
                    while (r5.hasNext()) {
                    }
                    concurrentHashMap.put("AD29", sb422.toString());
                    sb = new StringBuilder("00:");
                    Class.forName(new String[]{"dalvik.system.Taint"}[0]);
                    sb.append("1");
                    concurrentHashMap.put("AD30", sb.toString());
                    sb322 = new StringBuilder("00:");
                    LinkedHashMap linkedHashMap322 = new LinkedHashMap();
                    linkedHashMap322.put("BRAND", "generic");
                    linkedHashMap322.put("BOARD", "unknown");
                    linkedHashMap322.put("DEVICE", "generic");
                    linkedHashMap322.put("HARDWARE", "goldfish");
                    linkedHashMap322.put("PRODUCT", "sdk");
                    linkedHashMap322.put("MODEL", "sdk");
                    while (r6.hasNext()) {
                    }
                    concurrentHashMap.put("AD31", sb322.toString());
                    concurrentHashMap.put("AD32", String.valueOf(c.k()));
                    concurrentHashMap.put("AD33", c.l());
                    keyguardManager = (KeyguardManager) context.getSystemService("keyguard");
                    if (keyguardManager == null) {
                    }
                    concurrentHashMap.put("AD34", str);
                    concurrentHashMap.put("AD35", c.b(context));
                    String str522 = "";
                    if (!h.c(context, "android.permission.ACCESS_NETWORK_STATE")) {
                    }
                    concurrentHashMap.put("AD36", str522);
                    String displayName22 = "";
                    displayName22 = TimeZone.getDefault().getDisplayName(false, 0);
                    concurrentHashMap.put("AD37", h.b(displayName22));
                    string2 = "";
                    string2 = Locale.getDefault().toString();
                    if (string2 == null) {
                    }
                    concurrentHashMap.put("AD38", string2);
                    concurrentHashMap.put("AD39", c.a(context));
                    concurrentHashMap.put("AD40", c.h(context));
                    StatFs statFs22 = new StatFs(Environment.getDataDirectory().getPath());
                    blockSize = statFs22.getBlockSize() * statFs22.getAvailableBlocks();
                    concurrentHashMap.put("AD41", "" + blockSize);
                    concurrentHashMap.put("AD42", c.a());
                    concurrentHashMap.put("AD100", c.b());
                    concurrentHashMap.put("AD108", nativeProp3);
                    concurrentHashMap.put("AD104", nativeProp2);
                    concurrentHashMap.put("AD107", "0");
                    concurrentHashMap.put("AD102", nativeProp);
                    concurrentHashMap.put("AD49", String.valueOf(c.i(context)));
                    concurrentHashMap.put("AL3", h.b(""));
                    strA4 = p.a("ca59e3");
                    if (TextUtils.isEmpty(strA4)) {
                    }
                    return concurrentHashMap;
                }
                concurrentHashMap.put("AD11", h.b(strTrim2));
                concurrentHashMap.put("AD12", c.c());
                concurrentHashMap.put("AD13", c.d());
                concurrentHashMap.put("AD14", c.i());
                concurrentHashMap.put("AD15", c.m());
                concurrentHashMap.put("AD16", c.j());
                concurrentHashMap.put("AD18", strB2);
                strA = p.a("6bea51");
                if (!h.e(strA)) {
                }
                concurrentHashMap.put("AD19", strA);
                String strA8222 = "";
                strA8222 = c.a("gsm.version.baseband", "no message");
                concurrentHashMap.put("AD20", h.b(strA8222));
                concurrentHashMap.put("AD23", h.b(""));
                JSONArray jSONArray222 = new JSONArray();
                strA2 = p.a("bfe166");
                if (!h.e(strA2)) {
                }
                String str4222 = "";
                if (!h.d(strA2)) {
                }
                concurrentHashMap.put("AD24", str4222);
                strA3 = p.a("473de8");
                if (!h.e(strA3)) {
                }
                concurrentHashMap.put("AD26", strA3);
                StringBuilder sb2222 = new StringBuilder();
                String[] strArr222 = {"/dev/qemu_pipe", "/dev/socket/qemud", "/system/lib/libc_malloc_debug_qemu.so", "/sys/qemu_trace", "/system/bin/qemu-props", "/dev/socket/genyd", "/dev/socket/baseband_genyd"};
                sb2222.append("00").append(":");
                while (i < 7) {
                }
                string = sb2222.toString();
                concurrentHashMap.put("AD27", string);
                StringBuilder sb3222 = new StringBuilder("00:");
                LinkedHashMap linkedHashMap422 = new LinkedHashMap();
                linkedHashMap422.put("/system/build.prop", "ro.product.name=sdk");
                linkedHashMap422.put("/proc/tty/drivers", "goldfish");
                linkedHashMap422.put("/proc/cpuinfo", "goldfish");
                it = linkedHashMap422.keySet().iterator();
                while (true) {
                    if (it.hasNext()) {
                    }
                }
                concurrentHashMap.put("AD28", sb3222.toString());
                StringBuilder sb4222 = new StringBuilder("00:");
                LinkedHashMap linkedHashMap2222 = new LinkedHashMap();
                linkedHashMap2222.put("ro.hardware", "goldfish");
                linkedHashMap2222.put("ro.kernel.qemu", "1");
                linkedHashMap2222.put("ro.product.device", "generic");
                linkedHashMap2222.put("ro.product.model", "sdk");
                linkedHashMap2222.put("ro.product.brand", "generic");
                linkedHashMap2222.put("ro.product.name", "sdk");
                linkedHashMap2222.put("ro.build.fingerprint", "test-keys");
                linkedHashMap2222.put("ro.product.manufacturer", "unknow");
                while (r5.hasNext()) {
                }
                concurrentHashMap.put("AD29", sb4222.toString());
                sb = new StringBuilder("00:");
                Class.forName(new String[]{"dalvik.system.Taint"}[0]);
                sb.append("1");
                concurrentHashMap.put("AD30", sb.toString());
                sb3222 = new StringBuilder("00:");
                LinkedHashMap linkedHashMap3222 = new LinkedHashMap();
                linkedHashMap3222.put("BRAND", "generic");
                linkedHashMap3222.put("BOARD", "unknown");
                linkedHashMap3222.put("DEVICE", "generic");
                linkedHashMap3222.put("HARDWARE", "goldfish");
                linkedHashMap3222.put("PRODUCT", "sdk");
                linkedHashMap3222.put("MODEL", "sdk");
                while (r6.hasNext()) {
                }
                concurrentHashMap.put("AD31", sb3222.toString());
                concurrentHashMap.put("AD32", String.valueOf(c.k()));
                concurrentHashMap.put("AD33", c.l());
                keyguardManager = (KeyguardManager) context.getSystemService("keyguard");
                if (keyguardManager == null) {
                }
                concurrentHashMap.put("AD34", str);
                concurrentHashMap.put("AD35", c.b(context));
                String str5222 = "";
                if (!h.c(context, "android.permission.ACCESS_NETWORK_STATE")) {
                }
                concurrentHashMap.put("AD36", str5222);
                String displayName222 = "";
                displayName222 = TimeZone.getDefault().getDisplayName(false, 0);
                concurrentHashMap.put("AD37", h.b(displayName222));
                string2 = "";
                string2 = Locale.getDefault().toString();
                if (string2 == null) {
                }
                concurrentHashMap.put("AD38", string2);
                concurrentHashMap.put("AD39", c.a(context));
                concurrentHashMap.put("AD40", c.h(context));
                StatFs statFs222 = new StatFs(Environment.getDataDirectory().getPath());
                blockSize = statFs222.getBlockSize() * statFs222.getAvailableBlocks();
                concurrentHashMap.put("AD41", "" + blockSize);
                concurrentHashMap.put("AD42", c.a());
                concurrentHashMap.put("AD100", c.b());
                concurrentHashMap.put("AD108", nativeProp3);
                concurrentHashMap.put("AD104", nativeProp2);
                concurrentHashMap.put("AD107", "0");
                concurrentHashMap.put("AD102", nativeProp);
                concurrentHashMap.put("AD49", String.valueOf(c.i(context)));
                concurrentHashMap.put("AL3", h.b(""));
                strA4 = p.a("ca59e3");
                if (TextUtils.isEmpty(strA4)) {
                }
                return concurrentHashMap;
            }
        }
        if (h.d(strG)) {
            p.a("abfed9", "");
        }
        strB3 = h.b(strG);
        concurrentHashMap.put("AD3", strB3);
        concurrentHashMap.put("AD5", c.f(context));
        concurrentHashMap.put("AD6", c.g(context));
        concurrentHashMap.put("AD7", c.e(context));
        concurrentHashMap.put("AD8", strB);
        c cVar222 = c.a;
        concurrentHashMap.put("AD9", "");
        concurrentHashMap.put("AD10", str3);
        String strTrim22 = "0000000000000000";
        try {
            fileInputStream = new FileInputStream(new File("/proc/cpuinfo"));
            inputStreamReader = new InputStreamReader(fileInputStream);
            lineNumberReader = new LineNumberReader(inputStreamReader);
            i2 = 1;
            while (true) {
                if (i2 < 100) {
                    try {
                        String line = lineNumberReader.readLine();
                        if (line != null) {
                            if (line.contains("Serial")) {
                                break;
                            }
                            i2++;
                        }
                    } catch (Throwable th6) {
                        th = th6;
                        z.a.e("SEC_SDK-tool", th);
                        if (lineNumberReader != null) {
                            try {
                                lineNumberReader.close();
                            } catch (Throwable unused2) {
                            }
                        }
                        if (inputStreamReader != null) {
                            try {
                                inputStreamReader.close();
                            } catch (Throwable unused3) {
                            }
                        }
                        if (fileInputStream != null) {
                            fileInputStream.close();
                        }
                        concurrentHashMap.put("AD11", h.b(strTrim22));
                        concurrentHashMap.put("AD12", c.c());
                        concurrentHashMap.put("AD13", c.d());
                        concurrentHashMap.put("AD14", c.i());
                        concurrentHashMap.put("AD15", c.m());
                        concurrentHashMap.put("AD16", c.j());
                        concurrentHashMap.put("AD18", strB2);
                        strA = p.a("6bea51");
                        if (!h.e(strA)) {
                        }
                        concurrentHashMap.put("AD19", strA);
                        String strA82222 = "";
                        strA82222 = c.a("gsm.version.baseband", "no message");
                        concurrentHashMap.put("AD20", h.b(strA82222));
                        concurrentHashMap.put("AD23", h.b(""));
                        JSONArray jSONArray2222 = new JSONArray();
                        strA2 = p.a("bfe166");
                        if (!h.e(strA2)) {
                        }
                        String str42222 = "";
                        if (!h.d(strA2)) {
                        }
                        concurrentHashMap.put("AD24", str42222);
                        strA3 = p.a("473de8");
                        if (!h.e(strA3)) {
                        }
                        concurrentHashMap.put("AD26", strA3);
                        StringBuilder sb22222 = new StringBuilder();
                        String[] strArr2222 = {"/dev/qemu_pipe", "/dev/socket/qemud", "/system/lib/libc_malloc_debug_qemu.so", "/sys/qemu_trace", "/system/bin/qemu-props", "/dev/socket/genyd", "/dev/socket/baseband_genyd"};
                        sb22222.append("00").append(":");
                        while (i < 7) {
                        }
                        string = sb22222.toString();
                        concurrentHashMap.put("AD27", string);
                        StringBuilder sb32222 = new StringBuilder("00:");
                        LinkedHashMap linkedHashMap4222 = new LinkedHashMap();
                        linkedHashMap4222.put("/system/build.prop", "ro.product.name=sdk");
                        linkedHashMap4222.put("/proc/tty/drivers", "goldfish");
                        linkedHashMap4222.put("/proc/cpuinfo", "goldfish");
                        it = linkedHashMap4222.keySet().iterator();
                        while (true) {
                            if (it.hasNext()) {
                            }
                        }
                        concurrentHashMap.put("AD28", sb32222.toString());
                        StringBuilder sb42222 = new StringBuilder("00:");
                        LinkedHashMap linkedHashMap22222 = new LinkedHashMap();
                        linkedHashMap22222.put("ro.hardware", "goldfish");
                        linkedHashMap22222.put("ro.kernel.qemu", "1");
                        linkedHashMap22222.put("ro.product.device", "generic");
                        linkedHashMap22222.put("ro.product.model", "sdk");
                        linkedHashMap22222.put("ro.product.brand", "generic");
                        linkedHashMap22222.put("ro.product.name", "sdk");
                        linkedHashMap22222.put("ro.build.fingerprint", "test-keys");
                        linkedHashMap22222.put("ro.product.manufacturer", "unknow");
                        while (r5.hasNext()) {
                        }
                        concurrentHashMap.put("AD29", sb42222.toString());
                        sb = new StringBuilder("00:");
                        Class.forName(new String[]{"dalvik.system.Taint"}[0]);
                        sb.append("1");
                        concurrentHashMap.put("AD30", sb.toString());
                        sb32222 = new StringBuilder("00:");
                        LinkedHashMap linkedHashMap32222 = new LinkedHashMap();
                        linkedHashMap32222.put("BRAND", "generic");
                        linkedHashMap32222.put("BOARD", "unknown");
                        linkedHashMap32222.put("DEVICE", "generic");
                        linkedHashMap32222.put("HARDWARE", "goldfish");
                        linkedHashMap32222.put("PRODUCT", "sdk");
                        linkedHashMap32222.put("MODEL", "sdk");
                        while (r6.hasNext()) {
                        }
                        concurrentHashMap.put("AD31", sb32222.toString());
                        concurrentHashMap.put("AD32", String.valueOf(c.k()));
                        concurrentHashMap.put("AD33", c.l());
                        keyguardManager = (KeyguardManager) context.getSystemService("keyguard");
                        if (keyguardManager == null) {
                        }
                        concurrentHashMap.put("AD34", str);
                        concurrentHashMap.put("AD35", c.b(context));
                        String str52222 = "";
                        if (!h.c(context, "android.permission.ACCESS_NETWORK_STATE")) {
                        }
                        concurrentHashMap.put("AD36", str52222);
                        String displayName2222 = "";
                        displayName2222 = TimeZone.getDefault().getDisplayName(false, 0);
                        concurrentHashMap.put("AD37", h.b(displayName2222));
                        string2 = "";
                        string2 = Locale.getDefault().toString();
                        if (string2 == null) {
                        }
                        concurrentHashMap.put("AD38", string2);
                        concurrentHashMap.put("AD39", c.a(context));
                        concurrentHashMap.put("AD40", c.h(context));
                        StatFs statFs2222 = new StatFs(Environment.getDataDirectory().getPath());
                        blockSize = statFs2222.getBlockSize() * statFs2222.getAvailableBlocks();
                        concurrentHashMap.put("AD41", "" + blockSize);
                        concurrentHashMap.put("AD42", c.a());
                        concurrentHashMap.put("AD100", c.b());
                        concurrentHashMap.put("AD108", nativeProp3);
                        concurrentHashMap.put("AD104", nativeProp2);
                        concurrentHashMap.put("AD107", "0");
                        concurrentHashMap.put("AD102", nativeProp);
                        concurrentHashMap.put("AD49", String.valueOf(c.i(context)));
                        concurrentHashMap.put("AL3", h.b(""));
                        strA4 = p.a("ca59e3");
                        if (TextUtils.isEmpty(strA4)) {
                        }
                        return concurrentHashMap;
                    }
                }
            }
        } catch (Throwable th7) {
            th = th7;
            fileInputStream = null;
        }
        concurrentHashMap.put("AD11", h.b(strTrim22));
        concurrentHashMap.put("AD12", c.c());
        concurrentHashMap.put("AD13", c.d());
        concurrentHashMap.put("AD14", c.i());
        concurrentHashMap.put("AD15", c.m());
        concurrentHashMap.put("AD16", c.j());
        concurrentHashMap.put("AD18", strB2);
        strA = p.a("6bea51");
        if (!h.e(strA)) {
            try {
                TelephonyManager telephonyManager = (TelephonyManager) context.getSystemService("phone");
                if (telephonyManager != null) {
                    strA = String.valueOf(telephonyManager.getNetworkType());
                }
            } catch (Throwable th8) {
                z.a.e("SEC_SDK-tool", th8);
            }
            p.a("6bea51", strA);
        }
        concurrentHashMap.put("AD19", strA);
        String strA822222 = "";
        try {
            strA822222 = c.a("gsm.version.baseband", "no message");
        } catch (Throwable th9) {
            z.a.e("SEC_SDK-tool", th9);
        }
        concurrentHashMap.put("AD20", h.b(strA822222));
        concurrentHashMap.put("AD23", h.b(""));
        JSONArray jSONArray22222 = new JSONArray();
        strA2 = p.a("bfe166");
        if (!h.e(strA2)) {
            try {
                SensorManager sensorManager2 = (SensorManager) context.getSystemService(faceverify.g0.BLOB_ELEM_TYPE_SENSOR);
                if (sensorManager2 != null && (sensorList = sensorManager2.getSensorList(-1)) != null && sensorList.size() > 0) {
                    for (Sensor sensor2 : sensorList) {
                        if (sensor2 != null) {
                            JSONObject jSONObject3 = new JSONObject();
                            jSONObject3.put("name", sensor2.getName());
                            jSONObject3.put(IConstValues.VERSION, sensor2.getVersion());
                            jSONObject3.put(Constant.LOGIN_ACTIVITY_VENDOR_KEY, sensor2.getVendor());
                            jSONArray22222.put(jSONObject3);
                        }
                    }
                }
            } catch (Throwable th10) {
                z.a.e("SEC_SDK-tool", th10);
            }
            p.a("bfe166", jSONArray22222.toString());
            strA2 = jSONArray22222.toString();
        }
        String str422222 = "";
        if (!h.d(strA2)) {
            try {
                ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(strA2.getBytes("utf-8"));
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                GZIPOutputStream gZIPOutputStream = new GZIPOutputStream(byteArrayOutputStream);
                byte[] bArr = new byte[1024];
                while (true) {
                    int i3 = byteArrayInputStream.read(bArr, 0, 1024);
                    if (i3 == -1) {
                        break;
                    }
                    gZIPOutputStream.write(bArr, 0, i3);
                }
                gZIPOutputStream.flush();
                gZIPOutputStream.close();
                byte[] byteArray = byteArrayOutputStream.toByteArray();
                byteArrayOutputStream.flush();
                byteArrayOutputStream.close();
                byteArrayInputStream.close();
                str422222 = new String(Base64.encode(byteArray, 2));
            } catch (Exception e3) {
                z.a.e("SEC_SDK-tool", e3);
            }
        }
        concurrentHashMap.put("AD24", str422222);
        strA3 = p.a("473de8");
        if (!h.e(strA3)) {
            try {
                TelephonyManager telephonyManager2 = (TelephonyManager) context.getSystemService("phone");
                if (telephonyManager2 != null) {
                    strA3 = telephonyManager2.getNetworkOperatorName();
                }
            } catch (Throwable th11) {
                z.a.e("SEC_SDK-tool", th11);
            }
            if (strA3 == null || "null".equals(strA3)) {
                strA3 = "";
            }
            p.a("473de8", strA3);
        }
        concurrentHashMap.put("AD26", strA3);
        try {
            StringBuilder sb222222 = new StringBuilder();
            String[] strArr22222 = {"/dev/qemu_pipe", "/dev/socket/qemud", "/system/lib/libc_malloc_debug_qemu.so", "/sys/qemu_trace", "/system/bin/qemu-props", "/dev/socket/genyd", "/dev/socket/baseband_genyd"};
            sb222222.append("00").append(":");
            for (i = 0; i < 7; i++) {
                if (new File(strArr22222[i]).exists()) {
                    sb222222.append("1");
                } else {
                    sb222222.append("0");
                }
            }
            string = sb222222.toString();
        } catch (Throwable th12) {
            z.a.e("SEC_SDK-tool", th12);
            string = "";
        }
        concurrentHashMap.put("AD27", string);
        StringBuilder sb322222 = new StringBuilder("00:");
        LinkedHashMap linkedHashMap42222 = new LinkedHashMap();
        linkedHashMap42222.put("/system/build.prop", "ro.product.name=sdk");
        linkedHashMap42222.put("/proc/tty/drivers", "goldfish");
        linkedHashMap42222.put("/proc/cpuinfo", "goldfish");
        it = linkedHashMap42222.keySet().iterator();
        while (true) {
            if (it.hasNext()) {
                break;
            }
            String str6 = (String) it.next();
            try {
                lineNumberReader2 = new LineNumberReader(new InputStreamReader(new FileInputStream(str6)));
                while (true) {
                    try {
                        String line2 = lineNumberReader2.readLine();
                        if (line2 == null) {
                            c = '0';
                            break;
                        }
                        if (line2.toLowerCase().contains((CharSequence) linkedHashMap42222.get(str6))) {
                            c = '1';
                            break;
                        }
                    } catch (Throwable unused4) {
                        if (lineNumberReader2 != null) {
                            lineNumberReader2.close();
                        }
                    }
                }
                sb322222.append(c);
                try {
                    lineNumberReader2.close();
                } catch (Throwable unused5) {
                }
            } catch (Throwable unused6) {
                lineNumberReader2 = null;
            }
        }
        concurrentHashMap.put("AD28", sb322222.toString());
        StringBuilder sb422222 = new StringBuilder("00:");
        LinkedHashMap linkedHashMap222222 = new LinkedHashMap();
        linkedHashMap222222.put("ro.hardware", "goldfish");
        linkedHashMap222222.put("ro.kernel.qemu", "1");
        linkedHashMap222222.put("ro.product.device", "generic");
        linkedHashMap222222.put("ro.product.model", "sdk");
        linkedHashMap222222.put("ro.product.brand", "generic");
        linkedHashMap222222.put("ro.product.name", "sdk");
        linkedHashMap222222.put("ro.build.fingerprint", "test-keys");
        linkedHashMap222222.put("ro.product.manufacturer", "unknow");
        for (String str7 : linkedHashMap222222.keySet()) {
            String str8 = (String) linkedHashMap222222.get(str7);
            String strA9 = c.a(str7, "");
            sb422222.append((strA9 == null || !strA9.contains(str8)) ? '0' : '1');
        }
        concurrentHashMap.put("AD29", sb422222.toString());
        sb = new StringBuilder("00:");
        try {
            Class.forName(new String[]{"dalvik.system.Taint"}[0]);
            sb.append("1");
        } catch (Throwable unused7) {
            sb.append("0");
        }
        concurrentHashMap.put("AD30", sb.toString());
        sb322222 = new StringBuilder("00:");
        LinkedHashMap linkedHashMap322222 = new LinkedHashMap();
        linkedHashMap322222.put("BRAND", "generic");
        linkedHashMap322222.put("BOARD", "unknown");
        linkedHashMap322222.put("DEVICE", "generic");
        linkedHashMap322222.put("HARDWARE", "goldfish");
        linkedHashMap322222.put("PRODUCT", "sdk");
        linkedHashMap322222.put("MODEL", "sdk");
        for (String str9 : linkedHashMap322222.keySet()) {
            try {
                try {
                    String str10 = (String) Build.class.getField(str9).get(null);
                    String str11 = (String) linkedHashMap322222.get(str9);
                    String lowerCase = str10 != null ? str10.toLowerCase() : null;
                    sb322222.append((lowerCase == null || !lowerCase.contains(str11)) ? '0' : '1');
                } catch (Throwable th13) {
                    th = th13;
                    try {
                        z.a.e("SEC_SDK-tool", th);
                    } finally {
                        sb322222.append('0');
                    }
                }
            } catch (Throwable th14) {
                th = th14;
            }
        }
        concurrentHashMap.put("AD31", sb322222.toString());
        concurrentHashMap.put("AD32", String.valueOf(c.k()));
        concurrentHashMap.put("AD33", c.l());
        try {
            keyguardManager = (KeyguardManager) context.getSystemService("keyguard");
            if (keyguardManager == null && keyguardManager.isKeyguardSecure()) {
                String[] strArr3 = {"/data/system/password.key", "/data/system/gesture.key", "/data/system/gatekeeper.password.key", "/data/system/gatekeeper.gesture.key", "/data/system/gatekeeper.pattern.key"};
                long jMax = 0;
                for (int i4 = 0; i4 < 5; i4++) {
                    try {
                        jLastModified = new File(strArr3[i4]).lastModified();
                    } catch (Throwable th15) {
                        z.a.e("SEC_SDK-tool", th15);
                        jLastModified = -1;
                    }
                    jMax = Math.max(jLastModified, jMax);
                }
                str = "1:" + jMax;
            } else {
                str = "0:0";
            }
        } catch (Throwable th16) {
            z.a.e("SEC_SDK-tool", th16);
            str = "";
        }
        concurrentHashMap.put("AD34", str);
        concurrentHashMap.put("AD35", c.b(context));
        String str522222 = "";
        try {
            if (!h.c(context, "android.permission.ACCESS_NETWORK_STATE")) {
                try {
                    ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
                    NetworkInfo activeNetworkInfo = connectivityManager == null ? null : connectivityManager.getActiveNetworkInfo();
                    if (activeNetworkInfo == null) {
                        str2 = null;
                    } else if (activeNetworkInfo.getType() == 1) {
                        str2 = MobileUtil.NETWORK_WIFI;
                    } else if (activeNetworkInfo.getType() == 0) {
                        int subtype = activeNetworkInfo.getSubtype();
                        str2 = (subtype == 4 || subtype == 1 || subtype == 2 || subtype == 7 || subtype == 11) ? MobileUtil.NETWORK_2G : (subtype == 3 || subtype == 5 || subtype == 6 || subtype == 8 || subtype == 9 || subtype == 10 || subtype == 12 || subtype == 14 || subtype == 15) ? MobileUtil.NETWORK_3G : subtype == 13 ? MobileUtil.NETWORK_4G : "UNKNOW";
                    }
                } catch (Throwable th17) {
                    z.a.e("SEC_SDK-tool", th17);
                }
                if (h.e(str2)) {
                    str522222 = str2 + ":";
                }
            } else {
                str2 = "";
                if (h.e(str2) && h.e("")) {
                    str522222 = str2 + ":";
                }
            }
        } catch (Throwable th18) {
            z.a.e("SEC_SDK-tool", th18);
        }
        concurrentHashMap.put("AD36", str522222);
        String displayName22222 = "";
        try {
            displayName22222 = TimeZone.getDefault().getDisplayName(false, 0);
        } catch (Throwable th19) {
            z.a.e("SEC_SDK-tool", th19);
        }
        concurrentHashMap.put("AD37", h.b(displayName22222));
        string2 = "";
        try {
            string2 = Locale.getDefault().toString();
        } catch (Throwable th20) {
            z.a.e("SEC_SDK-tool", th20);
        }
        if (string2 == null) {
            string2 = "";
        }
        concurrentHashMap.put("AD38", string2);
        concurrentHashMap.put("AD39", c.a(context));
        concurrentHashMap.put("AD40", c.h(context));
        try {
            StatFs statFs22222 = new StatFs(Environment.getDataDirectory().getPath());
            blockSize = statFs22222.getBlockSize() * statFs22222.getAvailableBlocks();
        } catch (Throwable th21) {
            z.a.e("SEC_SDK-tool", th21);
            blockSize = 0;
        }
        concurrentHashMap.put("AD41", "" + blockSize);
        concurrentHashMap.put("AD42", c.a());
        concurrentHashMap.put("AD100", c.b());
        concurrentHashMap.put("AD108", nativeProp3);
        concurrentHashMap.put("AD104", nativeProp2);
        concurrentHashMap.put("AD107", "0");
        concurrentHashMap.put("AD102", nativeProp);
        concurrentHashMap.put("AD49", String.valueOf(c.i(context)));
        concurrentHashMap.put("AL3", h.b(""));
        strA4 = p.a("ca59e3");
        if (TextUtils.isEmpty(strA4)) {
            concurrentHashMap.put("AD111", strA4);
        } else {
            CountDownLatch countDownLatch = new CountDownLatch(1);
            r0.a().b.execute(new a(context, concurrentHashMap, countDownLatch));
            try {
                countDownLatch.await(ExoPlayer.DEFAULT_DETACH_SURFACE_TIMEOUT_MS, TimeUnit.MILLISECONDS);
            } catch (Throwable unused8) {
            }
        }
        return concurrentHashMap;
        fileInputStream.close();
        concurrentHashMap.put("AD11", h.b(strTrim22));
        concurrentHashMap.put("AD12", c.c());
        concurrentHashMap.put("AD13", c.d());
        concurrentHashMap.put("AD14", c.i());
        concurrentHashMap.put("AD15", c.m());
        concurrentHashMap.put("AD16", c.j());
        concurrentHashMap.put("AD18", strB2);
        strA = p.a("6bea51");
        if (!h.e(strA)) {
        }
        concurrentHashMap.put("AD19", strA);
        String strA8222222 = "";
        strA8222222 = c.a("gsm.version.baseband", "no message");
        concurrentHashMap.put("AD20", h.b(strA8222222));
        concurrentHashMap.put("AD23", h.b(""));
        JSONArray jSONArray222222 = new JSONArray();
        strA2 = p.a("bfe166");
        if (!h.e(strA2)) {
        }
        String str4222222 = "";
        if (!h.d(strA2)) {
        }
        concurrentHashMap.put("AD24", str4222222);
        strA3 = p.a("473de8");
        if (!h.e(strA3)) {
        }
        concurrentHashMap.put("AD26", strA3);
        StringBuilder sb2222222 = new StringBuilder();
        String[] strArr222222 = {"/dev/qemu_pipe", "/dev/socket/qemud", "/system/lib/libc_malloc_debug_qemu.so", "/sys/qemu_trace", "/system/bin/qemu-props", "/dev/socket/genyd", "/dev/socket/baseband_genyd"};
        sb2222222.append("00").append(":");
        while (i < 7) {
        }
        string = sb2222222.toString();
        concurrentHashMap.put("AD27", string);
        StringBuilder sb3222222 = new StringBuilder("00:");
        LinkedHashMap linkedHashMap422222 = new LinkedHashMap();
        linkedHashMap422222.put("/system/build.prop", "ro.product.name=sdk");
        linkedHashMap422222.put("/proc/tty/drivers", "goldfish");
        linkedHashMap422222.put("/proc/cpuinfo", "goldfish");
        it = linkedHashMap422222.keySet().iterator();
        while (true) {
            if (it.hasNext()) {
            }
        }
        concurrentHashMap.put("AD28", sb3222222.toString());
        StringBuilder sb4222222 = new StringBuilder("00:");
        LinkedHashMap linkedHashMap2222222 = new LinkedHashMap();
        linkedHashMap2222222.put("ro.hardware", "goldfish");
        linkedHashMap2222222.put("ro.kernel.qemu", "1");
        linkedHashMap2222222.put("ro.product.device", "generic");
        linkedHashMap2222222.put("ro.product.model", "sdk");
        linkedHashMap2222222.put("ro.product.brand", "generic");
        linkedHashMap2222222.put("ro.product.name", "sdk");
        linkedHashMap2222222.put("ro.build.fingerprint", "test-keys");
        linkedHashMap2222222.put("ro.product.manufacturer", "unknow");
        while (r5.hasNext()) {
        }
        concurrentHashMap.put("AD29", sb4222222.toString());
        sb = new StringBuilder("00:");
        Class.forName(new String[]{"dalvik.system.Taint"}[0]);
        sb.append("1");
        concurrentHashMap.put("AD30", sb.toString());
        sb3222222 = new StringBuilder("00:");
        LinkedHashMap linkedHashMap3222222 = new LinkedHashMap();
        linkedHashMap3222222.put("BRAND", "generic");
        linkedHashMap3222222.put("BOARD", "unknown");
        linkedHashMap3222222.put("DEVICE", "generic");
        linkedHashMap3222222.put("HARDWARE", "goldfish");
        linkedHashMap3222222.put("PRODUCT", "sdk");
        linkedHashMap3222222.put("MODEL", "sdk");
        while (r6.hasNext()) {
        }
        concurrentHashMap.put("AD31", sb3222222.toString());
        concurrentHashMap.put("AD32", String.valueOf(c.k()));
        concurrentHashMap.put("AD33", c.l());
        keyguardManager = (KeyguardManager) context.getSystemService("keyguard");
        if (keyguardManager == null) {
        }
        concurrentHashMap.put("AD34", str);
        concurrentHashMap.put("AD35", c.b(context));
        String str5222222 = "";
        if (!h.c(context, "android.permission.ACCESS_NETWORK_STATE")) {
        }
        concurrentHashMap.put("AD36", str5222222);
        String displayName222222 = "";
        displayName222222 = TimeZone.getDefault().getDisplayName(false, 0);
        concurrentHashMap.put("AD37", h.b(displayName222222));
        string2 = "";
        string2 = Locale.getDefault().toString();
        if (string2 == null) {
        }
        concurrentHashMap.put("AD38", string2);
        concurrentHashMap.put("AD39", c.a(context));
        concurrentHashMap.put("AD40", c.h(context));
        StatFs statFs222222 = new StatFs(Environment.getDataDirectory().getPath());
        blockSize = statFs222222.getBlockSize() * statFs222222.getAvailableBlocks();
        concurrentHashMap.put("AD41", "" + blockSize);
        concurrentHashMap.put("AD42", c.a());
        concurrentHashMap.put("AD100", c.b());
        concurrentHashMap.put("AD108", nativeProp3);
        concurrentHashMap.put("AD104", nativeProp2);
        concurrentHashMap.put("AD107", "0");
        concurrentHashMap.put("AD102", nativeProp);
        concurrentHashMap.put("AD49", String.valueOf(c.i(context)));
        concurrentHashMap.put("AL3", h.b(""));
        strA4 = p.a("ca59e3");
        if (TextUtils.isEmpty(strA4)) {
        }
        return concurrentHashMap;
        try {
            inputStreamReader.close();
        } catch (Throwable unused9) {
        }
        fileInputStream.close();
        concurrentHashMap.put("AD11", h.b(strTrim22));
        concurrentHashMap.put("AD12", c.c());
        concurrentHashMap.put("AD13", c.d());
        concurrentHashMap.put("AD14", c.i());
        concurrentHashMap.put("AD15", c.m());
        concurrentHashMap.put("AD16", c.j());
        concurrentHashMap.put("AD18", strB2);
        strA = p.a("6bea51");
        if (!h.e(strA)) {
        }
        concurrentHashMap.put("AD19", strA);
        String strA82222222 = "";
        strA82222222 = c.a("gsm.version.baseband", "no message");
        concurrentHashMap.put("AD20", h.b(strA82222222));
        concurrentHashMap.put("AD23", h.b(""));
        JSONArray jSONArray2222222 = new JSONArray();
        strA2 = p.a("bfe166");
        if (!h.e(strA2)) {
        }
        String str42222222 = "";
        if (!h.d(strA2)) {
        }
        concurrentHashMap.put("AD24", str42222222);
        strA3 = p.a("473de8");
        if (!h.e(strA3)) {
        }
        concurrentHashMap.put("AD26", strA3);
        StringBuilder sb22222222 = new StringBuilder();
        String[] strArr2222222 = {"/dev/qemu_pipe", "/dev/socket/qemud", "/system/lib/libc_malloc_debug_qemu.so", "/sys/qemu_trace", "/system/bin/qemu-props", "/dev/socket/genyd", "/dev/socket/baseband_genyd"};
        sb22222222.append("00").append(":");
        while (i < 7) {
        }
        string = sb22222222.toString();
        concurrentHashMap.put("AD27", string);
        StringBuilder sb32222222 = new StringBuilder("00:");
        LinkedHashMap linkedHashMap4222222 = new LinkedHashMap();
        linkedHashMap4222222.put("/system/build.prop", "ro.product.name=sdk");
        linkedHashMap4222222.put("/proc/tty/drivers", "goldfish");
        linkedHashMap4222222.put("/proc/cpuinfo", "goldfish");
        it = linkedHashMap4222222.keySet().iterator();
        while (true) {
            if (it.hasNext()) {
            }
        }
        concurrentHashMap.put("AD28", sb32222222.toString());
        StringBuilder sb42222222 = new StringBuilder("00:");
        LinkedHashMap linkedHashMap22222222 = new LinkedHashMap();
        linkedHashMap22222222.put("ro.hardware", "goldfish");
        linkedHashMap22222222.put("ro.kernel.qemu", "1");
        linkedHashMap22222222.put("ro.product.device", "generic");
        linkedHashMap22222222.put("ro.product.model", "sdk");
        linkedHashMap22222222.put("ro.product.brand", "generic");
        linkedHashMap22222222.put("ro.product.name", "sdk");
        linkedHashMap22222222.put("ro.build.fingerprint", "test-keys");
        linkedHashMap22222222.put("ro.product.manufacturer", "unknow");
        while (r5.hasNext()) {
        }
        concurrentHashMap.put("AD29", sb42222222.toString());
        sb = new StringBuilder("00:");
        Class.forName(new String[]{"dalvik.system.Taint"}[0]);
        sb.append("1");
        concurrentHashMap.put("AD30", sb.toString());
        sb32222222 = new StringBuilder("00:");
        LinkedHashMap linkedHashMap32222222 = new LinkedHashMap();
        linkedHashMap32222222.put("BRAND", "generic");
        linkedHashMap32222222.put("BOARD", "unknown");
        linkedHashMap32222222.put("DEVICE", "generic");
        linkedHashMap32222222.put("HARDWARE", "goldfish");
        linkedHashMap32222222.put("PRODUCT", "sdk");
        linkedHashMap32222222.put("MODEL", "sdk");
        while (r6.hasNext()) {
        }
        concurrentHashMap.put("AD31", sb32222222.toString());
        concurrentHashMap.put("AD32", String.valueOf(c.k()));
        concurrentHashMap.put("AD33", c.l());
        keyguardManager = (KeyguardManager) context.getSystemService("keyguard");
        if (keyguardManager == null) {
        }
        concurrentHashMap.put("AD34", str);
        concurrentHashMap.put("AD35", c.b(context));
        String str52222222 = "";
        if (!h.c(context, "android.permission.ACCESS_NETWORK_STATE")) {
        }
        concurrentHashMap.put("AD36", str52222222);
        String displayName2222222 = "";
        displayName2222222 = TimeZone.getDefault().getDisplayName(false, 0);
        concurrentHashMap.put("AD37", h.b(displayName2222222));
        string2 = "";
        string2 = Locale.getDefault().toString();
        if (string2 == null) {
        }
        concurrentHashMap.put("AD38", string2);
        concurrentHashMap.put("AD39", c.a(context));
        concurrentHashMap.put("AD40", c.h(context));
        StatFs statFs2222222 = new StatFs(Environment.getDataDirectory().getPath());
        blockSize = statFs2222222.getBlockSize() * statFs2222222.getAvailableBlocks();
        concurrentHashMap.put("AD41", "" + blockSize);
        concurrentHashMap.put("AD42", c.a());
        concurrentHashMap.put("AD100", c.b());
        concurrentHashMap.put("AD108", nativeProp3);
        concurrentHashMap.put("AD104", nativeProp2);
        concurrentHashMap.put("AD107", "0");
        concurrentHashMap.put("AD102", nativeProp);
        concurrentHashMap.put("AD49", String.valueOf(c.i(context)));
        concurrentHashMap.put("AL3", h.b(""));
        strA4 = p.a("ca59e3");
        if (TextUtils.isEmpty(strA4)) {
        }
        return concurrentHashMap;
    }
}
