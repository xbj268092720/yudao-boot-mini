package com.dtf.face.config;

import android.content.Context;
import com.dtf.face.ToygerConfig;
import com.dtf.face.baseverify.R;
import com.dtf.face.utils.CustomConfigUtil;
import com.dtf.face.utils.ResourceUtil;

/* loaded from: classes.dex */
public class FaceConfig {
    private String audioOffIconBase64;
    private String audioOffIconPath;
    private String audioOnIconBase64;
    private String audioOnIconPath;
    private String circleTxtBgAlpha;
    private String circleTxtColor;
    private String dialogArchSysFailedConfirmColor;
    private String dialogArchSysFailedMsgColor;
    private String dialogArchSysFailedTitleColor;
    private String dialogBgAlpha;
    private String dialogCamOpenFailedCancelColor;
    private String dialogCamOpenFailedConfirmColor;
    private String dialogCamOpenFailedMsgColor;
    private String dialogCamOpenFailedTitleColor;
    private String dialogCancelBgColor;
    private String dialogConfirmBgColor;
    private String dialogExitCancelColor;
    private String dialogExitConfirmColor;
    private String dialogExitMsgColor;
    private String dialogExitTitleColor;
    private String dialogInterruptCancelColor;
    private String dialogInterruptConfirmColor;
    private String dialogInterruptMsgColor;
    private String dialogInterruptTitleColor;
    private String dialogNetworkFailedConfirmColor;
    private String dialogNetworkFailedMsgColor;
    private String dialogNetworkFailedTitleColor;
    private String dialogSDKErrConfirmColor;
    private String dialogSDKErrMsgColor;
    private String dialogSDKErrTitleColor;
    private String dialogTimeOutConfirmColor;
    private String dialogTimeOutMsgColor;
    private String dialogTimeOutTitleColor;
    private String dialogTooManyRetriesConfirmColor;
    private String dialogTooManyRetriesMsgColor;
    private String dialogTooManyRetriesTitleColor;
    private String exitIconBase64;
    private String exitIconPath;
    private String faceBgColor;
    private String faceProgressEndColor;
    private String faceProgressStartColor;
    private String faceTitleColor;
    private String noticeBgColor;
    private String noticeIconBase64;
    private String noticeIconPath;
    private String noticeTxtColor;
    private String submitLoadingIconBase64;
    private String submitLoadingIconPath;
    private String submitTextColor;
    private String suitableExitBtnColor;
    private String suitableExitTxtColor;

    public String getAudioOffIconBase64() {
        return this.audioOffIconBase64;
    }

    public String getAudioOffIconPath() {
        return this.audioOffIconPath;
    }

    public String getAudioOnIconBase64() {
        return this.audioOnIconBase64;
    }

    public String getAudioOnIconPath() {
        return this.audioOnIconPath;
    }

    public int getCircleTxtBgColor(Context context) {
        String str = this.circleTxtBgAlpha;
        double dimension = str != null ? Double.parseDouble(str) : -1.0d;
        if (dimension < 0.0d || dimension > 1.0d) {
            dimension = ResourceUtil.getDimension(context, R.dimen.dtf_face_message_code_alpha) / 100.0f;
            if (ToygerConfig.getInstance().isElemUI()) {
                dimension = 0.0d;
            }
        }
        String hexString = Integer.toHexString((int) (dimension * 255.0d));
        StringBuilder sb = new StringBuilder("#");
        if ("0".equals(hexString)) {
            hexString = "00";
        }
        return ResourceUtil.getIntColor(context, sb.append(hexString).append("000000").toString(), R.color.dtf_face_message_code_bg_color);
    }

    public int getCircleTxtColor(Context context, int i) {
        return ResourceUtil.getIntColor(context, this.circleTxtColor, i);
    }

    public CustomConfigUtil.DialogConfig getDialogArchSysFailedConfig(Context context, int i) {
        CustomConfigUtil.DialogConfig dialogConfig = new CustomConfigUtil.DialogConfig();
        dialogConfig.titleColor = ResourceUtil.getIntColor(context, this.dialogArchSysFailedTitleColor, R.color.dtf_dialog_title_color);
        dialogConfig.msgColor = ResourceUtil.getIntColor(context, this.dialogArchSysFailedMsgColor, R.color.dtf_dialog_msg_color);
        dialogConfig.confirmColor = ResourceUtil.getIntColor(context, this.dialogArchSysFailedConfirmColor, i);
        return dialogConfig;
    }

