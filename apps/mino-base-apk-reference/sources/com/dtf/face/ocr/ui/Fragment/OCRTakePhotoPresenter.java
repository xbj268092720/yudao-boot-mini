package com.dtf.face.ocr.ui.Fragment;

import android.app.Activity;
import android.graphics.Bitmap;
import android.graphics.RectF;
import android.hardware.Camera;
import android.os.Looper;
import android.view.SurfaceView;
import android.widget.FrameLayout;
import com.dtf.face.ToygerConst;
import com.dtf.face.camera.CameraData;
import com.dtf.face.camera.CameraSurfaceView;
import com.dtf.face.camera.ICamCallback;
import com.dtf.face.camera.ICameraCallback;
import com.dtf.face.camera.ICameraInterface;
import com.dtf.face.camera.ICameraTakePicture;
import com.dtf.face.log.RecordConst;
import com.dtf.face.log.RecordService;
import com.dtf.face.ocr.ITakePhotoPresenter;
import com.dtf.face.ocr.OCRConst;
import com.dtf.face.ocr.api.IDTOCRTakePhotoFragment;
import com.dtf.face.ocr.api.IOCRCallback;
import com.dtf.face.ocr.ui.OCRActivity;

/* loaded from: classes.dex */
public class OCRTakePhotoPresenter implements ITakePhotoPresenter, ICameraCallback {
    private Bitmap bitmapToVerify;
    private IOCRCallback iOCRCallback;
    private IDTOCRTakePhotoFragment iOCRTakePhotoFragment;
    public Activity ocrActivity;
    private CameraSurfaceView mCameraSurfaceView = null;
    private long startTime = -1;

    /* renamed from: com.dtf.face.ocr.ui.Fragment.OCRTakePhotoPresenter$1, reason: invalid class name */
    public class AnonymousClass1 implements IDTOCRTakePhotoFragment.ITakePhotoCallback {
        public long lastTakePhotoClickTime = -1;
        public long lastConfirmClickTime = -1;
        public long lastRetakeClickTime = -1;

        public AnonymousClass1() {
        }

        @Override // com.dtf.face.ocr.api.IDTOCRTakePhotoFragment.ITakePhotoCallback
        public OCRConst.OCRStage getStage() {
            return OCRTakePhotoPresenter.this.iOCRCallback != null ? OCRTakePhotoPresenter.this.iOCRCallback.getCurrentStage() : OCRConst.OCRStage.DTFOCRVerifyFront;
        }

        @Override // com.dtf.face.ocr.api.IDTOCRTakePhotoFragment.ITakePhotoCallback
        public SurfaceView getSurfaceView() {
            return OCRTakePhotoPresenter.this.mCameraSurfaceView;
        }

        @Override // com.dtf.face.ocr.api.IDTOCRTakePhotoFragment.ITakePhotoCallback
        public void onClickClose() {
            if (OCRTakePhotoPresenter.this.iOCRCallback != null) {
                OCRTakePhotoPresenter.this.iOCRCallback.onTakePhotoCloseClick();
            }
        }

        @Override // com.dtf.face.ocr.api.IDTOCRTakePhotoFragment.ITakePhotoCallback
        public void onClickConfirmPhoto(Bitmap bitmap, RectF rectF) {
            if (System.currentTimeMillis() - this.lastConfirmClickTime > 1000) {
                this.lastConfirmClickTime = System.currentTimeMillis();
                Activity activity = OCRTakePhotoPresenter.this.ocrActivity;
                if (activity == null || !(activity instanceof OCRActivity)) {
                    RecordService.getInstance().recordEvent(4, "invalidOCRActivity", RecordConst.LOG_ERR_MSG, OCRTakePhotoPresenter.this.ocrActivity.getClass().getName());
                } else {
                    ((OCRActivity) activity).onPhotoTakeCompleted(bitmap, rectF, OCRConst.SOURCE_CAMERA);
                }
            }
        }

