package com.dtf.face.utils;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Color;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.Base64;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.dtf.face.ToygerConfig;
import com.dtf.face.ToygerConst;
import com.dtf.face.config.CustomUIConfig;
import com.dtf.face.config.FaceConfig;
import com.dtf.face.config.GuideConfig;
import com.dtf.face.log.RecordService;
import com.dtf.face.ui.overlay.CommAlertOverlay;
import io.rong.rtslog.RtsLogConst;
import java.io.File;
import java.io.FileInputStream;
import java.io.InputStream;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes.dex */
public class CustomConfigUtil {
    public static FaceConfig faceConfig = new FaceConfig();
    public static GuideConfig guideConfig = new GuideConfig();
    public static JSONObject docConfig = new JSONObject();
    public static JSONObject nfcConfig = new JSONObject();

    public static class DialogConfig {
        public int titleColor = 1;
        public int msgColor = 1;
        public int confirmColor = 1;
        public int cancelColor = 1;
        public float bgAlpha = 0.25f;
    }

    public static void applyDialogConfig(CommAlertOverlay commAlertOverlay, DialogConfig dialogConfig) {
        int i = dialogConfig.titleColor;
        if (1 != i) {
            commAlertOverlay.setTitleColor(i);
        }
        int i2 = dialogConfig.msgColor;
        if (1 != i2) {
            commAlertOverlay.setMsgColor(i2);
        }
        int i3 = dialogConfig.confirmColor;
        if (1 != i3) {
            commAlertOverlay.setConfirmColor(i3);
        }
        int i4 = dialogConfig.cancelColor;
        if (1 != i4) {
            commAlertOverlay.setCancelColor(i4);
        }
        commAlertOverlay.setBackgroundShadowAlpha(dialogConfig.bgAlpha);
    }

    public static Bitmap base64ToBitmap(String str) {
        try {
            byte[] bArrDecode = Base64.decode(str, 0);
            return BitmapFactory.decodeByteArray(bArrDecode, 0, bArrDecode.length);
        } catch (Throwable unused) {
            return null;
        }
    }

    public static boolean checkAlpha(JSONObject jSONObject, String str, StringBuilder sb) {
        try {
            Double dValueOf = Double.valueOf(Double.parseDouble(jSONObject.getString(str)));
            if (dValueOf.doubleValue() >= 0.0d) {
                if (dValueOf.doubleValue() <= 1.0d) {
                    return true;
                }
            }
        } catch (Throwable unused) {
        }
        sb.append(str).append("非法.\n");
        return false;
    }

    public static boolean checkBase64(JSONObject jSONObject, String str, StringBuilder sb) {
        try {
            String string = jSONObject.getString(str);
            if (TextUtils.isEmpty(string) || string.startsWith("data:image/jpeg;base64,") || string.startsWith("data:image/jpg;base64,") || string.startsWith("data:image/png;base64,")) {
                return true;
            }
            sb.append(str).append("图片base64格式不支持.\n");
            return false;
        } catch (Throwable unused) {
        }
        return true;
    }

    public static boolean colorCheck(JSONObject jSONObject, String str, StringBuilder sb) {
        try {
            Color.parseColor(jSONObject.getString(str));
            return true;
        } catch (Throwable unused) {
            sb.append(str).append("非法.\n");
            return false;
        }
    }

    public static Bitmap getAudioOffBitmap() {
        return getCustomUIBitmap(faceConfig.getAudioOffIconBase64(), faceConfig.getAudioOffIconPath());
    }

    public static Bitmap getAudioOnBitmap() {
        return getCustomUIBitmap(faceConfig.getAudioOnIconBase64(), faceConfig.getAudioOnIconPath());
    }

    public static Drawable getCustomDrawable(String str, String str2) {
        return getCustomDrawable(-1, str, str2);
    }

    public static Bitmap getCustomFaceExitBitmap() {
        return getCustomUIBitmap(faceConfig.getExitIconBase64(), faceConfig.getExitIconPath());
    }

    public static Bitmap getCustomFaceNoticeBitmap() {
        return getCustomUIBitmap(faceConfig.getNoticeIconBase64(), faceConfig.getNoticeIconPath());
    }

