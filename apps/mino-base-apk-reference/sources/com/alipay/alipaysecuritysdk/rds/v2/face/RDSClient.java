package com.alipay.alipaysecuritysdk.rds.v2.face;

import android.content.Context;
import com.alipay.alipaysecuritysdk.apdid.manager.ApdidManager;
import com.alipay.alipaysecuritysdk.common.crypto.bridge.JNIBridge;
import com.alipay.alipaysecuritysdk.common.model.TokenResult;
import com.alipay.alipaysecuritysdk.modules.x.w0;
import com.alipay.alipaysecuritysdk.modules.x.z;
import com.alipay.alipaysecuritysdk.rds.constant.DictionaryKeys;
import com.alipay.alipaysecuritysdk.rds.v2.model.DevNodeModel;
import com.alipay.alipaysecuritysdk.rds.v2.model.EnvNodeModel;
import com.alipay.alipaysecuritysdk.rds.v2.model.LocNodeModel;
import com.alipay.alipaysecuritysdk.rds.v2.model.SdkNodeModel;
import com.alipay.alipaysecuritysdk.rds.v2.model.SensorNodeModel;
import com.alipay.alipaysecuritysdk.rds.v2.model.UaNodeModel;
import com.alipay.alipaysecuritysdk.rds.v2.model.UsrNodeModel;
import com.dtf.face.config.IConstValues;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class RDSClient {
    private static final String RDS_VERSION = "1";
    private static final String RDS_ZIP_VERSION = "2";
    private static Context context = null;
    private static boolean debug = false;
    private w0 manager;

    public static synchronized void enableLog() {
        debug = true;
    }

    public static Context getContext() {
        return context;
    }

    public static void init(Context context2) {
        if (context2 == null) {
            return;
        }
        isDebug();
    }

    public static boolean isDebug() {
        return debug;
    }

    public static void setContext(Context context2) {
        context = context2;
    }

    public synchronized void onControlClick(String str, String str2) {
        w0 w0Var = this.manager;
        if (w0Var != null) {
            w0Var.f.onControlClick(str, str2);
        } else {
            z.a.e("SEC_SDK-rds", "onControlClick manager is null");
        }
    }

    public synchronized void onGetFocus(String str, String str2) {
        w0 w0Var = this.manager;
        if (w0Var != null) {
            w0Var.f.onFocusChange(str, str2, true);
        } else {
            z.a.e("SEC_SDK-rds", "onGetFocus manager is null");
        }
    }

    public synchronized void onKeyDown(String str, String str2, String str3) {
        w0 w0Var = this.manager;
        if (w0Var != null) {
            w0Var.f.onKeyDown(str, str2, str3);
        } else {
            z.a.e("SEC_SDK-rds", "onKeyDown manager is null");
        }
    }

    public synchronized void onLostFocus(String str, String str2) {
        w0 w0Var = this.manager;
        if (w0Var != null) {
            w0Var.f.onFocusChange(str, str2, false);
        } else {
            z.a.e("SEC_SDK-rds", "onLostFocus manager is null");
        }
    }

    public synchronized boolean onPage(Context context2, Map<String, String> map, boolean z) {
        String str;
        TokenResult tokenResult;
        if (context2 == null) {
            return false;
        }
        setContext(context2);
        String str2 = "";
        try {
            tokenResult = ApdidManager.getInstance().getTokenResult("");
        } catch (Throwable th) {
            z.a.e("SEC_SDK-rds", th);
        }
        if (tokenResult != null) {
            str2 = tokenResult.apdid;
            str = tokenResult.apdidToken;
        } else {
            str = "";
        }
        String str3 = str2;
        String str4 = map.get(DictionaryKeys.V2_UMID);
        String str5 = map.get("utdid");
        String str6 = map.get("tid");
        String str7 = map.get(DictionaryKeys.V2_APPVER);
        String str8 = map.get(DictionaryKeys.V2_USER);
        String str9 = map.get(DictionaryKeys.V2_APPNAME);
        String str10 = map.get("appkey");
        String str11 = map.get(DictionaryKeys.V2_PACKAGENAME);
        String str12 = map.get(DictionaryKeys.V2_PAGENAME);
        String str13 = map.get(DictionaryKeys.V2_REFPAGENAME);
        w0 w0Var = new w0(context2, str3, str4, str5, str6, str, str7, str8, str9, str10, str11, z);
        this.manager = w0Var;
        w0Var.f.onPage(str12, str13);
        return true;
    }

    public synchronized String onPageEnd(Context context2, String str) {
        return onPageEndAndZip(context2, str, false);
    }

    public synchronized String onPageEndAndZip(Context context2, String str) {
        return onPageEndAndZip(context2, str, true);
    }

    public synchronized void onTouchScreen(String str, String str2, double d, double d2) {
        w0 w0Var = this.manager;
        if (w0Var != null) {
            w0Var.f.onTouchScreen(str, str2, d, d2);
        } else {
            z.a.e("SEC_SDK-rds", "onTouchScreen manager is null");
        }
    }

    private String onPageEndAndZip(Context context2, String str, boolean z) throws JSONException {
        String str2;
        w0 w0Var = this.manager;
        if (w0Var == null) {
            z.a.e("SEC_SDK-rds", "onPageEndAndZip manager is null");
            return null;
        }
        w0Var.g.updateUser(str);
        this.manager.f.onPageEnd();
        if (getContext() == null) {
            return null;
        }
        w0 w0Var2 = this.manager;
        DevNodeModel devNodeModel = w0Var2.a;
        LocNodeModel locNodeModel = w0Var2.c;
        EnvNodeModel envNodeModel = w0Var2.b;
        UsrNodeModel usrNodeModel = w0Var2.g;
        SensorNodeModel sensorNodeModel = w0Var2.e;
        UaNodeModel uaNodeModel = w0Var2.f;
        SdkNodeModel sdkNodeModel = w0Var2.d;
        devNodeModel.injectNodes(sensorNodeModel);
        usrNodeModel.injectNodes(uaNodeModel);
        sdkNodeModel.injectNodes(devNodeModel, locNodeModel, envNodeModel, usrNodeModel);
        String string = sdkNodeModel.buildJsonNode().toString();
        String str3 = z ? "2" : "1";
        try {
            String str4 = "data:" + string;
            str2 = new String(JNIBridge.zipAndEncryptData(getContext(), string), "UTF-8");
        } catch (Throwable th) {
            z.a.e("SEC_SDK-rds", th);
            str2 = "";
        }
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(IConstValues.VERSION, str3);
            jSONObject.put("data", str2);
            jSONObject.toString();
            return jSONObject.toString();
        } catch (JSONException e) {
            z.a.e("SEC_SDK-rds", e);
            return "";
        }
    }

    public synchronized void onLostFocus(String str, String str2, boolean z) {
        w0 w0Var = this.manager;
        if (w0Var != null) {
            w0Var.f.onFocusChange(str, str2, z);
        } else {
            z.a.e("SEC_SDK-rds", "onLostFocus manager is null");
        }
    }
}
