package com.dtf.face.network;

import android.content.Context;
import android.text.TextUtils;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.alipay.face.network.PopNetHelper;
import com.alipay.zoloz.toyger.SgomInfoManager;
import com.alipay.zoloz.toyger.blob.FaceDataFrameInfo;
import com.dtf.face.ToygerConfig;
import com.dtf.face.ToygerConst;
import com.dtf.face.api.IDTResponseCode;
import com.dtf.face.config.AndroidClientConfig;
import com.dtf.face.config.OSSConfig;
import com.dtf.face.config.WishConfig;
import com.dtf.face.log.RecordConst;
import com.dtf.face.log.RecordService;
import com.dtf.face.network.callback.ZimValidateCallback;
import com.dtf.face.network.model.NetworkEnv;
import com.dtf.face.network.model.OCRInfo;
import com.dtf.face.network.model.ZimInitRes;
import com.dtf.face.network.model.ZimOcrIdentifyRes;
import com.dtf.face.network.model.ZimValidateRes;
import com.dtf.face.network.request.ValidateParams;
import com.dtf.face.network.upload.FileUploadManager;
import com.dtf.face.security.SecurityExt;
import com.dtf.face.utils.LogUtils;
import com.dtf.face.utils.MiscUtil;
import com.dtf.face.utils.OSSUploadUtils;
import facadeverify.a;
import io.rong.imlib.DataBuriedHelper;
import io.rong.rtslog.RtsLogConst;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* loaded from: classes.dex */
public class NetworkPresenter implements IDTNetWokProxy {
    private NetworkEnv networkEnv = new NetworkEnv();

    @Override // com.dtf.face.network.IDTNetWokProxy
    public boolean checkSMSCode(Map<String, Object> map, APICallback<Map<String, Object>> aPICallback) {
        if (aPICallback == null) {
            return true;
        }
        aPICallback.onSuccess(null);
        return true;
    }

    @Override // com.dtf.face.network.IDTNetWokProxy
    public void initNetwork(Context context, Map<String, Object> map) {
        Object obj;
        if (map == null || (obj = map.get("networkEnv")) == null || !(obj instanceof NetworkEnv)) {
            return;
        }
        this.networkEnv = (NetworkEnv) obj;
    }

    @Override // com.dtf.face.network.IDTNetWokProxy
    public boolean requestSMSVerifyCode(Map<String, Object> map, APICallback<Map<String, Object>> aPICallback) {
        if (aPICallback == null) {
            return true;
        }
        aPICallback.onSuccess(null);
        return true;
    }

    @Override // com.dtf.face.network.IDTNetWokProxy
    public boolean zimFileUpload(Map<String, Object> map, APICallback<Map<String, Object>> aPICallback) {
        if (map == null || !map.containsKey("ossConfig")) {
            if (aPICallback != null) {
                aPICallback.onError(null, "NULL", null);
            }
            return false;
        }
        Object obj = map.get("ossConfig");
        if (!(obj instanceof OSSConfig)) {
            if (aPICallback != null) {
                aPICallback.onError(null, "NULL", null);
            }
            return false;
        }
        OSSConfig oSSConfig = (OSSConfig) obj;
        OSSUploadUtils.OssInteralCB ossInteralCBOssUploadFile = OSSUploadUtils.ossUploadFile(oSSConfig.OssEndPoint, oSSConfig.AccessKeyId, oSSConfig.AccessKeySecret, oSSConfig.SecurityToken, oSSConfig.BucketName, (String) map.get("fileName"), (byte[]) map.get("fileContent"));
        if (ossInteralCBOssUploadFile == null) {
            if (aPICallback == null) {
                return true;
            }
            aPICallback.onError(null, ossInteralCBOssUploadFile.errMsg, null);
            return true;
        }
        if (aPICallback == null) {
            return true;
        }
        if (ossInteralCBOssUploadFile.success) {
            aPICallback.onSuccess(null);
            return true;
        }
        aPICallback.onError(null, ossInteralCBOssUploadFile.errMsg, null);
        return true;
    }