    public static Bitmap getCustomUIBitmap(String str, String str2) {
        Bitmap bitmapBase64ToBitmap;
        if (TextUtils.isEmpty(str)) {
            bitmapBase64ToBitmap = null;
        } else {
            String[] strArrSplit = str.split(RtsLogConst.COMMA);
            if (strArrSplit.length > 1) {
                str = strArrSplit[1];
            }
            bitmapBase64ToBitmap = base64ToBitmap(str);
        }
        if (bitmapBase64ToBitmap != null || TextUtils.isEmpty(str2)) {
            return bitmapBase64ToBitmap;
        }
        try {
            File file = new File(str2);
            return BitmapFactory.decodeStream(file.exists() ? new FileInputStream(file) : ToygerConfig.getInstance().getContext().getAssets().open(str2));
        } catch (Exception unused) {
            return bitmapBase64ToBitmap;
        }
    }

    public static DialogConfig getFaceDialogConfig(Context context, String str, int i, int i2) {
        DialogConfig dialogConfig = new DialogConfig();
        if (ToygerConst.ZcodeConstants.ZCODE_FACE_INTERRUPT.equals(str)) {
            dialogConfig = faceConfig.getDialogInterruptConfig(context, i, i2);
        } else if (ToygerConst.ZcodeConstants.ZCODE_USER_BACK.equals(str)) {
            dialogConfig = faceConfig.getDialogExitConfig(context, i, i2);
        } else if (ToygerConst.ZcodeConstants.ZCODE_NET_INIT_ERROR.equals(str) || ToygerConst.ZcodeConstants.ZCODE_NET_OVER_RATE_LIMIT.equals(str) || ToygerConst.ZcodeConstants.ZCODE_NET_UPLOAD_IMAGE_ERROR.equals(str) || ToygerConst.ZcodeConstants.ZCODE_NET_VERIFY_ERROR.equals(str) || ToygerConst.ZcodeConstants.ZCODE_NETWORK_TIMEOUT.equals(str) || ToygerConst.ZcodeConstants.ZCODE_NETWORK_ERROR.equals(str)) {
            dialogConfig = faceConfig.getDialogNetworkFailedConfig(context, i);
        } else if (ToygerConst.ZcodeConstants.ZCODE_INIT_TOYGER_ERROR.equals(str) || ToygerConst.ZcodeConstants.ZCODE_LIVENESS_ERROR.equals(str) || ToygerConst.ZcodeConstants.ZCODE_MODEL_LOAD_ERROR.equals(str)) {
            dialogConfig = faceConfig.getDialogSDKErrConfig(context, i);
        } else if (ToygerConst.ZcodeConstants.ZCODE_ERROR_CAMERA_OPEN_FAILED.equals(str) || ToygerConst.ZcodeConstants.ZCODE_ERROR_CAMERA_STREAM_ERROR.equals(str)) {
            dialogConfig = faceConfig.getDialogCamOpenFailedConfig(context, i);
        } else if (ToygerConst.ZcodeConstants.ZCODE_OS_VERSION_LOW.equals(str) || ToygerConst.ZcodeConstants.ZCODE_UNSUPPORTED_CPU.equals(str) || ToygerConst.ZcodeConstants.ZCODE_ERROR_CAMERA_NO_DEVICE.equals(str) || ToygerConst.ZcodeConstants.ZCODE_NO_FRANT_CAMERA.equals(str)) {
            dialogConfig = faceConfig.getDialogArchSysFailedConfig(context, i);
        } else if (ToygerConst.ZcodeConstants.ZCODE_OVER_TIME.equals(str)) {
            dialogConfig = faceConfig.getDialogTimeOutConfig(context, i);
        } else if (ToygerConst.ZcodeConstants.ZCODE_OUT_TIME.equals(str)) {
            dialogConfig = faceConfig.getDialogTooManyRetriesConfig(context, i);
        }
        dialogConfig.bgAlpha = (float) faceConfig.getDialogBgAlpha();
        return dialogConfig;
    }

