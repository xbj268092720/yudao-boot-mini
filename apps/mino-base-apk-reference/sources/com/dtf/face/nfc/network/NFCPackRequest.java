package com.dtf.face.nfc.network;

import android.os.Build;
import android.util.Log;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.alipay.alipaysecuritysdk.common.config.Constant;
import com.dtf.face.ToygerConst;
import com.dtf.face.config.ProtocolContent;
import com.dtf.face.log.RecordConst;
import com.dtf.face.log.RecordService;
import com.dtf.face.network.APICallback;
import com.dtf.face.network.callback.ZimValidateCallback;
import com.dtf.face.network.model.BisBehavCommon;
import com.dtf.face.network.model.BisBehavLog;
import com.dtf.face.network.model.BisBehavToken;
import com.dtf.face.network.model.BisClientInfo;
import com.dtf.face.network.model.Blob;
import com.dtf.face.network.model.BlobElem;
import com.dtf.face.network.model.Meta;
import com.dtf.face.network.model.RuntimeInfo;
import com.dtf.face.network.model.ValidateContent;
import com.dtf.face.network.model.ValidateData;
import com.dtf.face.network.model.ZimValidateResponse;
import com.dtf.face.network.request.ValidateParams;
import com.dtf.face.utils.MiscUtil;
import faceverify.g0;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes.dex */
public class NFCPackRequest {
    public static Map<String, Object> packageNfcVerify(ValidateParams validateParams, final ZimValidateCallback zimValidateCallback) {
        HashMap map = new HashMap();
        map.put("validateParams", validateParams);
        if (zimValidateCallback != null) {
            map.put("zimValidateCallback", zimValidateCallback);
        }
        map.put("callback", new APICallback<Map<String, Object>>() { // from class: com.dtf.face.nfc.network.NFCPackRequest.1
            /* JADX WARN: Removed duplicated region for block: B:17:0x0043 A[RETURN] */
            /* JADX WARN: Removed duplicated region for block: B:18:0x0044  */
            @Override // com.dtf.face.network.APICallback
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public void onSuccess(Map<String, Object> data) {
                ZimValidateResponse zimValidateResponse;
                Throwable th;
                if (data == null || data.size() == 0) {
                    return;
                }
                String str = (String) data.get("data");
                ZimValidateResponse zimValidateResponse2 = new ZimValidateResponse();
                try {
                    zimValidateResponse = (ZimValidateResponse) JSONObject.parseObject(str, ZimValidateResponse.class);
                    try {
                        zimValidateResponse.fixParams();
                    } catch (Throwable th2) {
                        th = th2;
                        RecordService.getInstance().recordEvent(4, "NfcResponseException", RecordService.getStackTraceString(th));
                        zimValidateResponse.validationRetCode = null;
                        if (zimValidateCallback != null) {
                        }
                    }
                } catch (Throwable th3) {
                    zimValidateResponse = zimValidateResponse2;
                    th = th3;
                }
                if (zimValidateCallback != null) {
                    return;
                }
                Log.i("VerifyFlow", JSON.toJSONString(zimValidateResponse));
                if ("Z5120".equals(zimValidateResponse.retCodeSub)) {
                    zimValidateCallback.onSuccess();
                } else {
                    zimValidateCallback.onValidateFail(zimValidateResponse.retCodeSub, zimValidateResponse.retMessageSub, str);
                }
            }

            @Override // com.dtf.face.network.APICallback
            public void onError(String errCode, String errMsg, String errType) {
                RecordService.getInstance().recordEvent(2, "faceVerifyValidate", "status", "error", RecordConst.LOG_ERR_CODE, errCode, RecordConst.LOG_ERR_MSG, errMsg);
                if (zimValidateCallback != null) {
                    if ("SERVER".equals(errType)) {
                        zimValidateCallback.onServerError(errCode, errMsg);
                    } else {
                        zimValidateCallback.onError(errCode, errMsg);
                    }
                }
            }
        });
        return map;
    }

    public static void packageValidate(Map<String, Object> params) {
        ValidateParams validateParams = (ValidateParams) params.get("validateParams");
        validateParams.setData(buildVerifyParams(validateParams));
        params.put("data", validateParams.getData());
    }

    protected static String buildVerifyParams(final ValidateParams validateParams) {
        String strBuildNfcValidateParams = buildNfcValidateParams(validateParams);
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("zimId", (Object) validateParams.getZimId());
        jSONObject.put("zimData", (Object) strBuildNfcValidateParams);
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("meta_info", (Object) validateParams.getMetaInfo());
        jSONObject.put("externParam", (Object) jSONObject2);
        return jSONObject.toJSONString();
    }

    public static String buildNfcValidateParams(final ValidateParams validateParams) {
        Blob blob = new Blob();
        BlobElem blobElem = new BlobElem();
        blobElem.subType = g0.SUB_TYPE_PANO;
        blobElem.idx = 0;
        blobElem.version = "1.0";
        blobElem.type = g0.BLOB_ELEM_TYPE_FACE;
        blob.blobElem = new BlobElem[1];
        blob.blobElem[0] = blobElem;
        blob.blobVersion = "";
        Meta meta = new Meta();
        meta.serialize = 1;
        meta.type = g0.META_TYPE_FACE;
        meta.collectInfo = new HashMap();
        try {
            String uploadFaceImageMd5 = validateParams.getUploadFaceImageMd5();
            RuntimeInfo runtimeInfo = new RuntimeInfo();
            runtimeInfo.hash = uploadFaceImageMd5;
            runtimeInfo.algVerison = "";
            meta.collectInfo.put("nfcInfo", validateParams.getNfcInfo());
        } catch (Exception unused) {
        }
        ValidateData validateData = new ValidateData();
        validateData.blob = blob;
        validateData.meta = meta;
        ValidateContent validateContent = new ValidateContent();
        validateContent.content = JSON.toJSONString(validateData);
        BisBehavLog bisBehavLog = new BisBehavLog();
        BisClientInfo bisClientInfo = new BisClientInfo();
        bisClientInfo.setClientVer(ToygerConst.TOYGER_SDK_VERSION);
        bisClientInfo.setModel(Build.MODEL);
        bisClientInfo.setOs(Constant.SDK_OS);
        bisClientInfo.setOsVer(Build.VERSION.RELEASE);
        ProtocolContent protocolContent = validateParams.getProtocolContent();
        BisBehavToken bisBehavToken = new BisBehavToken();
        if (protocolContent != null) {
            bisBehavToken.setToken(protocolContent.token);
            bisBehavToken.setSampleMode(protocolContent.sampleMode);
            bisBehavToken.setType(protocolContent.type);
        }
        BisBehavCommon bisBehavCommon = new BisBehavCommon();
        bisBehavCommon.setInvtp("normal");
        bisBehavCommon.setTm("");
        bisBehavCommon.setRetry(String.valueOf(validateParams.getRetry()));
        ArrayList arrayList = new ArrayList();
        bisBehavLog.setBehavCommon(bisBehavCommon);
        bisBehavLog.setBehavTask(arrayList);
        bisBehavLog.setBehavToken(bisBehavToken);
        bisBehavLog.setClientInfo(bisClientInfo);
        validateContent.behavLog = MiscUtil.base64Encode(JSON.toJSONString(bisBehavLog));
        validateContent.contentSig = "";
        validateContent.behavLogSig = "";
        validateContent.bisToken = "";
        if (protocolContent != null) {
            validateContent.bisToken = protocolContent.token;
        }
        return JSON.toJSONString(validateContent);
    }
}
