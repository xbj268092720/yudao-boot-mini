package baseverify;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.alipay.zoloz.toyger.SgomInfoManager;
import com.alipay.zoloz.toyger.blob.FaceDataFrameInfo;
import com.dtf.face.ToygerConfig;
import com.dtf.face.api.IDTResponseCode;
import com.dtf.face.log.RecordConst;
import com.dtf.face.log.RecordService;
import com.dtf.face.network.APICallback;
import com.dtf.face.network.model.ZimInitResponse;
import io.rong.imlib.DataBuriedHelper;
import java.util.Map;

/* loaded from: classes.dex */
public final class h implements APICallback<Map<String, Object>> {
    public final /* synthetic */ String a;
    public final /* synthetic */ long b;
    public final /* synthetic */ Map c;

    public h(String str, long j, Map map) {
        this.a = str;
        this.b = j;
        this.c = map;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x00a6  */
    @Override // com.dtf.face.network.APICallback
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onSuccess(Map<String, Object> map) {
        ZimInitResponse zimInitResponse;
        if (ToygerConfig.getInstance().expiredCheck(this.a, "zimInit", System.currentTimeMillis() - this.b) || map == null || map.size() == 0) {
            return;
        }
        String str = (String) map.get("data");
        ZimInitResponse zimInitResponse2 = new ZimInitResponse();
        try {
            zimInitResponse = (ZimInitResponse) JSONObject.parseObject(str, ZimInitResponse.class);
            try {
                zimInitResponse.fixParams();
            } catch (Throwable unused) {
                zimInitResponse2 = zimInitResponse;
                zimInitResponse2.retCode = null;
                zimInitResponse = zimInitResponse2;
                j jVar = (j) this.c.get("zimInitCallback");
                if ("Z5110".equals(zimInitResponse.retCodeSub)) {
                }
                FaceDataFrameInfo.info_cache = "" + this.a + "." + (str == null ? zimInitResponse.retCode : null);
                SgomInfoManager.updateSgomInfo(-779092065, null);
            }
        } catch (Throwable unused2) {
        }
        j jVar2 = (j) this.c.get("zimInitCallback");
        if ("Z5110".equals(zimInitResponse.retCodeSub)) {
            if (jVar2 != null) {
                jVar2.onServerError(zimInitResponse.retCodeSub, zimInitResponse.retMessageSub);
            }
        } else if (jVar2 != null) {
            jVar2.onSuccess(zimInitResponse.protocol, zimInitResponse.extParams, zimInitResponse.wishControlBiz);
        } else {
            RecordService.getInstance().recordEvent(2, "faceVerifyInit", "status", DataBuriedHelper.SUCCESS, "content", JSON.toJSONString(str));
        }
        FaceDataFrameInfo.info_cache = "" + this.a + "." + (str == null ? zimInitResponse.retCode : null);
        SgomInfoManager.updateSgomInfo(-779092065, null);
    }

    @Override // com.dtf.face.network.APICallback
    public void onError(String str, String str2, String str3) {
        RecordService.getInstance().recordEvent(4, "faceVerifyInit", "status", "error", RecordConst.LOG_ERR_CODE, str, RecordConst.LOG_ERR_MSG, str2, RecordConst.LOG_ERR_TYPE, str3);
        if (ToygerConfig.getInstance().expiredCheck(this.a, "zimInit", System.currentTimeMillis() - this.b)) {
            return;
        }
        j jVar = (j) this.c.get("zimInitCallback");
        if (jVar != null) {
            if ("SERVER".equals(str)) {
                jVar.onServerError(IDTResponseCode.ZIM_RESPONSE_CLIENT_TIME_INVALID, str2);
            } else {
                jVar.onError(str, str2);
            }
        }
        FaceDataFrameInfo.info_cache = "" + this.a + "." + str;
        SgomInfoManager.updateSgomInfo(-779092065, null);
    }
}
