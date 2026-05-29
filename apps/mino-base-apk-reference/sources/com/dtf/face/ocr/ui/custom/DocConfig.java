package com.dtf.face.ocr.ui.custom;

import android.content.Context;
import android.text.TextUtils;
import com.dtf.face.log.RecordService;
import com.dtf.face.ocr.R;
import com.dtf.face.ui.UICustomParams;
import com.dtf.face.utils.CustomConfigUtil;
import com.dtf.face.utils.ResourceUtil;

/* loaded from: classes.dex */
public class DocConfig {
    private String backDefaultImgBase64;
    private String backDefaultImgPath;
    private String bottomTipsColor;
    private String chooseCancelColor;
    private String chooseEnterIconBase64;
    private String chooseEnterIconPath;
    private String chooseFromAlbumColor;
    private String chooseTakePhotoColor;
    private String cleanIconBase64;
    private String cleanIconPath;
    private String dialogExitCancelColor;
    private String dialogExitConfirmColor;
    private String dialogExitMsgColor;
    private String dialogExitTitleColor;
    private String dialogFailTooManyConfirmColor;
    private String dialogFailTooManyMsgColor;
    private String dialogFailTooManyTitleColor;
    private String dialogIdentifyFailConfirmColor;
    private String dialogIdentifyFailExitIconBase64;
    private String dialogIdentifyFailExitIconPath;
    private String dialogIdentifyFailHintColor;
    private String dialogIdentifyFailImgBase64;
    private String dialogIdentifyFailImgPath;
    private String dialogIdentifyFailTitleColor;
    private String dialogIdentifyFailTxtColor;
    private String dialogNetworkErrCancelColor;
    private String dialogNetworkErrConfirmColor;
    private String dialogNetworkErrMsgColor;
    private String dialogNetworkErrTitleColor;
    private String dialogNoPermissionCancelColor;
    private String dialogNoPermissionMsgColor;
    private String dialogNoPermissionTitleColor;
    private String dialogNoPermissionToSetColor;
    private String exitIconBase64;
    private String exitIconPath;
    private String flashOffIconBase64;
    private String flashOffIconPath;
    private String flashOnIconBase64;
    private String flashOnIconPath;
    private String frontDefaultImgBase64;
    private String frontDefaultImgPath;
    private String infoCertNameColor;
    private String infoCertNoColor;
    private String infoDividerColor;
    private String infoHintColor;
    private String infoNoticeBgColor;
    private String infoNoticeIconBase64;
    private String infoNoticeIconPath;
    private String infoNoticeTxtColor;
    private String infoPageBgColor;
    private String infoTipsColor;
    private String livenessImgBase64;
    private String livenessImgPath;
    private String livenessLoadingBgColor;
    private String livenessLoadingImgBase64;
    private String livenessLoadingImgPath;
    private String livenessLoadingMsgColor;
    private String livenessMsgColor;
    private String livenessTipsColor;
    private String nextBgColor;
    private String nextDisableBgColor;
    private String nextDisableTxtColor;
    private String nextTxtColor;
    private String ocrActionSheetMaskColor;
    private String photoConfirmIconBase64;
    private String photoConfirmIconPath;
    private String photoRetakeIconBase64;
    private String photoRetakeIconPath;
    private String resultCertNameColor;
    private String resultCertNoColor;
    private String stageDefaultBgBase64;
    private String stageDefaultBgPath;
    private String stageDefaultTxtColor;
    private String stageDoneBgBase64;
    private String stageDoneBgPath;
    private String stageLineDefaultColor;
    private String stageLineSelectedColor;
    private String stageSelectedBgBase64;
    private String stageSelectedBgPath;
    private String stageSelectedTxtColor;
    private String takePhotoCoverAlpha;
    private String takePhotoExitIconBase64;
    private String takePhotoExitIconPath;
    private String takePhotoIconBase64;
    private String takePhotoIconPath;
    private String takePhotoRectBase64;
    private String takePhotoRectPath;
    private String takePhotoTipColor;
    private String takeRequestColor;
    private String takeRequestExitIconBase64;
    private String takeRequestExitIconPath;
    private String takeRequestImgBase64;
    private String takeRequestImgPath;
    private String takeRequestTitleColor;