    public double getDialogBgAlpha() {
        try {
            double d = Double.parseDouble(this.dialogBgAlpha);
            if (d <= 0.0d || d >= 1.0d) {
                return 0.25d;
            }
            return d;
        } catch (Throwable unused) {
            return 0.25d;
        }
    }

    public CustomConfigUtil.DialogConfig getDialogCamOpenFailedConfig(Context context, int i) {
        CustomConfigUtil.DialogConfig dialogConfig = new CustomConfigUtil.DialogConfig();
        dialogConfig.titleColor = ResourceUtil.getIntColor(context, this.dialogCamOpenFailedTitleColor, R.color.dtf_dialog_title_color);
        dialogConfig.msgColor = ResourceUtil.getIntColor(context, this.dialogCamOpenFailedMsgColor, R.color.dtf_dialog_msg_color);
        dialogConfig.confirmColor = ResourceUtil.getIntColor(context, this.dialogCamOpenFailedConfirmColor, i);
        return dialogConfig;
    }

    public CustomConfigUtil.DialogConfig getDialogExitConfig(Context context, int i, int i2) {
        CustomConfigUtil.DialogConfig dialogConfig = new CustomConfigUtil.DialogConfig();
        dialogConfig.titleColor = ResourceUtil.getIntColor(context, this.dialogExitTitleColor, R.color.dtf_dialog_title_color);
        dialogConfig.msgColor = ResourceUtil.getIntColor(context, this.dialogExitMsgColor, R.color.dtf_dialog_msg_color);
        dialogConfig.cancelColor = ResourceUtil.getIntColor(context, this.dialogExitCancelColor, i2);
        dialogConfig.confirmColor = ResourceUtil.getIntColor(context, this.dialogExitConfirmColor, i);
        return dialogConfig;
    }

    public CustomConfigUtil.DialogConfig getDialogInterruptConfig(Context context, int i, int i2) {
        CustomConfigUtil.DialogConfig dialogConfig = new CustomConfigUtil.DialogConfig();
        dialogConfig.titleColor = ResourceUtil.getIntColor(context, this.dialogInterruptTitleColor, R.color.dtf_dialog_title_color);
        dialogConfig.msgColor = ResourceUtil.getIntColor(context, this.dialogInterruptMsgColor, R.color.dtf_dialog_msg_color);
        dialogConfig.cancelColor = ResourceUtil.getIntColor(context, this.dialogInterruptCancelColor, i2);
        dialogConfig.confirmColor = ResourceUtil.getIntColor(context, this.dialogInterruptConfirmColor, i);
        return dialogConfig;
    }

    public CustomConfigUtil.DialogConfig getDialogNetworkFailedConfig(Context context, int i) {
        CustomConfigUtil.DialogConfig dialogConfig = new CustomConfigUtil.DialogConfig();
        dialogConfig.titleColor = ResourceUtil.getIntColor(context, this.dialogNetworkFailedTitleColor, R.color.dtf_dialog_title_color);
        dialogConfig.msgColor = ResourceUtil.getIntColor(context, this.dialogNetworkFailedMsgColor, R.color.dtf_dialog_msg_color);
        dialogConfig.confirmColor = ResourceUtil.getIntColor(context, this.dialogNetworkFailedConfirmColor, i);
        return dialogConfig;
    }

    public CustomConfigUtil.DialogConfig getDialogSDKErrConfig(Context context, int i) {
        CustomConfigUtil.DialogConfig dialogConfig = new CustomConfigUtil.DialogConfig();
        dialogConfig.titleColor = ResourceUtil.getIntColor(context, this.dialogSDKErrTitleColor, R.color.dtf_dialog_title_color);
        dialogConfig.msgColor = ResourceUtil.getIntColor(context, this.dialogSDKErrMsgColor, R.color.dtf_dialog_msg_color);
        dialogConfig.confirmColor = ResourceUtil.getIntColor(context, this.dialogSDKErrConfirmColor, i);
        return dialogConfig;
    }

