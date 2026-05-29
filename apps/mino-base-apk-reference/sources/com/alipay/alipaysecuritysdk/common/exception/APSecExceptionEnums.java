package com.alipay.alipaysecuritysdk.common.exception;

import face.security.device.api.FaceSecCode;

/* loaded from: classes.dex */
public enum APSecExceptionEnums {
    UNSUPPORTED_FUNCTION(10001, "unsupport"),
    CONTEXT_NULL(FaceSecCode.SC_NOT_PERMISSION, "context is null, you must call APSecuritySdk.init"),
    BIZTOKEN_NULL(FaceSecCode.SC_UNKNOWN_ERROR, "bizToken is null，you must call APSecuritySdk.getInstance().init() and set bizToken"),
    BACKGROUND_RUNNING(FaceSecCode.SC_NETWORK_ERROR, "The process is running in the background. It is prohibited to call the device information collection method"),
    DEVICE_COLOR_MODULE_NULL(FaceSecCode.SC_NETWORK_ERROR_EMPTY, "device color module is NULL!"),
    SCENE_NULL(FaceSecCode.SC_NETWORK_ERROR_INVALID, "scene is NULL!"),
    SCENE_RISK_BUILD_RESULT_ERR(FaceSecCode.SC_PARSE_SRV_CFG_ERROR, "get scene risk error!");

    private int errorCode;
    private String errorMsg;

    APSecExceptionEnums(int i, String str) {
        this.errorCode = i;
        this.errorMsg = str;
    }

    public int getErrorCode() {
        return this.errorCode;
    }

    public String getErrorMsg() {
        return this.errorMsg;
    }
}