    public String getBackDefaultImgBase64() {
        return this.backDefaultImgBase64;
    }

    public String getBackDefaultImgPath() {
        return this.backDefaultImgPath;
    }

    public int getBottomTipsColor(Context context, int i) {
        return ResourceUtil.getIntColor(context, this.bottomTipsColor, i);
    }

    public int getChooseCancelColor(Context context, int i) {
        return ResourceUtil.getIntColor(context, this.chooseCancelColor, i);
    }

    public String getChooseEnterIconBase64() {
        return this.chooseEnterIconBase64;
    }

    public String getChooseEnterIconPath() {
        return this.chooseEnterIconPath;
    }

    public int getChooseFromAlbumColor(Context context, int i) {
        return ResourceUtil.getIntColor(context, this.chooseFromAlbumColor, i);
    }

    public int getChooseTakePhotoColor(Context context, int i) {
        return ResourceUtil.getIntColor(context, this.chooseTakePhotoColor, i);
    }

    public String getCleanIconBase64() {
        return this.cleanIconBase64;
    }

    public String getCleanIconPath() {
        return this.cleanIconPath;
    }

    public int getDialogExitCancelColor(Context context, int i) {
        return ResourceUtil.getIntColor(context, this.dialogExitCancelColor, i);
    }

    public CustomConfigUtil.DialogConfig getDialogExitConfig(Context context) {
        CustomConfigUtil.DialogConfig dialogConfig = new CustomConfigUtil.DialogConfig();
        dialogConfig.titleColor = ResourceUtil.getIntColor(context, this.dialogExitTitleColor, R.color.dtf_dialog_title_color);
        dialogConfig.msgColor = ResourceUtil.getIntColor(context, this.dialogExitMsgColor, R.color.dtf_dialog_msg_color);
        dialogConfig.confirmColor = ResourceUtil.getIntColor(context, this.dialogExitConfirmColor, R.color.dtf_dialog_confirm_color);
        dialogConfig.cancelColor = ResourceUtil.getIntColor(context, this.dialogExitCancelColor, R.color.dtf_dialog_cancel_color);
        return dialogConfig;
    }

    public int getDialogExitConfirmColor(Context context, int i) {
        return ResourceUtil.getIntColor(context, this.dialogExitConfirmColor, i);
    }

    public int getDialogExitMsgColor(Context context, int i) {
        return ResourceUtil.getIntColor(context, this.dialogExitMsgColor, i);
    }

    public int getDialogExitTitleColor(Context context, int i) {
        return ResourceUtil.getIntColor(context, this.dialogExitTitleColor, i);
    }

    public CustomConfigUtil.DialogConfig getDialogFailTooManyConfig(Context context) {
        CustomConfigUtil.DialogConfig dialogConfig = new CustomConfigUtil.DialogConfig();
        dialogConfig.titleColor = ResourceUtil.getIntColor(context, this.dialogFailTooManyTitleColor, R.color.dtf_dialog_title_color);
        dialogConfig.msgColor = ResourceUtil.getIntColor(context, this.dialogFailTooManyMsgColor, R.color.dtf_dialog_msg_color);
        dialogConfig.confirmColor = ResourceUtil.getIntColor(context, this.dialogFailTooManyConfirmColor, R.color.dtf_dialog_confirm_color);
        return dialogConfig;
    }

    public int getDialogFailTooManyConfirmColor(Context context, int i) {
        return ResourceUtil.getIntColor(context, this.dialogFailTooManyConfirmColor, i);
    }

    public int getDialogFailTooManyMsgColor(Context context, int i) {
        return ResourceUtil.getIntColor(context, this.dialogFailTooManyMsgColor, i);
    }

    public int getDialogFailTooManyTitleColor(Context context, int i) {
        return ResourceUtil.getIntColor(context, this.dialogFailTooManyTitleColor, i);
    }

    public int getDialogIdentifyFailConfirmColor(Context context, int i) {
        return ResourceUtil.getIntColor(context, this.dialogIdentifyFailConfirmColor, i);
    }

    public String getDialogIdentifyFailExitIconBase64() {
        return this.dialogIdentifyFailExitIconBase64;
    }

    public String getDialogIdentifyFailExitIconPath() {
        return this.dialogIdentifyFailExitIconPath;
    }

