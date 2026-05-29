package com.alipay.alipaysecuritysdk.modules.x;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Debug;
import androidx.core.app.NotificationCompat;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.alipay.alipaysecuritysdk.api.service.MdapService;
import com.alipay.alipaysecuritysdk.common.config.ConfigManager;
import com.alipay.alipaysecuritysdk.common.config.GlobalConfig;
import com.alipay.alipaysecuritysdk.common.exception.ErrorCode;
import com.alipay.alipaysecuritysdk.modules.x.c1;
import com.alipay.alipaysecuritysdk.scp.bridge.ScpJNIBridge;
import com.alipay.blueshield.ITrustedSignatureModule;
import com.alipay.edge.face.EdgeException;
import com.alipay.edge.impl.EdgeNativeImplBridge;
import io.rong.common.rlog.RLogConfig;
import io.rong.rtslog.RtsLogConst;
import java.io.File;
import java.nio.ByteBuffer;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: ScpFrameworkEvents.java */
/* loaded from: classes.dex */
public class z0 {
    public static volatile int a = -1;
    public static AtomicBoolean b = new AtomicBoolean(false);
    public static AtomicBoolean c = new AtomicBoolean(false);

    public static void a() {
        c1 c1Var;
        synchronized (c1.class) {
            if (c1.a == null) {
                c1.a = new c1();
            }
            c1Var = c1.a;
        }
        c1.a aVar = c1Var.b;
        if (aVar.a) {
            Map<String, Map<String, Integer>> map = aVar.c;
            Map<String, Integer> map2 = map != null ? map.get(TtmlNode.START) : null;
            if (map2 == null) {
                return;
            }
            HashMap map3 = new HashMap();
            for (Map.Entry<String, Integer> entry : map2.entrySet()) {
                a1 a1VarA = a(entry.getKey(), "", null, entry.getValue().intValue());
                if (a1VarA == null) {
                    z.a.e("SEC_SDK-scp", "scp framework start " + entry.getKey() + " error: invalid result");
                    map3.put(entry.getKey(), String.valueOf(-1));
                } else if (a1VarA.a != 0) {
                    z.a.e("SEC_SDK-scp", "scp framework start " + entry.getKey() + " error: " + a1VarA.a);
                    map3.put(entry.getKey(), String.valueOf(a1VarA.a));
                } else {
                    try {
                        JSONObject jSONObject = new JSONObject(a1VarA.b);
                        String str = "scp framework start " + entry.getKey() + " result: " + jSONObject.getInt(com.alipay.sdk.m.y.o.c);
                        map3.put(entry.getKey(), String.valueOf(jSONObject.getInt(com.alipay.sdk.m.y.o.c)));
                    } catch (Exception e) {
                        map3.put(entry.getKey(), e.getMessage());
                    }
                }
            }
            double d = aVar.b;
            synchronized (a0.class) {
                MdapService mdapService = a0.a;
                try {
                    a0.a(x.UC_SCP_EVENT_FRAMEWORK_RESULT, d, map3, TtmlNode.START, "", "");
                } catch (Throwable unused) {
                }
            }
        }
    }

    public static int b(String str, int i) throws JSONException {
        try {
            a1 a1VarA = a("2be0eda17cce5eda", str, null, i);
            if (a1VarA == null) {
                return -1;
            }
            int i2 = a1VarA.a;
            if (i2 != 0) {
                a0.b("sendEvent", "2be0eda17cce5eda", String.valueOf(i2));
                z.a.e("SEC_SDK-scp", "device update error: " + String.valueOf(a1VarA.a));
                return a1VarA.a;
            }
            JSONObject jSONObject = new JSONObject(a1VarA.b);
            if (jSONObject.has("ret")) {
                int i3 = jSONObject.getInt("ret");
                return i3 != 0 ? jSONObject.getInt(NotificationCompat.CATEGORY_ERROR) : i3;
            }
            z.a.e("SEC_SDK-scp", "device update error, found no result in properties");
            return -1;
        } catch (Exception e) {
            a0.b("sendEvent", "2be0eda17cce5eda", "device update exception: " + e.getMessage());
            z.a.e("SEC_SDK-scp", "device update exception", e);
            return -2;
        }
    }

