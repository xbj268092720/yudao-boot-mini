package com.ypx.imagepicker.bean;

/* loaded from: classes2.dex */
public enum PickerError {
    CANCEL(-26883, "pick cancel"),
    MEDIA_NOT_FOUND(-26884, "not found media files"),
    PRESENTER_NOT_FOUND(-26885, "not found presenter,you must be implements IMultiPickerBindPresenter or ICropPickerBindPresenter"),
    UI_CONFIG_NOT_FOUND(-26886, "presenter not found uiConfig,please check IMultiPickerBindPresenter or ICropPickerBindPresenter's getUiConfig() method realize"),
    SELECT_CONFIG_NOT_FOUND(-26887, "not found selectConfig or cropConfig"),
    CROP_URL_NOT_FOUND(-26888, "not found imagePath to crop"),
    CROP_EXCEPTION(-26889, "crop exception"),
    TAKE_PHOTO_FAILED(-268890, "takePhoto failed"),
    MIMETYPES_EMPTY(-268892, "mimeTypes size is 0"),
    OTHER(-26891, "other error");

    private int mCode;
    private String mMessage;

    PickerError(int i, String str) {
        this.mCode = i;
        this.mMessage = str;
    }

    public void setMessage(String str) {
        this.mMessage = str;
    }

    public static PickerError valueOf(int i) {
        PickerError pickerError = CANCEL;
        if (i == pickerError.getCode()) {
            return pickerError;
        }
        PickerError pickerError2 = PRESENTER_NOT_FOUND;
        if (i == pickerError2.getCode()) {
            return pickerError2;
        }
        PickerError pickerError3 = UI_CONFIG_NOT_FOUND;
        if (i == pickerError3.getCode()) {
            return pickerError3;
        }
        PickerError pickerError4 = SELECT_CONFIG_NOT_FOUND;
        if (i == pickerError4.getCode()) {
            return pickerError4;
        }
        PickerError pickerError5 = MEDIA_NOT_FOUND;
        return i == pickerError5.getCode() ? pickerError5 : OTHER;
    }

    public int getCode() {
        return this.mCode;
    }

    public String getMessage() {
        return this.mMessage;
    }
}