    public int getDialogIdentifyFailHintColor(Context context, int i) {
        return ResourceUtil.getIntColor(context, this.dialogIdentifyFailHintColor, i);
    }

    public String getDialogIdentifyFailImgBase64() {
        return this.dialogIdentifyFailImgBase64;
    }

    public String getDialogIdentifyFailImgPath() {
        return this.dialogIdentifyFailImgPath;
    }

    public int getDialogIdentifyFailTitleColor(Context context, int i) {
        return ResourceUtil.getIntColor(context, this.dialogIdentifyFailTitleColor, i);
    }

    public int getDialogIdentifyFailTxtColor(Context context, int i) {
        return ResourceUtil.getIntColor(context, this.dialogIdentifyFailTxtColor, i);
    }

    public int getDialogNetworkErrCancelColor(Context context, int i) {
        return ResourceUtil.getIntColor(context, this.dialogNetworkErrCancelColor, i);
    }

    public CustomConfigUtil.DialogConfig getDialogNetworkErrConfig(Context context) {
        CustomConfigUtil.DialogConfig dialogConfig = new CustomConfigUtil.DialogConfig();
        dialogConfig.titleColor = ResourceUtil.getIntColor(context, this.dialogNetworkErrTitleColor, R.color.dtf_dialog_title_color);
        dialogConfig.msgColor = ResourceUtil.getIntColor(context, this.dialogNetworkErrMsgColor, R.color.dtf_dialog_msg_color);
        dialogConfig.confirmColor = ResourceUtil.getIntColor(context, this.dialogNetworkErrConfirmColor, R.color.dtf_dialog_confirm_color);
        dialogConfig.cancelColor = ResourceUtil.getIntColor(context, this.dialogNetworkErrCancelColor, R.color.dtf_dialog_cancel_color);
        return dialogConfig;
    }

    public int getDialogNetworkErrConfirmColor(Context context, int i) {
        return ResourceUtil.getIntColor(context, this.dialogNetworkErrConfirmColor, i);
    }

    public int getDialogNetworkErrMsgColor(Context context, int i) {
        return ResourceUtil.getIntColor(context, this.infoNoticeTxtColor, i);
    }

    public int getDialogNetworkErrTitleColor(Context context, int i) {
        return ResourceUtil.getIntColor(context, this.dialogNetworkErrTitleColor, i);
    }

    public int getDialogNoPermissionCancelColor(Context context, int i) {
        return ResourceUtil.getIntColor(context, this.dialogNoPermissionCancelColor, i);
    }

    public CustomConfigUtil.DialogConfig getDialogNoPermissionConfig(Context context) {
        CustomConfigUtil.DialogConfig dialogConfig = new CustomConfigUtil.DialogConfig();
        dialogConfig.titleColor = ResourceUtil.getIntColor(context, this.dialogNoPermissionTitleColor, R.color.dtf_dialog_title_color);
        dialogConfig.msgColor = ResourceUtil.getIntColor(context, this.dialogNoPermissionMsgColor, R.color.dtf_dialog_msg_color);
        dialogConfig.confirmColor = ResourceUtil.getIntColor(context, this.dialogNoPermissionToSetColor, R.color.dtf_dialog_confirm_color);
        dialogConfig.cancelColor = ResourceUtil.getIntColor(context, this.dialogNoPermissionCancelColor, R.color.dtf_dialog_cancel_color);
        return dialogConfig;
    }

    public int getDialogNoPermissionMsgColor(Context context, int i) {
        return ResourceUtil.getIntColor(context, this.dialogNoPermissionMsgColor, i);
    }

    public int getDialogNoPermissionTitleColor(Context context, int i) {
        return ResourceUtil.getIntColor(context, this.dialogNoPermissionTitleColor, i);
    }

    public int getDialogNoPermissionToSetColor(Context context, int i) {
        return ResourceUtil.getIntColor(context, this.dialogNoPermissionToSetColor, i);
    }

    public String getExitIconBase64() {
        return this.exitIconBase64;
    }

    public String getExitIconPath() {
        return this.exitIconPath;
    }

    public String getFlashOffIconBase64() {
        return this.flashOffIconBase64;
    }

    public String getFlashOffIconPath() {
        return this.flashOffIconPath;
    }

