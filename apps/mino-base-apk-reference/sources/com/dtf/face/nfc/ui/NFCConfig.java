package com.dtf.face.nfc.ui;

import android.content.Context;
import com.dtf.face.utils.ResourceUtil;

/* loaded from: classes.dex */
public class NFCConfig {
    private String animFingerBase64;
    private String animFingerPath;
    private String animIDCardBase64;
    private String animIDCardPath;
    private String animPassportBase64;
    private String animPassportPath;
    private String animSignDarkColor;
    private String animSignLightColor;
    private String birthdayColor;
    private String birthdayHintColor;
    private String birthdayValueColor;
    private String chooseIconBase64;
    private String chooseIconPath;
    private String closePositionHintIconBase64;
    private String closePositionHintIconPath;
    private String configExitIconBase64;
    private String configExitIconPath;
    private String configTitleColor;
    private String datePickerBgColor;
    private String datePickerCancelColor;
    private String datePickerConfirmColor;
    private String datePickerDefaultColor;
    private String datePickerDividerColor;
    private String datePickerLineColor;
    private String datePickerSelectedColor;
    private String dialogConfigErrConfirmColor;
    private String dialogConfigErrMsgColor;
    private String dialogConfigErrTitleColor;
    private String dialogNFCPermissionCancelColor;
    private String dialogNFCPermissionConfirmColor;
    private String dialogNFCPermissionMsgColor;
    private String dialogNFCPermissionTitleColor;
    private String dialogNFCReadPermissionCancelColor;
    private String dialogNFCReadPermissionConfirmColor;
    private String dialogNFCReadPermissionMsgColor;
    private String dialogNFCReadPermissionTitleColor;
    private String loadingTxtColor;
    private String nextBtnDisableBgColor;
    private String nextBtnDisableTxtColor;
    private String nextBtnEnableBgColor;
    private String nextBtnEnableTxtColor;
    private String passportHintColor;
    private String passportNoColor;
    private String passportNoValueColor;
    private String phoneBgColor;
    private String phoneFrameColor;
    private String positionCheckHintColor;
    private String positionEntryBase64;
    private String positionEntryPath;
    private String positionHintColor;
    private String readBackIconBase64;
    private String readBackIconPath;
    private String readBtnBgColor;
    private String readBtnTxtColor;
    private String readDialogBgColor;
    private String readDialogBtnBgColor;
    private String readDialogBtnTxtColor;
    private String readDialogErrIconBase64;
    private String readDialogErrIconPath;
    private String readDialogHintColor;
    private String readDialogMsgColor;
    private String readDialogReadingMsgColor;
    private String readDialogSuccessIconBase64;
    private String readDialogSuccessIconPath;
    private String readDialogSuccessMsgColor;
    private String readDialogTitleColor;
    private String readExitIconBase64;
    private String readExitIconPath;
    private String readHintColor;
    private String readTitleColor;
    private String readingAnimBgBase64;
    private String readingAnimBgPath;
    private String validityColor;
    private String validityHintColor;
    private String validityValueColor;
    private String verifyLoadingBase64;
    private String verifyLoadingPath;

    public int getConfigTitleColor(Context context, int colorId) {
        return ResourceUtil.getIntColor(context, this.configTitleColor, colorId);
    }

    public void setConfigTitleColor(String configTitleColor) {
        this.configTitleColor = configTitleColor;
    }

    public int getPassportNoColor(Context context, int colorId) {
        return ResourceUtil.getIntColor(context, this.passportNoColor, colorId);
    }

    public void setPassportNoColor(String passportNoColor) {
        this.passportNoColor = passportNoColor;
    }

    public int getPassportHintColor(Context context, int colorId) {
        return ResourceUtil.getIntColor(context, this.passportHintColor, colorId);
    }

    public void setPassportHintColor(String passportHintColor) {
        this.passportHintColor = passportHintColor;
    }

    public int getPassportNoValueColor(Context context, int colorId) {
        return ResourceUtil.getIntColor(context, this.passportNoValueColor, colorId);
    }

    public void setPassportNoValueColor(String passportNoValueColor) {
        this.passportNoValueColor = passportNoValueColor;
    }