        @Override // com.dtf.face.ocr.api.IDTOCRTakePhotoFragment.ITakePhotoCallback
        public void onClickTakePhoto() {
            if (System.currentTimeMillis() - this.lastTakePhotoClickTime > 1000) {
                this.lastTakePhotoClickTime = System.currentTimeMillis();
                if (OCRTakePhotoPresenter.this.mCameraSurfaceView != null) {
                    OCRTakePhotoPresenter.this.mCameraSurfaceView.getCameraInterface(new ICamCallback<ICameraInterface>() { // from class: com.dtf.face.ocr.ui.Fragment.OCRTakePhotoPresenter.1.1
                        @Override // com.dtf.face.camera.ICamCallback
                        public void onResult(ICameraInterface iCameraInterface) {
                            if (iCameraInterface != null) {
                                final Camera camera = iCameraInterface.getCamera();
                                iCameraInterface.takePhoto(new ICameraTakePicture() { // from class: com.dtf.face.ocr.ui.Fragment.OCRTakePhotoPresenter.1.1.1
                                    @Override // com.dtf.face.camera.ICameraTakePicture
                                    public void onTakenPicture(Bitmap bitmap) {
                                        OCRTakePhotoPresenter.this.bitmapToVerify = bitmap;
                                        if (OCRTakePhotoPresenter.this.iOCRTakePhotoFragment != null) {
                                            OCRTakePhotoPresenter.this.iOCRTakePhotoFragment.setTakenPicture(bitmap);
                                        }
                                        Camera camera2 = camera;
                                        if (camera2 != null) {
                                            camera2.stopPreview();
                                        }
                                    }
                                });
                            }
                        }
                    });
                }
            }
        }

        @Override // com.dtf.face.ocr.api.IDTOCRTakePhotoFragment.ITakePhotoCallback
        public void reTakePhoto() {
            if (System.currentTimeMillis() - this.lastRetakeClickTime > 1000) {
                this.lastRetakeClickTime = System.currentTimeMillis();
                OCRTakePhotoPresenter.this.bitmapToVerify = null;
                OCRTakePhotoPresenter.this.mCameraSurfaceView.getCameraInterface(new ICamCallback<ICameraInterface>() { // from class: com.dtf.face.ocr.ui.Fragment.OCRTakePhotoPresenter.1.2
                    @Override // com.dtf.face.camera.ICamCallback
                    public void onResult(ICameraInterface iCameraInterface) {
                        Camera camera;
                        if (iCameraInterface == null || (camera = iCameraInterface.getCamera()) == null) {
                            return;
                        }
                        camera.startPreview();
                    }
                });
            }
        }

        @Override // com.dtf.face.ocr.api.IDTOCRTakePhotoFragment.ITakePhotoCallback
        public void switchFlash(boolean z, ICamCallback<Boolean> iCamCallback) {
            if (OCRTakePhotoPresenter.this.mCameraSurfaceView != null) {
                OCRTakePhotoPresenter.this.mCameraSurfaceView.enableTakePhotoFlash(z, iCamCallback);
            }
        }
    }

    @Override // com.dtf.face.ocr.ITakePhotoPresenter
    public Bitmap getBitmapTaken() {
        return this.bitmapToVerify;
    }

    @Override // com.dtf.face.ocr.ITakePhotoPresenter
    public void newFragment(Activity activity, IDTOCRTakePhotoFragment iDTOCRTakePhotoFragment) {
        this.startTime = System.currentTimeMillis();
        IDTOCRTakePhotoFragment iDTOCRTakePhotoFragment2 = this.iOCRTakePhotoFragment;
        if (iDTOCRTakePhotoFragment2 != null) {
            iDTOCRTakePhotoFragment2.onVerifyBegin();
        }
        this.ocrActivity = activity;
        this.iOCRTakePhotoFragment = iDTOCRTakePhotoFragment;
        iDTOCRTakePhotoFragment.setOCRCallback(new AnonymousClass1());
        CameraSurfaceView cameraSurfaceView = new CameraSurfaceView(this.ocrActivity, null);
        this.mCameraSurfaceView = cameraSurfaceView;
        cameraSurfaceView.init(this.ocrActivity, false, false, null);
        this.mCameraSurfaceView.setCameraCallback(this);
    }

