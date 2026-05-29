package com.ypx.imagepicker.views;

import androidx.core.view.ViewCompat;
import com.ypx.imagepicker.ImagePicker;
import com.ypx.imagepicker.R;

/* loaded from: classes2.dex */
public class PickerUiConfig {
    public static final int DIRECTION_BOTTOM = 2;
    public static final int DIRECTION_TOP = 1;
    private int FillIconID;
    private int fitIconID;
    private int fullIconID;
    private int gapIconID;
    private boolean isShowStatusBar;
    private PickerUiProvider pickerUiProvider;
    private int statusBarColor;
    private int themeColor;
    private int videoPauseIconID;
    private int pickerBackgroundColor = -1;
    private int previewBackgroundColor = -1;
    private int singleCropBackgroundColor = -1;
    private int folderListOpenDirection = 1;
    private int folderListOpenMaxMargin = 0;
    private int cropViewBackgroundColor = ViewCompat.MEASURED_STATE_MASK;

    public PickerUiProvider getPickerUiProvider() {
        PickerUiProvider pickerUiProvider = this.pickerUiProvider;
        return pickerUiProvider == null ? new PickerUiProvider() : pickerUiProvider;
    }

    public void setPickerUiProvider(PickerUiProvider pickerUiProvider) {
        this.pickerUiProvider = pickerUiProvider;
    }

    public int getPickerBackgroundColor() {
        int i = this.pickerBackgroundColor;
        if (i == 0) {
            return -1;
        }
        return i;
    }

    public int getSingleCropBackgroundColor() {
        return this.singleCropBackgroundColor;
    }

    public void setSingleCropBackgroundColor(int i) {
        this.singleCropBackgroundColor = i;
    }

    public void setPickerBackgroundColor(int i) {
        this.pickerBackgroundColor = i;
    }

    public int getPreviewBackgroundColor() {
        return this.previewBackgroundColor;
    }

    public void setPreviewBackgroundColor(int i) {
        this.previewBackgroundColor = i;
    }

    public int getFolderListOpenDirection() {
        return this.folderListOpenDirection;
    }

    public void setFolderListOpenDirection(int i) {
        this.folderListOpenDirection = i;
    }

    public boolean isShowFromBottom() {
        return this.folderListOpenDirection == 2;
    }

    public boolean isShowStatusBar() {
        return this.isShowStatusBar;
    }

    public void setShowStatusBar(boolean z) {
        this.isShowStatusBar = z;
    }

    public int getStatusBarColor() {
        return this.statusBarColor;
    }

    public void setStatusBarColor(int i) {
        this.statusBarColor = i;
    }

    public int getFolderListOpenMaxMargin() {
        return this.folderListOpenMaxMargin;
    }

    public void setFolderListOpenMaxMargin(int i) {
        this.folderListOpenMaxMargin = i;
    }

    public int getCropViewBackgroundColor() {
        int i = this.cropViewBackgroundColor;
        return i == 0 ? ViewCompat.MEASURED_STATE_MASK : i;
    }

    public void setCropViewBackgroundColor(int i) {
        this.cropViewBackgroundColor = i;
    }

    public int getFullIconID() {
        if (this.fullIconID == 0) {
            this.fullIconID = R.mipmap.picker_icon_full;
        }
        return this.fullIconID;
    }

    public void setFullIconID(int i) {
        this.fullIconID = i;
    }

    public int getFitIconID() {
        if (this.fitIconID == 0) {
            this.fitIconID = R.mipmap.picker_icon_fit;
        }
        return this.fitIconID;
    }

    public void setFitIconID(int i) {
        this.fitIconID = i;
    }

    public int getGapIconID() {
        if (this.gapIconID == 0) {
            this.gapIconID = R.mipmap.picker_icon_haswhite;
        }
        return this.gapIconID;
    }

    public void setGapIconID(int i) {
        this.gapIconID = i;
    }

    public int getFillIconID() {
        if (this.FillIconID == 0) {
            this.FillIconID = R.mipmap.picker_icon_fill;
        }
        return this.FillIconID;
    }

    public void setFillIconID(int i) {
        this.FillIconID = i;
    }

    public int getVideoPauseIconID() {
        if (this.videoPauseIconID == 0) {
            this.videoPauseIconID = R.mipmap.picker_icon_video;
        }
        return this.videoPauseIconID;
    }

    public void setVideoPauseIconID(int i) {
        this.videoPauseIconID = i;
    }

    public int getThemeColor() {
        return this.themeColor;
    }

    public void setThemeColor(int i) {
        this.themeColor = i;
        ImagePicker.setThemeColor(i);
    }
}