    public int getBirthdayColor(Context context, int colorId) {
        return ResourceUtil.getIntColor(context, this.birthdayColor, colorId);
    }

    public void setBirthdayColor(String birthdayColor) {
        this.birthdayColor = birthdayColor;
    }

    public int getBirthdayHintColor(Context context, int colorId) {
        return ResourceUtil.getIntColor(context, this.birthdayHintColor, colorId);
    }

    public void setBirthdayHintColor(String birthdayHintColor) {
        this.birthdayHintColor = birthdayHintColor;
    }

    public int getBirthdayValueColor(Context context, int colorId) {
        return ResourceUtil.getIntColor(context, this.birthdayValueColor, colorId);
    }

    public void setBirthdayValueColor(String birthdayValueColor) {
        this.birthdayValueColor = birthdayValueColor;
    }

    public int getValidityColor(Context context, int colorId) {
        return ResourceUtil.getIntColor(context, this.validityColor, colorId);
    }

    public void setValidityColor(String validityColor) {
        this.validityColor = validityColor;
    }

    public int getValidityHintColor(Context context, int colorId) {
        return ResourceUtil.getIntColor(context, this.validityHintColor, colorId);
    }

    public void setValidityHintColor(String validityHintColor) {
        this.validityHintColor = validityHintColor;
    }

    public int getValidityValueColor(Context context, int colorId) {
        return ResourceUtil.getIntColor(context, this.validityValueColor, colorId);
    }

    public void setValidityValueColor(String validityValueColor) {
        this.validityValueColor = validityValueColor;
    }

    public String getChooseIconPath() {
        return this.chooseIconPath;
    }

    public void setChooseIconPath(String chooseIconPath) {
        this.chooseIconPath = chooseIconPath;
    }

    public String getChooseIconBase64() {
        return this.chooseIconBase64;
    }

    public void setChooseIconBase64(String chooseIconBase64) {
        this.chooseIconBase64 = chooseIconBase64;
    }

    public int getNextBtnDisableBgColor(Context context, int colorId) {
        return ResourceUtil.getIntColor(context, this.nextBtnDisableBgColor, colorId);
    }

    public void setNextBtnDisableBgColor(String nextBtnDisableBgColor) {
        this.nextBtnDisableBgColor = nextBtnDisableBgColor;
    }

    public int getNextBtnDisableTxtColor(Context context, int colorId) {
        return ResourceUtil.getIntColor(context, this.nextBtnDisableTxtColor, colorId);
    }

    public void setNextBtnDisableTxtColor(String nextBtnDisableTxtColor) {
        this.nextBtnDisableTxtColor = nextBtnDisableTxtColor;
    }

    public String getConfigExitIconBase64() {
        return this.configExitIconBase64;
    }

    public void setConfigExitIconBase64(String configExitIconBase64) {
        this.configExitIconBase64 = configExitIconBase64;
    }

    public String getConfigExitIconPath() {
        return this.configExitIconPath;
    }

    public void setConfigExitIconPath(String configExitIconPath) {
        this.configExitIconPath = configExitIconPath;
    }

    public int getNextBtnEnableBgColor(Context context, int colorId) {
        return ResourceUtil.getIntColor(context, this.nextBtnEnableBgColor, colorId);
    }

    public void setNextBtnEnableBgColor(String nextBtnEnableBgColor) {
        this.nextBtnEnableBgColor = nextBtnEnableBgColor;
    }

    public int getNextBtnEnableTxtColor(Context context, int colorId) {
        return ResourceUtil.getIntColor(context, this.nextBtnEnableTxtColor, colorId);
    }

    public void setNextBtnEnableTxtColor(String nextBtnEnableTxtColor) {
        this.nextBtnEnableTxtColor = nextBtnEnableTxtColor;
    }

    public int getDatePickerConfirmColor(Context context, int colorId) {
        return ResourceUtil.getIntColor(context, this.datePickerConfirmColor, colorId);
    }

    public void setDatePickerConfirmColor(String datePickerConfirmColor) {
        this.datePickerConfirmColor = datePickerConfirmColor;
    }

