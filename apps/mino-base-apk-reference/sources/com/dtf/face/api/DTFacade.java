package com.dtf.face.api;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.util.Log;
import androidx.media3.exoplayer.ExoPlayer;
import com.alibaba.fastjson.JSONObject;
import com.alipay.alipaysecuritysdk.common.config.Constant;
import com.alipay.alipaysecuritysdk.face.APSecFlow;
import com.alipay.zoloz.toyger.SgomInfoManager;
import com.alipay.zoloz.toyger.blob.FaceDataFrameInfo;
import com.dtf.face.ToygerConfig;
import com.dtf.face.ToygerConst;
import com.dtf.face.config.IConstValues;
import com.dtf.face.facadeverify.R;
import com.dtf.face.log.RecordConst;
import com.dtf.face.log.RecordService;
import com.dtf.face.network.APICallback;
import com.dtf.face.network.model.NetworkEnv;
import com.dtf.face.request.VerifyTask;
import com.dtf.face.thread.ThreadControl;
import com.dtf.face.ui.LandFaceLoadingActivity;
import com.dtf.face.ui.LandOpaqueFaceLoadingActivity;
import com.dtf.face.ui.PortFaceLoadingActivity;
import com.dtf.face.ui.PortOpaqueFaceLoadingActivity;
import com.dtf.face.ui.UICustomParams;
import com.dtf.face.ui.ZimActivityLifeCircle;
import com.dtf.face.utils.DownloadUtil;
import com.dtf.face.utils.LocalPreferencesUtil;
import com.dtf.face.utils.MobileUtil;
import com.dtf.face.utils.ModelDownloadUtil;
import com.dtf.face.utils.MultiLangUtils;
import com.dtf.face.utils.ProguardCheckUtil;
import com.dtf.face.utils.ResourceUtil;
import com.dtf.face.verify.IVerifyResultCallBack;
import io.rong.imlib.filetransfer.sse.SSEManager;
import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes.dex */
public class DTFacade {
    private static String deviceToken = null;
    private static boolean isInited = false;
    private static boolean sDelayInited = false;
    private Context ctx;
    private IDTCallback zimCallback = null;
    private long flowStartTime = 0;

    /* renamed from: com.dtf.face.api.DTFacade$2, reason: invalid class name */
    public class AnonymousClass2 implements IVerifyResultCallBack {
        public AnonymousClass2() {
        }