    public static synchronized int b() {
        String str;
        Context context;
        c1 c1Var;
        if (!GlobalConfig.getGlobalSwitchBoolean("edge_scp_framework_init", true)) {
            return 0;
        }
        boolean globalSwitchBoolean = GlobalConfig.getGlobalSwitchBoolean("edge_scp_framework_init_once", true);
        if (globalSwitchBoolean && b.get()) {
            return 0;
        }
        str = "cd3bc28964e3217f";
        try {
            context = b0.b().b;
        } catch (Throwable th) {
            a0.b("initialize", str, th.getMessage());
            z.a.e("SEC_SDK-scp", "scp framework initialize exception: " + th.getMessage());
        }
        if (context == null) {
            return ErrorCode.build(ErrorCode.E_INVALID_APP_CONTEXT);
        }
        String strD = h.d();
        if (h.d(strD)) {
            return ErrorCode.build(ErrorCode.E_LEVEL_DB_WORK_DIR);
        }
        String str2 = "memory scp native start:" + (Debug.getNativeHeapAllocatedSize() / RLogConfig.DEFAULT_MAX_SIZE) + ", " + (Debug.getNativeHeapSize() / RLogConfig.DEFAULT_MAX_SIZE);
        try {
            String globalSwitch = GlobalConfig.getGlobalSwitch("scp_db_clear_switch");
            if (h.e(globalSwitch)) {
                String str3 = "prepare delele db file : " + globalSwitch;
                String string = "";
                try {
                    string = context.getSharedPreferences("PREF_DB_CLEAR_DATA", 0).getString("KEY_DB_CLEARED", "");
                } catch (Exception e) {
                    z.a.e("SEC_SDK-store", e);
                }
                if (!h.c(globalSwitch, string)) {
                    String[] strArrSplit = globalSwitch.split(RtsLogConst.COMMA);
                    if (strArrSplit != null) {
                        for (String str4 : strArrSplit) {
                            String str5 = strD + File.separator + str4;
                            if (h.d(str5) ? false : new File(str5).exists()) {
                                new File(str5).delete();
                            }
                        }
                        try {
                            SharedPreferences.Editor editorEdit = context.getSharedPreferences("PREF_DB_CLEAR_DATA", 0).edit();
                            if (editorEdit != null) {
                                editorEdit.putString("KEY_DB_CLEARED", globalSwitch);
                                editorEdit.apply();
                            }
                        } catch (Exception e2) {
                            z.a.e("SEC_SDK-store", e2);
                        }
                    }
                    String str6 = "delete db file success: " + globalSwitch;
                } else {
                    String str7 = "has deleted db file : " + globalSwitch;
                }
            }
            String globalSwitch2 = GlobalConfig.getGlobalSwitch("scp_db_check_switch");
            int globalSwitchInt = GlobalConfig.getGlobalSwitchInt("edge_storage_max_limit", 204800);
            if (h.e(globalSwitch2)) {
                String str8 = "prepare check db file : " + globalSwitch2 + " : " + globalSwitchInt;
                String[] strArrSplit2 = globalSwitch2.split(RtsLogConst.COMMA);
                if (strArrSplit2 != null && globalSwitchInt > 0) {
                    for (String str9 : strArrSplit2) {
                        String str10 = strD + File.separator + str9;
                        File file = new File(str10);
                        long length = file.exists() ? file.length() : 0L;
                        if (length > globalSwitchInt * 1024) {
                            new File(str10).delete();
                            String str11 = "db file size : " + length + " delete success";
                            HashMap map = new HashMap();
                            map.put("fileName", str10);
                            map.put("fileSize", "" + length);
                            a0.a(x.UC_STORAGE_CHECK_MONITOR, true, (Map<String, String>) map, new String[0]);
                        }
                    }
                }
            }
        } catch (Exception e3) {
            z.a.e("SEC_SDK-scp", "delete db file failed", e3);
        }
        ConfigManager.initConfigData(context);
        JSONObject jSONObject = new JSONObject();
        jSONObject.put(ITrustedSignatureModule.SIGN_PARAM_KEY_SIGN_ENV, 0);
        jSONObject.put("workDirAbsPath", strD);
        jSONObject.put("config", h.b(h.b()));
        jSONObject.put("asyncInit", GlobalConfig.getGlobalSwitch("scp_async_init_switch"));
        if ("1".equals(GlobalConfig.getGlobalSwitch("edge_scp_framework_timer"))) {
            jSONObject.put("type", 3);
        }
        str = "1".equals(GlobalConfig.getGlobalSwitch("edge_scp_framework_multi_worker")) ? "3d10337bc6938740" : "cd3bc28964e3217f";
        int iScpInitialize = ScpJNIBridge.scpInitialize(context, str, jSONObject.toString(), null);
        if (iScpInitialize != 0) {
            a0.b("initialize", str, String.valueOf(iScpInitialize));
            return ErrorCode.build(ErrorCode.E_SCP_INIT_FAILED);
        }
        String str12 = "scp framework initialize with properties[" + jSONObject.toString() + "], result: " + iScpInitialize;
        try {
            if (!c.get() && a < 0) {
                a = GlobalConfig.getGlobalSwitchInt("edge_scp_entry_switch", 0);
            }
            int i = a;
            if (i > 0 && (i & 1) > 0) {
                EdgeNativeImplBridge.scpInvokeEvent(533853635, new Object[0]);
            }
            c.set(true);
            String str13 = "scp entry invoke with swi: " + i;
        } catch (EdgeException e4) {
            a0.b("invokeEvent", String.valueOf(533853635), String.valueOf(e4.getErrorCode()));
        }
        synchronized (c1.class) {
            if (c1.a == null) {
                c1.a = new c1();
            }
            c1Var = c1.a;
        }
        c1Var.a();
        a();
        if (globalSwitchBoolean) {
            b.set(true);
        }
        String str14 = "memory scp native end:" + (Debug.getNativeHeapAllocatedSize() / RLogConfig.DEFAULT_MAX_SIZE) + ", " + (Debug.getNativeHeapSize() / RLogConfig.DEFAULT_MAX_SIZE);
        return 0;
    }