    @Override // com.dtf.face.camera.ICameraCallback
    public void onError(int i, Throwable th) {
        String str;
        switch (i) {
            case 100:
                str = ToygerConst.ZcodeConstants.ZCODE_ERROR_CAMERA_NO_DEVICE;
                break;
            case 101:
                if (th != null) {
                    RecordService.getInstance().recordException(th);
                }
                str = ToygerConst.ZcodeConstants.ZCODE_ERROR_CAMERA_OPEN_FAILED;
                break;
            case 102:
                str = ToygerConst.ZcodeConstants.ZCODE_ERROR_CAMERA_STREAM_ERROR;
                break;
            default:
                str = "Z7001";
                break;
        }
        this.iOCRCallback.onError(str);
    }

    @Override // com.dtf.face.camera.ICameraCallback
    public void onPreviewFrame(CameraData cameraData) {
    }

    @Override // com.dtf.face.camera.ICameraCallback
    public void onSurfaceChanged(final double d, final double d2) {
        if (Looper.myLooper() != Looper.getMainLooper()) {
            Activity activity = this.ocrActivity;
            if (activity != null) {
                activity.runOnUiThread(new Runnable() { // from class: com.dtf.face.ocr.ui.Fragment.OCRTakePhotoPresenter.2
                    @Override // java.lang.Runnable
                    public void run() {
                        OCRTakePhotoPresenter.this.onSurfaceChanged(d, d2);
                    }
                });
                return;
            } else {
                RecordService.getInstance().recordEvent(4, "ocrOnSurfaceChanged", RecordConst.LOG_ERR_MSG, "mOCRActivityIsNull");
                return;
            }
        }
        CameraSurfaceView cameraSurfaceView = this.mCameraSurfaceView;
        if (cameraSurfaceView != null) {
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) cameraSurfaceView.getLayoutParams();
            if (d < d2) {
                layoutParams.width = -1;
                layoutParams.height = (int) (((-1) / (1.0d * d)) * d2);
            } else {
                layoutParams.height = -1;
                layoutParams.width = (int) (((-1) / (1.0d * d2)) * d);
            }
            this.mCameraSurfaceView.setLayoutParams(layoutParams);
            this.mCameraSurfaceView.setBackgroundColor(0);
        }
        IDTOCRTakePhotoFragment iDTOCRTakePhotoFragment = this.iOCRTakePhotoFragment;
        if (iDTOCRTakePhotoFragment != null) {
            iDTOCRTakePhotoFragment.onSurfaceChanged(d, d2);
        }
    }

    @Override // com.dtf.face.camera.ICameraCallback
    public void onSurfaceCreated() {
    }

    @Override // com.dtf.face.camera.ICameraCallback
    public void onSurfaceDestroyed() {
        long jCurrentTimeMillis = System.currentTimeMillis() - this.startTime;
        IOCRCallback iOCRCallback = this.iOCRCallback;
        OCRConst.OCRStage currentStage = iOCRCallback != null ? iOCRCallback.getCurrentStage() : null;
        RecordService recordService = RecordService.getInstance();
        String[] strArr = new String[4];
        strArr[0] = "takePhotoCost";
        strArr[1] = String.valueOf(jCurrentTimeMillis);
        strArr[2] = "stage";
        strArr[3] = currentStage == null ? "iOCRCallbackIsNull" : currentStage.toString();
        recordService.recordEvent(2, "ocrVerify", strArr);
        IDTOCRTakePhotoFragment iDTOCRTakePhotoFragment = this.iOCRTakePhotoFragment;
        if (iDTOCRTakePhotoFragment != null) {
            iDTOCRTakePhotoFragment.onVerifyEnd();
        }
        CameraSurfaceView cameraSurfaceView = this.mCameraSurfaceView;
        if (cameraSurfaceView != null) {
            cameraSurfaceView.releaseThread();
        }
    }

    @Override // com.dtf.face.ocr.ITakePhotoPresenter
    public void setOCRCallBack(IOCRCallback iOCRCallback) {
        this.iOCRCallback = iOCRCallback;
    }
}