    public CustomConfigUtil.DialogConfig getDialogTimeOutConfig(Context context, int i) {
        CustomConfigUtil.DialogConfig dialogConfig = new CustomConfigUtil.DialogConfig();
        dialogConfig.titleColor = ResourceUtil.getIntColor(context, this.dialogTimeOutTitleColor, R.color.dtf_dialog_title_color);
        dialogConfig.msgColor = ResourceUtil.getIntColor(context, this.dialogTimeOutMsgColor, R.color.dtf_dialog_msg_color);
        dialogConfig.confirmColor = ResourceUtil.getIntColor(context, this.dialogTimeOutConfirmColor, i);
        return dialogConfig;
    }

    public CustomConfigUtil.DialogConfig getDialogTooManyRetriesConfig(Context context, int i) {
        CustomConfigUtil.DialogConfig dialogConfig = new CustomConfigUtil.DialogConfig();
        dialogConfig.titleColor = ResourceUtil.getIntColor(context, this.dialogTooManyRetriesTitleColor, R.color.dtf_dialog_title_color);
        dialogConfig.msgColor = ResourceUtil.getIntColor(context, this.dialogTooManyRetriesMsgColor, R.color.dtf_dialog_msg_color);
        dialogConfig.confirmColor = ResourceUtil.getIntColor(context, this.dialogTooManyRetriesConfirmColor, i);
        return dialogConfig;
    }

    public int getEleDialogCancelBgColor(Context context, int i) {
        return ResourceUtil.getIntColor(context, this.dialogCancelBgColor, i);
    }

    public int getEleDialogConfirmBgColor(Context context, int i) {
        return ResourceUtil.getIntColor(context, this.dialogConfirmBgColor, i);
    }

    public String getExitIconBase64() {
        return this.exitIconBase64;
    }

    public String getExitIconPath() {
        return this.exitIconPath;
    }

    public int getFaceBgColor(Context context, int i) {
        return ResourceUtil.getIntColor(context, this.faceBgColor, i);
    }

    public int getFaceProgressEndColor(Context context, int i) {
        return ResourceUtil.getIntColor(context, this.faceProgressEndColor, i);
    }

    public int getFaceProgressStartColor(Context context, int i) {
        return ResourceUtil.getIntColor(context, this.faceProgressStartColor, i);
    }

    public int getFaceTitleColor(Context context, int i) {
        return ResourceUtil.getIntColor(context, this.faceTitleColor, i);
    }

    public int getNoticeBgColor(Context context, int i) {
        return ResourceUtil.getIntColor(context, this.noticeBgColor, i);
    }

    public String getNoticeIconBase64() {
        return this.noticeIconBase64;
    }

    public String getNoticeIconPath() {
        return this.noticeIconPath;
    }

    public int getNoticeTxtColor(Context context, int i) {
        return ResourceUtil.getIntColor(context, this.noticeTxtColor, i);
    }

    public String getSubmitLoadingIconBase64() {
        return this.submitLoadingIconBase64;
    }

    public String getSubmitLoadingIconPath() {
        return this.submitLoadingIconPath;
    }

    public int getSubmitTextColor(Context context, int i) {
        return ResourceUtil.getIntColor(context, this.submitTextColor, i);
    }

    public int getSuitableExitBtnColor(Context context, int i) {
        return ResourceUtil.getIntColor(context, this.suitableExitBtnColor, i);
    }

    public int getSuitableExitTxtColor(Context context, int i) {
        return ResourceUtil.getIntColor(context, this.suitableExitTxtColor, i);
    }

    public void setAudioOffIconBase64(String str) {
        this.audioOffIconBase64 = str;
    }

    public void setAudioOffIconPath(String str) {
        this.audioOffIconPath = str;
    }

    public void setAudioOnIconBase64(String str) {
        this.audioOnIconBase64 = str;
    }

    public void setAudioOnIconPath(String str) {
        this.audioOnIconPath = str;
    }

    public void setCircleTxtBgAlpha(String str) {
        this.circleTxtBgAlpha = str;
    }

    public void setCircleTxtColor(String str) {
        this.circleTxtColor = str;
    }

    public void setDialogArchSysFailedConfirmColor(String str) {
        this.dialogArchSysFailedConfirmColor = str;
    }

    public void setDialogArchSysFailedMsgColor(String str) {
        this.dialogArchSysFailedMsgColor = str;
    }

    public void setDialogArchSysFailedTitleColor(String str) {
        this.dialogArchSysFailedTitleColor = str;
    }

    public void setDialogBgAlpha(String str) {
        this.dialogBgAlpha = str;
    }

    public void setDialogCamOpenFailedCancelColor(String str) {
        this.dialogCamOpenFailedCancelColor = str;
    }

