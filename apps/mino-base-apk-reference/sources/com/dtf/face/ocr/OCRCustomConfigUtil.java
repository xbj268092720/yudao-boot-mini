package com.dtf.face.ocr;

import android.app.Fragment;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import com.alibaba.fastjson.JSON;
import com.dtf.face.ToygerConst;
import com.dtf.face.log.RecordService;
import com.dtf.face.ocr.ui.custom.DocConfig;
import com.dtf.face.utils.CustomConfigUtil;
import faceverify.g0;

/* loaded from: classes.dex */
public class OCRCustomConfigUtil {
    private static DocConfig docConfig = null;
    private static boolean hasParsed = false;
    private static OCRCustomConfigUtil ocrCustomConfig;
    private Class<? extends Fragment> ocrContentFragment;
    private Class<? extends Fragment> ocrTakePhotoFragment;

    public static Drawable getChooseEnterIconBitmap() {
        return CustomConfigUtil.getCustomDrawable(getDocConfig().getChooseEnterIconBase64(), getDocConfig().getChooseEnterIconPath());
    }

    public static DocConfig getDocConfig() {
        if (!hasParsed) {
            synchronized (OCRCustomConfigUtil.class) {
                docConfig = (DocConfig) JSON.toJavaObject(CustomConfigUtil.docConfig, DocConfig.class);
                hasParsed = true;
            }
        }
        if (docConfig == null) {
            docConfig = new DocConfig();
        }
        return docConfig;
    }

    public static CustomConfigUtil.DialogConfig getDocDialogConfig(Context context, String str) {
        return (ToygerConst.ZcodeConstants.ZCODE_OCR_NET_ERROR.equals(str) || ToygerConst.ZcodeConstants.ZCODE_NET_OVER_RATE_LIMIT.equals(str)) ? getDocConfig().getDialogNetworkErrConfig(context) : ToygerConst.ZcodeConstants.ZCODE_USER_BACK.equals(str) ? getDocConfig().getDialogExitConfig(context) : ToygerConst.ZcodeConstants.ZCODE_OCR_IDENTITY_MAX_COUNT.equals(str) ? getDocConfig().getDialogFailTooManyConfig(context) : ToygerConst.ZcodeConstants.ZCODE_NO_CAMERA_PERMISSION.equals(str) ? getDocConfig().getDialogNoPermissionConfig(context) : new CustomConfigUtil.DialogConfig();
    }

    public static OCRCustomConfigUtil getInstance() {
        if (ocrCustomConfig == null) {
            synchronized (OCRCustomConfigUtil.class) {
                if (ocrCustomConfig == null) {
                    ocrCustomConfig = new OCRCustomConfigUtil();
                }
            }
        }
        return ocrCustomConfig;
    }

    public static Bitmap getLivenessGuideImg() {
        return CustomConfigUtil.getCustomUIBitmap(getDocConfig().getLivenessImgBase64(), getDocConfig().getLivenessImgPath());
    }

    public static Drawable getOCRBackDefaultBitmap() {
        return CustomConfigUtil.getCustomDrawable(getDocConfig().getBackDefaultImgBase64(), getDocConfig().getBackDefaultImgPath());
    }

    public static Drawable getOCRConfirmIcon() {
        return CustomConfigUtil.getCustomDrawable(getDocConfig().getPhotoConfirmIconBase64(), getDocConfig().getPhotoConfirmIconPath());
    }

    public static Drawable getOCRFlashOffIcon() {
        return CustomConfigUtil.getCustomDrawable(getDocConfig().getFlashOffIconBase64(), getDocConfig().getFlashOffIconPath());
    }

    public static Drawable getOCRFlashOnIcon() {
        return CustomConfigUtil.getCustomDrawable(getDocConfig().getFlashOnIconBase64(), getDocConfig().getFlashOnIconPath());
    }

    public static Drawable getOCRFrontDefaultBitmap() {
        return CustomConfigUtil.getCustomDrawable(getDocConfig().getFrontDefaultImgBase64(), getDocConfig().getFrontDefaultImgPath());
    }

