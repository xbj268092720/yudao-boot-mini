package com.alipay.alipaysecuritysdk.modules.x;

import android.content.Context;
import androidx.core.app.NotificationCompat;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.alipay.alipaysecuritysdk.api.service.model.DeviceRpcRequest;
import com.alipay.alipaysecuritysdk.api.service.model.DeviceRpcResponse;
import com.alipay.alipaysecuritysdk.common.config.Constant;
import com.alipay.alipaysecuritysdk.common.config.GlobalConfig;
import com.alipay.alipaysecuritysdk.common.model.DynamicModel;
import com.alipay.alipaysecuritysdk.face.APSecFlow;
import com.alipay.blueshield.IDeviceColorModule;
import java.util.HashMap;
import java.util.Map;

/* compiled from: DynamicManager.java */
/* loaded from: classes.dex */
public class u0 implements f0 {
    public static volatile u0 a;

    /* compiled from: DynamicManager.java */
    public class a implements Runnable {
        public final /* synthetic */ int a;

        public a(int i) {
            this.a = i;
        }

        @Override // java.lang.Runnable
        public void run() throws InterruptedException {
            try {
                for (int i = this.a; i > 0; i -= 50) {
                    Thread.sleep(50L);
                }
                DynamicModel dynamicModel = new DynamicModel();
                dynamicModel.dynamicCmd = String.valueOf(2);
                u0.a(u0.this, dynamicModel);
            } catch (Exception e) {
                z.a.e("SEC_SDK-dynamic", e);
            }
        }
    }

    public static Map a(u0 u0Var, DynamicModel dynamicModel) {
        JSONObject jSONObject;
        u0Var.getClass();
        if (!dynamicModel.isDynamicCheck()) {
            return null;
        }
        String jSONString = JSON.toJSONString(dynamicModel);
        if (h.d(jSONString)) {
            return null;
        }
        HashMap map = new HashMap();
        try {
            double dCurrentTimeMillis = System.currentTimeMillis();
            int i = -1;
            a1 a1VarA = z0.a("3ffc6479504fce3c", jSONString, null, -1);
            double dCurrentTimeMillis2 = System.currentTimeMillis();
            if (a1VarA != null) {
                int i2 = a1VarA.a;
                if (i2 != 0) {
                    i = i2;
                } else if (!h.d(a1VarA.b) && (jSONObject = (JSONObject) JSON.parse(a1VarA.b)) != null) {
                    String string = jSONObject.getString("ret");
                    if (string != null) {
                        map.put(DynamicModel.KEY_DYNAMIC_DATA, string);
                    }
                    String string2 = jSONObject.getString("ext");
                    if (string2 != null) {
                        map.put(DynamicModel.KEY_DYNAMIC_CONFIG, string2);
                    }
                    int intValue = jSONObject.getIntValue(NotificationCompat.CATEGORY_ERROR);
                    i = ((h.d(string) || h.d(string2)) && intValue == 0) ? -2 : intValue;
                }
            }
            String strB = h.b(dynamicModel.dynamicCmd);
            String strB2 = h.b(dynamicModel.dynamicTrace);
            String strValueOf = String.valueOf(dCurrentTimeMillis2 - dCurrentTimeMillis);
            String strValueOf2 = String.valueOf(i);
            HashMap map2 = new HashMap();
            map2.put("cost", strValueOf);
            map2.put("error", strValueOf2);
            String str = "dynamicCheckLocal: " + strB + " " + strB2 + " " + strValueOf + " " + strValueOf2;
            a0.b("Local", strB, strB2, map2);
        } catch (Exception e) {
            z.a.e("SEC_SDK-dynamic", e);
            a0.b(x.UC_DYNAMIC_ERROR, "native", e.getMessage());
        }
        return map;
    }

