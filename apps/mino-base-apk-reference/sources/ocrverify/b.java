package ocrverify;

import com.alibaba.fastjson.JSONObject;
import com.dtf.face.network.APICallback;
import com.dtf.face.network.BizRequestProxy;
import com.dtf.face.network.model.OCRInfo;
import faceverify.g0;
import java.util.HashMap;

/* loaded from: classes3.dex */
public class b {
    public static void a(String str, String str2, boolean z, String str3, String str4, APICallback<OCRInfo> aPICallback) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        HashMap map = new HashMap();
        map.put("zimId", str);
        map.put("ossFileName", str2);
        map.put("isFront", Boolean.valueOf(z));
        map.put("ocrBitmap64", str3);
        map.put("zimOcrIdentifyCallback", aPICallback);
        map.put("callback", new a(str, jCurrentTimeMillis, map, aPICallback));
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("dataContext", (Object) str3);
        jSONObject.put("dataType", (Object) "BASE64_JPG");
        jSONObject.put("zimId", (Object) str);
        jSONObject.put("side", (Object) (z ? g0.BLOB_ELEM_TYPE_FACE : com.alipay.sdk.m.c0.d.v));
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("source", (Object) str4);
        jSONObject.put("externParam", (Object) jSONObject2.toJSONString());
        map.put("data", jSONObject.toJSONString());
        BizRequestProxy.getInstance().zimOCRIdentify(map, (APICallback) map.get("callback"));
    }
}
