package baseverify;

import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.alipay.zoloz.toyger.SgomInfoManager;
import com.dtf.face.ToygerConfig;
import com.dtf.face.log.RecordService;
import com.dtf.face.network.APICallback;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* loaded from: classes.dex */
public class d {
    public static Map<String, Object> a(String str, String str2, j jVar) {
        HashMap map = new HashMap();
        String strUpdateSgomInfo = SgomInfoManager.updateSgomInfo(1321598775, null);
        if (!TextUtils.isEmpty(strUpdateSgomInfo)) {
            try {
                JSONObject object = JSON.parseObject(str2);
                object.put("zconfigId", (Object) strUpdateSgomInfo);
                str2 = object.toJSONString();
            } catch (Exception unused) {
            }
        }
        map.put("zimId", str);
        map.put("metaInfo", str2);
        map.put("zimInitCallback", jVar);
        map.put("callback", new h(str, System.currentTimeMillis(), map));
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("zimId", (Object) str);
        jSONObject.put("metaInfo", (Object) str2);
        map.put("data", jSONObject.toJSONString());
        return map;
    }

    public static boolean b(Context context, Map<String, Object> map) throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        RecordService.getInstance().recordEvent(2, "startNFCAuthentication", new String[0]);
        try {
            Context startContext = ToygerConfig.getInstance().getStartContext();
            if (startContext != null && (startContext instanceof Activity)) {
                context = startContext;
            }
            Method declaredMethod = Class.forName("com.dtf.face.nfc.verify.DTFNfcFacade").getDeclaredMethod("startNfc", Context.class, Map.class);
            declaredMethod.setAccessible(true);
            declaredMethod.invoke(null, context, map);
            return true;
        } catch (Exception e) {
            RecordService.getInstance().recordEvent(4, "nfcError", "status", RecordService.getStackTraceString(e));
            return false;
        }
    }

    public static boolean a(Context context, Map<String, Object> map) {
        try {
            Context startContext = ToygerConfig.getInstance().getStartContext();
            if (startContext != null && (startContext instanceof Activity)) {
                context = startContext;
            }
            Method declaredMethod = Class.forName("com.dtf.face.verify.DTFaceFacade").getDeclaredMethod("startFace", Context.class, Map.class);
            declaredMethod.setAccessible(true);
            declaredMethod.invoke(null, context, map);
            return true;
        } catch (Throwable th) {
            RecordService.getInstance().recordEvent(4, "FacError", "status", RecordService.getStackTraceString(th));
            return false;
        }
    }

    public static Map<String, Object> a(List<String> list, String str, APICallback<String> aPICallback) {
        HashMap map = new HashMap();
        map.put("logs", list);
        map.put("data", JSONObject.toJSONString(list));
        map.put("logFileName", str);
        map.put("logCallback", aPICallback);
        map.put("callback", new i(map, str));
        return map;
    }
}