    public static Bitmap getOCRIdentifyFailCloseIcon() {
        return CustomConfigUtil.getCustomUIBitmap(getDocConfig().getDialogIdentifyFailExitIconBase64(), getDocConfig().getDialogIdentifyFailExitIconPath());
    }

    public static Bitmap getOCRIdentifyFailImgBitmap() {
        return CustomConfigUtil.getCustomUIBitmap(getDocConfig().getDialogIdentifyFailImgBase64(), getDocConfig().getDialogIdentifyFailImgPath());
    }

    public static Drawable getOCRInfoCleanIcon() {
        return CustomConfigUtil.getCustomDrawable(getDocConfig().getCleanIconBase64(), getDocConfig().getCleanIconPath());
    }

    public static Bitmap getOCRInfoExitIcon() {
        return CustomConfigUtil.getCustomUIBitmap(getDocConfig().getExitIconBase64(), getDocConfig().getExitIconPath());
    }

    public static Drawable getOCRInfoNoticeIcon() {
        return CustomConfigUtil.getCustomDrawable(getDocConfig().getInfoNoticeIconBase64(), getDocConfig().getInfoNoticeIconPath());
    }

    public static Bitmap getOCRLivenessLoadingBitmap() {
        return CustomConfigUtil.getCustomUIBitmap(getDocConfig().getLivenessLoadingImgBase64(), getDocConfig().getLivenessLoadingImgPath());
    }

    public static Bitmap getOCRRequireCloseIcon() {
        return CustomConfigUtil.getCustomUIBitmap(getDocConfig().getTakeRequestExitIconBase64(), getDocConfig().getTakeRequestExitIconPath());
    }

    public static Bitmap getOCRRequireImgBitmap() {
        return CustomConfigUtil.getCustomUIBitmap(getDocConfig().getTakeRequestImgBase64(), getDocConfig().getTakeRequestImgPath());
    }

    public static Drawable getOCRRetakeTakeIcon() {
        return CustomConfigUtil.getCustomDrawable(getDocConfig().getPhotoRetakeIconBase64(), getDocConfig().getPhotoRetakeIconPath());
    }

    public static Drawable getOCRStageDefault() {
        return CustomConfigUtil.getCustomDrawable(getDocConfig().getStageDefaultBgBase64(), getDocConfig().getStageDefaultBgPath());
    }

    public static Drawable getOCRStageDone() {
        return CustomConfigUtil.getCustomDrawable(getDocConfig().getStageDoneBgBase64(), getDocConfig().getStageDoneBgPath());
    }

    public static Drawable getOCRStageSelected() {
        return CustomConfigUtil.getCustomDrawable(getDocConfig().getStageSelectedBgBase64(), getDocConfig().getStageSelectedBgPath());
    }

    public static Drawable getOCRTakePhotoExitIcon() {
        return CustomConfigUtil.getCustomDrawable(getDocConfig().getTakePhotoExitIconBase64(), getDocConfig().getTakePhotoExitIconPath());
    }

    public static Drawable getOCRTakePhotoIcon() {
        return CustomConfigUtil.getCustomDrawable(getDocConfig().getTakePhotoIconBase64(), getDocConfig().getTakePhotoIconPath());
    }

    public Class<? extends Fragment> getOcrContentFragment() {
        return this.ocrContentFragment;
    }

    public Class<? extends Fragment> getOcrTakePhotoFragment() {
        return this.ocrTakePhotoFragment;
    }

    public void release() {
        this.ocrContentFragment = null;
        this.ocrTakePhotoFragment = null;
        docConfig = null;
        hasParsed = false;
    }

    public void setOcrContentFragment(Class<? extends Fragment> cls) {
        this.ocrContentFragment = cls;
        if (cls != null) {
            RecordService.getInstance().recordEvent(2, "customContent", "type", g0.BLOB_ELEM_TYPE_DOC, "msg", "ocrContent", "className", cls.getName());
        }
    }

    public void setOcrTakePhotoFragment(Class<? extends Fragment> cls) {
        this.ocrTakePhotoFragment = cls;
        if (cls != null) {
            RecordService.getInstance().recordEvent(2, "customContent", "type", g0.BLOB_ELEM_TYPE_DOC, "msg", "ocrTakePhoto", "className", cls.getName());
        }
    }
}