    public int getDatePickerCancelColor(Context context, int colorId) {
        return ResourceUtil.getIntColor(context, this.datePickerCancelColor, colorId);
    }

    public void setDatePickerCancelColor(String datePickerCancelColor) {
        this.datePickerCancelColor = datePickerCancelColor;
    }

    public int getDatePickerSelectedColor(Context context, int colorId) {
        return ResourceUtil.getIntColor(context, this.datePickerSelectedColor, colorId);
    }

    public void setDatePickerSelectedColor(String datePickerSelectedColor) {
        this.datePickerSelectedColor = datePickerSelectedColor;
    }

    public int getDatePickerDefaultColor(Context context, int colorId) {
        return ResourceUtil.getIntColor(context, this.datePickerDefaultColor, colorId);
    }

    public void setDatePickerDefaultColor(String datePickerDefaultColor) {
        this.datePickerDefaultColor = datePickerDefaultColor;
    }

    public int getDatePickerDividerColor(Context context, int colorId) {
        return ResourceUtil.getIntColor(context, this.datePickerDividerColor, colorId);
    }

    public void setDatePickerDividerColor(String datePickerDividerColor) {
        this.datePickerDividerColor = datePickerDividerColor;
    }

    public int getDatePickerLineColor(Context context, int colorId) {
        return ResourceUtil.getIntColor(context, this.datePickerLineColor, colorId);
    }

    public void setDatePickerLineColor(String datePickerLineColor) {
        this.datePickerLineColor = datePickerLineColor;
    }

    public int getDatePickerBgColor(Context context, int colorId) {
        return ResourceUtil.getIntColor(context, this.datePickerBgColor, colorId);
    }

    public void setDatePickerBgColor(String datePickerBgColor) {
        this.datePickerBgColor = datePickerBgColor;
    }

    public int getDialogConfigErrTitleColor(Context context, int colorId) {
        return ResourceUtil.getIntColor(context, this.dialogConfigErrTitleColor, colorId);
    }

    public void setDialogConfigErrTitleColor(String dialogConfigErrTitleColor) {
        this.dialogConfigErrTitleColor = dialogConfigErrTitleColor;
    }

    public int getDialogConfigErrMsgColor(Context context, int colorId) {
        return ResourceUtil.getIntColor(context, this.dialogConfigErrMsgColor, colorId);
    }

    public void setDialogConfigErrMsgColor(String dialogConfigErrMsgColor) {
        this.dialogConfigErrMsgColor = dialogConfigErrMsgColor;
    }

    public int getDialogConfigErrConfirmColor(Context context, int colorId) {
        return ResourceUtil.getIntColor(context, this.dialogConfigErrConfirmColor, colorId);
    }

    public void setDialogConfigErrConfirmColor(String dialogConfigErrConfirmColor) {
        this.dialogConfigErrConfirmColor = dialogConfigErrConfirmColor;
    }

    public int getReadTitleColor(Context context, int colorId) {
        return ResourceUtil.getIntColor(context, this.readTitleColor, colorId);
    }

    public void setReadTitleColor(String readTitleColor) {
        this.readTitleColor = readTitleColor;
    }

    public String getReadExitIconPath() {
        return this.readExitIconPath;
    }

    public void setReadExitIconPath(String readExitIconPath) {
        this.readExitIconPath = readExitIconPath;
    }

    public String getReadBackIconPath() {
        return this.readBackIconPath;
    }

    public void setReadBackIconPath(String readBackIconPath) {
        this.readBackIconPath = readBackIconPath;
    }

    public String getReadBackIconBase64() {
        return this.readBackIconBase64;
    }

    public void setReadBackIconBase64(String readBackIconBase64) {
        this.readBackIconBase64 = readBackIconBase64;
    }

    public String getReadExitIconBase64() {
        return this.readExitIconBase64;
    }

    public void setReadExitIconBase64(String readExitIconBase64) {
        this.readExitIconBase64 = readExitIconBase64;
    }

    public int getReadHintColor(Context context, int colorId) {
        return ResourceUtil.getIntColor(context, this.readHintColor, colorId);
    }

    public void setReadHintColor(String readHintColor) {
        this.readHintColor = readHintColor;
    }

