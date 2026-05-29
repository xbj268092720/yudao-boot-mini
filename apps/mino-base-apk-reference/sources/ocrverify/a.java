package ocrverify;

import android.text.TextUtils;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.dtf.face.ToygerConfig;
import com.dtf.face.log.RecordService;
import com.dtf.face.network.APICallback;
import com.dtf.face.network.model.OCRInfo;
import com.dtf.face.network.model.ZimOcrResponse;
import java.util.Map;

/* loaded from: classes3.dex */
public final class a implements APICallback<Map<String, Object>> {
    public final /* synthetic */ String a;
    public final /* synthetic */ long b;
    public final /* synthetic */ Map c;
    public final /* synthetic */ APICallback d;

    public a(String str, long j, Map map, APICallback aPICallback) {
        this.a = str;
        this.b = j;
        this.c = map;
        this.d = aPICallback;
    }

    @Override // com.dtf.face.network.APICallback
    public void onError(String str, String str2, String str3) {
        APICallback aPICallback;
        if (ToygerConfig.getInstance().expiredCheck(this.a, "OcrDevice", System.currentTimeMillis() - this.b) || (aPICallback = this.d) == null) {
            return;
        }
        aPICallback.onError(str, str2, str3);
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:35:? A[RETURN, SYNTHETIC] */
    @Override // com.dtf.face.network.APICallback
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onSuccess(Map<String, Object> map) {
        ZimOcrResponse zimOcrResponse;
        APICallback aPICallback;
        String str;
        Map<String, Object> map2 = map;
        if (ToygerConfig.getInstance().expiredCheck(this.a, "OcrDevice", System.currentTimeMillis() - this.b) || map2 == null || map2.size() == 0) {
            return;
        }
        try {
            zimOcrResponse = (ZimOcrResponse) JSONObject.parseObject((String) map2.get("data"), ZimOcrResponse.class);
            try {
                zimOcrResponse.fixParams();
            } catch (Throwable th) {
                th = th;
                RecordService.getStackTraceString(th);
                zimOcrResponse.retCode = null;
                aPICallback = (APICallback) this.c.get("zimOcrIdentifyCallback");
                if (TextUtils.equals(zimOcrResponse.retCode, "4000")) {
                }
                if (aPICallback == null) {
                }
            }
        } catch (Throwable th2) {
            th = th2;
            zimOcrResponse = null;
        }
        aPICallback = (APICallback) this.c.get("zimOcrIdentifyCallback");
        if (TextUtils.equals(zimOcrResponse.retCode, "4000") || (str = zimOcrResponse.ocrInfo) == null) {
            if (aPICallback == null) {
                aPICallback.onError(zimOcrResponse.retCodeSub, JSON.toJSONString(zimOcrResponse), "SERVER");
            }
        } else {
            OCRInfo oCRInfo = (OCRInfo) JSON.parseObject(str, OCRInfo.class);
            if (aPICallback != null) {
                aPICallback.onSuccess(oCRInfo);
            }
        }
    }
}