    @Override // com.alipay.alipaysecuritysdk.modules.x.f0
    public String b(String str, String str2) {
        if (h.d(str2)) {
            return null;
        }
        DynamicModel dynamicModel = (DynamicModel) JSON.parseObject(str2, DynamicModel.class);
        if (!Constant.SDK_OS.equals(dynamicModel.getOs().toLowerCase())) {
            return null;
        }
        String str3 = "dynamicModel: " + JSON.toJSONString(dynamicModel);
        if (b(1 << dynamicModel.getCmd())) {
            return null;
        }
        return a(dynamicModel);
    }

    public final boolean c(int i) {
        String globalSwitch = GlobalConfig.getGlobalSwitch("TDynamicDetectSwitchV3");
        boolean z = false;
        int iA = h.a(globalSwitch, 0);
        if (iA != 0 && (iA & i) == i) {
            z = true;
        }
        String str = "check switch open:" + z + ", flag:" + i + ", switch:" + globalSwitch + ", switch(int):" + iA;
        return z;
    }

    public final boolean b(int i) {
        String globalSwitch = GlobalConfig.getGlobalSwitch("TDynamicDetectSwitch");
        boolean z = false;
        int iA = h.a(globalSwitch, 0);
        if (iA != 0 && (iA & i) == i) {
            z = true;
        }
        String str = "check switch close:" + z + ", flag:" + i + ", switch:" + globalSwitch + ", switch(int):" + iA;
        return z;
    }

    public static u0 a() {
        if (a == null) {
            synchronized (u0.class) {
                if (a == null) {
                    a = new u0();
                    b0.b().g = a;
                    b1.a().b();
                }
            }
        }
        return a;
    }

    @Override // com.alipay.alipaysecuritysdk.modules.x.f0
    public void a(String str, String str2) {
        r0 r0VarA = r0.a();
        r0VarA.b.execute(new s0(this, str, str2, null));
    }

    public final String a(Context context, String str, DynamicModel dynamicModel, String str2) throws Exception {
        if (h.d(str2)) {
            return null;
        }
        int i = dynamicModel.getSwitch();
        int interval = dynamicModel.getInterval();
        String str3 = "dynamicSwi:" + i + ",interval:" + interval;
        while (interval > 0) {
            Thread.sleep(50L);
            interval -= 50;
        }
        dynamicModel.dynamicData = str2;
        String str4 = "dynamicData: " + (str2.length() > 1000 ? str2.substring(0, 1000) : str2);
        HashMap map = new HashMap();
        map.put(APSecFlow.KEY_APP_NAME, str);
        map.put(DynamicModel.KEY_DYNAMIC_TRACE, dynamicModel.dynamicTrace);
        map.put(DynamicModel.KEY_DYNAMIC_NUM, dynamicModel.dynamicNum);
        map.put(DynamicModel.KEY_DYNAMIC_DATA, str2);
        DeviceRpcRequest deviceRpcRequest = new DeviceRpcRequest();
        deviceRpcRequest.setOs(Constant.SDK_OS);
        deviceRpcRequest.setToken(b0.b().f.getLocalToken((String) map.get(APSecFlow.KEY_APP_NAME)));
        HashMap map2 = new HashMap(2);
        map2.put(DynamicModel.KEY_DYNAMIC_TRACE, map.get(DynamicModel.KEY_DYNAMIC_TRACE));
        map2.put(DynamicModel.KEY_DYNAMIC_NUM, map.get(DynamicModel.KEY_DYNAMIC_NUM));
        deviceRpcRequest.setBizMap(map2);
        HashMap map3 = new HashMap();
        map3.put(DynamicModel.KEY_DYNAMIC_DATA, map.get(DynamicModel.KEY_DYNAMIC_DATA));
        deviceRpcRequest.setDataMap(map3);
        h.a(deviceRpcRequest);
        DeviceRpcResponse deviceRpcResponseA = h.a(context, str, deviceRpcRequest);
        b0.b().h.updateColorLabel(IDeviceColorModule.UPDATE_LABEL_SCENE_DYNAMIC, deviceRpcResponseA.getResultDataToJson());
        if (deviceRpcResponseA.getResultData() != null) {
            return deviceRpcResponseA.getResultDataToJson();
        }
        return null;
    }

