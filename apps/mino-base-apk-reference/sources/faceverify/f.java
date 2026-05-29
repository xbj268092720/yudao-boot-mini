package faceverify;

import com.alibaba.fastjson.JSONObject;
import com.alipay.zoloz.toyger.SgomInfoManager;
import com.alipay.zoloz.toyger.blob.FaceDataFrameInfo;
import com.dtf.face.ToygerConfig;
import com.dtf.face.log.RecordConst;
import com.dtf.face.log.RecordService;
import com.dtf.face.network.APICallback;
import com.dtf.face.network.callback.ZimValidateCallback;
import com.dtf.face.network.model.ZimValidateResponse;
import com.dtf.face.network.request.ValidateParams;
import io.rong.imlib.DataBuriedHelper;
import java.util.Map;

/* loaded from: classes2.dex */
public final class f implements APICallback<Map<String, Object>> {
    public final /* synthetic */ ValidateParams a;
    public final /* synthetic */ long b;
    public final /* synthetic */ Map c;

    public f(ValidateParams validateParams, long j, Map map) {
        this.a = validateParams;
        this.b = j;
        this.c = map;
    }

    @Override // com.dtf.face.network.APICallback
    public void onError(String str, String str2, String str3) {
        if (ToygerConfig.getInstance().expiredCheck(this.a.getZimId(), "zimValidate", System.currentTimeMillis() - this.b)) {
            return;
        }
        FaceDataFrameInfo.info_cache = "" + this.a.getZimId() + "." + str + ".";
        SgomInfoManager.updateSgomInfo(294245281, null);
        RecordService.getInstance().recordEvent(4, "faceVerifyValidate", "status", "error", RecordConst.LOG_ERR_CODE, str, RecordConst.LOG_ERR_MSG, str2);
        ZimValidateCallback zimValidateCallback = (ZimValidateCallback) this.c.get("zimValidateCallback");
        if (zimValidateCallback != null) {
            if ("SERVER".equals(str3)) {
                RecordService.getInstance().recordEvent(4, "netVerifyRes", "status", "fail", "msg", "Server Internal onError, code=" + str + " errMsg=" + str2);
                zimValidateCallback.onServerError(str, str2);
            } else {
                RecordService.getInstance().recordEvent(4, "netVerifyRes", "status", "fail", "msg", "Face Compare onError, code=" + str + " errMsg=" + str2);
                zimValidateCallback.onError(str, str2);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:40:? A[RETURN, SYNTHETIC] */
    @Override // com.dtf.face.network.APICallback
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onSuccess(Map<String, Object> map) {
        ZimValidateResponse zimValidateResponse;
        ZimValidateCallback zimValidateCallback;
        Map<String, Object> map2 = map;
        if (ToygerConfig.getInstance().expiredCheck(this.a.getZimId(), "zimValidate", System.currentTimeMillis() - this.b) || map2 == null || map2.size() == 0) {
            return;
        }
        String str = (String) map2.get("data");
        ZimValidateResponse zimValidateResponse2 = new ZimValidateResponse();
        try {
            zimValidateResponse = (ZimValidateResponse) JSONObject.parseObject(str, ZimValidateResponse.class);
            try {
                zimValidateResponse.fixParams();
            } catch (Throwable unused) {
                zimValidateResponse2 = zimValidateResponse;
                zimValidateResponse2.validationRetCode = null;
                zimValidateResponse = zimValidateResponse2;
                FaceDataFrameInfo.info_cache = "" + this.a.getZimId() + "." + zimValidateResponse.productRetCode + "." + zimValidateResponse.validationRetCode;
                SgomInfoManager.updateSgomInfo(294245281, null);
                RecordService.getInstance().recordEvent(1, "faceVerifyValidate", "status", DataBuriedHelper.SUCCESS, "content", str);
                zimValidateCallback = (ZimValidateCallback) this.c.get("zimValidateCallback");
                if (zimValidateCallback != null) {
                }
            }
        } catch (Throwable unused2) {
        }
        FaceDataFrameInfo.info_cache = "" + this.a.getZimId() + "." + zimValidateResponse.productRetCode + "." + zimValidateResponse.validationRetCode;
        SgomInfoManager.updateSgomInfo(294245281, null);
        RecordService.getInstance().recordEvent(1, "faceVerifyValidate", "status", DataBuriedHelper.SUCCESS, "content", str);
        zimValidateCallback = (ZimValidateCallback) this.c.get("zimValidateCallback");
        if (zimValidateCallback != null) {
            return;
        }
        if ("Z5120".equals(zimValidateResponse.retCodeSub)) {
            RecordService.getInstance().recordEvent(2, "netVerifyRes", "status", DataBuriedHelper.SUCCESS, "verify", DataBuriedHelper.SUCCESS);
            zimValidateCallback.onSuccess();
        } else if (String.valueOf(3003).equals(zimValidateResponse.validationRetCode)) {
            JSONObject object = JSONObject.parseObject(zimValidateResponse.extParams);
            zimValidateCallback.onNextVerify(3003, object != null ? object.getString("phoneNo") : null);
        } else {
            RecordService.getInstance().recordEvent(2, "netVerifyRes", "status", DataBuriedHelper.SUCCESS, "verify", "false", "msg", "Face Compare onValidateFail, retCodeSub=" + zimValidateResponse.retCodeSub + " retMessageSub=" + zimValidateResponse.retMessageSub + " srvRes=" + str);
            zimValidateCallback.onValidateFail(zimValidateResponse.retCodeSub, zimValidateResponse.retMessageSub, str);
        }
    }
}
