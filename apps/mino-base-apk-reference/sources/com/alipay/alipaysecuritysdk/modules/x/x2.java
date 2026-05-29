package com.alipay.alipaysecuritysdk.modules.x;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import androidx.media3.common.PlaybackException;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.alipay.alipaysecuritysdk.common.config.GlobalConfig;
import com.alipay.alipaysecuritysdk.common.model.DynamicModel;
import com.alipay.blueshield.TrustedTerminalManager;
import com.alipay.edge.face.EdgeException;
import com.alipay.edge.impl.EdgeNativeImplBridge;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: DynamicDetectingController.java */
/* loaded from: classes.dex */
public class x2 implements c0 {
    public static volatile x2 a = null;
    public static volatile int b = 3;
    public volatile ConcurrentMap<String, Long> c;
    public volatile ConcurrentLinkedQueue<DynamicModel> d;
    public volatile ConcurrentMap<String, Boolean> e;
    public volatile AtomicInteger f = new AtomicInteger(0);
    public volatile AtomicBoolean g = new AtomicBoolean(false);

    /* compiled from: DynamicDetectingController.java */
    public class a implements Runnable {
        public final /* synthetic */ String a;

        public a(String str) {
            this.a = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                x2.a(x2.this, this.a);
            } catch (Exception e) {
                z.a.e("djy_dy", e);
                a0.a("-", this.a, "-", 3010, null);
            }
        }
    }

    public x2() {
        int intValue;
        Map<String, ?> mapA;
        this.c = null;
        this.d = null;
        this.e = null;
        this.d = new ConcurrentLinkedQueue<>();
        this.c = new ConcurrentHashMap();
        this.e = new ConcurrentHashMap();
        try {
            Context contextA = b0.b().a();
            if (contextA != null && (mapA = h.a(contextA, "apSecurity_dynamicDetectingController_expire")) != null) {
                for (Map.Entry<String, ?> entry : mapA.entrySet()) {
                    this.c.put(entry.getKey(), (Long) entry.getValue());
                }
            }
            JSONObject globalSwitchJson = GlobalConfig.getGlobalSwitchJson("edge_djy_dynamic_detecting_controller_switch", "{\"open\":\"1\",\"defaultExpire\":\"60\",\"concurrencyNum\":\"3\"}");
            if (globalSwitchJson == null || globalSwitchJson.isEmpty() || !globalSwitchJson.containsKey("concurrencyNum") || (intValue = globalSwitchJson.getIntValue("concurrencyNum")) < 1) {
                return;
            }
            b = intValue;
        } catch (Throwable unused) {
        }
    }

    public static void a(x2 x2Var, String str) {
        int iA;
        DynamicModel dynamicModelRemove;
        x2Var.getClass();
        String cmdString = "-";
        String trace = "-";
        try {
            if (x2Var.d.isEmpty()) {
                dynamicModelRemove = null;
            } else {
                synchronized ("apSecurity_dynamicDetectingController_expire") {
                    try {
                        dynamicModelRemove = x2Var.d.remove();
                    } catch (Throwable unused) {
                        dynamicModelRemove = null;
                    }
                }
            }
        } catch (Exception e) {
            z.a.e("djy_dy", "dynamicDetectingController: " + e);
            iA = PlaybackException.ERROR_CODE_IO_INVALID_HTTP_CONTENT_TYPE;
        }
        if (dynamicModelRemove == null) {
            synchronized ("THREAD_COUNT_LOCK") {
                x2Var.f.decrementAndGet();
                return;
            }
        }
        trace = dynamicModelRemove.getTrace();
        cmdString = dynamicModelRemove.getCmdString();
        if (h.d(trace) || h.d(cmdString)) {
            iA = PlaybackException.ERROR_CODE_IO_NETWORK_CONNECTION_FAILED;
        } else {
            Context context = b0.b().b;
            f0 f0Var = b0.b().g;
            iA = f0Var != null ? f0Var.a(context, dynamicModelRemove) : 0;
            if (iA == 0) {
                long jCurrentTimeMillis = System.currentTimeMillis();
                x2Var.c.put(trace, Long.valueOf(jCurrentTimeMillis));
                SharedPreferences.Editor editorEdit = context.getSharedPreferences("apSecurity_dynamicDetectingController_expire", 0).edit();
                editorEdit.putLong(trace, jCurrentTimeMillis);
                editorEdit.apply();
            }
        }
        a0.a(cmdString, str, trace, iA, null);
        synchronized ("THREAD_COUNT_LOCK") {
            x2Var.f.decrementAndGet();
            x2Var.a(str);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:117:0x0234  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x024d  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x004b A[PHI: r9
  0x004b: PHI (r9v1 boolean) = (r9v0 boolean), (r9v10 boolean), (r9v10 boolean), (r9v10 boolean), (r9v10 boolean) binds: [B:23:0x004a, B:126:0x004b, B:17:0x003a, B:19:0x0040, B:21:0x0046] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0052  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0057  */
    @Override // com.alipay.alipaysecuritysdk.modules.x.c0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void a(String str, String str2, String str3) {
        boolean z;
        boolean z2;
        int i;
        int errorCode;
        String str4;
        int i2;
        JSONArray jSONArray;
        if (h.d(str2) || h.d(str3)) {
            return;
        }
        JSONObject globalSwitchJson = GlobalConfig.getGlobalSwitchJson("edge_djy_dynamic_detecting_controller_switch", "{\"open\":\"1\",\"defaultExpire\":\"60\",\"concurrencyNum\":\"3\"}");
        Map map = null;
        if (globalSwitchJson != null && !globalSwitchJson.isEmpty()) {
            try {
                z = globalSwitchJson.getIntValue(TtmlNode.TEXT_EMPHASIS_MARK_OPEN) == 1;
            } catch (Throwable unused) {
                z = true;
            }
            if (!globalSwitchJson.containsKey("blackList") || (jSONArray = globalSwitchJson.getJSONArray("blackList")) == null) {
                z2 = false;
                if ((z || z2) ? false : true) {
                    ArrayList arrayList = new ArrayList();
                    ArrayList arrayList2 = new ArrayList();
                    try {
                        JSONArray array = JSON.parseArray(str2);
                        if (array == null || array.isEmpty()) {
                            i = 3002;
                        } else {
                            int size = array.size();
                            int i3 = 0;
                            while (i3 < size) {
                                DynamicModel dynamicModelJsonObject2DynamicModel = DynamicModel.jsonObject2DynamicModel((JSONObject) array.get(i3));
                                if (dynamicModelJsonObject2DynamicModel == null) {
                                    a0.a("-", str3, "-", 3005, map);
                                } else {
                                    dynamicModelJsonObject2DynamicModel.setAppName(str);
                                    if (dynamicModelJsonObject2DynamicModel.getCmd() == 11) {
                                        arrayList.add(dynamicModelJsonObject2DynamicModel);
                                    } else {
                                        String trace = dynamicModelJsonObject2DynamicModel.getTrace();
                                        if (h.d(trace)) {
                                            a0.a(dynamicModelJsonObject2DynamicModel.getCmdString(), str3, dynamicModelJsonObject2DynamicModel.getTrace(), 3006, map);
                                        } else {
                                            long jCurrentTimeMillis = System.currentTimeMillis();
                                            if (this.c.containsKey(trace)) {
                                                int expire = dynamicModelJsonObject2DynamicModel.getExpire();
                                                if (expire < 0) {
                                                    expire = globalSwitchJson.getIntValue("defaultExpire");
                                                }
                                                i2 = size;
                                                if (this.c.get(trace).longValue() + (expire * 1000) >= jCurrentTimeMillis) {
                                                    a0.a(dynamicModelJsonObject2DynamicModel.getCmdString(), str3, dynamicModelJsonObject2DynamicModel.getTrace(), 3008, null);
                                                }
                                                i3++;
                                                size = i2;
                                                map = null;
                                            } else {
                                                i2 = size;
                                            }
                                            this.c.put(trace, Long.valueOf(jCurrentTimeMillis));
                                            arrayList2.add(dynamicModelJsonObject2DynamicModel);
                                            i3++;
                                            size = i2;
                                            map = null;
                                        }
                                    }
                                }
                                i2 = size;
                                i3++;
                                size = i2;
                                map = null;
                            }
                            i = 0;
                        }
                    } catch (Exception e) {
                        z.a.e("djy_dy", "dynamicDetectingController unKnow error: " + e);
                        i = 3001;
                    }
                    if (i != 0) {
                        a0.a("-", str3, "dynamicCmdListAnalysisError", i, null);
                    }
                    if (arrayList2.size() >= 1) {
                        r0.a().b.execute(new w2(this, arrayList2, str3));
                    }
                    if (arrayList.size() < 1) {
                        return;
                    }
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        DynamicModel dynamicModel = (DynamicModel) it.next();
                        String trace2 = dynamicModel.getTrace();
                        if (h.d(trace2)) {
                            a0.a(dynamicModel.getCmdString(), str3, dynamicModel.getTrace(), 5001, null);
                        } else {
                            JSONArray jSONArray2 = dynamicModel.operationTypes;
                            if (jSONArray2 == null || jSONArray2.size() == 0) {
                                jSONArray2 = new JSONArray();
                                jSONArray2.add(str3);
                            }
                            JSONArray jSONArray3 = jSONArray2;
                            for (int i4 = 0; i4 < jSONArray3.size(); i4++) {
                                String string = jSONArray3.getString(i4);
                                if (!TextUtils.isEmpty(string)) {
                                    String str5 = trace2 + "_" + string;
                                    if (this.e.containsKey(str5)) {
                                        a0.a(dynamicModel.getCmdString(), str3, str5, 3008, null);
                                    } else {
                                        JSONArray jSONArray4 = new JSONArray();
                                        dynamicModel.operationTypes = jSONArray4;
                                        jSONArray4.add(string);
                                        Context context = b0.b().b;
                                        if (context == null) {
                                            a0.a(dynamicModel.getCmdString(), str3, str5, 3011, null);
                                        } else {
                                            try {
                                                if (TrustedTerminalManager.getInstance(context, TrustedTerminalManager.getInitedAuthoCode()) != null) {
                                                    try {
                                                        str4 = (String) EdgeNativeImplBridge.scpInvokeEvent(-154031326, JSON.toJSONString(dynamicModel));
                                                    } catch (EdgeException e2) {
                                                        e = e2;
                                                        errorCode = e.getErrorCode();
                                                        str4 = null;
                                                        if (!h.d(str4)) {
                                                            HashMap map2 = new HashMap();
                                                            map2.put("scpError", String.valueOf(errorCode));
                                                            a0.a(dynamicModel.getCmdString(), str3, str5, PlaybackException.ERROR_CODE_AUDIO_TRACK_WRITE_FAILED, map2);
                                                        }
                                                    } catch (Throwable th) {
                                                        th = th;
                                                        z.a.e("djy_dy", "djy scpInvoke" + th);
                                                        errorCode = 3010;
                                                        str4 = null;
                                                        if (!h.d(str4)) {
                                                        }
                                                    }
                                                } else {
                                                    str4 = null;
                                                }
                                                errorCode = 0;
                                            } catch (EdgeException e3) {
                                                e = e3;
                                            } catch (Throwable th2) {
                                                th = th2;
                                            }
                                            if (!h.d(str4) && "0".equals(str4)) {
                                                this.e.put(str5, Boolean.TRUE);
                                                a0.a(dynamicModel.getCmdString(), str3, str5, 0, null);
                                            } else {
                                                HashMap map22 = new HashMap();
                                                map22.put("scpError", String.valueOf(errorCode));
                                                a0.a(dynamicModel.getCmdString(), str3, str5, PlaybackException.ERROR_CODE_AUDIO_TRACK_WRITE_FAILED, map22);
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                    return;
                }
            } else {
                if (jSONArray.contains(str3)) {
                    z2 = true;
                }
                if (z) {
                    if ((z || z2) ? false : true) {
                    }
                }
            }
        }
        a0.a("-", str3, "-", 3009, null);
    }

    public final boolean a(DynamicModel dynamicModel) {
        boolean z = false;
        if (this.d.size() >= 99) {
            return false;
        }
        synchronized ("apSecurity_dynamicDetectingController_expire") {
            if (this.d.size() < 99 && this.d.add(dynamicModel)) {
                z = true;
            }
        }
        return z;
    }

    public final void a(String str) {
        boolean z;
        if (this.f.get() < b) {
            synchronized ("THREAD_COUNT_LOCK") {
                if (this.f.get() < b) {
                    this.f.incrementAndGet();
                    z = true;
                } else {
                    z = false;
                }
            }
        } else {
            z = false;
        }
        if (z) {
            r0 r0VarA = r0.a();
            r0VarA.b.execute(new a(str));
        }
    }

    @Override // com.alipay.alipaysecuritysdk.modules.x.c0
    public void a() {
        if (this.g.get()) {
            return;
        }
        this.g.set(true);
    }
}