    public static int a(String str, int i) throws JSONException {
        try {
            a1 a1VarA = a("b6afb4e6eabe87db", str, null, i);
            if (a1VarA == null) {
                return -1;
            }
            int i2 = a1VarA.a;
            if (i2 != 0) {
                a0.b("sendEvent", "b6afb4e6eabe87db", String.valueOf(i2));
                z.a.e("SEC_SDK-scp", "device update error: " + String.valueOf(a1VarA.a));
                return a1VarA.a;
            }
            JSONObject jSONObject = new JSONObject(a1VarA.b);
            if (!jSONObject.has("ret")) {
                z.a.e("SEC_SDK-scp", "device update error, found no result in properties");
                return -1;
            }
            int i3 = jSONObject.getInt("ret");
            return i3 != 0 ? jSONObject.getInt(NotificationCompat.CATEGORY_ERROR) : i3;
        } catch (Exception e) {
            a0.b("sendEvent", "b6afb4e6eabe87db", "device update exception: " + e.getMessage());
            z.a.e("SEC_SDK-scp", "device update exception", e);
            return -2;
        }
    }

    public static a1 a(String str, String str2, byte[] bArr, int i) {
        byte[] bArrScpSendEvent = ScpJNIBridge.scpSendEvent(str, str2, null, i);
        if (bArrScpSendEvent != null && 4 <= bArrScpSendEvent.length) {
            a1 a1Var = new a1();
            ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArrScpSendEvent, 0, 4);
            byteBufferWrap.asIntBuffer();
            int i2 = byteBufferWrap.getInt();
            a1Var.a = i2;
            if (i2 == 0 && bArrScpSendEvent.length > 8) {
                ByteBuffer byteBufferWrap2 = ByteBuffer.wrap(bArrScpSendEvent, 4, 4);
                byteBufferWrap2.asIntBuffer();
                int i3 = byteBufferWrap2.getInt();
                if (i3 > 0 && i3 + 8 <= bArrScpSendEvent.length) {
                    a1Var.b = new String(bArrScpSendEvent, 8, i3);
                }
                int i4 = i3 + 8;
                if (i4 < bArrScpSendEvent.length) {
                    int length = (bArrScpSendEvent.length - i3) - 8;
                    byte[] bArr2 = new byte[length];
                    a1Var.c = bArr2;
                    System.arraycopy(bArrScpSendEvent, i4, bArr2, 0, length);
                }
            }
            return a1Var;
        }
        a0.b("sendEvent", str, "invalid result");
        z.a.e("SEC_SDK-scp", "send event protocol[" + str + "], invalid result");
        return null;
    }
}