    public final String a(DynamicModel dynamicModel) {
        JSONObject jSONObject;
        String string = null;
        if (!dynamicModel.isDynamicCheck()) {
            return null;
        }
        String jSONString = JSON.toJSONString(dynamicModel);
        if (h.d(jSONString)) {
            return null;
        }
        try {
            double dCurrentTimeMillis = System.currentTimeMillis();
            int intValue = -1;
            a1 a1VarA = z0.a("dc126087feb91952", jSONString, null, -1);
            double dCurrentTimeMillis2 = System.currentTimeMillis();
            if (a1VarA != null) {
                int i = a1VarA.a;
                if (i != 0) {
                    intValue = i;
                } else if (!h.d(a1VarA.b) && (jSONObject = (JSONObject) JSON.parse(a1VarA.b)) != null) {
                    string = jSONObject.getString("ret");
                    intValue = jSONObject.getIntValue(NotificationCompat.CATEGORY_ERROR);
                    if (h.d(string) && intValue == 0) {
                        intValue = -2;
                    }
                }
            }
            String strB = h.b(dynamicModel.dynamicCmd);
            String strB2 = h.b(dynamicModel.dynamicTrace);
            String strValueOf = String.valueOf(dCurrentTimeMillis2 - dCurrentTimeMillis);
            String strValueOf2 = String.valueOf(intValue);
            HashMap map = new HashMap();
            map.put("cost", strValueOf);
            map.put("error", strValueOf2);
            String str = "dynamicCheck: " + strB + " " + strB2 + " " + strValueOf + " " + strValueOf2;
            String str2 = "dynamicCheck result : " + string;
            a0.b("Online", strB, strB2, map);
        } catch (Exception e) {
            z.a.e("SEC_SDK-dynamic", e);
            a0.b(x.UC_DYNAMIC_ERROR, "native", e.getMessage());
        }
        return string;
    }

    @Override // com.alipay.alipaysecuritysdk.modules.x.f0
    public void a(int i) {
        if (c(4)) {
            r0 r0VarA = r0.a();
            r0VarA.b.execute(new a(i));
        }
    }

    @Override // com.alipay.alipaysecuritysdk.modules.x.f0
    public String a(Context context, String str, String str2, String str3, String str4) {
        try {
            DynamicModel dynamicModel = new DynamicModel();
            dynamicModel.dynamicCmd = String.valueOf(str4);
            dynamicModel.dynamicNum = String.valueOf(str3);
            dynamicModel.dynamicTrace = str2;
            return a(context, "", dynamicModel, str);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    @Override // com.alipay.alipaysecuritysdk.modules.x.f0
    public int a(Context context, DynamicModel dynamicModel) {
        c0 c0Var;
        if (context == null) {
            return 1001;
        }
        try {
            if (!Constant.SDK_OS.equals(dynamicModel.getOs().toLowerCase())) {
                return 1002;
            }
            String str = "processDJY dynamicModel: " + JSON.toJSONString(dynamicModel);
            String strA = a(dynamicModel);
            if (strA == null) {
                return 1003;
            }
            if (dynamicModel.getCmd() == 10 && (c0Var = b0.b().j) != null) {
                c0Var.a();
            }
            try {
                String strA2 = a(context, dynamicModel.getAppName(), dynamicModel, strA);
                if (strA2 == null) {
                    return 0;
                }
                String str2 = "resultJson: " + strA2;
                r0.a().b.execute(new t0(this, strA2, null, context, dynamicModel.getAppName()));
                return 0;
            } catch (Exception e) {
                z.a.e("SEC_SDK-dynamic", e);
                return 1004;
            }
        } catch (Exception e2) {
            z.a.e("SEC_SDK-dynamic", e2);
            return 1005;
        }
    }
}