    public int getReadBtnTxtColor(Context context, int colorId) {
        return ResourceUtil.getIntColor(context, this.readBtnTxtColor, colorId);
    }

    public void setReadBtnTxtColor(String readBtnTxtColor) {
        this.readBtnTxtColor = readBtnTxtColor;
    }

    public int getReadBtnBgColor(Context context, int colorId) {
        return ResourceUtil.getIntColor(context, this.readBtnBgColor, colorId);
    }

    public void setReadBtnBgColor(String readBtnBgColor) {
        this.readBtnBgColor = readBtnBgColor;
    }

    public int getReadDialogTitleColor(Context context, int colorId) {
        return ResourceUtil.getIntColor(context, this.readDialogTitleColor, colorId);
    }

    public void setReadDialogTitleColor(String readDialogTitleColor) {
        this.readDialogTitleColor = readDialogTitleColor;
    }

    public int getReadDialogBgColor(Context context, int colorId) {
        return ResourceUtil.getIntColor(context, this.readDialogBgColor, colorId);
    }

    public void setReadDialogBgColor(String readDialogBgColor) {
        this.readDialogBgColor = readDialogBgColor;
    }

    public int getReadDialogBtnTxtColor(Context context, int colorId) {
        return ResourceUtil.getIntColor(context, this.readDialogBtnTxtColor, colorId);
    }

    public void setReadDialogBtnTxtColor(String readDialogBtnTxtColor) {
        this.readDialogBtnTxtColor = readDialogBtnTxtColor;
    }

    public int getReadDialogBtnBgColor(Context context, int colorId) {
        return ResourceUtil.getIntColor(context, this.readDialogBtnBgColor, colorId);
    }

    public void setReadDialogBtnBgColor(String readDialogBtnBgColor) {
        this.readDialogBtnBgColor = readDialogBtnBgColor;
    }

    public int getReadDialogHintColor(Context context, int colorId) {
        return ResourceUtil.getIntColor(context, this.readDialogHintColor, colorId);
    }

    public void setReadDialogHintColor(String readDialogHintColor) {
        this.readDialogHintColor = readDialogHintColor;
    }

    public int getReadDialogMsgColor(Context context, int colorId) {
        return ResourceUtil.getIntColor(context, this.readDialogMsgColor, colorId);
    }

    public void setReadDialogMsgColor(String readDialogMsgColor) {
        this.readDialogMsgColor = readDialogMsgColor;
    }

    public int getReadDialogReadingMsgColor(Context context, int colorId) {
        return ResourceUtil.getIntColor(context, this.readDialogReadingMsgColor, colorId);
    }

    public void setReadDialogReadingMsgColor(String readDialogReadingMsgColor) {
        this.readDialogReadingMsgColor = readDialogReadingMsgColor;
    }

    public int getReadDialogSuccessMsgColor(Context context, int colorId) {
        return ResourceUtil.getIntColor(context, this.readDialogSuccessMsgColor, colorId);
    }

    public void setReadDialogSuccessMsgColor(String readDialogSuccessMsgColor) {
        this.readDialogSuccessMsgColor = readDialogSuccessMsgColor;
    }

    public String getReadDialogErrIconPath() {
        return this.readDialogErrIconPath;
    }

    public void setReadDialogErrIconPath(String readDialogErrIconPath) {
        this.readDialogErrIconPath = readDialogErrIconPath;
    }

    public String getReadDialogErrIconBase64() {
        return this.readDialogErrIconBase64;
    }

    public void setReadDialogErrIconBase64(String readDialogErrIconBase64) {
        this.readDialogErrIconBase64 = readDialogErrIconBase64;
    }

    public String getReadingAnimBgPath() {
        return this.readingAnimBgPath;
    }

    public void setReadingAnimBgPath(String readingAnimBgPath) {
        this.readingAnimBgPath = readingAnimBgPath;
    }

    public String getReadingAnimBgBase64() {
        return this.readingAnimBgBase64;
    }

    public void setReadingAnimBgBase64(String readingAnimBgBase64) {
        this.readingAnimBgBase64 = readingAnimBgBase64;
    }

