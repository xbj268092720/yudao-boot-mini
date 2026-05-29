package com.dtf.face.nfc.ui;

import android.graphics.drawable.Drawable;
import com.alibaba.fastjson.JSON;
import com.dtf.face.nfc.R;
import com.dtf.face.utils.CustomConfigUtil;
import com.dtf.face.utils.ResourceUtil;

/* loaded from: classes.dex */
public class NFCCustomConfigUtil {
    private static boolean hasParsed = false;
    private static NFCConfig nfcConfig;
    private static NFCCustomConfigUtil nfcCustomConfig;

    public static NFCConfig getNFCConfig() {
        if (!hasParsed) {
            synchronized (NFCCustomConfigUtil.class) {
                try {
                    nfcConfig = (NFCConfig) JSON.toJavaObject(CustomConfigUtil.nfcConfig, NFCConfig.class);
                } finally {
                    hasParsed = true;
                }
                hasParsed = true;
            }
        }
        if (nfcConfig == null) {
            nfcConfig = new NFCConfig();
        }
        return nfcConfig;
    }

    public static NFCCustomConfigUtil getInstance() {
        if (nfcCustomConfig == null) {
            synchronized (NFCCustomConfigUtil.class) {
                if (nfcCustomConfig == null) {
                    nfcCustomConfig = new NFCCustomConfigUtil();
                }
            }
        }
        return nfcCustomConfig;
    }

    public static Drawable getReadDialogSuccessIconBitmap() {
        return CustomConfigUtil.getCustomDrawable(ResourceUtil.getResourceID("dtf_read_success"), getNFCConfig().getReadDialogSuccessIconBase64(), getNFCConfig().getReadDialogSuccessIconPath());
    }

    public static Drawable getReadDialogErrIconBitmap() {
        return CustomConfigUtil.getCustomDrawable(ResourceUtil.getResourceID("dtf_read_error"), getNFCConfig().getReadDialogErrIconBase64(), getNFCConfig().getReadDialogErrIconPath());
    }

    public static Drawable getReadingAnimBgBitmap() {
        return CustomConfigUtil.getCustomDrawable(ResourceUtil.getResourceID("dtf_nfc_reading_bg"), getNFCConfig().getReadingAnimBgBase64(), getNFCConfig().getReadingAnimBgPath());
    }

    public static Drawable getAnimPassportPortBitmap() {
        return CustomConfigUtil.getCustomDrawable(R.mipmap.dtf_nfc_passport, getNFCConfig().getAnimPassportBase64(), getNFCConfig().getAnimPassportPath());
    }

    public static Drawable getAnimFingerBitmap() {
        return CustomConfigUtil.getCustomDrawable(ResourceUtil.getResourceID("dtf_finger"), getNFCConfig().getAnimFingerBase64(), getNFCConfig().getAnimFingerPath());
    }

    public static Drawable getAnimIDCardBitmap() {
        return CustomConfigUtil.getCustomDrawable(ResourceUtil.getResourceID("dtf_idcard"), getNFCConfig().getAnimIDCardBase64(), getNFCConfig().getAnimIDCardPath());
    }

    public static Drawable getReadExitIconBitmap() {
        return CustomConfigUtil.getCustomDrawable(R.mipmap.dtf_face_black_close, getNFCConfig().getReadExitIconBase64(), getNFCConfig().getReadExitIconPath());
    }

    public static Drawable getReadBackIconBitmap() {
        return CustomConfigUtil.getCustomDrawable(R.mipmap.dtf_left_arrow, getNFCConfig().getReadBackIconBase64(), getNFCConfig().getReadBackIconPath());
    }

    public static Drawable getChooseIconBitmap() {
        return CustomConfigUtil.getCustomDrawable(R.mipmap.dtf_right_arrow, getNFCConfig().getChooseIconBase64(), getNFCConfig().getChooseIconPath());
    }

    public static Drawable getConfigExitBitmap() {
        return CustomConfigUtil.getCustomDrawable(R.mipmap.dtf_face_black_close, getNFCConfig().getConfigExitIconBase64(), getNFCConfig().getConfigExitIconPath());
    }

    public static Drawable getLoadingIconBitmap() {
        return CustomConfigUtil.getCustomDrawable(getNFCConfig().getVerifyLoadingBase64(), getNFCConfig().getVerifyLoadingPath());
    }

    public static Drawable getPositionCloseIconDrawable(int resourceId) {
        return CustomConfigUtil.getCustomDrawable(resourceId, getNFCConfig().getClosePositionHintIconBase64(), getNFCConfig().getClosePositionHintIconPath());
    }

    public static Drawable getPositionEntryDrawable() {
        return CustomConfigUtil.getCustomDrawable(R.mipmap.dtf_nfc_ic_question, getNFCConfig().getPositionEntryBase64(), getNFCConfig().getPositionEntryPath());
    }

    public void release() {
        nfcConfig = null;
        hasParsed = false;
    }
}