    public static Bitmap getFaceSubmitIcon() {
        return getCustomUIBitmap(faceConfig.getSubmitLoadingIconBase64(), faceConfig.getSubmitLoadingIconPath());
    }

    public static DialogConfig getGuideDialogConfig(Context context, String str, int i, int i2) {
        DialogConfig dialogConfig = new DialogConfig();
        GuideConfig guideConfig2 = guideConfig;
        return (ToygerConst.ZcodeConstants.ZCODE_NO_AUDIO_PERMISSION.equals(str) || ToygerConst.ZcodeConstants.ZCODE_NO_CAMERA_PERMISSION.equals(str)) ? guideConfig2.getDialogPermissionFailedConfig(context, i) : (ToygerConst.ZcodeConstants.ZCODE_NET_INIT_ERROR.equals(str) || ToygerConst.ZcodeConstants.ZCODE_NETWORK_TIMEOUT.equals(str) || ToygerConst.ZcodeConstants.ZCODE_NETWORK_ERROR.equals(str) || ToygerConst.ZcodeConstants.ZCODE_NET_OVER_RATE_LIMIT.equals(str) || ToygerConst.ZcodeConstants.ZCODE_NET_MODEL_DOWNLOAD_FAILED.equals(str)) ? guideConfig2.getDialogNetworkFailedConfig(context, i) : (ToygerConst.ZcodeConstants.ZCODE_ERROR_CAMERA_NO_DEVICE.equals(str) || ToygerConst.ZcodeConstants.ZCODE_ERROR_CAMERA_STREAM_ERROR.equals(str) || ToygerConst.ZcodeConstants.ZCODE_NO_FRANT_CAMERA.equals(str) || ToygerConst.ZcodeConstants.ZCODE_OS_VERSION_LOW.equals(str) || ToygerConst.ZcodeConstants.ZCODE_UNSUPPORTED_CPU.equals(str)) ? guideConfig2.getDialogSupportFailedConfig(context, i) : ToygerConst.ZcodeConstants.ZCODE_USER_BACK.equals(str) ? guideConfig2.getDialogExitConfig(context, i, i2) : dialogConfig;
    }

    public static Bitmap getGuideTitleBackBitmap() {
        return getCustomUIBitmap(guideConfig.getTitleBackBase64(), guideConfig.getTitleBackPath());
    }

    public static Bitmap getGuideTitleCloseBitmap() {
        return getCustomUIBitmap(guideConfig.getTitleCloseBase64(), guideConfig.getTitleClosePath());
    }

    public static void reset() {
        guideConfig = new GuideConfig();
        faceConfig = new FaceConfig();
        docConfig = new JSONObject();
        nfcConfig = new JSONObject();
    }

    /* JADX WARN: Can't wrap try/catch for region: R(8:(2:4|(2:6|7)(1:8))(2:11|(1:13)(10:(2:49|50)|16|17|59|18|54|(9:20|56|21|(4:23|(1:25)|61|26)|27|(4:29|(2:32|30)|62|33)|34|(1:36)|37)(1:40)|53|44|45))|59|18|54|(0)(0)|53|44|45) */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x00d1, code lost:
    