    public int getAnimSignLightColor(Context context, int colorId) {
        return ResourceUtil.getIntColor(context, this.animSignLightColor, colorId);
    }

    public void setAnimSignLightColor(String animSignLightColor) {
        this.animSignLightColor = animSignLightColor;
    }

    public int getAnimSignDarkColor(Context context, int colorId) {
        return ResourceUtil.getIntColor(context, this.animSignDarkColor, colorId);
    }

    public void setAnimSignDarkColor(String animSignDarkColor) {
        this.animSignDarkColor = animSignDarkColor;
    }

    public String getAnimIDCardPath() {
        return this.animIDCardPath;
    }

    public void setAnimIDCardPath(String animIDCardPath) {
        this.animIDCardPath = animIDCardPath;
    }

    public String getAnimIDCardBase64() {
        return this.animIDCardBase64;
    }

    public void setAnimIDCardBase64(String animIDCardBase64) {
        this.animIDCardBase64 = animIDCardBase64;
    }

    public String getAnimPassportPath() {
        return this.animPassportPath;
    }

    public void setAnimPassportPath(String animPassportPath) {
        this.animPassportPath = animPassportPath;
    }

    public String getAnimPassportBase64() {
        return this.animPassportBase64;
    }

    public void setAnimPassportBase64(String animPassportBase64) {
        this.animPassportBase64 = animPassportBase64;
    }

    public String getAnimFingerPath() {
        return this.animFingerPath;
    }

    public void setAnimFingerPath(String animFingerPath) {
        this.animFingerPath = animFingerPath;
    }

    public String getAnimFingerBase64() {
        return this.animFingerBase64;
    }

    public void setAnimFingerBase64(String animFingerBase64) {
        this.animFingerBase64 = animFingerBase64;
    }

    public int getPhoneFrameColor(Context context, int colorId) {
        return ResourceUtil.getIntColor(context, this.phoneFrameColor, colorId);
    }

    public void setPhoneFrameColor(String phoneFrameColor) {
        this.phoneFrameColor = phoneFrameColor;
    }

    public int getPhoneBgColor(Context context, int colorId) {
        return ResourceUtil.getIntColor(context, this.phoneBgColor, colorId);
    }

    public void setPhoneBgColor(String phoneBgColor) {
        this.phoneBgColor = phoneBgColor;
    }

    public String getReadDialogSuccessIconPath() {
        return this.readDialogSuccessIconPath;
    }

    public void setReadDialogSuccessIconPath(String readDialogSuccessIconPath) {
        this.readDialogSuccessIconPath = readDialogSuccessIconPath;
    }

    public String getReadDialogSuccessIconBase64() {
        return this.readDialogSuccessIconBase64;
    }

    public void setReadDialogSuccessIconBase64(String readDialogSuccessIconBase64) {
        this.readDialogSuccessIconBase64 = readDialogSuccessIconBase64;
    }

    public String getVerifyLoadingPath() {
        return this.verifyLoadingPath;
    }

    public void setVerifyLoadingPath(String verifyLoadingPath) {
        this.verifyLoadingPath = verifyLoadingPath;
    }

    public String getVerifyLoadingBase64() {
        return this.verifyLoadingBase64;
    }

    public void setVerifyLoadingBase64(String verifyLoadingBase64) {
        this.verifyLoadingBase64 = verifyLoadingBase64;
    }

    public int getLoadingTxtColor(Context context, int colorId) {
        return ResourceUtil.getIntColor(context, this.loadingTxtColor, colorId);
    }

    public void setLoadingTxtColor(String loadingTxtColor) {
        this.loadingTxtColor = loadingTxtColor;
    }

    public int getDialogNFCPermissionTitleColor(Context context, int colorId) {
        return ResourceUtil.getIntColor(context, this.dialogNFCPermissionTitleColor, colorId);
    }

    public void setDialogNFCPermissionTitleColor(String dialogNFCPermissionTitleColor) {
        this.dialogNFCPermissionTitleColor = dialogNFCPermissionTitleColor;
    }

    public int getDialogNFCPermissionMsgColor(Context context, int colorId) {
        return ResourceUtil.getIntColor(context, this.dialogNFCPermissionMsgColor, colorId);
    }