    public String getFlashOnIconBase64() {
        return this.flashOnIconBase64;
    }

    public String getFlashOnIconPath() {
        return this.flashOnIconPath;
    }

    public String getFrontDefaultImgBase64() {
        return this.frontDefaultImgBase64;
    }

    public String getFrontDefaultImgPath() {
        return this.frontDefaultImgPath;
    }

    public int getInfoCertNameColor(Context context, int i) {
        return ResourceUtil.getIntColor(context, this.infoCertNameColor, i);
    }

    public int getInfoCertNoColor(Context context, int i) {
        return ResourceUtil.getIntColor(context, this.infoCertNoColor, i);
    }

    public int getInfoDividerColor(Context context, int i) {
        return ResourceUtil.getIntColor(context, this.infoDividerColor, i);
    }

    public int getInfoHintColor(Context context, int i) {
        return ResourceUtil.getIntColor(context, this.infoHintColor, i);
    }

    public int getInfoNoticeBgColor(Context context, String str) {
        return ResourceUtil.getIntColor(context, this.infoNoticeBgColor, ResourceUtil.getResourceID(str));
    }

    public String getInfoNoticeIconBase64() {
        return this.infoNoticeIconBase64;
    }

    public String getInfoNoticeIconPath() {
        return this.infoNoticeIconPath;
    }

    public int getInfoNoticeTxtColor(Context context, int i) {
        return ResourceUtil.getIntColor(context, this.infoNoticeTxtColor, i);
    }

    public int getInfoPageBgColor(Context context, int i) {
        return ResourceUtil.getIntColor(context, this.infoPageBgColor, i);
    }

    public int getInfoTipsColor(Context context, int i) {
        return ResourceUtil.getIntColor(context, this.infoTipsColor, i);
    }

    public String getLivenessImgBase64() {
        return this.livenessImgBase64;
    }

    public String getLivenessImgPath() {
        return this.livenessImgPath;
    }

    public int getLivenessLoadingBgColor(Context context, int i) {
        return ResourceUtil.getIntColor(context, this.livenessLoadingBgColor, i);
    }

    public String getLivenessLoadingImgBase64() {
        return this.livenessLoadingImgBase64;
    }

    public String getLivenessLoadingImgPath() {
        return this.livenessLoadingImgPath;
    }

    public int getLivenessLoadingMsgColor(Context context, int i) {
        return ResourceUtil.getIntColor(context, this.livenessLoadingMsgColor, i);
    }

    public int getLivenessMsgColor(Context context, int i) {
        return ResourceUtil.getIntColor(context, this.livenessMsgColor, i);
    }

    public int getLivenessTipsColor(Context context, int i) {
        return ResourceUtil.getIntColor(context, this.livenessTipsColor, i);
    }

    public int getNextBgColor(Context context, int i) {
        if (!TextUtils.isEmpty(UICustomParams.OCR_BOTTOM_COLOR)) {
            this.nextBgColor = UICustomParams.OCR_BOTTOM_COLOR;
        }
        return ResourceUtil.getIntColor(context, this.nextBgColor, i);
    }

    public int getNextDisableBgColor(Context context, int i) {
        return ResourceUtil.getIntColor(context, this.nextDisableBgColor, i);
    }

    public int getNextDisableTxtColor(Context context, int i) {
        return ResourceUtil.getIntColor(context, this.nextDisableTxtColor, i);
    }

    public int getNextTxtColor(Context context, int i) {
        return ResourceUtil.getIntColor(context, this.nextTxtColor, i);
    }

    public int getOcrActionSheetMaskColor(Context context, int i) {
        return ResourceUtil.getIntColor(context, this.ocrActionSheetMaskColor, i);
    }

    public String getPhotoConfirmIconBase64() {
        return this.photoConfirmIconBase64;
    }

    public String getPhotoConfirmIconPath() {
        return this.photoConfirmIconPath;
    }

    public String getPhotoRetakeIconBase64() {
        return this.photoRetakeIconBase64;
    }

    public String getPhotoRetakeIconPath() {
        return this.photoRetakeIconPath;
    }

    public int getResultCertNameColor(Context context, int i) {
        return ResourceUtil.getIntColor(context, this.resultCertNameColor, i);
    }