    public void setDialogCamOpenFailedConfirmColor(String str) {
        this.dialogCamOpenFailedConfirmColor = str;
    }

    public void setDialogCamOpenFailedMsgColor(String str) {
        this.dialogCamOpenFailedMsgColor = str;
    }

    public void setDialogCamOpenFailedTitleColor(String str) {
        this.dialogCamOpenFailedTitleColor = str;
    }

    public void setDialogCancelBgColor(String str) {
        this.dialogCancelBgColor = str;
    }

    public void setDialogConfirmBgColor(String str) {
        this.dialogConfirmBgColor = str;
    }

    public void setDialogExitCancelColor(String str) {
        this.dialogExitCancelColor = str;
    }

    public void setDialogExitConfirmColor(String str) {
        this.dialogExitConfirmColor = str;
    }

    public void setDialogExitMsgColor(String str) {
        this.dialogExitMsgColor = str;
    }

    public void setDialogExitTitleColor(String str) {
        this.dialogExitTitleColor = str;
    }

    public void setDialogInterruptCancelColor(String str) {
        this.dialogInterruptCancelColor = str;
    }

    public void setDialogInterruptConfirmColor(String str) {
        this.dialogInterruptConfirmColor = str;
    }

    public void setDialogInterruptMsgColor(String str) {
        this.dialogInterruptMsgColor = str;
    }

    public void setDialogInterruptTitleColor(String str) {
        this.dialogInterruptTitleColor = str;
    }

    public void setDialogNetworkFailedConfirmColor(String str) {
        this.dialogNetworkFailedConfirmColor = str;
    }

    public void setDialogNetworkFailedMsgColor(String str) {
        this.dialogNetworkFailedMsgColor = str;
    }

    public void setDialogNetworkFailedTitleColor(String str) {
        this.dialogNetworkFailedTitleColor = str;
    }

    public void setDialogSDKErrConfirmColor(String str) {
        this.dialogSDKErrConfirmColor = str;
    }

    public void setDialogSDKErrMsgColor(String str) {
        this.dialogSDKErrMsgColor = str;
    }

    public void setDialogSDKErrTitleColor(String str) {
        this.dialogSDKErrTitleColor = str;
    }

    public void setDialogTimeOutConfirmColor(String str) {
        this.dialogTimeOutConfirmColor = str;
    }

    public void setDialogTimeOutMsgColor(String str) {
        this.dialogTimeOutMsgColor = str;
    }

    public void setDialogTimeOutTitleColor(String str) {
        this.dialogTimeOutTitleColor = str;
    }

    public void setDialogTooManyRetriesConfirmColor(String str) {
        this.dialogTooManyRetriesConfirmColor = str;
    }

    public void setDialogTooManyRetriesMsgColor(String str) {
        this.dialogTooManyRetriesMsgColor = str;
    }

    public void setDialogTooManyRetriesTitleColor(String str) {
        this.dialogTooManyRetriesTitleColor = str;
    }

    public void setExitIconBase64(String str) {
        this.exitIconBase64 = str;
    }

    public void setExitIconPath(String str) {
        this.exitIconPath = str;
    }

    public void setFaceBgColor(String str) {
        this.faceBgColor = str;
    }

    public void setFaceProgressEndColor(String str) {
        this.faceProgressEndColor = str;
    }

    public void setFaceProgressStartColor(String str) {
        this.faceProgressStartColor = str;
    }

    public void setFaceTitleColor(String str) {
        this.faceTitleColor = str;
    }

    public void setNoticeBgColor(String str) {
        this.noticeBgColor = str;
    }

    public void setNoticeIconBase64(String str) {
        this.noticeIconBase64 = str;
    }

    public void setNoticeIconPath(String str) {
        this.noticeIconPath = str;
    }

    public void setNoticeTxtColor(String str) {
        this.noticeTxtColor = str;
    }

    public void setSubmitLoadingIconBase64(String str) {
        this.submitLoadingIconBase64 = str;
    }

    public void setSubmitLoadingIconPath(String str) {
        this.submitLoadingIconPath = str;
    }

    public void setSubmitTextColor(String str) {
        this.submitTextColor = str;
    }

    public void setSuitableExitBtnColor(String str) {
        this.suitableExitBtnColor = str;
    }

    public void setSuitableExitTxtColor(String str) {
        this.suitableExitTxtColor = str;
    }
}
