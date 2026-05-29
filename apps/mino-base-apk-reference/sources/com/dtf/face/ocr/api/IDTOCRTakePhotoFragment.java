package com.dtf.face.ocr.api;

import android.graphics.Bitmap;
import android.graphics.RectF;
import android.view.SurfaceView;
import com.dtf.face.api.IDTBaseOCRUICallBack;
import com.dtf.face.camera.ICamCallback;
import com.dtf.face.ocr.OCRConst;

/* loaded from: classes.dex */
public interface IDTOCRTakePhotoFragment extends IDTBaseOCRUICallBack {

    public interface ITakePhotoCallback {
        OCRConst.OCRStage getStage();

        SurfaceView getSurfaceView();

        void onClickClose();

        void onClickConfirmPhoto(Bitmap bitmap, RectF rectF);

        void onClickTakePhoto();

        void reTakePhoto();

        void switchFlash(boolean z, ICamCallback<Boolean> iCamCallback);
    }

    void onSurfaceChanged(double d, double d2);

    void setOCRCallback(ITakePhotoCallback iTakePhotoCallback);

    void setTakenPicture(Bitmap bitmap);
}
