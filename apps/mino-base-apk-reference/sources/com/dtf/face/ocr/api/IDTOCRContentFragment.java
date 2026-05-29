package com.dtf.face.ocr.api;

import android.graphics.Bitmap;
import android.graphics.RectF;
import android.view.View;
import com.dtf.face.api.IDTBaseOCRUICallBack;
import com.dtf.face.network.model.OCRInfo;
import com.dtf.face.ocr.OCRConst;
import com.dtf.face.ocr.entify.ErrorModel;

/* loaded from: classes.dex */
public interface IDTOCRContentFragment extends IDTBaseOCRUICallBack {

    public interface IBottomBtnView {
        void setOnClickListener(View.OnClickListener onClickListener);

        void setTxtAndEnable(String str, boolean z);
    }

    public interface ICardPhotoView {

        public interface IClickListener {
            void onCardClick();

            void onRequireClick();
        }

        void setCardPhoto(boolean z, Bitmap bitmap);

        void setOnClickListener(IClickListener iClickListener);
    }

    public interface IGuideStageView {
        void setStage(OCRConst.OCRStage oCRStage);
    }

    public interface IInfoView {
        OCRInfo getInfo();

        void setInfo(String str, String str2);
    }

    public interface IPhotoSourceChooseView {

        public interface PhotoSourceChooseClickListener {
            void onChoosePhotoFromAlbum();

            void onTakePhotoClick();
        }

        void setPhotoSourceChooseClickListener(PhotoSourceChooseClickListener photoSourceChooseClickListener);
    }

    public interface ITitleView {
        void setOnClickListener(View.OnClickListener onClickListener);
    }

    void finishTakePhotoPage();

    void hideLoading();

    void onIdentityResult(OCRInfo oCRInfo, ErrorModel errorModel);

    void onPermissionGranted();

    void onPhotoTakenCompleted(Bitmap bitmap, RectF rectF, String str);

    void setOCRCallback(IOCRCallback iOCRCallback);

    void showLoading();
}
