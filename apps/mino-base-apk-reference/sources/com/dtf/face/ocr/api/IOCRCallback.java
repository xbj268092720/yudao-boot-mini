package com.dtf.face.ocr.api;

import android.graphics.Bitmap;
import com.dtf.face.network.model.OCRInfo;
import com.dtf.face.ocr.ITakePhotoPresenter;
import com.dtf.face.ocr.OCRConst;
import com.dtf.face.ocr.entify.ErrorModel;

/* loaded from: classes.dex */
public interface IOCRCallback {
    boolean checkPermission();

    void choosePhoto();

    OCRConst.OCRStage getCurrentStage();

    ITakePhotoPresenter getOCRTakePhotoPresenter();

    OCRConst.OCRStage nextStage(ErrorModel errorModel);

    void onError(String str);

    void onExit();

    void onTakePhotoCloseClick();

    void startOCRIdentify(Bitmap bitmap, String str);

    String updateOcrInfo(OCRInfo oCRInfo);
}