    public int getResultCertNoColor(Context context, int i) {
        return ResourceUtil.getIntColor(context, this.resultCertNoColor, i);
    }

    public String getStageDefaultBgBase64() {
        return this.stageDefaultBgBase64;
    }

    public String getStageDefaultBgPath() {
        return this.stageDefaultBgPath;
    }

    public int getStageDefaultTxtColor(Context context, int i) {
        return ResourceUtil.getIntColor(context, this.stageDefaultTxtColor, i);
    }

    public String getStageDoneBgBase64() {
        return this.stageDoneBgBase64;
    }

    public String getStageDoneBgPath() {
        return this.stageDoneBgPath;
    }

    public int getStageLineDefaultColor(Context context, int i) {
        return ResourceUtil.getIntColor(context, this.stageLineDefaultColor, i);
    }

    public int getStageLineSelectedColor(Context context, int i) {
        return ResourceUtil.getIntColor(context, this.stageLineSelectedColor, i);
    }

    public String getStageSelectedBgBase64() {
        return this.stageSelectedBgBase64;
    }

    public String getStageSelectedBgPath() {
        return this.stageSelectedBgPath;
    }

    public int getStageSelectedTxtColor(Context context, int i) {
        return ResourceUtil.getIntColor(context, this.stageSelectedTxtColor, i);
    }

    public double getTakePhotoCoverAlpha() {
        if (TextUtils.isEmpty(this.takePhotoCoverAlpha)) {
            return 0.8d;
        }
        try {
            double d = Double.parseDouble(this.takePhotoCoverAlpha);
            if (d <= 0.0d || d >= 1.0d) {
                return 0.8d;
            }
            return d;
        } catch (Throwable unused) {
            RecordService.getInstance().recordEvent(3, "docConfigEx", "takePhotoCoverAlpha", this.takePhotoCoverAlpha);
            return 0.8d;
        }
    }

    public String getTakePhotoExitIconBase64() {
        return this.takePhotoExitIconBase64;
    }

    public String getTakePhotoExitIconPath() {
        return this.takePhotoExitIconPath;
    }

    public String getTakePhotoIconBase64() {
        return this.takePhotoIconBase64;
    }

    public String getTakePhotoIconPath() {
        return this.takePhotoIconPath;
    }

    public String getTakePhotoRectBase64() {
        return this.takePhotoRectBase64;
    }

    public String getTakePhotoRectPath() {
        return this.takePhotoRectPath;
    }

    public int getTakePhotoTipColor(Context context, int i) {
        return ResourceUtil.getIntColor(context, this.takePhotoTipColor, i);
    }

    public int getTakeRequestColor(Context context, int i) {
        return ResourceUtil.getIntColor(context, this.takeRequestColor, i);
    }

    public String getTakeRequestExitIconBase64() {
        return this.takeRequestExitIconBase64;
    }

    public String getTakeRequestExitIconPath() {
        return this.takeRequestExitIconPath;
    }

    public String getTakeRequestImgBase64() {
        return this.takeRequestImgBase64;
    }

    public String getTakeRequestImgPath() {
        return this.takeRequestImgPath;
    }

    public int getTakeRequestTitleColor(Context context, int i) {
        return ResourceUtil.getIntColor(context, this.takeRequestTitleColor, i);
    }

    public void setBackDefaultImgBase64(String str) {
        this.backDefaultImgBase64 = str;
    }

    public void setBackDefaultImgPath(String str) {
        this.backDefaultImgPath = str;
    }

    public void setBottomTipsColor(String str) {
        this.bottomTipsColor = str;
    }

    public void setChooseCancelColor(String str) {
        this.chooseCancelColor = str;
    }

    public void setChooseEnterIconBase64(String str) {
        this.chooseEnterIconBase64 = str;
    }

    public void setChooseEnterIconPath(String str) {
        this.chooseEnterIconPath = str;
    }

    public void setChooseFromAlbumColor(String str) {
        this.chooseFromAlbumColor = str;
    }

    public void setChooseTakePhotoColor(String str) {
        this.chooseTakePhotoColor = str;
    }

    public void setCleanIconBase64(String str) {
        this.cleanIconBase64 = str;
    }