        r8 = th;
     */
    /* JADX WARN: Removed duplicated region for block: B:20:0x004a A[Catch: all -> 0x00d1, TRY_ENTER, TRY_LEAVE, TryCatch #0 {all -> 0x00d1, blocks: (B:20:0x004a, B:40:0x00c7), top: B:54:0x0048 }] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00c7 A[Catch: all -> 0x00d1, TRY_ENTER, TRY_LEAVE, TryCatch #0 {all -> 0x00d1, blocks: (B:20:0x004a, B:40:0x00c7), top: B:54:0x0048 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static CustomUIConfig setCustomConfig(int i, String str) {
        String strInput2String;
        JSONObject object;
        CustomUIConfig customUIConfig = new CustomUIConfig();
        try {
            try {
                if (2 == i) {
                    InputStream inputStreamOpen = ToygerConfig.getInstance().getContext().getAssets().open(str);
                    if (inputStreamOpen == null) {
                        customUIConfig.setErrMsg("文件不存在");
                        return customUIConfig;
                    }
                    strInput2String = InputStreamUtils.input2String(inputStreamOpen);
                } else {
                    if (1 != i) {
                        if (i != 0) {
                            customUIConfig.setErrMsg("参数类型非法");
                            return customUIConfig;
                        }
                        StringBuilder sb = new StringBuilder();
                        new JSONObject();
                        object = JSONObject.parseObject(str);
                        if (object == null) {
                            CustomUIConfig customUIConfig2 = (CustomUIConfig) JSON.toJavaObject(object, CustomUIConfig.class);
                            try {
                                faceConfig = customUIConfig2.getFaceConfig();
                                guideConfig = customUIConfig2.getGuideConfig();
                                docConfig = customUIConfig2.getDocConfig();
                                nfcConfig = customUIConfig2.getNfcConfig();
                                JSONObject jSONObject = object.getJSONObject("faceConfig");
                                if (jSONObject != null) {
                                    Field[] declaredFields = FaceConfig.class.getDeclaredFields();
                                    ArrayList arrayList = new ArrayList();
                                    for (Field field : declaredFields) {
                                        arrayList.add(field.getName());
                                    }
                                    valueCheck(arrayList, jSONObject, sb);
                                }
                                JSONObject jSONObject2 = object.getJSONObject("guideConfig");
                                if (jSONObject2 != null) {
                                    Iterator<String> it = valueCheck(null, jSONObject2, sb).iterator();
                                    while (it.hasNext()) {
                                        jSONObject2.remove(it.next());
                                    }
                                    ToygerConfig.getInstance().setJsonCustomGuideConfig(jSONObject2);
                                }
                                JSONObject jSONObject3 = object.getJSONObject("docConfig");
                                if (jSONObject3 != null) {
                                    valueCheck(null, jSONObject3, sb);
                                }
                                customUIConfig = customUIConfig2;
                            } catch (Throwable th) {
                                th = th;
                                customUIConfig = customUIConfig2;
                                sb.append(RecordService.getStackTraceString(th));
                                RecordService.getInstance().recordException(th);
                                customUIConfig.setErrMsg(sb.toString());
                                return customUIConfig;
                            }
                        } else {
                            sb.append("格式非法.");
                            customUIConfig.setValid(false);
                        }
                        customUIConfig.setErrMsg(sb.toString());
                        return customUIConfig;
                    }
                    strInput2String = InputStreamUtils.input2String(new FileInputStream(str));
                }
                object = JSONObject.parseObject(str);
                if (object == null) {
                }
                customUIConfig.setErrMsg(sb.toString());
                return customUIConfig;
            } catch (Throwable th2) {
                customUIConfig.setErrMsg(RecordService.getStackTraceString(th2));
                customUIConfig.setValid(false);
                return customUIConfig;
            }
            str = strInput2String;
            StringBuilder sb2 = new StringBuilder();
            new JSONObject();
        } catch (Throwable th3) {
            customUIConfig.setErrMsg(RecordService.getStackTraceString(th3));
            return customUIConfig;
        }
    }

    public static List<String> valueCheck(List<String> list, JSONObject jSONObject, StringBuilder sb) {
        ArrayList arrayList = new ArrayList();
        if (jSONObject == null) {
            return arrayList;
        }
        for (String str : jSONObject.keySet()) {
            if (list != null && !list.contains(str)) {
                sb.append(str + "没有匹配.\n");
            }
            if (str.contains("Color") && !colorCheck(jSONObject, str, sb)) {
                arrayList.add(str);
            }
            if (str.contains("Alpha") && !checkAlpha(jSONObject, str, sb)) {
                arrayList.add(str);
            }
            if (str.contains("Base64") && !checkBase64(jSONObject, str, sb)) {
                arrayList.add(str);
            }
        }
        return arrayList;
    }

    public static Drawable getCustomDrawable(int i, String str, String str2) {
        Bitmap customUIBitmap = getCustomUIBitmap(str, str2);
        if (customUIBitmap != null) {
            return new BitmapDrawable(customUIBitmap);
        }
        if (i == -1) {
            return null;
        }
        return ResourceUtil.getDrawable(ToygerConfig.getInstance().getContext(), i);
    }
}