    public void setDialogNFCPermissionMsgColor(String dialogNFCPermissionMsgColor) {
        this.dialogNFCPermissionMsgColor = dialogNFCPermissionMsgColor;
    }

    public int getDialogNFCPermissionCancelColor(Context context, int colorId) {
        return ResourceUtil.getIntColor(context, this.dialogNFCPermissionCancelColor, colorId);
    }

    public void setDialogNFCPermissionCancelColor(String dialogNFCPermissionCancelColor) {
        this.dialogNFCPermissionCancelColor = dialogNFCPermissionCancelColor;
    }

    public int getDialogNFCPermissionConfirmColor(Context context, int colorId) {
        return ResourceUtil.getIntColor(context, this.dialogNFCPermissionConfirmColor, colorId);
    }

    public void setDialogNFCPermissionConfirmColor(String dialogNFCPermissionConfirmColor) {
        this.dialogNFCPermissionConfirmColor = dialogNFCPermissionConfirmColor;
    }

    public int getDialogNFCReadPermissionTitleColor(Context context, int colorId) {
        return ResourceUtil.getIntColor(context, this.dialogNFCReadPermissionTitleColor, colorId);
    }

    public void setDialogNFCReadPermissionTitleColor(String dialogNFCReadPermissionTitleColor) {
        this.dialogNFCReadPermissionTitleColor = dialogNFCReadPermissionTitleColor;
    }

    public int getDialogNFCReadPermissionMsgColor(Context context, int colorId) {
        return ResourceUtil.getIntColor(context, this.dialogNFCReadPermissionMsgColor, colorId);
    }

    public void setDialogNFCReadPermissionMsgColor(String dialogNFCReadPermissionMsgColor) {
        this.dialogNFCReadPermissionMsgColor = dialogNFCReadPermissionMsgColor;
    }

    public int getDialogNFCReadPermissionCancelColor(Context context, int colorId) {
        return ResourceUtil.getIntColor(context, this.dialogNFCReadPermissionCancelColor, colorId);
    }

    public void setDialogNFCReadPermissionCancelColor(String dialogNFCReadPermissionCancelColor) {
        this.dialogNFCReadPermissionCancelColor = dialogNFCReadPermissionCancelColor;
    }

    public int getDialogNFCReadPermissionConfirmColor(Context context, int colorId) {
        return ResourceUtil.getIntColor(context, this.dialogNFCReadPermissionConfirmColor, colorId);
    }

    public void setDialogNFCReadPermissionConfirmColor(String dialogNFCReadPermissionConfirmColor) {
        this.dialogNFCReadPermissionConfirmColor = dialogNFCReadPermissionConfirmColor;
    }

    public String getClosePositionHintIconPath() {
        return this.closePositionHintIconPath;
    }

    public void setClosePositionHintIconPath(String closePositionHintIconPath) {
        this.closePositionHintIconPath = closePositionHintIconPath;
    }

    public String getClosePositionHintIconBase64() {
        return this.closePositionHintIconBase64;
    }

    public void setClosePositionHintIconBase64(String closePositionHintIconBase64) {
        this.closePositionHintIconBase64 = closePositionHintIconBase64;
    }

    public String getPositionEntryBase64() {
        return this.positionEntryBase64;
    }

    public void setPositionEntryBase64(String positionEntryBase64) {
        this.positionEntryBase64 = positionEntryBase64;
    }

    public String getPositionEntryPath() {
        return this.positionEntryPath;
    }

    public void setPositionEntryPath(String positionEntryPath) {
        this.positionEntryPath = positionEntryPath;
    }

    public int getPositionHintColor(Context context, int colorId) {
        return ResourceUtil.getIntColor(context, this.positionHintColor, colorId);
    }

    public void setPositionHintColor(String positionHintColor) {
        this.positionHintColor = positionHintColor;
    }

    public int getPositionCheckHintColor(Context context, int colorId) {
        return ResourceUtil.getIntColor(context, this.positionCheckHintColor, colorId);
    }

    public void setPositionCheckHintColor(String positionCheckHintColor) {
        this.positionCheckHintColor = positionCheckHintColor;
    }
}
