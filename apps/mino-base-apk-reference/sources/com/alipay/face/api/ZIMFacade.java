package com.alipay.face.api;

import android.content.Context;
import com.alibaba.fastjson.JSONObject;
import com.dtf.face.ToygerConst;
import com.dtf.face.api.DTFacade;
import com.dtf.face.api.DTFacadeBuilder;
import com.dtf.face.api.DTFacadeExt;
import com.dtf.face.api.DTResponse;
import com.dtf.face.api.IDTCallback;
import com.dtf.face.api.IDTCrashCallback;
import com.dtf.face.api.IDTFacade;
import com.dtf.face.api.IDTFragment;
import com.dtf.face.api.IDTLoadingFragment;
import com.dtf.face.network.APICallback;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes.dex */
public class ZIMFacade {
    public static final String ZIM_EXT_PARAMS_KEY_FACE_PROGRESS_COLOR = "ext_params_key_face_progress_color";
    public static final String ZIM_EXT_PARAMS_KEY_FULLSCREEN = "ext_params_key_open_fullscreen";
    public static final String ZIM_EXT_PARAMS_KEY_NEED_FACE_NOTICE = "params_key_need_face_notice";
    public static final String ZIM_EXT_PARAMS_KEY_NEED_PERMISSION_TOAST = "params_key_need_permission_toast";
    public static final String ZIM_EXT_PARAMS_KEY_NEED_PERMISSION_TOAST_DURATION = "params_key_need_permission_toast_duration";
    public static final String ZIM_EXT_PARAMS_KEY_OCR_BOTTOM_BUTTON_COLOR = "ext_params_key_ocr_bottom_button_color";
    public static final String ZIM_EXT_PARAMS_KEY_OK_HTTP_OPT = "ext_params_key_ok_http_opt";
    public static final String ZIM_EXT_PARAMS_KEY_OPEN_WEBVIEW_RENDER = "ext_params_key_open_webview_render";
    public static final String ZIM_EXT_PARAMS_KEY_PRELOAD_MODEL_URL = "modelURL";
    public static final String ZIM_EXT_PARAMS_KEY_SCREEN_ORIENTATION = "ext_params_key_screen_orientation";
    public static final String ZIM_EXT_PARAMS_KEY_TIMEOUT_FOR_INIT = "ext_params_key_timeout_for_init";
    public static final String ZIM_EXT_PARAMS_KEY_TIMEOUT_FOR_VERIFY = "ext_params_key_timeout_for_verify";
    public static final String ZIM_EXT_PARAMS_KEY_TIP_INDEX_TT = "ext_params_key_tip_index_tt";
    public static final String ZIM_EXT_PARAMS_KEY_TOP_TIP_INDEX = "ext_params_key_top_tip_index";
    public static final String ZIM_EXT_PARAMS_KEY_USE_VIDEO = "ext_params_key_use_video";
    public static final String ZIM_EXT_PARAMS_VAL_CLOSE_FULLSCREEN = "false";
    public static final String ZIM_EXT_PARAMS_VAL_NEED_FACE_NOTICE_FALSE = "false";
    public static final String ZIM_EXT_PARAMS_VAL_NEED_FACE_NOTICE_TRUE = "true";
    public static final String ZIM_EXT_PARAMS_VAL_NEED_PERMISSION_TOAST_FALSE = "false";
    public static final String ZIM_EXT_PARAMS_VAL_NEED_PERMISSION_TOAST_TRUE = "true";
    public static final String ZIM_EXT_PARAMS_VAL_OK_HTTP_OPT_FALSE = "false";
    public static final String ZIM_EXT_PARAMS_VAL_OK_HTTP_OPT_TRUE = "true";
    public static final String ZIM_EXT_PARAMS_VAL_OPEN_FULLSCREEN = "true";
    public static final String ZIM_EXT_PARAMS_VAL_OPEN_WEBVIEW_RENDER_FALSE = "false";
    public static final String ZIM_EXT_PARAMS_VAL_OPEN_WEBVIEW_RENDER_TRUE = "true";
    public static final String ZIM_EXT_PARAMS_VAL_SCREEN_LAND = "ext_params_val_screen_land";
    public static final String ZIM_EXT_PARAMS_VAL_SCREEN_PORT = "ext_params_val_screen_port";
    public static final String ZIM_EXT_PARAMS_VAL_USE_VIDEO_FALSE = "false";
    public static final String ZIM_EXT_PARAMS_VAL_USE_VIDEO_TRUE = "true";
    public static final int ZIM_EXT_PARAMS_VAL_ZIM_EXT_PARAMS_CONFIG_ASSETS_NAME = 2;
    public static final int ZIM_EXT_PARAMS_VAL_ZIM_EXT_PARAMS_CONFIG_FILE_JSON = 0;
    public static final int ZIM_EXT_PARAMS_VAL_ZIM_EXT_PARAMS_CONFIG_FILE_PATH = 1;
    public String ZIM_EXT_PARAMS_KEY_LANGUAGE = IDTFacade.ZIM_EXT_PARAMS_KEY_LANGUAGE;
    public String ZIM_EXT_PARAMS_LAN_VAL_EN = IDTFacade.ZIM_EXT_PARAMS_LAN_VAL_EN;
    public String ZIM_EXT_PARAMS_LAN_VAL_IN = IDTFacade.ZIM_EXT_PARAMS_LAN_VAL_IN;
    public String ZIM_EXT_PARAMS_LAN_VAL_JA = IDTFacade.ZIM_EXT_PARAMS_LAN_VAL_JA;
    public String ZIM_EXT_PARAMS_LAN_VAL_ko = IDTFacade.ZIM_EXT_PARAMS_LAN_VAL_KO;
    public String ZIM_EXT_PARAMS_LAN_VAL_zh = IDTFacade.ZIM_EXT_PARAMS_LAN_VAL_ZH;
    public String ZIM_EXT_PARAMS_LAN_VAL_zh_hk = IDTFacade.ZIM_EXT_PARAMS_LAN_VAL_ZH_HK;
    public String ZIM_EXT_PARAMS_LAN_VAL_zh_tw = IDTFacade.ZIM_EXT_PARAMS_LAN_VAL_ZH_TW;
    private DTFacade facade;