    public void setCleanIconPath(String str) {
        this.cleanIconPath = str;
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

    public void setDialogFailTooManyConfirmColor(String str) {
        this.dialogFailTooManyConfirmColor = str;
    }

    public void setDialogFailTooManyMsgColor(String str) {
        this.dialogFailTooManyMsgColor = str;
    }

    public void setDialogFailTooManyTitleColor(String str) {
        this.dialogFailTooManyTitleColor = str;
    }

    public void setDialogIdentifyFailConfirmColor(String str) {
        this.dialogIdentifyFailConfirmColor = str;
    }

    public void setDialogIdentifyFailExitIconBase64(String str) {
        this.dialogIdentifyFailExitIconBase64 = str;
    }

    public void setDialogIdentifyFailExitIconPath(String str) {
        this.dialogIdentifyFailExitIconPath = str;
    }

    public void setDialogIdentifyFailHintColor(String str) {
        this.dialogIdentifyFailHintColor = str;
    }

    public void setDialogIdentifyFailImgBase64(String str) {
        this.dialogIdentifyFailImgBase64 = str;
    }

    public void setDialogIdentifyFailImgPath(String str) {
        this.dialogIdentifyFailImgPath = str;
    }

    public void setDialogIdentifyFailTitleColor(String str) {
        this.dialogIdentifyFailTitleColor = str;
    }

    public void setDialogIdentifyFailTxtColor(String str) {
        this.dialogIdentifyFailTxtColor = str;
    }

    public void setDialogNetworkErrCancelColor(String str) {
        this.dialogNetworkErrCancelColor = str;
    }

    public void setDialogNetworkErrConfirmColor(String str) {
        this.dialogNetworkErrConfirmColor = str;
    }

    public void setDialogNetworkErrMsgColor(String str) {
        this.dialogNetworkErrMsgColor = str;
    }

    public void setDialogNetworkErrTitleColor(String str) {
        this.dialogNetworkErrTitleColor = str;
    }

    public void setDialogNoPermissionCancelColor(String str) {
        this.dialogNoPermissionCancelColor = str;
    }

    public void setDialogNoPermissionMsgColor(String str) {
        this.dialogNoPermissionMsgColor = str;
    }

    public void setDialogNoPermissionTitleColor(String str) {
        this.dialogNoPermissionTitleColor = str;
    }

    public void setDialogNoPermissionToSetColor(String str) {
        this.dialogNoPermissionToSetColor = str;
    }

    public void setExitIconBase64(String str) {
        this.exitIconBase64 = str;
    }

    public void setExitIconPath(String str) {
        this.exitIconPath = str;
    }

    public void setFlashOffIconBase64(String str) {
        this.flashOffIconBase64 = str;
    }

    public void setFlashOffIconPath(String str) {
        this.flashOffIconPath = str;
    }

    public void setFlashOnIconBase64(String str) {
        this.flashOnIconBase64 = str;
    }

    public void setFlashOnIconPath(String str) {
        this.flashOnIconPath = str;
    }

    public void setFrontDefaultImgBase64(String str) {
        this.frontDefaultImgBase64 = str;
    }

    public void setFrontDefaultImgPath(String str) {
        this.frontDefaultImgPath = str;
    }

    public void setInfoCertNameColor(String str) {
        this.infoCertNameColor = str;
    }

    public void setInfoCertNoColor(String str) {
        this.infoCertNoColor = str;
    }

    public void setInfoDividerColor(String str) {
        this.infoDividerColor = str;
    }

    public void setInfoHintColor(String str) {
        this.infoHintColor = str;
    }

    public void setInfoNoticeBgColor(String str) {
        this.infoNoticeBgColor = str;
    }

    public void setInfoNoticeIconBase64(String str) {
        this.infoNoticeIconBase64 = str;
    }

    public void setInfoNoticeIconPath(String str) {
        this.infoNoticeIconPath = str;
    }

    public void setInfoNoticeTxtColor(String str) {
        this.infoNoticeTxtColor = str;
    }

    public void setInfoPageBgColor(String str) {
        this.infoPageBgColor = str;
    }

    public void setInfoTipsColor(String str) {
        this.infoTipsColor = str;
    }

    public void setLivenessImgBase64(String str) {
        this.livenessImgBase64 = str;
    }

    public void setLivenessImgPath(String str) {
        this.livenessImgPath = str;
    }

    public void setLivenessLoadingBgColor(String str) {
        this.livenessLoadingBgColor = str;
    }

    public void setLivenessLoadingImgBase64(String str) {
        this.livenessLoadingImgBase64 = str;
    }

    public void setLivenessLoadingImgPath(String str) {
        this.livenessLoadingImgPath = str;
    }

    public void setLivenessLoadingMsgColor(String str) {
        this.livenessLoadingMsgColor = str;
    }

    public void setLivenessMsgColor(String str) {
        this.livenessMsgColor = str;
    }

    public void setLivenessTipsColor(String str) {
        this.livenessTipsColor = str;
    }

    public void setNextBgColor(String str) {
        this.nextBgColor = str;
    }

    public void setNextDisableBgColor(String str) {
        this.nextDisableBgColor = str;
    }

    public void setNextDisableTxtColor(String str) {
        this.nextDisableTxtColor = str;
    }

    public void setNextTxtColor(String str) {
        this.nextTxtColor = str;
    }

    public void setOcrActionSheetMaskColor(String str) {
        this.ocrActionSheetMaskColor = str;
    }

    public void setPhotoConfirmIconBase64(String str) {
        this.photoConfirmIconBase64 = str;
    }

    public void setPhotoConfirmIconPath(String str) {
        this.photoConfirmIconPath = str;
    }

    public void setPhotoRetakeIconBase64(String str) {
        this.photoRetakeIconBase64 = str;
    }

    public void setPhotoRetakeIconPath(String str) {
        this.photoRetakeIconPath = str;
    }

    public void setResultCertNameColor(String str) {
        this.resultCertNameColor = str;
    }

    public void setResultCertNoColor(String str) {
        this.resultCertNoColor = str;
    }

    public void setStageDefaultBgBase64(String str) {
        this.stageDefaultBgBase64 = str;
    }

    public void setStageDefaultBgPath(String str) {
        this.stageDefaultBgPath = str;
    }

    public void setStageDefaultTxtColor(String str) {
        this.stageDefaultTxtColor = str;
    }

    public void setStageDoneBgBase64(String str) {
        this.stageDoneBgBase64 = str;
    }

    public void setStageDoneBgPath(String str) {
        this.stageDoneBgPath = str;
    }

    public void setStageLineDefaultColor(String str) {
        this.stageLineDefaultColor = str;
    }

    public void setStageLineSelectedColor(String str) {
        this.stageLineSelectedColor = str;
    }

    public void setStageSelectedBgBase64(String str) {
        this.stageSelectedBgBase64 = str;
    }

    public void setStageSelectedBgPath(String str) {
        this.stageSelectedBgPath = str;
    }

    public void setStageSelectedTxtColor(String str) {
        this.stageSelectedTxtColor = str;
    }

    public void setTakePhotoCoverAlpha(String str) {
        this.takePhotoCoverAlpha = str;
    }

    public void setTakePhotoExitIconBase64(String str) {
        this.takePhotoExitIconBase64 = str;
    }

    public void setTakePhotoExitIconPath(String str) {
        this.takePhotoExitIconPath = str;
    }

    public void setTakePhotoIconBase64(String str) {
        this.takePhotoIconBase64 = str;
    }

    public void setTakePhotoIconPath(String str) {
        this.takePhotoIconPath = str;
    }

    public void setTakePhotoRectBase64(String str) {
        this.takePhotoRectBase64 = str;
    }

    public void setTakePhotoRectPath(String str) {
        this.takePhotoRectPath = str;
    }

    public void setTakePhotoTipColor(String str) {
        this.takePhotoTipColor = str;
    }

    public void setTakeRequestColor(String str) {
        this.takeRequestColor = str;
    }

    public void setTakeRequestExitIconBase64(String str) {
        this.takeRequestExitIconBase64 = str;
    }

    public void setTakeRequestExitIconPath(String str) {
        this.takeRequestExitIconPath = str;
    }

    public void setTakeRequestImgBase64(String str) {
        this.takeRequestImgBase64 = str;
    }

    public void setTakeRequestImgPath(String str) {
        this.takeRequestImgPath = str;
    }

    public void setTakeRequestTitleColor(String str) {
        this.takeRequestTitleColor = str;
    }
}