        @Override // com.dtf.face.verify.IVerifyResultCallBack
        public void sendResAndExit(final String str, final String str2) {
            if (Looper.getMainLooper() == Looper.myLooper()) {
                DTFacade.this.sendResponse(ToygerConfig.getInstance().getZimId(), str);
            } else {
                new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.dtf.face.api.DTFacade.2.1
                    @Override // java.lang.Runnable
                    public void run() {
                        AnonymousClass2.this.sendResAndExit(str, str2);
                    }
                });
            }
        }
    }

    public DTFacade(Context context) {
        ToygerConfig.getInstance().setStartContext(context);
        this.ctx = context != null ? context.getApplicationContext() : context;
    }

    private static boolean delayInit(final Context context) {
        if (sDelayInited) {
            return true;
        }
        sDelayInited = true;
        ToygerConfig.getInstance().setProduct(ToygerConst.PRODUCT_ALIYUN);
        RecordService.getInstance().reportLogs();
        initSgomInfo(context);
        deviceToken = DTFacadeExt.initApdid(context, new APICallback<String>() { // from class: com.dtf.face.api.DTFacade.4
            @Override // com.dtf.face.network.APICallback
            public void onError(String str, String str2, String str3) {
                String unused = DTFacade.deviceToken = "";
                DTFacade.getMetaInfo(context, null);
            }

            @Override // com.dtf.face.network.APICallback
            public void onSuccess(String str) {
                String unused = DTFacade.deviceToken = str;
                DTFacade.getMetaInfo(context, null);
            }
        });
        NetworkEnv networkEnv = ToygerConfig.getInstance().getNetworkEnv();
        DTFacadeFaceExt.initOthers(context, networkEnv != null ? networkEnv.isIPv6 : true);
        MultiLangUtils.preload(context);
        return false;
    }

    public static String getMetaInfo(Context context, Map<String, Object> map) {
        if (context != null && !isInited) {
            init(context, map);
        }
        if (context != null) {
            context = context.getApplicationContext();
        }
        delayInit(context);
        JSONObject jSONObject = new JSONObject();
        if (TextUtils.isEmpty(deviceToken)) {
            deviceToken = SgomInfoManager.getTokenResult(context);
        }
        jSONObject.put("apdidToken", (Object) deviceToken);
        String str = "";
        jSONObject.put(APSecFlow.KEY_APP_NAME, (Object) (context == null ? "" : context.getPackageName()));
        try {
            str = context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionName;
        } catch (Throwable unused) {
        }
        jSONObject.put("appVersion", (Object) str);
        jSONObject.put("deviceModel", (Object) Build.MODEL);
        jSONObject.put(IConstValues.DEVICE_TYPE, (Object) Constant.SDK_OS);
        jSONObject.put("osVersion", (Object) Build.VERSION.RELEASE);
        jSONObject.put("bioMetaInfo", (Object) DTFacadeExt.TOYGER_BIO_META_INFO);
        jSONObject.put("zimVer", (Object) "1.0.0");
        jSONObject.put(SSEManager.SDK_VERSION, (Object) ToygerConst.TOYGER_SDK_VERSION);
        jSONObject.put("nfcSupport", (Object) (context.getPackageManager().hasSystemFeature("android.hardware.nfc") ? "Y" : "N"));
        jSONObject.put(Constant.IN_KEY_SESSION_ID, (Object) RecordService.getInstance().getSessionId());
        try {
            jSONObject.put("voiceSdkVersion", (Object) "1.0.0");
        } catch (Throwable th) {
            RecordService.getInstance().recordException(th);
        }
        String strInitEnv = SgomInfoManager.initEnv();
        if (!TextUtils.isEmpty(strInitEnv)) {
            jSONObject.put("securityVersion", (Object) strInitEnv);
            if (!TextUtils.isEmpty(SgomInfoManager.getDeepSecVersion())) {
                jSONObject.put("deepSecVersion", (Object) SgomInfoManager.getDeepSecVersion());
            }
            String secChannel = SgomInfoManager.getSecChannel();
            if (!TextUtils.isEmpty(secChannel)) {
                jSONObject.put("securityChannel", (Object) secChannel);
            }
        }
        String faceGuardVersion = DTFacadeFaceExt.getFaceGuardVersion();
        if (!TextUtils.isEmpty(faceGuardVersion)) {
            jSONObject.put("guardVersion", (Object) faceGuardVersion);
        }
        if (!TextUtils.isEmpty(ToygerConfig.getInstance().getZimId())) {
            jSONObject.put("guardToken", (Object) ToygerConfig.getInstance().getGuardToken());
        }
        String jSONString = jSONObject.toJSONString();
        ToygerConfig.getInstance().setMetaInfo(jSONString);
        return jSONString;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x003b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static int init(Context context, Map<String, Object> map) {
        boolean zBooleanValue;
        if (context == null) {
            return -1;
        }
        Context applicationContext = context.getApplicationContext();
        ToygerConfig.getInstance().setContext(applicationContext);
        LocalPreferencesUtil.init(applicationContext);
        if (isInited) {
            return 0;
        }
        ToygerConfig.getInstance().setProduct(ToygerConst.PRODUCT_ALIYUN);
        if (map == null || !map.containsKey("isIPv6")) {
            zBooleanValue = true;
        } else {
            Object obj = map.get("isIPv6");
            if (obj instanceof Boolean) {
                zBooleanValue = ((Boolean) obj).booleanValue();
            }
        }
        DTFacadeExt.initNetwork(zBooleanValue);
        DTFacadeExt.initNetworkProxy(applicationContext);
        RecordService.getInstance().initSDK(applicationContext, applicationContext.getPackageName());
        if (!TextUtils.isEmpty(ProguardCheckUtil.getInitClassCheckError())) {
            return -3;
        }
        if (!TextUtils.isEmpty(DTFacadeExt.validateSdk())) {
            return -2;
        }
        isInited = true;
        return 0;
    }

    private static void initSgomInfo(Context context) {
        SgomInfoManager.setContext(context, new SgomInfoManager.IReport() { // from class: com.dtf.face.api.DTFacade.3
            @Override // com.alipay.zoloz.toyger.SgomInfoManager.IReport
            public void onException(Throwable th) {
                RecordService.getInstance().recordException(th);
            }

            @Override // com.alipay.zoloz.toyger.SgomInfoManager.IReport
            public void onReport(String str, String str2, Throwable th, String... strArr) {
                if (th != null) {
                    ArrayList arrayList = new ArrayList();
                    if (strArr != null && strArr.length > 0) {
                        arrayList = new ArrayList(Arrays.asList(strArr));
                    }
                    if (TextUtils.isEmpty(str2)) {
                        str2 = RecordConst.LOG_ERR_MSG;
                    }
                    arrayList.add(str2);
                    arrayList.add(RecordService.getStackTraceString(th));
                    strArr = (String[]) arrayList.toArray(new String[0]);
                }
                RecordService.getInstance().recordEvent(4, str, strArr);
            }
        });
        SgomInfoManager.initEnv();
    }

    public static void preload(Context context, Map<String, Object> map, APICallback<String> aPICallback) {
        if (context == null) {
            if (aPICallback != null) {
                aPICallback.onError(DownloadUtil.ERR_CODE_NULL_PARAMS, RecordService.getInstance().getSessionId(), null);
                return;
            }
            return;
        }
        ToygerConfig.getInstance().setContext(context.getApplicationContext());
        LocalPreferencesUtil.init(context);
        Object obj = map != null ? map.get("modelURL") : null;
        ArrayList arrayList = new ArrayList();
        if (obj != null && (obj instanceof String)) {
            arrayList.add((String) obj);
        }
        Object obj2 = map != null ? map.get(IDTFacade.ZIM_EXT_PARAMS_KEY_PRELOAD_QUALITY_MODEL_URL) : null;
        ArrayList arrayList2 = new ArrayList();
        if (obj2 != null && (obj2 instanceof String)) {
            arrayList2.add((String) obj);
        }
        ModelDownloadUtil.checkAndDownloadModelAsync(context, arrayList, arrayList2, true, aPICallback);
        MultiLangUtils.customerLanguage(map, "preload");
        MultiLangUtils.preload(context);
    }

    public void release() {
    }

    public void sendResponse(String str, String str2) {
        if (TextUtils.isEmpty(str2)) {
            str2 = ToygerConst.ZcodeConstants.ZCODE_SYSTEM_EXC;
        }
        if (this.zimCallback != null) {
            DTResponse dTResponse = new DTResponse();
            dTResponse.reason = str2;
            dTResponse.msg = str;
            dTResponse.id = str;
            dTResponse.deviceToken = ToygerConfig.getInstance().getApdidDeviceToken();
            dTResponse.retMessageSub = ToygerConfig.getInstance().getRetMessageSub(str2);
            DTFacadeFaceExt.updateResult(dTResponse);
            if ("Z5120".equals(str2) || IDTResponseCode.ZIM_NET_CONFIRM_SUCCESS.equals(str2)) {
                dTResponse.code = 1000;
            } else if (str2.startsWith(ToygerConst.ZcodeConstants.ZCODE_VERIFY_FAIL_PREFIX) || str2.equals(IDTResponseCode.ZIM_NET_WAITING_FOR_RESULT)) {
                String[] strArrSplit = str2.split("\\|");
                if (2 == strArrSplit.length) {
                    dTResponse.reason = strArrSplit[1];
                }
                dTResponse.code = 2006;
            } else if (ToygerConst.ZcodeConstants.ZCODE_NET_INIT_ERROR.equals(str2) || ToygerConst.ZcodeConstants.ZCODE_NET_UPLOAD_IMAGE_ERROR.equals(str2) || ToygerConst.ZcodeConstants.ZCODE_NET_VERIFY_ERROR.equals(str2) || ToygerConst.ZcodeConstants.ZCODE_NETWORK_TIMEOUT.equals(str2) || ToygerConst.ZcodeConstants.ZCODE_NETWORK_ERROR.equals(str2) || ToygerConst.ZcodeConstants.ZCODE_NET_OVER_RATE_LIMIT.equals(str2) || Integer.toString(2002).equals(str2) || ToygerConst.ZcodeConstants.ZCODE_NET_MODEL_DOWNLOAD_FAILED.equals(str2) || ToygerConst.ZcodeConstants.ZCODE_OCR_NET_ERROR.equals(str2) || ToygerConst.ZcodeConstants.ZCODE_FACE_NET_ERROR.equals(str2) || ToygerConst.ZcodeConstants.ZCODE_NET_UPLOAD_VERIFY_AUDIO_ERROR.equals(str2) || ToygerConst.ZcodeConstants.ZCODE_OCR_UPLOAD_TIME_OUT.equals(str2)) {
                dTResponse.code = 2002;
            } else if (ToygerConst.ZcodeConstants.ZCODE_USER_BACK.equals(str2) || ToygerConst.ZcodeConstants.ZCODE_USER_NOT_AUTH.equals(str2) || ToygerConst.ZcodeConstants.ZCODE_OVER_TIME.equals(str2) || ToygerConst.ZcodeConstants.ZCODE_OUT_TIME.equals(str2) || ToygerConst.ZcodeConstants.ZCODE_LIVENESS_ERROR.equals(str2) || ToygerConst.ZcodeConstants.ZCODE_AUG_OCR_OUT_TIME.equals(str2) || ToygerConst.ZcodeConstants.ZCODE_SCREEN_CHANGE.equals(str2) || ToygerConst.ZcodeConstants.ZCODE_NFC_ITME_OUT.equals(str2)) {
                dTResponse.code = 1003;
            } else if (IDTResponseCode.ZIM_RESPONSE_CLIENT_TIME_INVALID.equals(str2)) {
                dTResponse.code = Integer.parseInt(IDTResponseCode.ZIM_RESPONSE_CLIENT_TIME_INVALID);
            } else {
                dTResponse.code = 1001;
            }
            ArrayList arrayList = new ArrayList();
            arrayList.add("code");
            arrayList.add(String.valueOf(dTResponse.code));
            arrayList.add(Constant.IN_KEY_REASON);
            arrayList.add(dTResponse.reason);
            arrayList.add("msg");
            arrayList.add(dTResponse.msg);
            arrayList.add("retMessageSub");
            arrayList.add(dTResponse.retMessageSub);
            if (!ModelDownloadUtil.hasAssetFaceModel(this.ctx)) {
                String string = LocalPreferencesUtil.getString("faceModelURL", null);
                if (string == null) {
                    File fileChooseValidFaceModel = ModelDownloadUtil.chooseValidFaceModel(this.ctx);
                    string = fileChooseValidFaceModel != null ? fileChooseValidFaceModel.getAbsolutePath() : "faceModelURL";
                }
                arrayList.add("faceModelURL");
                arrayList.add(string);
            }
            arrayList.add("encrypted");
            arrayList.add(ToygerConfig.getInstance().isNeedEncryption() ? "1" : "0");
            arrayList.add("timeCost");
            arrayList.add(String.valueOf(System.currentTimeMillis() - this.flowStartTime));
            long loadingStartTime = ToygerConfig.getInstance().getLoadingStartTime();
            if (loadingStartTime != 0) {
                arrayList.add("loadingCost");
                arrayList.add(String.valueOf(System.currentTimeMillis() - loadingStartTime));
            }
            String flowCode = ToygerConfig.getInstance().getFlowCode();
            if (dTResponse.reason.startsWith("Z51")) {
                flowCode = ToygerConfig.getInstance().isNFCMode() ? "nfcVerify" : "faceVerify";
            }
            if (ToygerConfig.getInstance().isNFCMode()) {
                arrayList.add("nfcReadCount");
                arrayList.add(ToygerConfig.getInstance().getNfcReadCount());
            }
            if (ToygerConfig.getInstance().getWishConfig() != null) {
                String multifactorCurrent = ToygerConfig.getInstance().getMultifactorCurrent();
                if (!TextUtils.isEmpty(multifactorCurrent)) {
                    arrayList.add("multifactorCurrent");
                    arrayList.add(multifactorCurrent);
                }
                String multifactorTotal = ToygerConfig.getInstance().getMultifactorTotal();
                if (!TextUtils.isEmpty(multifactorTotal)) {
                    arrayList.add("multifactorTotal");
                    arrayList.add(multifactorTotal);
                }
            }
            if (!TextUtils.isEmpty(flowCode)) {
                arrayList.add("flowCode");
                arrayList.add(String.valueOf(flowCode));
            }
            RecordService.getInstance().recordEvent(2, "finalResult", (String[]) arrayList.toArray(new String[arrayList.size()]));
            this.zimCallback.response(dTResponse);
        }
        VerifyTask.release();
        RecordService.getInstance().zimEnd();
        SgomInfoManager.release();
        DTFacadeFaceExt.release();
        this.zimCallback = null;
        ToygerConfig.getInstance().release();
        MultiLangUtils.resetLanMap();
        ThreadControl.verifyEnd();
        if (ToygerConst.ZcodeConstants.ZCODE_CONTEXT_IS_NULL.equals(str2)) {
            ZimActivityLifeCircle.getInstance().finishActivity();
        }
    }

    public void updateContext(Context context) {
        try {
            ToygerConfig.getInstance().setStartContext(context);
        } catch (Throwable unused) {
        }
    }

    public void verify(String str, boolean z, HashMap<String, String> map, IDTCallback iDTCallback) {
        Intent intent;
        boolean z2;
        int iMax;
        this.zimCallback = iDTCallback;
        if (this.ctx == null) {
            sendResponse(str, ToygerConst.ZcodeConstants.ZCODE_NO_CONTEXT);
            return;
        }
        RecordService.getInstance().init(this.ctx, str);
        RecordService recordService = RecordService.getInstance();
        String[] strArr = new String[4];
        strArr[0] = "zimId";
        strArr[1] = str;
        strArr[2] = "callbackIsNotNull";
        strArr[3] = String.valueOf(iDTCallback != null);
        recordService.recordEvent(2, "zimstart", strArr);
        if (ZimActivityLifeCircle.getInstance().hasVerifyActivity()) {
            sendResponse(str, ToygerConst.ZcodeConstants.ZCODE_ZIM_IS_BUSY);
            ZimActivityLifeCircle.getInstance().finishActivity();
            DTFacadeFaceExt.initWorkState();
            return;
        }
        HashMap map2 = new HashMap();
        try {
            map2.put("toyger_circle_progress_foreground", Integer.valueOf(R.color.toyger_circle_progress_foreground));
        } catch (Throwable th) {
            RecordService.getInstance().recordEvent(2, "resourceEx", RecordConst.LOG_ERR_MSG, Log.getStackTraceString(th));
        }
        try {
            map2.put("dtf_audio_on", Integer.valueOf(R.mipmap.dtf_audio_on));
        } catch (Throwable th2) {
            RecordService.getInstance().recordEvent(2, "resourceEx", RecordConst.LOG_ERR_MSG, Log.getStackTraceString(th2));
        }
        try {
            map2.put("comm_stage_icon", Integer.valueOf(R.mipmap.comm_stage_icon));
            map2.put("comm_stage_finish_icon", Integer.valueOf(R.mipmap.comm_stage_finish_icon));
            map2.put("dtf_ocr_icon_notice", Integer.valueOf(R.mipmap.dtf_ocr_icon_notice));
            map2.put("ocr_take_photo_confirm", Integer.valueOf(R.mipmap.ocr_take_photo_confirm));
            map2.put("dtf_ocr_theme", Integer.valueOf(R.color.dtf_ocr_theme));
            map2.put("dtf_ocr_notice_bg", Integer.valueOf(R.color.dtf_ocr_notice_bg));
        } catch (Throwable th3) {
            RecordService.getInstance().recordEvent(2, "resourceEx", RecordConst.LOG_ERR_MSG, Log.getStackTraceString(th3));
        }
        try {
            map2.put("dtf_color_signal", Integer.valueOf(R.color.dtf_color_signal));
            map2.put("dtf_color_signal_gray", Integer.valueOf(R.color.dtf_color_signal_gray));
            map2.put("dtf_color_reading_signal_gray", Integer.valueOf(R.color.dtf_color_reading_signal_gray));
            map2.put("dtf_color_nfc_main_color", Integer.valueOf(R.color.dtf_color_nfc_main_color));
            map2.put("dtf_read_success", Integer.valueOf(R.mipmap.dtf_read_success));
            map2.put("dtf_read_error", Integer.valueOf(R.mipmap.dtf_read_error));
            map2.put("dtf_finger", Integer.valueOf(R.mipmap.dtf_finger));
            map2.put("dtf_idcard", Integer.valueOf(R.mipmap.dtf_idcard));
            map2.put("dtf_nfc_reading_bg", Integer.valueOf(R.mipmap.dtf_nfc_reading_bg));
        } catch (Throwable th4) {
            RecordService.getInstance().recordEvent(2, "resourceEx", RecordConst.LOG_ERR_MSG, Log.getStackTraceString(th4));
        }
        ResourceUtil.setResourceMap(map2);
        ToygerConfig.getInstance().setProduct(ToygerConst.PRODUCT_ALIYUN);
        String classFoundError = ProguardCheckUtil.getClassFoundError();
        if (TextUtils.isEmpty(classFoundError)) {
            classFoundError = DTFacadeExt.checkClass();
        }
        if (!TextUtils.isEmpty(classFoundError)) {
            RecordService.getInstance().recordEvent(2, "proguardCheck", "classNotFoundException", classFoundError);
            sendResponse(str, ToygerConst.ZcodeConstants.ZCODE_PROGUARD_ERROR);
            return;
        }
        String strValidateSdk = DTFacadeExt.validateSdk();
        if (!TextUtils.isEmpty(strValidateSdk)) {
            sendResponse(str, strValidateSdk);
            return;
        }
        if (!isInited) {
            sendResponse(str, ToygerConst.ZcodeConstants.ZCODE_NO_INSTALLED);
            return;
        }
        if (str == null || str.isEmpty()) {
            sendResponse(str, ToygerConst.ZcodeConstants.ZCODE_CERTIFYID_ERROR);
            return;
        }
        initSgomInfo(this.ctx);
        if (delayInit(this.ctx) || TextUtils.isEmpty(deviceToken)) {
            deviceToken = DTFacadeExt.initApdid(this.ctx, new APICallback<String>() { // from class: com.dtf.face.api.DTFacade.1
                @Override // com.dtf.face.network.APICallback
                public void onError(String str2, String str3, String str4) {
                    String unused = DTFacade.deviceToken = "";
                    DTFacade.getMetaInfo(DTFacade.this.ctx, null);
                }

                @Override // com.dtf.face.network.APICallback
                public void onSuccess(String str2) {
                    String unused = DTFacade.deviceToken = str2;
                    DTFacade.getMetaInfo(DTFacade.this.ctx, null);
                }
            });
        }
        DTFacadeExt.verifyInit();
        DTFacadeFaceExt.init();
        DTFacadeWishExt.init();
        DTFacadeExt.initNetworkProxy(this.ctx);
        DTFacadeFaceExt.initWorkState();
        FaceDataFrameInfo.info_cache = str;
        ArrayList arrayList = new ArrayList();
        arrayList.add("status");
        String str2 = deviceToken;
        if (TextUtils.isEmpty(str2)) {
            arrayList.add("false");
        } else {
            arrayList.add("true");
        }
        arrayList.add("token");
        if (TextUtils.isEmpty(str2)) {
            str2 = "NULL";
        }
        arrayList.add(str2);
        arrayList.add("archABI");
        arrayList.add(Build.CPU_ABI);
        if (map != null) {
            for (String str3 : map.keySet()) {
                arrayList.add(str3);
                String str4 = map.get(str3);
                if (TextUtils.isEmpty(str4)) {
                    arrayList.add("NULL");
                } else {
                    arrayList.add(str4);
                }
            }
        }
        RecordService.getInstance().recordEvent(2, "verifyGetSession", (String[]) arrayList.toArray(new String[0]));
        ToygerConfig.getInstance().setAndroidClientProtocol(null);
        ToygerConfig.getInstance().setZimId(str);
        ToygerConfig.getInstance().setContext(this.ctx);
        SgomInfoManager.updateSgomInfo(1544293176, null);
        FaceDataFrameInfo.info_got = false;
        ToygerConfig.getInstance().setUseMsgBox(z);
        int iMax2 = 20;
        if (map != null) {
            if (map.containsKey("ext_params_key_ocr_bottom_button_color")) {
                String str5 = map.get("ext_params_key_ocr_bottom_button_color");
                if (TextUtils.isEmpty(str5)) {
                    UICustomParams.OCR_BOTTOM_COLOR = null;
                } else {
                    try {
                        Color.parseColor(str5);
                        UICustomParams.OCR_BOTTOM_COLOR = str5;
                    } catch (Exception unused) {
                        UICustomParams.OCR_BOTTOM_COLOR = null;
                    }
                }
            }
            if (map.containsKey("ext_params_key_face_progress_color")) {
                String str6 = map.get("ext_params_key_face_progress_color");
                if (TextUtils.isEmpty(str6)) {
                    UICustomParams.FACE_PROGRESS_COLOR = null;
                } else {
                    try {
                        Color.parseColor(str6);
                        UICustomParams.FACE_PROGRESS_COLOR = str6;
                    } catch (Exception unused2) {
                        UICustomParams.FACE_PROGRESS_COLOR = null;
                    }
                }
            }
            if (map.containsKey("ext_params_key_top_tip_index")) {
                String str7 = map.get("ext_params_key_top_tip_index");
                if (!TextUtils.isEmpty(str7) && str7 != null && "ext_params_key_tip_index_tt".equals(str7)) {
                    UICustomParams.TOP_TIP_TEXT = MultiLangUtils.getLanguageValue(ToygerConfig.getInstance().getStartContext(), "scanCompare", R.string.dtf_tantan_top_tip_text);
                }
            }
            if (map.containsKey("ext_params_key_open_webview_render") && "true".equals(map.get("ext_params_key_open_webview_render"))) {
                UICustomParams.OPEN_WEBVIEW_RENDER = true;
            } else {
                UICustomParams.OPEN_WEBVIEW_RENDER = false;
            }
            if (map.containsKey("params_key_need_permission_toast")) {
                UICustomParams.NEED_DEFAULT_PERMISSION_TOAST_DURATION = ExoPlayer.DEFAULT_DETACH_SURFACE_TIMEOUT_MS;
                if ("true".equals(map.get("params_key_need_permission_toast"))) {
                    try {
                        if (!TextUtils.isEmpty(map.get("params_key_need_permission_toast_duration"))) {
                            UICustomParams.NEED_DEFAULT_PERMISSION_TOAST_DURATION = Long.parseLong(map.get("params_key_need_permission_toast_duration"));
                        }
                    } catch (Throwable th5) {
                        RecordService.getInstance().recordException(th5);
                    }
                    UICustomParams.NEED_DEFAULT_PERMISSION_TOAST = true;
                } else {
                    UICustomParams.NEED_DEFAULT_PERMISSION_TOAST = false;
                }
            } else {
                UICustomParams.NEED_DEFAULT_PERMISSION_TOAST = false;
            }
            if (map.containsKey("params_key_need_face_notice")) {
                UICustomParams.NEED_FACE_NOTICE = "true".equals(map.get("params_key_need_face_notice"));
            } else {
                UICustomParams.NEED_FACE_NOTICE = false;
            }
            if (map.containsKey("ext_params_key_timeout_for_init")) {
                try {
                    iMax = Math.max(1, Integer.parseInt(map.get("ext_params_key_timeout_for_init")));
                } catch (NumberFormatException unused3) {
                    iMax = 20;
                }
                ToygerConfig.getInstance().setTimeoutFoInit(iMax);
            } else {
                ToygerConfig.getInstance().setTimeoutFoInit(20);
            }
            if (map.containsKey("ext_params_key_timeout_for_verify")) {
                try {
                    iMax2 = Math.max(1, Integer.parseInt(map.get("ext_params_key_timeout_for_verify")));
                } catch (NumberFormatException unused4) {
                }
                ToygerConfig.getInstance().setTimeoutForVerify(iMax2);
            } else {
                ToygerConfig.getInstance().setTimeoutForVerify(20);
            }
            if (map.containsKey("ext_params_key_open_fullscreen") && "false".equals(map.get("ext_params_key_open_fullscreen"))) {
                ToygerConfig.getInstance().setEnableImmersive(true);
            }
            if (map.containsKey(IDTFacade.ZIM_EXT_PARAMS_KEY_LANGUAGE)) {
                HashMap map3 = new HashMap();
                map3.put(IDTFacade.ZIM_EXT_PARAMS_KEY_LANGUAGE, map.get(IDTFacade.ZIM_EXT_PARAMS_KEY_LANGUAGE));
                MultiLangUtils.customerLanguage(map3, "verify");
            }
            if (map.containsKey("ext_params_key_ok_http_opt")) {
                try {
                    z2 = Boolean.parseBoolean(map.get("ext_params_key_ok_http_opt"));
                } catch (Throwable th6) {
                    RecordService.getInstance().recordEvent(4, RecordConst.LOG_ERR_MSG, Log.getStackTraceString(th6));
                    z2 = false;
                }
                ToygerConfig.getInstance().setOkHttpOpt(z2);
            }
            if (map.containsKey(IDTFacade.ZIM_EXT_PARAMS_KEY_WAVE_ANIMATE_CLOSE)) {
                UICustomParams.APPLY_WAVE_LOADING = !"true".equals(map.get(IDTFacade.ZIM_EXT_PARAMS_KEY_WAVE_ANIMATE_CLOSE));
            } else {
                UICustomParams.APPLY_WAVE_LOADING = true;
            }
        } else {
            UICustomParams.OCR_BOTTOM_COLOR = null;
            UICustomParams.FACE_PROGRESS_COLOR = null;
            UICustomParams.TOP_TIP_TEXT = "";
            UICustomParams.OPEN_WEBVIEW_RENDER = false;
            UICustomParams.NEED_DEFAULT_PERMISSION_TOAST = false;
            ToygerConfig.getInstance().setTimeoutFoInit(20);
            ToygerConfig.getInstance().setTimeoutForVerify(20);
            ToygerConfig.getInstance().setCustomerLan(MobileUtil.getSystemLanguageWithoutRegion());
        }
        String metaInfo = getMetaInfo(this.ctx, null);
        Context startContext = ToygerConfig.getInstance().getStartContext();
        if (startContext == null) {
            startContext = this.ctx;
        }
        if (map != null && map.containsKey("ext_params_key_screen_orientation") && map.get("ext_params_key_screen_orientation").equals("ext_params_val_screen_land")) {
            intent = Build.VERSION.SDK_INT == 26 ? new Intent(startContext, (Class<?>) LandOpaqueFaceLoadingActivity.class) : new Intent(startContext, (Class<?>) LandFaceLoadingActivity.class);
            intent.putExtra("ext_params_key_screen_orientation", map.get("ext_params_key_screen_orientation"));
            ToygerConfig.getInstance().setLand(true);
        } else {
            intent = Build.VERSION.SDK_INT == 26 ? new Intent(startContext, (Class<?>) PortOpaqueFaceLoadingActivity.class) : new Intent(startContext, (Class<?>) PortFaceLoadingActivity.class);
            ToygerConfig.getInstance().setLand(false);
        }
        intent.putExtra(ToygerConst.TOYGER_META_INFO, metaInfo);
        if (!(startContext instanceof Activity)) {
            intent.addFlags(268435456);
        }
        intent.putExtra("comeFrom", DTFacade.class.getName());
        ToygerConfig.getInstance().setResultCallBack(new AnonymousClass2());
        DTFacadeFaceExt.initCallBack(this, map, intent);
        this.flowStartTime = System.currentTimeMillis();
        startContext.startActivity(intent);
    }
}