    @Override // com.dtf.face.network.IDTNetWokProxy
    public boolean zimInit(Map<String, Object> map, final APICallback<Map<String, Object>> aPICallback) {
        String str;
        if (map == null) {
            return false;
        }
        final String str2 = (String) map.get("zimId");
        String str3 = (String) map.get("metaInfo");
        String str4 = (String) map.get("deviceToken");
        HashMap map2 = new HashMap();
        if (this.networkEnv == null) {
            return true;
        }
        if (!TextUtils.isEmpty(str4)) {
            map2.put("DeviceToken", str4);
        }
        map2.put("CertifyId", str2);
        map2.put("MetaInfo", str3);
        NetworkEnv networkEnv = this.networkEnv;
        PopNetHelper.HOST = networkEnv.safHost;
        PopNetHelper.appKey = networkEnv.appKey;
        PopNetHelper.appSecret = networkEnv.appSecret;
        if (PopNetHelper.isNormalCertifyId(str2)) {
            str = "InitDevice";
        } else {
            map2.put("AppVersion", "2021-07-01");
            str = "InitDeviceSecurity";
        }
        final long jCurrentTimeMillis = System.currentTimeMillis();
        try {
            if (LogUtils.needLog()) {
                LogUtils.save(str2, str, map2.toString());
            }
        } catch (Throwable unused) {
        }
        final String str5 = str;
        PopNetHelper.sendAsynRequest(this.networkEnv, str, "2019-03-07", map2, null, new a() { // from class: com.dtf.face.network.NetworkPresenter.2
            @Override // facadeverify.a
            public void onError(int i, String str6, Object obj, String str7) {
                RecordService.getInstance().recordEvent(4, "InitDeviceResFail", "status", "error", RecordConst.LOG_ERR_MSG, str6);
                APICallback aPICallback2 = aPICallback;
                if (aPICallback2 != null) {
                    aPICallback2.onError(ToygerConst.ZcodeConstants.ZCODE_NETWORK_ERROR, str6, null);
                }
            }

            @Override // facadeverify.a
            public void onSuccess(int i, String str6, Object obj, String str7) {
                SecurityExt.lp(SecurityExt.LPS, str2);
                RecordService.getInstance().recordEvent(2, "InitDeviceResOK", "status", DataBuriedHelper.SUCCESS, "initCost", String.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
                try {
                    if (LogUtils.needLog()) {
                        LogUtils.save(str2, str5, str6);
                    }
                } catch (Throwable unused2) {
                }
                ZimInitRes zimInitRes = (ZimInitRes) MiscUtil.json2Object(str6, ZimInitRes.class);
                if (zimInitRes != null && IDTResponseCode.ZIM_RESPONSE_CLIENT_TIME_INVALID == zimInitRes.Code) {
                    APICallback aPICallback2 = aPICallback;
                    if (aPICallback2 != null) {
                        aPICallback2.onError(IDTResponseCode.ZIM_RESPONSE_CLIENT_TIME_INVALID, str6, "SERVER");
                        return;
                    }
                    return;
                }
                if (zimInitRes == null || !zimInitRes.isValid()) {
                    APICallback aPICallback3 = aPICallback;
                    if (aPICallback3 != null) {
                        aPICallback3.onError("NET_RESPONSE_INVALID", str6, null);
                        return;
                    }
                    return;
                }
                if (zimInitRes.resultObject != null) {
                    ToygerConfig toygerConfig = ToygerConfig.getInstance();
                    ZimInitRes.ResultObject resultObject = zimInitRes.resultObject;
                    toygerConfig.addCodeMessage(resultObject.RetCodeSub, resultObject.RetMessageSub);
                }
                if (aPICallback != null) {
                    OSSConfig oSSConfig = new OSSConfig();
                    oSSConfig.AccessKeyId = zimInitRes.getAccessKeyId();
                    oSSConfig.AccessKeySecret = zimInitRes.getAccessKeySecret();
                    oSSConfig.SecurityToken = zimInitRes.getSecurityToken();
                    if (TextUtils.isEmpty(zimInitRes.getBucketName())) {
                        oSSConfig.BucketName = "emptyBucketName";
                    } else {
                        oSSConfig.BucketName = zimInitRes.getBucketName();
                    }
                    oSSConfig.FileNamePrefix = zimInitRes.getFileName();
                    oSSConfig.OssEndPoint = zimInitRes.getOssEndPoint();
                    oSSConfig.useOSSAsPossible = true;
                    oSSConfig.backupOssEndPoint = zimInitRes.getBackupOssEndPoint();
                    oSSConfig.backupBucketName = zimInitRes.getBackupBucketName();
                    ToygerConfig.getInstance().setAliyunOssConfig(oSSConfig);
                    WishConfig wishConfig = WishConfig.parse(zimInitRes.getWishContent(), zimInitRes.getControlConfig());
                    zimInitRes.resultObject.wishControlBiz = wishConfig != null ? JSONObject.toJSONString(wishConfig) : null;
                    zimInitRes.resultObject.ossConfigBiz = JSONObject.toJSONString(oSSConfig);
                    HashMap map3 = new HashMap();
                    map3.put("data", JSONObject.toJSONString(zimInitRes.resultObject));
                    aPICallback.onSuccess(map3);
                }
            }
        });
        return true;
    }

    public void zimNfcValidate(final ValidateParams validateParams, final ZimValidateCallback zimValidateCallback) {
        String str;
        HashMap map = new HashMap();
        map.put("CertifyId", validateParams.getZimId());
        try {
            map.put("CertifyData", ((JSONObject) JSONObject.parse(validateParams.getData())).getString("zimData"));
        } catch (Exception unused) {
        }
        JSONObject jSONObject = new JSONObject();
        String metaInfo = validateParams.getMetaInfo();
        if (!TextUtils.isEmpty(metaInfo)) {
            String strUpdateSgomInfo = SgomInfoManager.updateSgomInfo(-1910231429, null);
            try {
                JSONObject object = JSON.parseObject(metaInfo);
                object.put("zconfigId", (Object) strUpdateSgomInfo);
                metaInfo = object.toJSONString();
            } catch (Exception unused2) {
            }
            jSONObject.put("metaInfo", (Object) metaInfo);
        }
        map.put("ExtInfo", jSONObject.toJSONString());
        NetworkEnv networkEnv = this.networkEnv;
        PopNetHelper.HOST = networkEnv.safHost;
        PopNetHelper.appKey = networkEnv.appKey;
        PopNetHelper.appSecret = networkEnv.appSecret;
        if (PopNetHelper.isNormalCertifyId(validateParams.getZimId())) {
            str = "VerifyDevice";
        } else {
            map.put("AppVersion", "2021-07-01");
            str = "VerifyDeviceSecurity";
        }
        final String str2 = str;
        final long jCurrentTimeMillis = System.currentTimeMillis();
        try {
            if (LogUtils.needLog()) {
                LogUtils.save(validateParams.getZimId(), str2, map.toString());
            }
        } catch (Throwable unused3) {
        }
        PopNetHelper.sendAsynRequest(this.networkEnv, str2, "2019-03-07", map, null, new a() { // from class: com.dtf.face.network.NetworkPresenter.1
            @Override // facadeverify.a
            public void onError(int i, String str3, Object obj, String str4) {
                RecordService.getInstance().recordEvent(4, "NfcVerifyDeviceResError", "status", "false", RecordConst.LOG_ERR_MSG, str3);
                ZimValidateCallback zimValidateCallback2 = zimValidateCallback;
                if (zimValidateCallback2 != null) {
                    zimValidateCallback2.onError(i + "", str3);
                }
                FaceDataFrameInfo.info_cache = "" + validateParams.getZimId() + ".Z1012.";
                SgomInfoManager.updateSgomInfo(294245281, null);
            }

            @Override // facadeverify.a
            public void onSuccess(int i, String str3, Object obj, String str4) {
                String retCodeSub;
                String retMessageSub;
                ZimValidateRes zimValidateRes = (ZimValidateRes) MiscUtil.json2Object(str3, ZimValidateRes.class);
                long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                String string = zimValidateRes != null ? zimValidateRes.toString() : "zimValidateRes is null";
                RecordService.getInstance().recordEvent(2, "NfcVerifyDeviceResOK", "status", "true", "content", string, "verifyCost", String.valueOf(jCurrentTimeMillis2));
                try {
                    if (LogUtils.needLog()) {
                        LogUtils.save(validateParams.getZimId(), str2, string);
                    }
                } catch (Throwable unused4) {
                }
                if (zimValidateRes != null && IDTResponseCode.ZIM_RESPONSE_CLIENT_TIME_INVALID == zimValidateRes.Code) {
                    ZimValidateCallback zimValidateCallback2 = zimValidateCallback;
                    if (zimValidateCallback2 != null) {
                        zimValidateCallback2.onServerError(IDTResponseCode.ZIM_RESPONSE_CLIENT_TIME_INVALID, str3);
                    }
                    FaceDataFrameInfo.info_cache = "" + validateParams.getZimId() + ".2003.";
                    SgomInfoManager.updateSgomInfo(294245281, null);
                    return;
                }
                if (zimValidateRes != null && zimValidateRes.isValid() && "Z5120".equals(zimValidateRes.getRetCodeSub())) {
                    ToygerConfig.getInstance().addCodeMessage(zimValidateRes.getRetCodeSub(), zimValidateRes.getRetMessageSub());
                    ZimValidateCallback zimValidateCallback3 = zimValidateCallback;
                    if (zimValidateCallback3 != null) {
                        zimValidateCallback3.onSuccess();
                    }
                    FaceDataFrameInfo.info_cache = "" + validateParams.getZimId() + "." + zimValidateRes.ResultObject.ProductRetCode + "." + zimValidateRes.ResultObject.ValidationRetCode;
                    SgomInfoManager.updateSgomInfo(294245281, null);
                    return;
                }
                if (zimValidateRes == null || !zimValidateRes.isValid()) {
                    retCodeSub = "NET_RESPONSE_INVALID";
                    retMessageSub = "NET_RESPONSE_INVALID";
                } else {
                    retCodeSub = zimValidateRes.getRetCodeSub();
                    retMessageSub = zimValidateRes.getRetMessageSub();
                }
                ToygerConfig.getInstance().addCodeMessage(retCodeSub, retMessageSub);
                ZimValidateCallback zimValidateCallback4 = zimValidateCallback;
                if (zimValidateCallback4 != null) {
                    zimValidateCallback4.onValidateFail(retCodeSub, retMessageSub, str3);
                }
                FaceDataFrameInfo.info_cache = "" + validateParams.getZimId() + "." + retCodeSub + ".";
                SgomInfoManager.updateSgomInfo(294245281, null);
            }
        });
    }

    @Override // com.dtf.face.network.IDTNetWokProxy
    public boolean zimNfcVerify(Map<String, Object> map, APICallback<Map<String, Object>> aPICallback) {
        if (map == null) {
            return false;
        }
        try {
            zimNfcValidate((ValidateParams) map.get("validateParams"), (ZimValidateCallback) map.get("zimValidateCallback"));
        } catch (Throwable unused) {
        }
        return false;
    }

    @Override // com.dtf.face.network.IDTNetWokProxy
    public boolean zimOCRConfirm(Map<String, Object> map, APICallback<Map<String, Object>> aPICallback) {
        return false;
    }

    @Override // com.dtf.face.network.IDTNetWokProxy
    public boolean zimOCRIdentify(Map<String, Object> map, final APICallback<Map<String, Object>> aPICallback) {
        String str;
        if (map == null) {
            return false;
        }
        final String str2 = (String) map.get("zimId");
        String str3 = (String) map.get("ossFileName");
        Boolean bool = (Boolean) map.get("isFront");
        String str4 = (String) map.get("ocrBitmap64");
        HashMap map2 = new HashMap();
        if (str4 != null) {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(str3, (Object) str4);
            map2.put("base64Info", jSONObject.toJSONString());
        }
        map2.put("AppVersion", "2020-02-07");
        map2.put("CertifyId", str2);
        map2.put("FileName", str3);
        if (bool.booleanValue()) {
            map2.put("Side", "OCR_ID_FACE");
        } else {
            map2.put("Side", "OCR_ID_NATIONAL_EMBLEM");
        }
        Object obj = map.get("data");
        String string = ((JSONObject) JSONObject.parse(obj != null ? String.valueOf(obj) : "")).getString("externParam");
        if (!TextUtils.isEmpty(string)) {
            map2.put("ExtInfo", string);
        }
        NetworkEnv networkEnv = this.networkEnv;
        PopNetHelper.HOST = networkEnv.safHost;
        PopNetHelper.appKey = networkEnv.appKey;
        PopNetHelper.appSecret = networkEnv.appSecret;
        if (PopNetHelper.isNormalCertifyId(str2)) {
            str = "OcrDevice";
        } else {
            map2.put("AppVersion", "2021-07-01");
            str = "OcrDeviceSecurity";
        }
        final String str5 = str;
        System.currentTimeMillis();
        try {
            if (LogUtils.needLog()) {
                LogUtils.save(str2, str5, map2.toString());
            }
        } catch (Throwable unused) {
        }
        PopNetHelper.sendAsynRequest(this.networkEnv, str5, "2019-03-07", map2, null, new a() { // from class: com.dtf.face.network.NetworkPresenter.4
            @Override // facadeverify.a
            public void onError(int i, String str6, Object obj2, String str7) {
                APICallback aPICallback2 = aPICallback;
                if (aPICallback2 != null) {
                    aPICallback2.onError(String.valueOf(i), str6, null);
                }
            }

            @Override // facadeverify.a
            public void onSuccess(int i, String str6, Object obj2, String str7) {
                ZimOcrIdentifyRes.ResultObjectInfo resultObjectInfo;
                OCRInfo oCRInfo;
                String str8;
                String str9;
                try {
                    if (LogUtils.needLog()) {
                        LogUtils.save(str2, str5, str6);
                    }
                } catch (Throwable unused2) {
                }
                ZimOcrIdentifyRes zimOcrIdentifyRes = (ZimOcrIdentifyRes) MiscUtil.json2Object(str6, ZimOcrIdentifyRes.class);
                if (zimOcrIdentifyRes != null && (resultObjectInfo = zimOcrIdentifyRes.ResultObject) != null && (oCRInfo = resultObjectInfo.OcrInfo) != null) {
                    if (TextUtils.isEmpty(oCRInfo.name) && (str9 = oCRInfo.certName) != null) {
                        oCRInfo.name = str9;
                    }
                    if (TextUtils.isEmpty(oCRInfo.num) && (str8 = oCRInfo.certNo) != null) {
                        oCRInfo.num = str8;
                    }
                }
                if (zimOcrIdentifyRes != null && IDTResponseCode.ZIM_RESPONSE_CLIENT_TIME_INVALID == zimOcrIdentifyRes.Code) {
                    APICallback aPICallback2 = aPICallback;
                    if (aPICallback2 != null) {
                        aPICallback2.onError(IDTResponseCode.ZIM_RESPONSE_CLIENT_TIME_INVALID, str6, "SERVER");
                        return;
                    }
                    return;
                }
                if (zimOcrIdentifyRes != null && zimOcrIdentifyRes.ResultObject != null) {
                    ToygerConfig toygerConfig = ToygerConfig.getInstance();
                    ZimOcrIdentifyRes.ResultObjectInfo resultObjectInfo2 = zimOcrIdentifyRes.ResultObject;
                    toygerConfig.addCodeMessage(resultObjectInfo2.RetCodeSub, resultObjectInfo2.RetMessageSub);
                }
                if (aPICallback != null) {
                    if (zimOcrIdentifyRes == null || !zimOcrIdentifyRes.isValid()) {
                        aPICallback.onError(ToygerConst.ZcodeConstants.ZCODE_OCR_NET_ERROR, str6, "SERVER");
                        return;
                    }
                    HashMap map3 = new HashMap();
                    map3.put("data", JSONObject.toJSONString(zimOcrIdentifyRes.ResultObject));
                    aPICallback.onSuccess(map3);
                }
            }
        });
        return true;
    }

    @Override // com.dtf.face.network.IDTNetWokProxy
    public boolean zimUploadLog(final Map<String, Object> map, final APICallback<Map<String, Object>> aPICallback) {
        if (map == null) {
            return false;
        }
        List<String> list = (List) map.get("logs");
        try {
            if (LogUtils.needLog()) {
                try {
                    for (String str : list) {
                        LogUtils.save(ToygerConfig.getInstance().getZimId(), str.split(RtsLogConst.COMMA)[15], str);
                    }
                } catch (Throwable th) {
                    RecordService.getInstance().recordException(th);
                }
            }
        } catch (Throwable unused) {
        }
        HashMap map2 = new HashMap();
        map2.put("BizType", "ALIYUN_CLOUD_AUTH");
        map2.put("AppVersion", "2020-11-12");
        map2.put("UploadInfos", MiscUtil.object2Json(list));
        NetworkEnv networkEnv = this.networkEnv;
        PopNetHelper.HOST = networkEnv.safHost;
        PopNetHelper.appKey = networkEnv.appKey;
        PopNetHelper.appSecret = networkEnv.appSecret;
        PopNetHelper.sendAsynRequest(networkEnv, "UploadDeviceInfos", "2020-11-12", map2, null, new a() { // from class: com.dtf.face.network.NetworkPresenter.5
            @Override // facadeverify.a
            public void onError(int i, String str2, Object obj, String str3) {
                APICallback aPICallback2 = aPICallback;
                if (aPICallback2 != null) {
                    aPICallback2.onError(String.valueOf(i), str2, null);
                }
            }

            @Override // facadeverify.a
            public void onSuccess(int i, String str2, Object obj, String str3) {
                APICallback aPICallback2 = aPICallback;
                if (aPICallback2 != null) {
                    aPICallback2.onSuccess(map);
                }
            }
        });
        return true;
    }

    @Override // com.dtf.face.network.IDTNetWokProxy
    public boolean zimValidate(Map<String, Object> map, final APICallback<Map<String, Object>> aPICallback) {
        String str;
        String str2;
        if (map == null) {
            return false;
        }
        SecurityExt.lp(SecurityExt.LPE, null);
        SecurityExt.lx();
        final ValidateParams validateParams = (ValidateParams) map.get("validateParams");
        Boolean bool = (Boolean) map.get("ossErrorRetry");
        HashMap map2 = new HashMap();
        map2.put("CertifyId", validateParams.getZimId());
        map2.put("CertifyData", validateParams.getData());
        JSONObject jSONObject = new JSONObject();
        if (validateParams.getOcrInfo() != null) {
            jSONObject.put("confirmCertName", (Object) validateParams.getOcrInfo().name);
            jSONObject.put("confirmCertNo", (Object) validateParams.getOcrInfo().num);
        }
        if (!TextUtils.isEmpty(validateParams.getOssVerifyVideo())) {
            jSONObject.put("videoFileName", (Object) validateParams.getOssVerifyVideo());
            jSONObject.put("videoFileMd5", (Object) validateParams.getOssVerifyVideoMd5());
        }
        jSONObject.put("finalBucket", (Object) ToygerConfig.getInstance().getFinalBucket());
        String metaInfo = validateParams.getMetaInfo();
        if (!TextUtils.isEmpty(metaInfo)) {
            jSONObject.put("metaInfo", (Object) metaInfo);
        }
        AndroidClientConfig androidClientConfig = ToygerConfig.getInstance().getAndroidClientConfig();
        if (androidClientConfig != null && androidClientConfig.getNavi() != null && androidClientConfig.getNavi().isNeedRareCharUi()) {
            jSONObject.put("cert_name", (Object) ToygerConfig.getInstance().getRareName());
            ToygerConfig.getInstance().setRareName("");
            jSONObject.put("cert_no", (Object) ToygerConfig.getInstance().getRareIdNumber());
            ToygerConfig.getInstance().setRareIdNumber("");
        }
        if (bool != null && bool.booleanValue()) {
            JSONObject jSONObject2 = new JSONObject();
            ArrayList<FileUploadManager.FileItem> uploadItems = FileUploadManager.getInstance().getUploadItems();
            if (uploadItems != null && !uploadItems.isEmpty()) {
                for (int i = 0; i < uploadItems.size(); i++) {
                    int i2 = uploadItems.get(i).fileIdx;
                    if ((i2 == 0 || i2 == 3 || i2 == 4) && (str2 = uploadItems.get(i).fileName) != null && str2.endsWith(".jpeg")) {
                        jSONObject2.put(uploadItems.get(i).fileName, (Object) MiscUtil.base64Encode(uploadItems.get(i).fileContent));
                    }
                }
                map2.put("base64Info", jSONObject2.toJSONString());
            }
        }
        map2.put("ExtInfo", jSONObject.toJSONString());
        NetworkEnv networkEnv = this.networkEnv;
        PopNetHelper.HOST = networkEnv.safHost;
        PopNetHelper.appKey = networkEnv.appKey;
        PopNetHelper.appSecret = networkEnv.appSecret;
        if (PopNetHelper.isNormalCertifyId(validateParams.getZimId())) {
            str = "VerifyDevice";
        } else {
            map2.put("AppVersion", "2021-07-01");
            str = "VerifyDeviceSecurity";
        }
        final long jCurrentTimeMillis = System.currentTimeMillis();
        try {
            if (LogUtils.needLog()) {
                LogUtils.save(validateParams.getZimId(), str, map2.toString());
            }
        } catch (Throwable unused) {
        }
        final String str3 = str;
        PopNetHelper.sendAsynRequest(this.networkEnv, str, "2019-03-07", map2, null, new a() { // from class: com.dtf.face.network.NetworkPresenter.3
            @Override // facadeverify.a
            public void onError(int i3, String str4, Object obj, String str5) {
                APICallback aPICallback2 = aPICallback;
                if (aPICallback2 != null) {
                    aPICallback2.onError(String.valueOf(i3), str4, null);
                }
            }

            @Override // facadeverify.a
            public void onSuccess(int i3, String str4, Object obj, String str5) {
                RecordService.getInstance().recordEvent(2, "VerifyDeviceResOK", "status", "true", "content", str4, "verifyCost", String.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
                try {
                    if (LogUtils.needLog()) {
                        LogUtils.save(validateParams.getZimId(), str3, str4);
                    }
                } catch (Throwable unused2) {
                }
                ZimValidateRes zimValidateRes = (ZimValidateRes) MiscUtil.json2Object(str4, ZimValidateRes.class);
                if (zimValidateRes != null && IDTResponseCode.ZIM_RESPONSE_CLIENT_TIME_INVALID == zimValidateRes.Code) {
                    APICallback aPICallback2 = aPICallback;
                    if (aPICallback2 != null) {
                        aPICallback2.onError(IDTResponseCode.ZIM_RESPONSE_CLIENT_TIME_INVALID, str4, "SERVER");
                        return;
                    }
                    return;
                }
                if (zimValidateRes == null || !zimValidateRes.isValid()) {
                    APICallback aPICallback3 = aPICallback;
                    if (aPICallback3 != null) {
                        aPICallback3.onError(ToygerConst.ZcodeConstants.ZCODE_FACE_NET_ERROR, "NET_RESPONSE_INVALID", str4);
                        return;
                    }
                    return;
                }
                HashMap map3 = new HashMap();
                map3.put("data", JSONObject.toJSONString(zimValidateRes.ResultObject));
                ToygerConfig.getInstance().addCodeMessage(zimValidateRes.getRetCodeSub(), zimValidateRes.getRetMessageSub());
                APICallback aPICallback4 = aPICallback;
                if (aPICallback4 != null) {
                    aPICallback4.onSuccess(map3);
                }
            }
        });
        return true;
    }
}
