package com.dtf.face.config;

import android.content.Context;
import android.graphics.Color;
import com.dtf.face.baseverify.R;
import com.dtf.face.log.RecordService;
import com.dtf.face.utils.CustomConfigUtil;
import com.dtf.face.utils.ResourceUtil;

/* loaded from: classes.dex */
public class GuideConfig {
    private String dialogExitCancelColor;
    private String dialogExitConfirmColor;
    private String dialogExitMsgColor;
    private String dialogExitTitleColor;
    private String dialogNetworkFailedConfirmColor;
    private String dialogNetworkFailedMsgColor;
    private String dialogNetworkFailedTitleColor;
    private String dialogPermissionFailedConfirmColor;
    private String dialogPermissionFailedMsgColor;
    private String dialogPermissionFailedTitleColor;
    private String dialogSupportFailedConfirmColor;
    private String dialogSupportFailedMsgColor;
    private String dialogSupportFailedTitleColor;
    private String loadingPageColor;
    private String permissionToastBgColor;
    private String permissionToastMsgColor;
    private String permissionToastTitleColor;
    private String statusBarLightTxt;
    private String titleBackBase64;
    private String titleBackPath;
    private String titleCloseBase64;
    private String titleClosePath;

    public CustomConfigUtil.DialogConfig getDialogExitConfig(Context context, int i, int i2) {
        CustomConfigUtil.DialogConfig dialogConfig = new CustomConfigUtil.DialogConfig();
        dialogConfig.titleColor = ResourceUtil.getIntColor(context, this.dialogExitTitleColor, R.color.dtf_dialog_title_color);
        dialogConfig.msgColor = ResourceUtil.getIntColor(context, this.dialogExitMsgColor, R.color.dtf_dialog_msg_color);
        dialogConfig.confirmColor = ResourceUtil.getIntColor(context, this.dialogExitConfirmColor, i);
        dialogConfig.cancelColor = ResourceUtil.getIntColor(context, this.dialogExitCancelColor, i2);
        return dialogConfig;
    }

    public CustomConfigUtil.DialogConfig getDialogNetworkFailedConfig(Context context, int i) {
        CustomConfigUtil.DialogConfig dialogConfig = new CustomConfigUtil.DialogConfig();
        dialogConfig.titleColor = ResourceUtil.getIntColor(context, this.dialogNetworkFailedTitleColor, R.color.dtf_dialog_title_color);
        dialogConfig.msgColor = ResourceUtil.getIntColor(context, this.dialogNetworkFailedMsgColor, R.color.dtf_dialog_msg_color);
        dialogConfig.confirmColor = ResourceUtil.getIntColor(context, this.dialogNetworkFailedConfirmColor, i);
        return dialogConfig;
    }

    public CustomConfigUtil.DialogConfig getDialogPermissionFailedConfig(Context context, int i) {
        CustomConfigUtil.DialogConfig dialogConfig = new CustomConfigUtil.DialogConfig();
        dialogConfig.titleColor = ResourceUtil.getIntColor(context, this.dialogPermissionFailedTitleColor, R.color.dtf_dialog_title_color);
        dialogConfig.msgColor = ResourceUtil.getIntColor(context, this.dialogPermissionFailedMsgColor, R.color.dtf_dialog_msg_color);
        dialogConfig.confirmColor = ResourceUtil.getIntColor(context, this.dialogPermissionFailedConfirmColor, i);
        return dialogConfig;
    }

    public CustomConfigUtil.DialogConfig getDialogSupportFailedConfig(Context context, int i) {
        CustomConfigUtil.DialogConfig dialogConfig = new CustomConfigUtil.DialogConfig();
        dialogConfig.titleColor = ResourceUtil.getIntColor(context, this.dialogSupportFailedTitleColor, R.color.dtf_dialog_title_color);
        dialogConfig.msgColor = ResourceUtil.getIntColor(context, this.dialogSupportFailedMsgColor, R.color.dtf_dialog_msg_color);
        dialogConfig.confirmColor = ResourceUtil.getIntColor(context, this.dialogSupportFailedConfirmColor, i);
        return dialogConfig;
    }

    public int getLoadingPageColor(Context context, int i) {
        return ResourceUtil.getIntColor(context, this.loadingPageColor, i);
    }

    public int getPermissionToastBgColor(Context context, int i) {
        return ResourceUtil.getIntColor(context, this.permissionToastBgColor, i);
    }

    public int getPermissionToastMsgColor(Context context, int i) {
        return ResourceUtil.getIntColor(context, this.permissionToastMsgColor, i);
    }

    public int getPermissionToastTitleColor(Context context, int i) {
        return ResourceUtil.getIntColor(context, this.permissionToastTitleColor, i);
    }

    public String getTitleBackBase64() {
        return this.titleBackBase64;
    }

    public String getTitleBackPath() {
        return this.titleBackPath;
    }

    public String getTitleCloseBase64() {
        return this.titleCloseBase64;
    }

    public String getTitleClosePath() {
        return this.titleClosePath;
    }

    public boolean hasLoadingPageColor() {
        return ResourceUtil.isValidColor(this.loadingPageColor);
    }

    public boolean isLightStatusBar() {
        return true ^ String.valueOf(true).equalsIgnoreCase(this.statusBarLightTxt);
    }

    public boolean needTransparentLoading(Context context) {
        try {
            return Color.alpha(getLoadingPageColor(context, R.color.dtf_guide_loading_page_default)) == 0;
        } catch (Throwable th) {
            RecordService.getInstance().recordException(th);
            return false;
        }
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

    public void setDialogNetworkFailedConfirmColor(String str) {
        this.dialogNetworkFailedConfirmColor = str;
    }

    public void setDialogNetworkFailedMsgColor(String str) {
        this.dialogNetworkFailedMsgColor = str;
    }

    public void setDialogNetworkFailedTitleColor(String str) {
        this.dialogNetworkFailedTitleColor = str;
    }

    public void setDialogPermissionFailedConfirmColor(String str) {
        this.dialogPermissionFailedConfirmColor = str;
    }

    public void setDialogPermissionFailedMsgColor(String str) {
        this.dialogPermissionFailedMsgColor = str;
    }

    public void setDialogPermissionFailedTitleColor(String str) {
        this.dialogPermissionFailedTitleColor = str;
    }

    public void setDialogSupportFailedConfirmColor(String str) {
        this.dialogSupportFailedConfirmColor = str;
    }

    public void setDialogSupportFailedMsgColor(String str) {
        this.dialogSupportFailedMsgColor = str;
    }

    public void setDialogSupportFailedTitleColor(String str) {
        this.dialogSupportFailedTitleColor = str;
    }

    public void setLoadingPageColor(String str) {
        this.loadingPageColor = str;
    }

    public void setPermissionToastBgColor(String str) {
        this.permissionToastBgColor = str;
    }

    public void setPermissionToastMsgColor(String str) {
        this.permissionToastMsgColor = str;
    }

    public void setPermissionToastTitleColor(String str) {
        this.permissionToastTitleColor = str;
    }

    public void setStatusBarLightTxt(String str) {
        this.statusBarLightTxt = str;
    }

    public void setTitleBackBase64(String str) {
        this.titleBackBase64 = str;
    }

    public void setTitleBackPath(String str) {
        this.titleBackPath = str;
    }

    public void setTitleCloseBase64(String str) {
        this.titleCloseBase64 = str;
    }

    public void setTitleClosePath(String str) {
        this.titleClosePath = str;
    }
}