    public ZIMFacade(Context context) {
        this.facade = DTFacadeBuilder.create(context);
    }

    public static String getMetaInfos(Context context) {
        return getMetaInfos(context, null);
    }

    public static String getSdkVersion() {
        return ToygerConst.TOYGER_SDK_VERSION;
    }

    public static int install(Context context) {
        return installCommon(context, false);
    }

    private static int installCommon(Context context, boolean z) {
        HashMap map = new HashMap();
        map.put("isIPv6", Boolean.valueOf(z));
        return DTFacade.init(context, map);
    }

    public static int installIPv6(Context context) {
        return installCommon(context, true);
    }

    public static void preload(Context context, Map<String, Object> map, APICallback<String> aPICallback) {
        DTFacade.preload(context, map, aPICallback);
    }

    public static void reportCrash(String str, final ZIMCrashCallback zIMCrashCallback) {
        DTFacadeExt.reportCrash(str, zIMCrashCallback == null ? null : new IDTCrashCallback() { // from class: com.alipay.face.api.ZIMFacade.2
            @Override // com.dtf.face.api.IDTCrashCallback
            public void onError() {
                zIMCrashCallback.onError();
            }

            @Override // com.dtf.face.api.IDTCrashCallback
            public void onSuccess() {
                zIMCrashCallback.onSuccess();
            }
        });
    }

    @Deprecated
    public void cleanResource() {
        release();
    }

    public void release() {
        DTFacade dTFacade = this.facade;
        if (dTFacade != null) {
            dTFacade.release();
        }
    }

    public void setCustomLoadingFragment(Class<? extends IDTLoadingFragment> cls) {
        DTFacadeExt.setCustomLoadingFragment(cls);
    }

    public String setCustomTxtConfig(int i, String str) {
        return DTFacadeExt.setCustomTxtConfig(i, str);
    }

    public String setCustomUIConfig(int i, String str) {
        return DTFacadeExt.setCustomUIConfig(i, str);
    }

    public void setCustomUIListener(ZIMUICustomListener zIMUICustomListener) {
        DTFacadeExt.setCustomUIListener(zIMUICustomListener);
    }

    public void setCustomZimFragment(Class<? extends IDTFragment> cls) {
        DTFacadeExt.setCustomFragment(cls);
    }

    public void updateContext(Context context) {
        this.facade.updateContext(context);
    }

    public void verify(String str, boolean z, ZIMCallback zIMCallback) {
        verify(str, z, null, zIMCallback);
    }

    public static String getMetaInfos(Context context, Map<String, Object> map) {
        String metaInfo = DTFacade.getMetaInfo(context, map);
        try {
            JSONObject object = JSONObject.parseObject(metaInfo);
            if (object == null) {
                return metaInfo;
            }
            object.remove("guardToken");
            return object.toJSONString();
        } catch (Throwable unused) {
            return metaInfo;
        }
    }

    public void verify(String str, boolean z, HashMap<String, String> map, final ZIMCallback zIMCallback) {
        this.facade.verify(str, z, map, new IDTCallback() { // from class: com.alipay.face.api.ZIMFacade.1
            @Override // com.dtf.face.api.IDTCallback
            public boolean response(DTResponse dTResponse) {
                ZIMResponse zIMResponse = new ZIMResponse();
                if (dTResponse != null) {
                    zIMResponse.code = dTResponse.code;
                    zIMResponse.reason = dTResponse.reason;
                    zIMResponse.msg = dTResponse.msg;
                    zIMResponse.id = dTResponse.id;
                    zIMResponse.deviceToken = dTResponse.deviceToken;
                    zIMResponse.videoFilePath = dTResponse.videoFilePath;
                    zIMResponse.bitmap = dTResponse.bitmap;
                    zIMResponse.ocrFrontBitmap = dTResponse.ocrFrontBitmap;
                    zIMResponse.ocrBackBitmap = dTResponse.ocrBackBitmap;
                    zIMResponse.lastBitmap = dTResponse.lastBitmap;
                    zIMResponse.faceImageContent = dTResponse.faceImageContent;
                    zIMResponse.retMessageSub = dTResponse.retMessageSub;
                    zIMResponse.extInfo = dTResponse.extInfo;
                }
                ZIMCallback zIMCallback2 = zIMCallback;
                if (zIMCallback2 != null) {
                    return zIMCallback2.response(zIMResponse);
                }
                return true;
            }
        });
    }
}
