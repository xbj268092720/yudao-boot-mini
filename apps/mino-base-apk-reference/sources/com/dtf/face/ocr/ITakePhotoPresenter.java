package com.dtf.face.ocr;

import android.app.Activity;
import android.graphics.Bitmap;
import com.dtf.face.ocr.api.IDTOCRTakePhotoFragment;
import com.dtf.face.ocr.api.IOCRCallback;

/* loaded from: classes.dex */
public interface ITakePhotoPresenter {
    Bitmap getBitmapTaken();

    void newFragment(Activity activity, IDTOCRTakePhotoFragment iDTOCRTakePhotoFragment);

    void setOCRCallBack(IOCRCallback iOCRCallback);
}
