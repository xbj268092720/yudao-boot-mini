package com.dtf.face.ui.toyger;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import android.util.Pair;
import android.view.View;
import android.view.animation.AlphaAnimation;
import android.view.animation.Animation;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.alipay.alipaysecuritysdk.common.config.Constant;
import com.alipay.sdk.m.c0.d;
import com.alipay.zoloz.toyger.SgomInfoManager;
import com.dtf.face.ToygerConfig;
import com.dtf.face.ToygerConst;
import com.dtf.face.ToygerPresenter;
import com.dtf.face.ToygerResponse;
import com.dtf.face.WorkState;
import com.dtf.face.ZIMFinallImage;
import com.dtf.face.api.IDTFragment;
import com.dtf.face.api.IDTUICallBack;
import com.dtf.face.camera.CameraConstants;
import com.dtf.face.camera.CameraSurfaceView;
import com.dtf.face.camera.ICamCallback;
import com.dtf.face.camera.ICameraInterface;
import com.dtf.face.camera.utils.DisplayUtil;
import com.dtf.face.config.AndroidClientConfig;
import com.dtf.face.config.OSSConfig;
import com.dtf.face.config.ProtocolContent;
import com.dtf.face.log.MemoryService;
import com.dtf.face.log.RecordConst;
import com.dtf.face.log.RecordService;
import com.dtf.face.network.callback.ZimValidateCallback;
import com.dtf.face.network.model.BisBehavCommon;
import com.dtf.face.network.model.BisBehavLog;
import com.dtf.face.network.model.BisBehavToken;
import com.dtf.face.network.model.BisClientInfo;
import com.dtf.face.network.model.Blob;
import com.dtf.face.network.model.BlobElem;
import com.dtf.face.network.model.FaceInfo;
import com.dtf.face.network.model.Meta;
import com.dtf.face.network.model.OCRInfo;
import com.dtf.face.network.model.RuntimeInfo;
import com.dtf.face.network.model.ValidateContent;
import com.dtf.face.network.model.ValidateData;
import com.dtf.face.network.request.ValidateParams;
import com.dtf.face.network.upload.FileUploadManager;
import com.dtf.face.photinus.PhotinusHelper;
import com.dtf.face.request.VerifyContent;
import com.dtf.face.request.VerifyTask;
import com.dtf.face.request.impl.FaceValidateCallBack;
import com.dtf.face.security.SecurityExt;
import com.dtf.face.thread.ThreadControl;
import com.dtf.face.utils.ClientConfigUtil;
import com.dtf.face.utils.CountdownUpdater;
import com.dtf.face.utils.MiscUtil;
import com.dtf.face.utils.MultiLangUtils;
import com.dtf.face.utils.StringUtil;
import com.dtf.face.verify.DTFaceFacade;
import com.dtf.face.verify.R;
import com.dtf.toyger.base.HandlerThreadPool;
import com.dtf.toyger.base.face.ToygerFaceAlgorithmConfig;
import com.dtf.toyger.base.face.ToygerFaceAttr;
import com.dtf.toyger.base.face.ToygerFaceInfo;
import com.dtf.toyger.base.face.ToygerFaceService;
import faceverify.a;
import faceverify.a0;
import faceverify.b;
import faceverify.e;
import faceverify.f;
import faceverify.g;
import faceverify.g0;
import faceverify.h;
import faceverify.h0;
import faceverify.i;
import faceverify.j0;
import faceverify.m;
import faceverify.w;
import faceverify.y;
import io.rong.imlib.DataBuriedHelper;
import java.io.File;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes.dex */
public class FaceShowPresenter implements IPresenter {
    private static final String CODE_SPLIT_SIGN = "~_~";
    public static final int STATUS_INIT = 0;
    public static final int STATUS_PAUSE = 1;
    public static final int STATUS_PREVIEW_COVER = -1;
    public static final int STATUS_STOP = 2;
    private static final int TG_TIPS_DO_PHOTIUS = 100;
    private String audioFileName;
    public IDTFragment.ICloseCallBack closeCallBack;
    public Activity mActivity;
    public ImageView mAvatarView;
    public IDTFragment mBizFragment;
    public FrameLayout mCameraContainer;
    public CameraSurfaceView mCameraSurfaceView;
    public CountdownUpdater mCountDown;
    public FrameLayout mPhotinusContianer;
    public View mPhotinusView;
    public VerifyContent verifyContent;
    public long faceScanStartTime = System.currentTimeMillis();
    public long activityStartTime = System.currentTimeMillis();
    public int pageStatus = 0;
    public int faceScanRetryCnt = 0;
    public int currentShowAction = -1;
    public int currentDetectAction = -1;
    public boolean hasLivenessAction = false;
    private Map<String, Object> algoParams = new HashMap();
    private boolean isAudioOpen = false;
    private int currentAudio = -1;
    public int rotation = -1;
    private final Runnable audioRunnable = new Runnable() { // from class: com.dtf.face.ui.toyger.FaceShowPresenter.1
        @Override // java.lang.Runnable
        public void run() {
            HashMap<String, String> map;
            String str = FaceShowPresenter.this.audioFileName;
            w.c = str;
            if (w.a == null) {
                w.a();
            }
            if (w.b.containsKey(str)) {
                if (w.e.contains(w.b.get(str))) {
                    w.a(w.b.get(str).intValue());
                    return;
                }
                return;
            }
            try {
                Context context = ToygerConfig.getInstance().getContext();
                String[] list = context.getAssets().list(FaceShowElderlyFragment.AUDIO_ASSTES_PATH);
                if (list != null && list.length > 0) {
                    w.a(FaceShowElderlyFragment.AUDIO_ASSTES_PATH, str, false);
                    return;
                }
                File file = new File(context.getCacheDir(), FaceShowElderlyFragment.DOWNLOAD_AUDIO_PATH);
                if (new File(file.getAbsolutePath() + File.separator + str + FaceShowElderlyFragment.AUDIO_FORM).exists() && w.a(str)) {
                    w.a(file.getAbsolutePath(), str, true);
                    return;
                }
                HashMap<String, String> map2 = new HashMap<>();
                AndroidClientConfig androidClientConfig = ToygerConfig.getInstance().getAndroidClientConfig();
                if (androidClientConfig != null && (map = androidClientConfig.suitable) != null) {
                    map2 = map;
                }
                String str2 = map2.get(str);
                if (map2.size() <= 0 || TextUtils.isEmpty(str2)) {
                    return;
                }
                ThreadControl.runOnMultiThread(new y(str, str2));
            } catch (Throwable th) {
                RecordService.getInstance().recordException(th);
            }
        }
    };
    private long actionStartTime = 0;
    private long actionEndTime = 0;
    private final Map<String, Long> faceDetectCostInfos = new HashMap();
    public final Handler uiControlHandler = new Handler(new Handler.Callback() { // from class: com.dtf.face.ui.toyger.FaceShowPresenter.2
        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            int i = message.what;
            if (i == 917) {
                FaceShowPresenter.this.mBizFragment.onPhotinusInterrupt();
                View view = FaceShowPresenter.this.mPhotinusView;
                if (view != null) {
                    view.setBackgroundColor(0);
                }
            } else if (i == 923) {
                IDTFragment iDTFragment = FaceShowPresenter.this.mBizFragment;
                if (iDTFragment != null) {
                    iDTFragment.onCameraPreviewBegin(1);
                    AlphaAnimation alphaAnimation = new AlphaAnimation(1.0f, 0.0f);
                    alphaAnimation.setDuration(200L);
                    alphaAnimation.setAnimationListener(new Animation.AnimationListener() { // from class: com.dtf.face.ui.toyger.FaceShowPresenter.2.1
                        @Override // android.view.animation.Animation.AnimationListener
                        public void onAnimationEnd(Animation animation) {
                            ImageView imageView = FaceShowPresenter.this.mAvatarView;
                            if (imageView != null) {
                                imageView.setVisibility(8);
                            }
                            FaceShowPresenter.this.pageStatus = 0;
                        }

                        @Override // android.view.animation.Animation.AnimationListener
                        public void onAnimationRepeat(Animation animation) {
                        }

                        @Override // android.view.animation.Animation.AnimationListener
                        public void onAnimationStart(Animation animation) {
                        }
                    });
                    ImageView imageView = FaceShowPresenter.this.mAvatarView;
                    if (imageView != null) {
                        imageView.startAnimation(alphaAnimation);
                    }
                }
            } else if (i != 924) {
                switch (i) {
                    case ToygerConst.TOYGER_UI_MSG_SURFACE_CHANGE /* 901 */:
                        FaceShowPresenter.this.onCameraSizeChanged(message.arg1, message.arg2);
                        break;
                    case ToygerConst.TOYGER_UI_MSG_FACE_COMPLETE /* 902 */:
                        FaceShowPresenter.this.onFaceComplete();
                        break;
                    case ToygerConst.TOYGER_UI_MSG_ERROR_CODE /* 903 */:
                        FaceShowPresenter.this.onErrorCode((String) message.obj);
                        break;
                    case ToygerConst.TOYGER_UI_MSG_SHOW_TIPS /* 904 */:
                        FaceShowPresenter.this.showFaceTips(message.arg1, message.arg2, message.peekData());
                        break;
                    default:
                        switch (i) {
                            case ToygerConst.TOYGER_UI_MSG_RETRY_FACE_SCAN /* 910 */:
                                FaceShowPresenter.this.retryFaceScan();
                                break;
                            case ToygerConst.TOYGER_UI_MSG_START_PHOTINUS /* 911 */:
                                FaceShowPresenter.this.startPhotinus();
                                break;
                            case ToygerConst.TOYGER_UI_MSG_CHANGE_PHOTINUS_COLOR /* 912 */:
                                FaceShowPresenter.this.onChangePhotinusColor(message.arg1);
                                break;
                            case ToygerConst.TOYGER_UI_MSG_START_LOADING /* 913 */:
                                ToygerConfig.getInstance().setLoadingStartTime(System.currentTimeMillis());
                                FaceShowPresenter.this.generateFaceDetectInfos(true);
                                CountdownUpdater countdownUpdater = FaceShowPresenter.this.mCountDown;
                                if (countdownUpdater != null) {
                                    countdownUpdater.pause();
                                }
                                FaceShowPresenter.this.showAvatar(true, true);
                                if (ToygerPresenter.getInstance().y) {
                                    FaceShowPresenter.this.mBizFragment.onPhotinusEnd();
                                }
                                FaceShowPresenter.this.mBizFragment.onVerifyBegin();
                                break;
                            case ToygerConst.TOYGER_UI_MSG_UPDATE_ACTION /* 914 */:
                                ToygerPresenter toygerPresenter = ToygerPresenter.getInstance();
                                int i2 = message.arg1;
                                ToygerFaceService toygerFaceService = toygerPresenter.c;
                                if (toygerFaceService != null) {
                                    try {
                                        toygerFaceService.updateNativeState(106, String.valueOf(i2));
                                    } catch (Exception unused) {
                                    }
                                }
                                FaceShowPresenter.this.currentShowAction = message.arg1;
                                break;
                        }
                }
            } else {
                FaceShowPresenter.this.mBizFragment.onPhotinusEnd();
                View view2 = FaceShowPresenter.this.mPhotinusView;
                if (view2 != null) {
                    view2.setBackgroundColor(0);
                }
            }
            return true;
        }
    });
    private WorkState prevWorkState = null;

    /* renamed from: com.dtf.face.ui.toyger.FaceShowPresenter$11, reason: invalid class name */
    public class AnonymousClass11 implements CountdownUpdater.Callback {
        public final /* synthetic */ int val$countTime;

        public AnonymousClass11(int i) {
            this.val$countTime = i;
        }

        @Override // com.dtf.face.utils.CountdownUpdater.Callback
        public void onCountDownUpdate(final int i) {
            if (Looper.myLooper() != Looper.getMainLooper()) {
                FaceShowPresenter.this.uiControlHandler.post(new Runnable() { // from class: com.dtf.face.ui.toyger.FaceShowPresenter.11.1
                    @Override // java.lang.Runnable
                    public void run() {
                        AnonymousClass11.this.onCountDownUpdate(i);
                    }
                });
            } else {
                FaceShowPresenter.this.mBizFragment.onTimeChanged(i, this.val$countTime);
            }
        }

        @Override // com.dtf.face.utils.CountdownUpdater.Callback
        public void onCountdownCompleted() {
            if (Looper.myLooper() != Looper.getMainLooper()) {
                FaceShowPresenter.this.uiControlHandler.post(new Runnable() { // from class: com.dtf.face.ui.toyger.FaceShowPresenter.11.2
                    @Override // java.lang.Runnable
                    public void run() {
                        AnonymousClass11.this.onCountdownCompleted();
                    }
                });
                return;
            }
            ToygerFaceService toygerFaceService = ToygerPresenter.getInstance().c;
            if (toygerFaceService != null) {
                toygerFaceService.updateNativeState(108, "");
            }
            FaceShowPresenter.this.addFaceDetectInfos(false);
            RecordService.getInstance().recordEvent(2, "faceScanFailed", RecordConst.LOG_ERR_TYPE, "timeOut", "msg", ZIMFinallImage.getInstance().getAttrArrayString());
            if (FaceShowPresenter.this.checkRetryCount()) {
                ToygerPresenter toygerPresenter = ToygerPresenter.getInstance();
                toygerPresenter.a(toygerPresenter.q);
                String faceLanguageValue = MultiLangUtils.getFaceLanguageValue(FaceShowPresenter.this.mActivity, "dialogTimeOutTitle", R.string.dtf_message_box_title_retry_face_scan);
                FaceShowPresenter faceShowPresenter = FaceShowPresenter.this;
                if (faceShowPresenter.pageStatus != 0) {
                    faceLanguageValue = MultiLangUtils.getFaceLanguageValue(faceShowPresenter.mActivity, "dialogInterruptTitle", R.string.dtf_message_box_title_operation_fail);
                }
                MemoryService.getInstance().trigger(ToygerConst.ZcodeConstants.ZCODE_OVER_TIME);
                FaceShowPresenter faceShowPresenter2 = FaceShowPresenter.this;
                faceShowPresenter2.showMessageBox(faceLanguageValue, MultiLangUtils.getFaceLanguageValue(faceShowPresenter2.mActivity, "dialogTimeOutMsg", R.string.dtf_message_box_message_retry_face_scan), MultiLangUtils.getFaceLanguageValue(FaceShowPresenter.this.mActivity, "dialogTimeOutConfirm", R.string.dtf_message_box_btn_retry_ok), null, ToygerConst.ZcodeConstants.ZCODE_OVER_TIME, new IDTUICallBack.MessageBoxCallBack() { // from class: com.dtf.face.ui.toyger.FaceShowPresenter.11.3
                    @Override // com.dtf.face.api.IDTUICallBack.MessageBoxCallBack
                    public void onCancel() {
                        RecordService.getInstance().recordEvent(2, "faceScan", "status", "time out, user back");
                        FaceShowPresenter.this.sendErrorCode(ToygerConst.ZcodeConstants.ZCODE_OVER_TIME);
                    }

                    @Override // com.dtf.face.api.IDTUICallBack.MessageBoxCallBack
                    public void onOK() {
                        FaceShowPresenter.this.cleanAndRetryFaceScan();
                    }
                });
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void cleanAndRetryFaceScan() {
        CameraSurfaceView cameraSurfaceView;
        if (this.pageStatus == 1 && (cameraSurfaceView = this.mCameraSurfaceView) != null) {
            cameraSurfaceView.getCameraInterface(new ICamCallback<ICameraInterface>() { // from class: com.dtf.face.ui.toyger.FaceShowPresenter.12
                @Override // com.dtf.face.camera.ICamCallback
                public void onResult(ICameraInterface iCameraInterface) {
                    if (iCameraInterface == null || iCameraInterface.getCamera() == null) {
                        return;
                    }
                    try {
                        iCameraInterface.getCamera().startPreview();
                    } catch (Throwable th) {
                        RecordService.getInstance().recordEvent(4, "cameraException", RecordConst.LOG_ERR_MSG, RecordService.getStackTraceString(th));
                    }
                }
            });
        }
        this.pageStatus = 0;
        SgomInfoManager.updateToken();
        RecordService.getInstance().recordEvent(2, "faceScan", "status", "time out, user retry:" + this.faceScanRetryCnt);
        this.faceScanRetryCnt++;
        ZIMFinallImage.getInstance().clean();
        ToygerPresenter toygerPresenter = ToygerPresenter.getInstance();
        int i = this.faceScanRetryCnt;
        ToygerFaceService toygerFaceService = toygerPresenter.c;
        if (toygerFaceService != null) {
            try {
                toygerPresenter.e = i;
                toygerFaceService.updateNativeState(107, String.valueOf(i));
            } catch (Exception unused) {
            }
        }
        this.mBizFragment.onRetry(this.faceScanRetryCnt);
        this.uiControlHandler.sendEmptyMessage(ToygerConst.TOYGER_UI_MSG_RETRY_FACE_SCAN);
        this.currentDetectAction = -1;
        this.faceDetectCostInfos.clear();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void generateUploadContent(OSSConfig oSSConfig) {
        e eVar = ToygerPresenter.getInstance().f;
        byte[] bArr = ToygerConfig.getInstance().isNeedEncryption() ? eVar.h : eVar.c;
        if (bArr == null) {
            sendErrorCode(ToygerConst.ZcodeConstants.ZCODE_FACE_IMAGE_ERROR);
        } else if (oSSConfig != null) {
            generateOSSContent(bArr, oSSConfig);
        } else {
            RecordService.getInstance().recordEvent(4, "uploadFaceImage", "status", "false", RecordConst.LOG_ERR_MSG, "ossConfig is invalid");
            sendErrorCode(ToygerConst.ZcodeConstants.ZCODE_NET_INIT_ERROR);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onErrorCode(final String str) {
        String str2;
        if (str.contains(CODE_SPLIT_SIGN)) {
            String[] strArrSplit = str.split(CODE_SPLIT_SIGN);
            String str3 = strArrSplit[0];
            str2 = strArrSplit[1];
            str = str3;
        } else {
            str2 = "";
        }
        if (TextUtils.isEmpty(str)) {
            str = ToygerConst.ZcodeConstants.ZCODE_SYSTEM_EXC;
        }
        generateFaceDetectInfos(false);
        this.mBizFragment.onVerifyEnd();
        boolean zEquals = str.equals("3003");
        if (!ToygerConfig.getInstance().isUseMsgBox() || zEquals) {
            sendResponseAndFinish(str, str2);
        } else {
            if (showErrorMsgBox(str, new IDTUICallBack.MessageBoxCallBack() { // from class: com.dtf.face.ui.toyger.FaceShowPresenter.8
                @Override // com.dtf.face.api.IDTUICallBack.MessageBoxCallBack
                public void onCancel() {
                }

                @Override // com.dtf.face.api.IDTUICallBack.MessageBoxCallBack
                public void onOK() {
                    FaceShowPresenter.this.sendResponseAndFinish(str, "");
                }
            })) {
                return;
            }
            sendResponseAndFinish(str, "");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onFaceComplete() {
        ToygerConfig.getInstance().setFlowCode("faceLiveness");
        RecordService.getInstance().recordEvent(2, "faceScan", "status", "face completed", "scanCost", String.valueOf(System.currentTimeMillis() - this.faceScanStartTime));
        stopPreview();
        CountdownUpdater countdownUpdater = this.mCountDown;
        if (countdownUpdater != null) {
            countdownUpdater.cleanup();
        }
        RecordService.getInstance().recordEvent(2, "uploadFaceImage", "status", "start upload face image");
        this.uiControlHandler.post(new Runnable() { // from class: com.dtf.face.ui.toyger.FaceShowPresenter.13
            @Override // java.lang.Runnable
            public void run() {
                try {
                    FaceShowPresenter faceShowPresenter = FaceShowPresenter.this;
                    faceShowPresenter.mCameraContainer.removeView(faceShowPresenter.mCameraSurfaceView);
                } catch (Throwable th) {
                    RecordService.getInstance().recordException(th);
                }
            }
        });
        ThreadControl.runOnSingleThread(new Runnable() { // from class: com.dtf.face.ui.toyger.FaceShowPresenter.14
            @Override // java.lang.Runnable
            public void run() {
                FaceShowPresenter.this.generateUploadContent(ToygerConfig.getInstance().getOSSConfig());
                FaceShowPresenter.this.onFaceVerify();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void pauseFaceScanProcess(boolean z) {
        if (z && ToygerPresenter.getInstance().i == WorkState.PAUSE) {
            CountdownUpdater countdownUpdater = this.mCountDown;
            if (countdownUpdater != null) {
                countdownUpdater.pause();
                return;
            }
            return;
        }
        if (z) {
            CountdownUpdater countdownUpdater2 = this.mCountDown;
            if (countdownUpdater2 != null) {
                countdownUpdater2.pause();
            }
            this.prevWorkState = ToygerPresenter.getInstance().setWorkState(WorkState.PAUSE);
            return;
        }
        CountdownUpdater countdownUpdater3 = this.mCountDown;
        if (countdownUpdater3 != null) {
            countdownUpdater3.resume();
        }
        ToygerPresenter.getInstance().setWorkState(this.prevWorkState);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void sendResponseAndFinish(String str, String str2) {
        if (ToygerResponse.getInstance().lastBitmap == null) {
            ToygerResponse.getInstance().lastBitmap = ZIMFinallImage.getInstance().a();
        }
        ZIMFinallImage zIMFinallImage = ZIMFinallImage.getInstance();
        zIMFinallImage.b = null;
        try {
            Bitmap bitmap = zIMFinallImage.f;
            if (bitmap != null && !bitmap.isRecycled()) {
                zIMFinallImage.f.recycle();
            }
            zIMFinallImage.f = null;
        } catch (Throwable unused) {
        }
        RecordService.getInstance().recordEvent(2, "ToygerActivityClose", RecordConst.LOG_ERR_CODE, str);
        ToygerPresenter.getInstance().a(str, str2);
        this.mActivity.finish();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showAvatar(boolean z, boolean z2) {
        ImageView imageView = this.mAvatarView;
        if (imageView != null) {
            if (!z) {
                imageView.setVisibility(8);
                return;
            }
            if (imageView.getVisibility() == 0) {
                return;
            }
            this.mAvatarView.setVisibility(0);
            ZIMFinallImage zIMFinallImage = ZIMFinallImage.getInstance();
            Bitmap bitmapA = zIMFinallImage.a(zIMFinallImage.b, zIMFinallImage.c, zIMFinallImage.d, zIMFinallImage.e, true);
            if (!z2) {
                if (bitmapA != null) {
                    this.mAvatarView.setImageBitmap(Bitmap.createBitmap(bitmapA));
                    return;
                }
                return;
            }
            Bitmap bitmapA2 = null;
            if (bitmapA != null) {
                try {
                    Bitmap bitmapCreateBitmap = Bitmap.createBitmap((int) (bitmapA.getWidth() / 6.0f), (int) (bitmapA.getHeight() / 6.0f), Bitmap.Config.ARGB_4444);
                    Canvas canvas = new Canvas(bitmapCreateBitmap);
                    canvas.scale(0.16666667f, 0.16666667f);
                    Paint paint = new Paint();
                    paint.setFlags(2);
                    canvas.drawBitmap(bitmapA, 0.0f, 0.0f, paint);
                    bitmapA2 = g.a(bitmapCreateBitmap, 1, true);
                } catch (OutOfMemoryError unused) {
                }
            }
            if (bitmapA2 != null) {
                this.mAvatarView.setImageBitmap(bitmapA2);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0031  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void updateUiShowAction(int i, int i2) {
        if (i == 0) {
            i2 = this.currentShowAction;
        } else if (i == 11) {
            i2 = 1;
        } else if (i != 12) {
            if (i == 14) {
                i2 = 2;
            } else if (i == 15) {
                i2 = 3;
            } else if (i == 17) {
                i2 = 5;
            } else if (i != 18) {
                switch (i) {
                    case 25:
                    case 26:
                    case 27:
                    case 28:
                    case 29:
                        if (i2 != 8) {
                            i2 = 7;
                            break;
                        } else {
                            i2 = 8;
                            break;
                        }
                    case 30:
                        break;
                    default:
                        i2 = 0;
                        break;
                }
            } else {
                i2 = 6;
            }
        }
        if (this.currentShowAction == i2) {
            return;
        }
        this.currentShowAction = i2;
        this.uiControlHandler.removeMessages(ToygerConst.TOYGER_UI_MSG_UPDATE_ACTION);
        Message messageObtain = Message.obtain(this.uiControlHandler);
        messageObtain.what = ToygerConst.TOYGER_UI_MSG_UPDATE_ACTION;
        int i3 = this.currentShowAction;
        messageObtain.arg1 = i3;
        this.uiControlHandler.sendMessageDelayed(messageObtain, i3 == 0 ? 0L : 100L);
    }

    public void addFaceDetectInfos(boolean z) {
        String strA = g.a(this.currentDetectAction);
        if (!"null".equals(strA)) {
            long jCurrentTimeMillis = System.currentTimeMillis() - this.actionStartTime;
            RecordService recordService = RecordService.getInstance();
            String[] strArr = new String[6];
            strArr[0] = "name";
            strArr[1] = strA;
            strArr[2] = "cost";
            strArr[3] = String.valueOf(jCurrentTimeMillis);
            strArr[4] = "type";
            strArr[5] = z ? DataBuriedHelper.SUCCESS : "fail";
            recordService.recordEvent(2, "actionEnd", strArr);
            this.faceDetectCostInfos.put(strA, Long.valueOf(jCurrentTimeMillis));
        } else if (-1 != this.currentDetectAction) {
            RecordService.getInstance().recordEvent(3, "costActionCodeErr", "currentActionCode", String.valueOf(this.currentDetectAction));
        }
        this.actionStartTime = System.currentTimeMillis();
    }

    public boolean checkRetryCount() {
        if (WorkState.FACE_COMPLETED == ToygerPresenter.getInstance().i) {
            return false;
        }
        AndroidClientConfig androidClientConfig = ToygerConfig.getInstance().getAndroidClientConfig();
        if (this.faceScanRetryCnt < ((androidClientConfig == null || androidClientConfig.getColl() == null) ? 4 : androidClientConfig.getColl().retry)) {
            return true;
        }
        ToygerPresenter toygerPresenter = ToygerPresenter.getInstance();
        toygerPresenter.a(toygerPresenter.q);
        MemoryService.getInstance().trigger(ToygerConst.ZcodeConstants.ZCODE_OUT_TIME);
        showMessageBox(MultiLangUtils.getFaceLanguageValue(this.mActivity, "dialogTooManyRetriesTitle", R.string.dtf_message_box_title_retry_face_scan_time_out), MultiLangUtils.getFaceLanguageValue(this.mActivity, "dialogTooManyRetriesMsg", R.string.dtf_message_box_message_retry_face_scan_time_out), MultiLangUtils.getFaceLanguageValue(this.mActivity, "dialogTooManyRetriesConfirm", R.string.dtf_message_box_message_btn_retry_ok_time_out), null, ToygerConst.ZcodeConstants.ZCODE_OUT_TIME, new IDTUICallBack.MessageBoxCallBack() { // from class: com.dtf.face.ui.toyger.FaceShowPresenter.10
            @Override // com.dtf.face.api.IDTUICallBack.MessageBoxCallBack
            public void onCancel() {
            }

            @Override // com.dtf.face.api.IDTUICallBack.MessageBoxCallBack
            public void onOK() {
                RecordService.getInstance().recordEvent(2, "faceScan", "status", "time out, not success");
                FaceShowPresenter.this.sendErrorCode(ToygerConst.ZcodeConstants.ZCODE_OUT_TIME);
            }
        });
        return false;
    }

    public void generateChameleonOSSContent(OSSConfig oSSConfig) {
        m mVar = ToygerPresenter.getInstance().B;
        if (mVar != null) {
            List<byte[]> list = mVar.o;
            for (int i = 0; i < list.size(); i++) {
                byte[] bArr = list.get(i);
                if (bArr != null && oSSConfig != null) {
                    this.verifyContent.addUploadContent(FileUploadManager.getInstance().generateUsableIndex(), oSSConfig.BucketName, mVar.q.get(i), bArr, oSSConfig, false);
                }
            }
        }
    }

    public void generateFaceDetectInfos(boolean z) {
        HashMap map = new HashMap();
        synchronized (this.faceDetectCostInfos) {
            if (this.faceDetectCostInfos.containsKey("total")) {
                return;
            }
            if (0 == this.actionEndTime) {
                this.actionEndTime = System.currentTimeMillis();
            }
            long j = this.actionEndTime - this.activityStartTime;
            this.faceDetectCostInfos.put("total", Long.valueOf(j));
            String strA = g.a(this.currentDetectAction);
            if (this.currentDetectAction != 0 || !this.hasLivenessAction) {
                if (!this.faceDetectCostInfos.containsKey(strA)) {
                    this.faceDetectCostInfos.put(strA, Long.valueOf(j));
                }
                RecordService recordService = RecordService.getInstance();
                String[] strArr = new String[6];
                strArr[0] = "name";
                strArr[1] = strA;
                strArr[2] = "cost";
                strArr[3] = String.valueOf(j);
                strArr[4] = "type";
                strArr[5] = z ? DataBuriedHelper.SUCCESS : "fail";
                recordService.recordEvent(2, "actionEnd", strArr);
            }
            String jSONString = JSONObject.toJSONString(this.faceDetectCostInfos);
            map.put("verifyCost", jSONString);
            RecordService.getInstance().recordEvent(2, "actionCost", "cost", jSONString);
            if (ToygerResponse.getInstance().extInfo == null) {
                ToygerResponse.getInstance().extInfo = new HashMap();
            }
            ToygerResponse.getInstance().extInfo.putAll(map);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x02be  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x0322  */
    /* JADX WARN: Removed duplicated region for block: B:146:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:63:0x01b5  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x01b8  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x01bb  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0226  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0229  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x02b3  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x02ba  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void generateOSSContent(byte[] bArr, OSSConfig oSSConfig) {
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        int i;
        List<h> list;
        List<h> listC;
        String str7;
        String str8;
        String str9;
        String str10;
        Map<String, String> map;
        Map<String, String> map2;
        SecurityExt.lp(-291334075, null);
        e eVar = ToygerPresenter.getInstance().f;
        if (bArr != null && ToygerConfig.getInstance().isForceUseOss()) {
            this.verifyContent.addUploadContent(0, oSSConfig.BucketName, oSSConfig.FileNamePrefix + "_0.jpeg", bArr, oSSConfig, false);
        }
        i iVar = ToygerPresenter.getInstance().d;
        List<h> listB = iVar != null ? iVar.b() : null;
        i iVar2 = ToygerPresenter.getInstance().d;
        if (iVar2 != null) {
            ToygerFaceInfo toygerFaceInfo = iVar2.a;
            str = (toygerFaceInfo == null || (map2 = toygerFaceInfo.extras) == null || !map2.containsKey("verifyMetaInfo")) ? "" : iVar2.a.extras.get("verifyMetaInfo");
        } else {
            str = null;
        }
        if (listB != null && listB.size() > 0) {
            Iterator<h> it = listB.iterator();
            String strReplaceAll = str;
            while (it.hasNext()) {
                h next = it.next();
                int iGenerateUsableIndex = FileUploadManager.getInstance().generateUsableIndex();
                Iterator<h> it2 = it;
                this.verifyContent.addUploadContent(iGenerateUsableIndex, oSSConfig.BucketName, MiscUtil.genOssFileName(oSSConfig.FileNamePrefix, (next.i ? "evidence_" : "") + next.c.replace("multipic_", ""), "jpeg"), next.g, oSSConfig, false);
                this.verifyContent.addUploadAnonymousMapping(next.c, iGenerateUsableIndex);
                if (!TextUtils.isEmpty(strReplaceAll) && (map = next.j) != null && map.get("uuid") != null) {
                    strReplaceAll = strReplaceAll.replaceAll(next.j.get("uuid"), this.verifyContent.getContentFileName(iGenerateUsableIndex));
                }
                it = it2;
            }
            str = strReplaceAll;
        }
        if (!TextUtils.isEmpty(str)) {
            int iGenerateUsableIndex2 = FileUploadManager.getInstance().generateUsableIndex();
            this.verifyContent.addUploadContent(iGenerateUsableIndex2, oSSConfig.BucketName, MiscUtil.genOssFileName(oSSConfig.FileNamePrefix, "verifyMetaInfo", "json"), str.getBytes(), oSSConfig, false);
            this.verifyContent.addUploadAnonymousMapping("verifyMetaInfo", iGenerateUsableIndex2);
        }
        String str11 = eVar.i;
        if (TextUtils.isEmpty(str11)) {
            str2 = RecordConst.LOG_ERR_MSG;
            str3 = "status";
            str4 = ToygerConst.TOYGER_VERIFY_FILE_EXT_ZIP;
            str5 = "uploadFaceVideo";
            str6 = "false";
        } else {
            byte[] fileContent = MiscUtil.readFileContent(str11);
            if (fileContent == null || fileContent.length <= 2) {
                str2 = RecordConst.LOG_ERR_MSG;
                str3 = "status";
                str4 = ToygerConst.TOYGER_VERIFY_FILE_EXT_ZIP;
                str5 = "uploadFaceVideo";
                str6 = "false";
                i = 4;
                RecordService.getInstance().recordEvent(4, str5, str3, str6, str2, "evidence is invalid");
                i iVar3 = ToygerPresenter.getInstance().d;
                list = iVar3 == null ? iVar3.h : null;
                if (list != null) {
                    for (h hVar : list) {
                        if (!TextUtils.equals(str11, hVar.e)) {
                            if (hVar.f) {
                                byte[] fileContent2 = MiscUtil.readFileContent(hVar.e);
                                if (fileContent2 != null && fileContent2.length > 2) {
                                    if (fileContent2[0] == 80) {
                                        str9 = str6;
                                        if (fileContent2[1] == 75) {
                                            str10 = str4;
                                        }
                                        int iGenerateUsableIndex3 = !"photinusVideoFileId".equals(hVar.c) ? 2 : FileUploadManager.getInstance().generateUsableIndex();
                                        str8 = str11;
                                        str7 = str9;
                                        this.verifyContent.addUploadContent(iGenerateUsableIndex3, oSSConfig.BucketName, MiscUtil.genOssFileName(oSSConfig.FileNamePrefix, hVar.c.replace("multipic_", "").replace("photinusVideoFileId", "colorvideo"), str10), fileContent2, oSSConfig, false);
                                        this.verifyContent.addUploadAnonymousMapping(hVar.c, iGenerateUsableIndex3);
                                        i = 4;
                                    } else {
                                        str9 = str6;
                                    }
                                    str10 = ToygerConst.TOYGER_VERIFY_FILE_EXT_MP4;
                                    if (!"photinusVideoFileId".equals(hVar.c)) {
                                    }
                                    str8 = str11;
                                    str7 = str9;
                                    this.verifyContent.addUploadContent(iGenerateUsableIndex3, oSSConfig.BucketName, MiscUtil.genOssFileName(oSSConfig.FileNamePrefix, hVar.c.replace("multipic_", "").replace("photinusVideoFileId", "colorvideo"), str10), fileContent2, oSSConfig, false);
                                    this.verifyContent.addUploadAnonymousMapping(hVar.c, iGenerateUsableIndex3);
                                    i = 4;
                                }
                            } else {
                                str7 = str6;
                                str8 = str11;
                                int i2 = i;
                                RecordService recordService = RecordService.getInstance();
                                String[] strArr = new String[i2];
                                strArr[0] = str3;
                                strArr[1] = str7;
                                strArr[2] = str2;
                                strArr[3] = hVar.c + " is invalid";
                                recordService.recordEvent(i2, str5, strArr);
                            }
                            str11 = str8;
                            str6 = str7;
                        } else if (TextUtils.isEmpty(hVar.d)) {
                            this.verifyContent.addUploadAnonymousMapping(hVar.c, 5);
                        } else {
                            this.verifyContent.addUploadAnonymousMapping(hVar.d, 5);
                        }
                    }
                }
                int i3 = i;
                int i4 = 2;
                i iVar4 = ToygerPresenter.getInstance().d;
                listC = iVar4 == null ? iVar4.c() : null;
                if (listC != null) {
                    for (h hVar2 : listC) {
                        byte[] fileContent3 = MiscUtil.readFileContent(hVar2.e);
                        if (fileContent3 != null && fileContent3.length > i4) {
                            int iGenerateUsableIndex4 = "photinusMetadataFileId".equals(hVar2.c) ? 1 : FileUploadManager.getInstance().generateUsableIndex();
                            this.verifyContent.addUploadContent(iGenerateUsableIndex4, oSSConfig.BucketName, MiscUtil.genOssFileName(oSSConfig.FileNamePrefix, hVar2.c.replace("photinusMetadataFileId", "colorinfo"), "json"), fileContent3, oSSConfig, false);
                            this.verifyContent.addUploadAnonymousMapping(hVar2.c, iGenerateUsableIndex4);
                            i4 = i4;
                        }
                    }
                }
                if (ToygerConfig.getInstance().isChameleonFrameEnable()) {
                    return;
                }
                OSSConfig dtOssConfig = ToygerConfig.getInstance().getDtOssConfig();
                if (dtOssConfig != null) {
                    generateChameleonOSSContent(dtOssConfig);
                    return;
                } else {
                    RecordService.getInstance().recordEvent(i3, "Chameleon", str2, "ossConfig is null");
                    return;
                }
            }
            String str12 = (fileContent[0] == 80 && fileContent[1] == 75) ? ToygerConst.TOYGER_VERIFY_FILE_EXT_ZIP : ToygerConst.TOYGER_VERIFY_FILE_EXT_MP4;
            VerifyContent verifyContent = this.verifyContent;
            String str13 = oSSConfig.BucketName;
            String strGenOssFileName = MiscUtil.genOssFileName(oSSConfig.FileNamePrefix, "verifyvideo", str12);
            str2 = RecordConst.LOG_ERR_MSG;
            str3 = "status";
            str4 = ToygerConst.TOYGER_VERIFY_FILE_EXT_ZIP;
            str5 = "uploadFaceVideo";
            verifyContent.addUploadContent(5, str13, strGenOssFileName, fileContent, oSSConfig, true);
            str6 = "false";
        }
        i = 4;
        i iVar32 = ToygerPresenter.getInstance().d;
        if (iVar32 == null) {
        }
        if (list != null) {
        }
        int i32 = i;
        int i42 = 2;
        i iVar42 = ToygerPresenter.getInstance().d;
        if (iVar42 == null) {
        }
        if (listC != null) {
        }
        if (ToygerConfig.getInstance().isChameleonFrameEnable()) {
        }
    }

    public ValidateParams generateVerifyContent() {
        String fileMd5;
        String contentFileName;
        String contentFileName2;
        Rect rect;
        String contentFileName3 = null;
        SecurityExt.lp(-354339754, null);
        e eVar = ToygerPresenter.getInstance().f;
        String zimId = ToygerConfig.getInstance().getZimId();
        ToygerFaceAttr toygerFaceAttr = eVar.e;
        RecordService.getInstance().recordEvent(2, "startNetVerify", "status", "start net verify");
        if (!ToygerPresenter.getInstance().o || !ToygerConfig.getInstance().isClientOpenVideo()) {
            fileMd5 = "";
            contentFileName = "";
        } else if (TextUtils.isEmpty(eVar.i)) {
            RecordService.getInstance().recordEvent(4, "makeVideo", "status", "false");
            fileMd5 = "";
            contentFileName = "";
        } else {
            fileMd5 = MiscUtil.getFileMd5(eVar.i);
            contentFileName = this.verifyContent.getContentFileName(5);
            RecordService.getInstance().recordEvent(2, "makeVideo", "status", "true");
        }
        OSSConfig oSSConfig = ToygerConfig.getInstance().getOSSConfig();
        String str = oSSConfig != null ? "/" + oSSConfig.BucketName + "/" : "/";
        String contentFileName4 = this.verifyContent.getContentFileName(0);
        if (ToygerPresenter.getInstance().y) {
            contentFileName3 = this.verifyContent.getContentFileName(1);
            if (!StringUtil.isNullorEmpty(contentFileName3)) {
                contentFileName3 = str + contentFileName3;
            }
            contentFileName2 = this.verifyContent.getContentFileName(2);
            if (!StringUtil.isNullorEmpty(contentFileName2)) {
                contentFileName2 = str + contentFileName2;
            }
        } else {
            contentFileName2 = null;
        }
        OCRInfo oCRInfo = eVar.o;
        ArrayList arrayList = new ArrayList();
        List<Pair<String, Integer>> anonymousMappingContents = this.verifyContent.getAnonymousMappingContents();
        if (oSSConfig != null && anonymousMappingContents != null && anonymousMappingContents.size() > 0) {
            Iterator<Pair<String, Integer>> it = anonymousMappingContents.iterator();
            while (it.hasNext()) {
                Pair<String, Integer> next = it.next();
                arrayList.add(new Pair(next.first, "/" + oSSConfig.BucketName + "/" + this.verifyContent.getContentFileName(((Integer) next.second).intValue())));
                it = it;
                toygerFaceAttr = toygerFaceAttr;
                oCRInfo = oCRInfo;
            }
        }
        ToygerFaceAttr toygerFaceAttr2 = toygerFaceAttr;
        ValidateParams validateParams = new ValidateParams();
        ValidateParams context = validateParams.setZimId(zimId).setContext(ToygerConfig.getInstance().getContext());
        ToygerPresenter.getInstance().getClass();
        context.setPubKey(MiscUtil.readAssetsFile(ToygerConfig.getInstance().getContext(), ToygerConst.TOYGER_PUBLIC_KEY_NAME)).setMetaInfo(ToygerConfig.getInstance().getMetaInfo()).setUploadFaceImageMd5(eVar.d).setProtocolContent(ToygerConfig.getInstance().getClientProtocolContent()).setOssVerifyVideo(contentFileName).setOssVerifyVideoMd5(fileMd5).setOssFaceFile(contentFileName4).setOssPhotinusMetaFile(contentFileName3).setOssPhotinusVideoFile(contentFileName2).setFaceImage(eVar.c).setOcrInfo(oCRInfo).setOcrFrontBitmap(eVar.m).setVerifyContent(eVar.j).setVerifyContentSig(eVar.k).setVerifyCollectSig(eVar.l).setRetry(this.faceScanRetryCnt).setOssOptionalFiles(arrayList);
        m mVar = ToygerPresenter.getInstance().B;
        if (mVar != null) {
            ValidateParams chameleonFileName = validateParams.setChameleonFileName(mVar.p);
            if (mVar.r == null) {
                mVar.r = new JSONObject();
            }
            chameleonFileName.setChameleonMetaInfo(mVar.r.toJSONString());
        }
        FaceInfo faceInfo = eVar.f;
        if (faceInfo != null && (rect = faceInfo.rect) != null) {
            validateParams.setFaceRect(rect);
        }
        if (toygerFaceAttr2 != null) {
            validateParams.setFaceAttrRect(toygerFaceAttr2.faceRegion);
            validateParams.setFaceAttrConfidence(toygerFaceAttr2.confidence);
            validateParams.setFaceAttrQuality(toygerFaceAttr2.quality);
        }
        ToygerResponse.getInstance().videoFilePath = eVar.i;
        ToygerResponse.getInstance().bitmap = eVar.c;
        ToygerResponse.getInstance().ocrFrontBitmap = eVar.m;
        ToygerResponse.getInstance().ocrBackBitmap = eVar.n;
        ToygerResponse.getInstance().lastBitmap = ZIMFinallImage.getInstance().a();
        ToygerResponse.getInstance().faceImageContent = eVar.g;
        Map<String, List<byte[]>> map = eVar.p;
        if (map != null) {
            if (ToygerResponse.getInstance().extInfo == null) {
                ToygerResponse.getInstance().extInfo = new HashMap();
            }
            ToygerResponse.getInstance().extInfo.putAll(map);
        }
        return validateParams;
    }

    public String getActionTitle(int i, int i2) {
        int i3;
        String str;
        switch (i) {
            case 20:
            case 21:
            case 22:
            case 23:
                i3 = R.string.dtf_static_message_quality_tips;
                str = "qualityTitle";
                break;
            default:
                str = "";
                i3 = -1;
                break;
        }
        if (i3 == -1) {
            if (i2 != 0) {
                if (i2 == 1) {
                    i3 = R.string.dtf_face_comm_tips_text;
                    this.hasLivenessAction = true;
                    str = "faceTitleBlink";
                } else if (i2 == 2) {
                    i3 = R.string.dtf_static_message_left_yaw_liveness;
                    this.hasLivenessAction = true;
                    str = "leftYawLiveness";
                } else if (i2 == 3) {
                    i3 = R.string.dtf_static_message_right_yaw_liveness;
                    this.hasLivenessAction = true;
                    str = "rightYawLiveness";
                } else if (i2 == 6) {
                    i3 = R.string.dtf_face_photinus_comm_tips_text;
                    this.hasLivenessAction = true;
                    str = "photinusCommTips";
                } else if (i2 == 7 || i2 == 8) {
                    this.hasLivenessAction = true;
                }
            } else if (!this.hasLivenessAction) {
                i3 = R.string.dtf_face_photinus_comm_tips_text;
                str = "photinusCommTips";
            } else if (i != 0) {
                i3 = R.string.dtf_face_comm_tips_text;
                str = "faceTitleBlink";
            }
        }
        return MultiLangUtils.getFaceLanguageValue(this.mActivity, str, i3);
    }

    public IDTFragment.ICloseCallBack getCloseCallBack() {
        return new IDTFragment.ICloseCallBack() { // from class: com.dtf.face.ui.toyger.FaceShowPresenter.6
            @Override // com.dtf.face.api.IDTFragment.ICloseCallBack
            public void onBack() {
            }

            @Override // com.dtf.face.api.IDTFragment.ICloseCallBack
            public void onClose() {
                ToygerFaceService toygerFaceService = ToygerPresenter.getInstance().c;
                if (toygerFaceService != null) {
                    toygerFaceService.updateNativeState(109, "");
                }
                MemoryService.getInstance().trigger(ToygerConst.ZcodeConstants.ZCODE_USER_BACK);
                FaceShowPresenter faceShowPresenter = FaceShowPresenter.this;
                if (faceShowPresenter.showMessageBox(MultiLangUtils.getFaceLanguageValue(faceShowPresenter.mActivity, "dialogExitTitle", R.string.dtf_message_box_title_exit_tip), MultiLangUtils.getFaceLanguageValue(FaceShowPresenter.this.mActivity, "dialogExitMsg", R.string.dtf_message_box_message_exit_tip), MultiLangUtils.getFaceLanguageValue(FaceShowPresenter.this.mActivity, "dialogExitConfirm", R.string.dtf_message_box_btn_ok_tip), MultiLangUtils.getFaceLanguageValue(FaceShowPresenter.this.mActivity, "dialogExitCancel", R.string.dtf_message_box_btn_cancel_tip), ToygerConst.ZcodeConstants.ZCODE_USER_BACK, new IDTUICallBack.MessageBoxCallBack() { // from class: com.dtf.face.ui.toyger.FaceShowPresenter.6.1
                    @Override // com.dtf.face.api.IDTUICallBack.MessageBoxCallBack
                    public void onCancel() {
                        FaceShowPresenter.this.actionEndTime = 0L;
                    }

                    @Override // com.dtf.face.api.IDTUICallBack.MessageBoxCallBack
                    public void onOK() {
                        RecordService.getInstance().recordEvent(2, "userBack", "type", "pressCloseButton");
                        FaceShowPresenter.this.sendErrorCode(ToygerConst.ZcodeConstants.ZCODE_USER_BACK);
                    }
                })) {
                    RecordService.getInstance().recordEvent(2, "faceScanFailed", RecordConst.LOG_ERR_TYPE, d.v, "msg", ZIMFinallImage.getInstance().getAttrArrayString());
                    ZIMFinallImage.getInstance().clean();
                    ToygerFaceService toygerFaceService2 = ToygerPresenter.getInstance().c;
                    if (toygerFaceService2 != null) {
                        try {
                            toygerFaceService2.reset();
                        } catch (Exception unused) {
                        }
                    }
                }
            }
        };
    }

    public ZimValidateCallback getValidateCallback() {
        return new FaceValidateCallBack() { // from class: com.dtf.face.ui.toyger.FaceShowPresenter.17
            @Override // com.dtf.face.request.impl.FaceValidateCallBack, com.dtf.face.request.VerifyTask.VerifyCallBack
            public boolean onContentUploadFailed(VerifyTask verifyTask, List<Pair<Integer, String>> list) {
                Object obj;
                m mVar = ToygerPresenter.getInstance().B;
                if (mVar != null && verifyTask != null) {
                    Map<String, Object> verifyParams = verifyTask.getVerifyParams();
                    mVar.getClass();
                    ValidateParams validateParams = (ValidateParams) verifyParams.get("validateParams");
                    if (validateParams != null && list != null) {
                        Iterator<Pair<Integer, String>> it = list.iterator();
                        while (true) {
                            if (!it.hasNext()) {
                                break;
                            }
                            Pair<Integer, String> next = it.next();
                            if (next != null && (obj = next.second) != null && ((String) obj).contains("chameleon")) {
                                validateParams.setChameleonFileName(null);
                                JSONObject jSONObject = mVar.r;
                                if (jSONObject != null) {
                                    jSONObject.put("chameleon", (Object) "");
                                }
                                if (mVar.r == null) {
                                    mVar.r = new JSONObject();
                                }
                                validateParams.setChameleonMetaInfo(mVar.r.toJSONString());
                            }
                        }
                    }
                }
                ValidateParams validateParams2 = (ValidateParams) verifyTask.getVerifyParams().get("validateParams");
                List<Pair<String, String>> ossOptionalFiles = validateParams2.getOssOptionalFiles();
                for (Pair<Integer, String> pair : list) {
                    ArrayList arrayList = new ArrayList();
                    for (int i = 0; i < ossOptionalFiles.size(); i++) {
                        if (((String) ossOptionalFiles.get(i).second).contains((CharSequence) pair.second)) {
                            arrayList.add(ossOptionalFiles.get(i));
                        }
                    }
                    Iterator it2 = arrayList.iterator();
                    while (it2.hasNext()) {
                        ossOptionalFiles.remove((Pair) it2.next());
                    }
                }
                validateParams2.setOssOptionalFiles(ossOptionalFiles);
                return super.onContentUploadFailed(verifyTask, list);
            }

            @Override // com.dtf.face.request.impl.FaceValidateCallBack
            public void sendErrorCode(String str, String str2) {
                FaceShowPresenter.this.sendErrorCode(str, str2);
            }
        };
    }

    public VerifyTask getVerifyTask(boolean z) {
        ValidateParams validateParamsGenerateVerifyContent = generateVerifyContent();
        ZimValidateCallback validateCallback = z ? null : getValidateCallback();
        final HashMap map = new HashMap();
        String strUpdateSgomInfo = SgomInfoManager.updateSgomInfo(-1910231429, null);
        if (!TextUtils.isEmpty(strUpdateSgomInfo)) {
            try {
                JSONObject object = JSON.parseObject(validateParamsGenerateVerifyContent.getMetaInfo());
                object.put("zconfigId", (Object) strUpdateSgomInfo);
                validateParamsGenerateVerifyContent.setMetaInfo(object.toJSONString());
            } catch (Exception unused) {
            }
        }
        map.put("validateParams", validateParamsGenerateVerifyContent);
        map.put("ossErrorRetry", Boolean.FALSE);
        if (validateCallback != null) {
            map.put("zimValidateCallback", validateCallback);
        }
        map.put("callback", new f(validateParamsGenerateVerifyContent, System.currentTimeMillis(), map));
        this.verifyContent.setValidateParams(validateParamsGenerateVerifyContent);
        VerifyTask verifyTask = new VerifyTask();
        verifyTask.setVerifyContent(this.verifyContent);
        verifyTask.setVerifyParams(map);
        verifyTask.setPackRequestRunnable(new Runnable() { // from class: com.dtf.face.ui.toyger.FaceShowPresenter.16
            @Override // java.lang.Runnable
            public void run() throws NoSuchAlgorithmException {
                MessageDigest messageDigest;
                j0 j0Var;
                if (ToygerConfig.getInstance().isForceUseOss()) {
                    ValidateParams validateParams = (ValidateParams) map.get("validateParams");
                    String ossFaceFile = validateParams.getOssFaceFile();
                    List<String> voiceAudioFileIds = validateParams.getVoiceAudioFileIds();
                    List<String> screenVideoFileIds = validateParams.getScreenVideoFileIds();
                    FaceInfo faceInfo = new FaceInfo();
                    faceInfo.confidence = validateParams.getFaceAttrConfidence();
                    if (validateParams.getFaceInfo() != null) {
                        faceInfo.rect = validateParams.getFaceInfo();
                    }
                    faceInfo.feaVersion = "1.0";
                    BlobElem blobElem = new BlobElem();
                    blobElem.subType = g0.SUB_TYPE_PANO;
                    blobElem.idx = 0;
                    blobElem.version = "1.0";
                    blobElem.type = g0.BLOB_ELEM_TYPE_FACE;
                    ArrayList arrayList = new ArrayList();
                    blobElem.faceInfos = arrayList;
                    arrayList.add(faceInfo);
                    blobElem.content = ossFaceFile;
                    Blob blob = new Blob();
                    blob.blobVersion = "";
                    blob.blobElem = new BlobElem[]{blobElem};
                    Meta meta = new Meta();
                    meta.serialize = 1;
                    meta.type = g0.META_TYPE_FACE;
                    HashMap map2 = new HashMap();
                    meta.score = map2;
                    map2.put("quality", Float.valueOf(validateParams.getFaceAttrQuality()));
                    meta.collectInfo = new HashMap();
                    g.b(meta, validateParams);
                    if (voiceAudioFileIds != null) {
                        meta.collectInfo.put("voiceAudioFileIds", voiceAudioFileIds);
                    }
                    if (screenVideoFileIds != null) {
                        meta.collectInfo.put("screenVideoFileIds", screenVideoFileIds);
                    }
                    if (ToygerConfig.getInstance().isChameleonFrameEnable()) {
                        g.a(meta.collectInfo, validateParams);
                    }
                    g.a(meta, validateParams);
                    try {
                        String uploadFaceImageMd5 = validateParams.getUploadFaceImageMd5();
                        RuntimeInfo runtimeInfo = new RuntimeInfo();
                        runtimeInfo.hash = uploadFaceImageMd5;
                        runtimeInfo.algVerison = "";
                        meta.collectInfo.put(g0.BLOB_ELEM_IMAGE_RUNTIMEINFO, runtimeInfo);
                    } catch (Exception unused2) {
                    }
                    ValidateData validateData = new ValidateData();
                    validateData.blob = blob;
                    validateData.meta = meta;
                    ValidateContent validateContent = new ValidateContent();
                    validateContent.content = JSON.toJSONString(validateData);
                    BisBehavLog bisBehavLog = new BisBehavLog();
                    BisClientInfo bisClientInfo = new BisClientInfo();
                    bisClientInfo.setClientVer(ToygerConst.TOYGER_SDK_VERSION);
                    bisClientInfo.setModel(Build.MODEL);
                    bisClientInfo.setOs(Constant.SDK_OS);
                    bisClientInfo.setOsVer(Build.VERSION.RELEASE);
                    ProtocolContent protocolContent = validateParams.getProtocolContent();
                    BisBehavToken bisBehavToken = new BisBehavToken();
                    if (protocolContent != null) {
                        AndroidClientConfig androidClientConfig = protocolContent.androidClientConfig;
                        if (androidClientConfig == null || TextUtils.isEmpty(androidClientConfig.token)) {
                            bisBehavToken.setToken(protocolContent.token);
                        } else {
                            bisBehavToken.setToken(protocolContent.androidClientConfig.token);
                        }
                        bisBehavToken.setSampleMode(protocolContent.sampleMode);
                        bisBehavToken.setType(protocolContent.type);
                    }
                    BisBehavCommon bisBehavCommon = new BisBehavCommon();
                    bisBehavCommon.setInvtp("normal");
                    bisBehavCommon.setTm("");
                    bisBehavCommon.setRetry(String.valueOf(validateParams.getRetry()));
                    ArrayList arrayList2 = new ArrayList();
                    bisBehavLog.setBehavCommon(bisBehavCommon);
                    bisBehavLog.setBehavTask(arrayList2);
                    bisBehavLog.setBehavToken(bisBehavToken);
                    bisBehavLog.setClientInfo(bisClientInfo);
                    validateContent.behavLog = MiscUtil.base64Encode(JSON.toJSONString(bisBehavLog));
                    validateContent.contentSig = ToygerConfig.getInstance().isNeedEncryption() ? MiscUtil.base64Encode(validateParams.getVerifyContentSig()) : "";
                    validateContent.behavLogSig = "";
                    validateContent.bisToken = "";
                    if (protocolContent != null) {
                        AndroidClientConfig androidClientConfig2 = protocolContent.androidClientConfig;
                        if (androidClientConfig2 == null || TextUtils.isEmpty(androidClientConfig2.token)) {
                            validateContent.bisToken = protocolContent.token;
                        } else {
                            validateContent.bisToken = protocolContent.androidClientConfig.token;
                        }
                    }
                    String jSONString = JSON.toJSONString(validateContent);
                    String mainBucketName = ToygerConfig.getInstance().getMainBucketName();
                    String finalBucket = ToygerConfig.getInstance().getFinalBucket();
                    if (mainBucketName != null && finalBucket != null && !TextUtils.equals(mainBucketName, finalBucket)) {
                        jSONString = jSONString.replace(mainBucketName, finalBucket);
                    }
                    validateParams.setData(jSONString);
                    return;
                }
                Map map3 = map;
                ValidateParams validateParams2 = (ValidateParams) map3.get("validateParams");
                ValidateContent validateContent2 = new ValidateContent();
                byte[] verifyContent = validateParams2.getVerifyContent();
                if (verifyContent != null) {
                    validateContent2.content = new String(verifyContent);
                } else {
                    validateContent2.content = "";
                    RecordService.getInstance().recordEvent(4, "verifyParamsErr", RecordConst.LOG_ERR_MSG, "content is null");
                }
                h0 h0Var = (h0) JSONObject.parseObject(validateContent2.content, h0.class);
                if (h0Var != null && (j0Var = h0Var.a) != null && j0Var.collectInfo != null) {
                    if (ToygerConfig.getInstance().isChameleonFrameEnable() || (validateParams2.getOssOptionalFiles() != null && validateParams2.getOssOptionalFiles().size() > 0)) {
                        g.a(h0Var.a.collectInfo, validateParams2);
                        g.a(h0Var.a, validateParams2);
                        g.b(h0Var.a, validateParams2);
                    }
                    String jSONString2 = JSONObject.toJSONString(h0Var);
                    String mainBucketName2 = ToygerConfig.getInstance().getMainBucketName();
                    String finalBucket2 = ToygerConfig.getInstance().getFinalBucket();
                    if (mainBucketName2 != null && finalBucket2 != null && !TextUtils.equals(mainBucketName2, finalBucket2)) {
                        jSONString2 = jSONString2.replace(mainBucketName2, finalBucket2);
                    }
                    validateContent2.content = jSONString2;
                }
                validateContent2.contentSig = MiscUtil.base64Encode(validateParams2.getVerifyContentSig());
                BisBehavLog bisBehavLog2 = new BisBehavLog();
                BisClientInfo bisClientInfo2 = new BisClientInfo();
                bisClientInfo2.setClientVer(ToygerConst.TOYGER_SDK_VERSION);
                bisClientInfo2.setModel(Build.MODEL);
                bisClientInfo2.setOs(Constant.SDK_OS);
                bisClientInfo2.setOsVer(Build.VERSION.RELEASE);
                ProtocolContent protocolContent2 = validateParams2.getProtocolContent();
                BisBehavToken bisBehavToken2 = new BisBehavToken();
                if (protocolContent2 != null) {
                    AndroidClientConfig androidClientConfig3 = protocolContent2.androidClientConfig;
                    if (androidClientConfig3 == null || TextUtils.isEmpty(androidClientConfig3.token)) {
                        bisBehavToken2.setToken(protocolContent2.token);
                    } else {
                        bisBehavToken2.setToken(protocolContent2.androidClientConfig.token);
                    }
                    bisBehavToken2.setSampleMode(protocolContent2.sampleMode);
                    bisBehavToken2.setType(protocolContent2.type);
                    String tokenResult = SgomInfoManager.getTokenResult(validateParams2.getContext());
                    if (TextUtils.isEmpty(tokenResult)) {
                        tokenResult = "";
                    }
                    bisBehavToken2.setApdidToken(tokenResult);
                }
                BisBehavCommon bisBehavCommon2 = new BisBehavCommon();
                bisBehavCommon2.setInvtp("normal");
                bisBehavCommon2.setTm("");
                bisBehavCommon2.setRetry(String.valueOf(validateParams2.getRetry()));
                ArrayList arrayList3 = new ArrayList();
                bisBehavLog2.setBehavCommon(bisBehavCommon2);
                bisBehavLog2.setBehavTask(arrayList3);
                bisBehavLog2.setBehavToken(bisBehavToken2);
                bisBehavLog2.setClientInfo(bisClientInfo2);
                try {
                    StringBuilder sb = new StringBuilder();
                    try {
                        messageDigest = MessageDigest.getInstance("MD5");
                        try {
                            messageDigest.update(JSON.toJSONString(bisBehavLog2).getBytes());
                        } catch (NoSuchAlgorithmException unused3) {
                        }
                    } catch (NoSuchAlgorithmException unused4) {
                        messageDigest = null;
                    }
                    if (messageDigest != null) {
                        for (byte b : messageDigest.digest()) {
                            sb.append(String.format("%02X", Byte.valueOf(b)));
                        }
                    }
                    HandlerThreadPool.result_image_frame_hash.add(sb.toString().toLowerCase());
                    validateContent2.behavLog = MiscUtil.base64Encode(JSON.toJSONString(bisBehavLog2).getBytes());
                    validateContent2.behavLogSig = "";
                } catch (Exception e) {
                    RecordService.getInstance().recordException(e);
                }
                validateContent2.bisToken = "";
                if (protocolContent2 != null) {
                    AndroidClientConfig androidClientConfig4 = protocolContent2.androidClientConfig;
                    if (androidClientConfig4 == null || TextUtils.isEmpty(androidClientConfig4.token)) {
                        validateContent2.bisToken = protocolContent2.token;
                    } else {
                        validateContent2.bisToken = protocolContent2.androidClientConfig.token;
                    }
                }
                String jSONString3 = JSON.toJSONString(validateContent2);
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("zimId", (Object) validateParams2.getZimId());
                jSONObject.put("zimData", (Object) jSONString3);
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("meta_info", (Object) validateParams2.getMetaInfo());
                String ossVerifyVideo = validateParams2.getOssVerifyVideo();
                if (!TextUtils.isEmpty(ossVerifyVideo)) {
                    jSONObject2.put("verifyVideo", (Object) ("/" + ToygerConfig.getInstance().getOSSConfig().BucketName + "/" + ossVerifyVideo));
                    jSONObject2.put("verifyVideoMd5", (Object) validateParams2.getOssVerifyVideoMd5());
                }
                byte[] ocrFrontBitmap = validateParams2.getOcrFrontBitmap();
                if (validateParams2.getOcrInfo() != null && ocrFrontBitmap != null) {
                    jSONObject2.put("cert_name", (Object) validateParams2.getOcrInfo().name);
                    jSONObject2.put("cert_no", (Object) validateParams2.getOcrInfo().num);
                    jSONObject2.put("cert_type", (Object) "IDCARD");
                    jSONObject2.put("identity_type", (Object) "CERT");
                    jSONObject2.put("custom_data_type", (Object) "BASE64_JPG");
                    jSONObject2.put("custom_data", (Object) MiscUtil.base64Encode(ocrFrontBitmap));
                }
                AndroidClientConfig androidClientConfig5 = ToygerConfig.getInstance().getAndroidClientConfig();
                if (androidClientConfig5 != null && androidClientConfig5.getNavi() != null && androidClientConfig5.getNavi().isNeedRareCharUi()) {
                    jSONObject2.put("cert_name", (Object) ToygerConfig.getInstance().getRareName());
                    ToygerConfig.getInstance().setRareName("");
                    jSONObject2.put("cert_no", (Object) ToygerConfig.getInstance().getRareIdNumber());
                    ToygerConfig.getInstance().setRareIdNumber("");
                }
                jSONObject.put("externParam", (Object) jSONObject2);
                validateParams2.setData(jSONObject.toJSONString());
                map3.put("data", validateParams2.getData());
            }
        });
        return verifyTask;
    }

    public boolean initCameraView() {
        if (this.mCameraSurfaceView != null) {
            return true;
        }
        FrameLayout cameraContainer = this.mBizFragment.getCameraContainer();
        this.mCameraContainer = cameraContainer;
        if (cameraContainer == null) {
            return false;
        }
        cameraContainer.setVisibility(0);
        this.mCameraSurfaceView = new CameraSurfaceView(this.mActivity, null);
        ImageView imageView = new ImageView(this.mActivity, null);
        this.mAvatarView = imageView;
        imageView.setBackgroundColor(-1);
        this.mAvatarView.setVisibility(0);
        this.mAvatarView.setScaleType(ImageView.ScaleType.FIT_XY);
        this.mCameraContainer.addView(this.mCameraSurfaceView, new FrameLayout.LayoutParams(-1, -1));
        this.mCameraContainer.addView(this.mAvatarView, new FrameLayout.LayoutParams(-1, -1));
        return true;
    }

    public boolean initPhotinusView() {
        if (this.mPhotinusView != null) {
            return true;
        }
        FrameLayout photinusContainer = this.mBizFragment.getPhotinusContainer();
        this.mPhotinusContianer = photinusContainer;
        if (photinusContainer == null) {
            return false;
        }
        photinusContainer.setVisibility(0);
        View view = new View(this.mActivity, null);
        this.mPhotinusView = view;
        this.mPhotinusContianer.addView(view, new FrameLayout.LayoutParams(-1, -1));
        return true;
    }

    public void initToyger() {
        if (this.pageStatus == 2) {
            return;
        }
        RecordService.getInstance().recordEvent(2, "faceScan", "status", "start preview");
        SgomInfoManager.updateSgomInfo(-11706411, null);
        ToygerPresenter toygerPresenter = ToygerPresenter.getInstance();
        if (toygerPresenter != null) {
            initCameraView();
            startPreview();
            CameraSurfaceView cameraSurfaceView = this.mCameraSurfaceView;
            if (cameraSurfaceView == null) {
                RecordService.getInstance().recordEvent(2, "faceScan", "status", "mCameraSurfaceViewIsNULL");
                sendErrorCode(ToygerConst.ZcodeConstants.ZCODE_INIT_TOYGER_ERROR);
                return;
            }
            Context applicationContext = this.mActivity;
            Handler handler = this.uiControlHandler;
            ICamCallback<Boolean> iCamCallback = new ICamCallback<Boolean>() { // from class: com.dtf.face.ui.toyger.FaceShowPresenter.7
                @Override // com.dtf.face.camera.ICamCallback
                public void onResult(Boolean bool) {
                    if (!bool.booleanValue()) {
                        RecordService.getInstance().recordEvent(2, "faceScan", "status", "init toyger presenter fail");
                        FaceShowPresenter.this.sendErrorCode(ToygerConst.ZcodeConstants.ZCODE_INIT_TOYGER_ERROR);
                        return;
                    }
                    RecordService.getInstance().recordEvent(2, "faceScan", "status", "faceScan init Success");
                    FaceShowPresenter faceShowPresenter = FaceShowPresenter.this;
                    faceShowPresenter.faceScanRetryCnt = 0;
                    faceShowPresenter.faceScanStartTime = System.currentTimeMillis();
                    FaceShowPresenter.this.retryFaceScan();
                }
            };
            toygerPresenter.getClass();
            if (applicationContext != null) {
                applicationContext = applicationContext.getApplicationContext();
            }
            e eVar = toygerPresenter.f;
            eVar.b = null;
            eVar.i = "";
            toygerPresenter.i = WorkState.INIT;
            toygerPresenter.k = new AtomicBoolean(false);
            toygerPresenter.m = false;
            toygerPresenter.y = true;
            toygerPresenter.e = 0;
            toygerPresenter.a(toygerPresenter.q);
            toygerPresenter.a(toygerPresenter.r);
            toygerPresenter.g = handler;
            toygerPresenter.E = cameraSurfaceView;
            cameraSurfaceView.getCameraInterface(new a(toygerPresenter, applicationContext, iCamCallback));
        }
    }

    @Override // com.dtf.face.ui.toyger.IPresenter
    public boolean isViewActive() {
        return this.mBizFragment.isActive();
    }

    @Override // com.dtf.face.ui.toyger.IPresenter
    public void onActivityResult(int i, int i2, Intent intent) {
    }

    @Override // com.dtf.face.ui.toyger.IPresenter
    public boolean onBackPressed() {
        this.actionEndTime = System.currentTimeMillis();
        if (this.mBizFragment.onBackPressed() || this.mBizFragment.hasShowMessageBox()) {
            return true;
        }
        if (this.closeCallBack == null) {
            this.closeCallBack = getCloseCallBack();
        }
        this.closeCallBack.onClose();
        return true;
    }

    public void onCameraSizeChanged(double d, double d2) {
        int rotation = DisplayUtil.getRotation(null);
        if (this.pageStatus != 2) {
            int i = this.rotation;
            if (i == -1) {
                this.rotation = rotation;
            } else if (rotation != i) {
                RecordService.getInstance().recordEvent(4, "rotationChanged", "rotationBefore", String.valueOf(this.rotation), "rotationCurrent", String.valueOf(rotation));
                sendResponseAndFinish(ToygerConst.ZcodeConstants.ZCODE_SCREEN_CHANGE, "");
                return;
            }
        }
        if (this.mCameraSurfaceView != null) {
            this.mBizFragment.onCameraSizeChanged(d, d2);
            this.mCameraSurfaceView.setBackgroundColor(0);
        }
    }

    public void onChangePhotinusColor(int i) {
        View view = this.mPhotinusView;
        if (view != null) {
            view.setBackgroundColor(i);
        }
        this.mBizFragment.onPhotinusColorUpdate(i);
    }

    @Override // com.dtf.face.ui.toyger.IPresenter
    public void onCreate(IDTFragment iDTFragment, Activity activity) {
        this.mBizFragment = iDTFragment;
        this.mActivity = activity;
        this.pageStatus = -1;
        this.verifyContent = new VerifyContent("FACE", ToygerConfig.getInstance().getZimId());
    }

    @Override // com.dtf.face.ui.toyger.IPresenter
    public void onDestroy() {
        CountdownUpdater countdownUpdater = this.mCountDown;
        if (countdownUpdater != null) {
            countdownUpdater.cleanup();
        }
        ToygerPresenter toygerPresenter = ToygerPresenter.getInstance();
        ToygerFaceService toygerFaceService = toygerPresenter.c;
        if (toygerFaceService != null) {
            try {
                toygerFaceService.release();
            } catch (Exception unused) {
            }
        }
        toygerPresenter.a(toygerPresenter.q);
        toygerPresenter.a(toygerPresenter.r);
        synchronized (toygerPresenter) {
            Handler handler = toygerPresenter.g;
            if (handler != null) {
                handler.removeCallbacks(null);
                handler.removeMessages(0);
                toygerPresenter.g = null;
            }
        }
        toygerPresenter.b = null;
        toygerPresenter.c = null;
        toygerPresenter.C = false;
        toygerPresenter.v = true;
        e eVar = toygerPresenter.f;
        Bitmap bitmap = eVar.b;
        if (bitmap != null && !bitmap.isRecycled()) {
            eVar.b.recycle();
            eVar.b = null;
        }
        eVar.b = null;
        eVar.i = "";
        eVar.j = null;
        eVar.k = null;
        eVar.e = null;
        eVar.h = null;
        eVar.n = null;
        eVar.m = null;
        eVar.c = null;
        eVar.g = null;
        m mVar = toygerPresenter.B;
        if (mVar != null) {
            mVar.a();
            toygerPresenter.B = null;
        }
        try {
            PhotinusHelper photinusHelper = toygerPresenter.z;
            if (photinusHelper != null) {
                photinusHelper.discard();
            }
        } catch (Throwable th) {
            RecordService.getInstance().recordException(th);
        }
        toygerPresenter.f = new e();
        i iVar = toygerPresenter.d;
        if (iVar != null) {
            if (!iVar.m) {
                synchronized (iVar) {
                    iVar.m = true;
                }
            }
            toygerPresenter.d = null;
        }
        toygerPresenter.p = null;
        ThreadControl.runOnSingleThread(new b(toygerPresenter));
        FileUploadManager.getInstance().release();
        RecordService.getInstance().recordEvent(2, "destroyToygerActivity", "timeCost", Long.toString(System.currentTimeMillis() - this.activityStartTime));
        this.uiControlHandler.removeCallbacks(null);
        this.uiControlHandler.removeMessages(0);
        CameraSurfaceView cameraSurfaceView = this.mCameraSurfaceView;
        if (cameraSurfaceView != null) {
            cameraSurfaceView.releaseThread();
        }
    }

    public void onFaceVerify() {
        boolean zBooleanValue = (ToygerConfig.getInstance().getClientProtocolContent() != null ? Boolean.valueOf(ToygerConfig.getInstance().getClientProtocolContent().hasNextProtocol()) : null).booleanValue();
        VerifyTask verifyTask = getVerifyTask(zBooleanValue);
        if (zBooleanValue) {
            VerifyTask.addTask(verifyTask);
            this.uiControlHandler.post(new Runnable() { // from class: com.dtf.face.ui.toyger.FaceShowPresenter.15
                @Override // java.lang.Runnable
                public void run() {
                    FaceShowPresenter.this.mBizFragment.onVerifyEnd();
                    ToygerConfig.getInstance().gotoNextFlow(FaceShowPresenter.this.mActivity, "PENDING", "PENDING", DTFaceFacade.S_EXTRAS);
                    FaceShowPresenter.this.mActivity.finish();
                }
            });
        } else {
            MemoryService.getInstance().trigger("faceVerify");
            verifyTask.request();
        }
    }

    @Override // com.dtf.face.ui.toyger.IPresenter
    public void onPause() {
        this.actionEndTime = System.currentTimeMillis();
        WorkState workState = ToygerPresenter.getInstance().i;
        if (this.pageStatus == 2 || WorkState.RET == workState || WorkState.FACE_COMPLETED == workState || WorkState.PHOTINUS == workState) {
            return;
        }
        boolean zShowInterruptDialog = ClientConfigUtil.showInterruptDialog();
        if (zShowInterruptDialog) {
            CameraSurfaceView cameraSurfaceView = this.mCameraSurfaceView;
            if (cameraSurfaceView != null) {
                cameraSurfaceView.getCameraInterface(new ICamCallback<ICameraInterface>() { // from class: com.dtf.face.ui.toyger.FaceShowPresenter.3
                    @Override // com.dtf.face.camera.ICamCallback
                    public void onResult(ICameraInterface iCameraInterface) {
                        if (iCameraInterface == null || iCameraInterface.getCamera() == null) {
                            return;
                        }
                        try {
                            iCameraInterface.stopCamera();
                        } catch (Throwable th) {
                            RecordService.getInstance().recordEvent(4, "cameraException", RecordConst.LOG_ERR_MSG, RecordService.getStackTraceString(th));
                        }
                    }
                });
            }
            CountdownUpdater countdownUpdater = this.mCountDown;
            if (countdownUpdater != null) {
                countdownUpdater.cleanup();
            }
        }
        if (checkRetryCount()) {
            RecordService.getInstance().recordEvent(3, "interrupt", "msg", "interrupt");
            if (zShowInterruptDialog) {
                showMessageBox(MultiLangUtils.getFaceLanguageValue(this.mActivity, "dialogInterruptTitle", R.string.dtf_message_box_title_operation_fail), "", null, MultiLangUtils.getFaceLanguageValue(this.mActivity, "dialogInterruptCancel", R.string.dtf_message_box_btn_retry_exit), ToygerConst.ZcodeConstants.ZCODE_FACE_INTERRUPT, new IDTUICallBack.MessageBoxCallBack() { // from class: com.dtf.face.ui.toyger.FaceShowPresenter.4
                    @Override // com.dtf.face.api.IDTUICallBack.MessageBoxCallBack
                    public void onCancel() {
                        RecordService.getInstance().recordEvent(2, "userBack", "type", "pressCloseButton");
                        FaceShowPresenter.this.sendErrorCode(ToygerConst.ZcodeConstants.ZCODE_FACE_INTERRUPT);
                    }

                    @Override // com.dtf.face.api.IDTUICallBack.MessageBoxCallBack
                    public void onOK() {
                    }
                });
            } else {
                RecordService.getInstance().recordEvent(3, "interrupt", "msg", "hideInterruptDialog");
            }
        }
        if (zShowInterruptDialog) {
            this.pageStatus = 1;
        }
    }

    @Override // com.dtf.face.ui.toyger.IPresenter
    public void onResume() {
        if (this.pageStatus == 2) {
            RecordService.getInstance().recordEvent(2, "userBack", "type", "pressBackClose", "msg", ZIMFinallImage.getInstance().getAttrArrayString());
            sendErrorCode(ToygerConst.ZcodeConstants.ZCODE_USER_BACK);
        }
    }

    @Override // com.dtf.face.ui.toyger.IPresenter
    public void onStart() {
    }

    @Override // com.dtf.face.ui.toyger.IPresenter
    public void onStop() {
        this.pageStatus = 2;
        this.mBizFragment.hideMessageBox();
        showAvatar(true, false);
    }

    @Override // com.dtf.face.ui.toyger.IPresenter
    public void onViewAttach(IDTFragment iDTFragment, Activity activity) {
        this.mBizFragment = iDTFragment;
        if (iDTFragment == null) {
            return;
        }
        this.mActivity = activity;
        IDTFragment.ICloseCallBack closeCallBack = getCloseCallBack();
        this.closeCallBack = closeCallBack;
        this.mBizFragment.setCloseCallBack(closeCallBack);
        this.mBizFragment.setDTCallBack(new IDTFragment.IDTCallBack() { // from class: com.dtf.face.ui.toyger.FaceShowPresenter.5
            @Override // com.dtf.face.api.IDTFragment.IDTCallBack
            public void onElderAudioSwitch(boolean z) {
                FaceShowPresenter.this.isAudioOpen = z;
            }

            @Override // com.dtf.face.api.IDTFragment.IDTCallBack
            public void onFaceRegionChange(Map<String, Object> map) {
                try {
                    JSONObject jSONObject = new JSONObject();
                    JSONObject jSONObject2 = new JSONObject();
                    if (map.containsKey(ICameraInterface.KEY_FACE_REGION)) {
                        jSONObject2.put(ICameraInterface.KEY_FACE_REGION, (Object) JSONArray.parseArray((String) map.get(ICameraInterface.KEY_FACE_REGION)));
                        int i = FaceShowPresenter.this.currentDetectAction;
                        jSONObject.put(i == 0 ? ToygerFaceAlgorithmConfig.NO_LIVENESS : i == 1 ? ToygerFaceAlgorithmConfig.ZFACE_BLINK_LIVENESS : i == 2 ? ToygerFaceAlgorithmConfig.ZFACE_LEFT_LIVENESS : i == 3 ? ToygerFaceAlgorithmConfig.ZFACE_RIGHT_LIVENESS : i == 5 ? ToygerFaceAlgorithmConfig.ZFACE_LIPMOVEMENT_LIVENESS : i == 6 ? ToygerFaceAlgorithmConfig.ZFACE_PHOTINUS_LIVENESS : i == 7 ? ToygerFaceAlgorithmConfig.ZFACE_NEARFAR_LIVENESS : i == 8 ? ToygerFaceAlgorithmConfig.ZFACE_EQUIPMENT_LIVENESS : "", (Object) jSONObject2);
                    }
                    if (map.containsKey("eleRegion")) {
                        JSONObject object = JSONObject.parseObject((String) map.get("eleRegion"));
                        if (object == null) {
                            return;
                        }
                        FaceShowPresenter.this.algoParams.put(a0.KEY_FACE_AREA, object);
                        ToygerPresenter toygerPresenter = ToygerPresenter.getInstance();
                        Map<? extends String, ? extends Object> map2 = FaceShowPresenter.this.algoParams;
                        toygerPresenter.getClass();
                        if (map2 != null) {
                            RecordService.getInstance().recordEvent(2, "toygerConfigUpdate", "msg", JSONObject.toJSONString(map2));
                            toygerPresenter.n.putAll(map2);
                            toygerPresenter.l = false;
                        }
                        jSONObject.put(ToygerFaceAlgorithmConfig.ZFACE_EQUIPMENT_LIVENESS, (Object) jSONObject2);
                    }
                    ToygerPresenter toygerPresenter2 = ToygerPresenter.getInstance();
                    String jSONString = jSONObject.toJSONString();
                    ToygerFaceService toygerFaceService = toygerPresenter2.c;
                    if (toygerFaceService != null) {
                        try {
                            toygerFaceService.updateNativeState(102, jSONString);
                        } catch (Exception unused) {
                        }
                    }
                    RecordService.getInstance().recordEvent(2, "updateFaceCaptureRegion", "msg", jSONObject.toJSONString());
                } catch (Throwable th) {
                    RecordService.getInstance().recordEvent(3, "updateFaceCaptureRegionError", RecordConst.LOG_ERR_MSG, RecordService.getStackTraceString(th));
                }
            }
        });
        this.mBizFragment.onUILoadSuccess();
        initToyger();
    }

    public void retryFaceScan() {
        int i;
        this.actionEndTime = 0L;
        AndroidClientConfig androidClientConfig = ToygerConfig.getInstance().getAndroidClientConfig();
        if (androidClientConfig == null || androidClientConfig.getColl() == null || (i = androidClientConfig.getColl().time) <= 0) {
            i = 20;
        }
        this.mCountDown = CountdownUpdater.startCountDown(i, new AnonymousClass11(i));
    }

    public void sendErrorCode(String str) {
        sendErrorCode(str, null);
    }

    public boolean showErrorMsgBox(String str, IDTUICallBack.MessageBoxCallBack messageBoxCallBack) {
        if (ToygerConst.ZcodeConstants.ZCODE_NET_INIT_ERROR.equals(str) || ToygerConst.ZcodeConstants.ZCODE_NET_OVER_RATE_LIMIT.equals(str) || ToygerConst.ZcodeConstants.ZCODE_NET_UPLOAD_IMAGE_ERROR.equals(str) || ToygerConst.ZcodeConstants.ZCODE_NET_VERIFY_ERROR.equals(str) || ToygerConst.ZcodeConstants.ZCODE_NETWORK_TIMEOUT.equals(str) || ToygerConst.ZcodeConstants.ZCODE_NETWORK_ERROR.equals(str)) {
            showMessageBox(MultiLangUtils.getFaceLanguageValue(this.mActivity, "dialogNetworkFailedTitle", R.string.dtf_message_box_title_network), MultiLangUtils.getFaceLanguageValue(this.mActivity, "dialogNetworkFailedMsg", R.string.dtf_message_box_message_network), MultiLangUtils.getFaceLanguageValue(this.mActivity, "dialogNetworkFailedConfirm", R.string.dtf_message_box_btn_ok_tip), null, str, messageBoxCallBack);
            return true;
        }
        if (ToygerConst.ZcodeConstants.ZCODE_INIT_TOYGER_ERROR.equals(str) || ToygerConst.ZcodeConstants.ZCODE_LIVENESS_ERROR.equals(str) || ToygerConst.ZcodeConstants.ZCODE_MODEL_LOAD_ERROR.equals(str)) {
            showMessageBox(MultiLangUtils.getFaceLanguageValue(this.mActivity, "dialogSDKErrTitle", R.string.dtf_message_box_title_sys_error), MultiLangUtils.getFaceLanguageValue(this.mActivity, "dialogSDKErrMsg", R.string.dtf_message_box_message_sys_error), MultiLangUtils.getFaceLanguageValue(this.mActivity, "dialogSDKErrConfirm", R.string.dtf_message_box_btn_ok_tip), null, str, messageBoxCallBack);
            return true;
        }
        if (ToygerConst.ZcodeConstants.ZCODE_ERROR_CAMERA_OPEN_FAILED.equals(str) || ToygerConst.ZcodeConstants.ZCODE_ERROR_CAMERA_STREAM_ERROR.equals(str)) {
            showMessageBox(MultiLangUtils.getFaceLanguageValue(this.mActivity, "dialogCamOpenFailedTitle", R.string.dtf_message_box_title_camera_open_fail), MultiLangUtils.getFaceLanguageValue(this.mActivity, "dialogCamOpenFailedMsg", R.string.dtf_message_box_message_reopen), MultiLangUtils.getFaceLanguageValue(this.mActivity, "dialogCamOpenFailedConfirm", R.string.dtf_message_box_btn_ok_tip), null, str, messageBoxCallBack);
            return true;
        }
        if (!ToygerConst.ZcodeConstants.ZCODE_OS_VERSION_LOW.equals(str) && !ToygerConst.ZcodeConstants.ZCODE_UNSUPPORTED_CPU.equals(str) && !ToygerConst.ZcodeConstants.ZCODE_NO_FRANT_CAMERA.equals(str) && !ToygerConst.ZcodeConstants.ZCODE_ERROR_CAMERA_NO_DEVICE.equals(str)) {
            return false;
        }
        showMessageBox(MultiLangUtils.getFaceLanguageValue(this.mActivity, "dialogArchSysFailedTitle", R.string.dtf_message_box_title_not_support), MultiLangUtils.getFaceLanguageValue(this.mActivity, "dialogArchSysFailedMsg", R.string.dtf_message_box_message_not_support), MultiLangUtils.getFaceLanguageValue(this.mActivity, "dialogArchSysFailedConfirm", R.string.dtf_message_box_btn_ok_tip), null, str, messageBoxCallBack);
        return true;
    }

    public void showFaceTips(int i, int i2, Bundle bundle) {
        if (this.currentDetectAction != i2) {
            addFaceDetectInfos(i != 1);
        }
        this.currentDetectAction = i2;
        this.mBizFragment.onFaceTipsUpdateFace(getActionTitle(i, i2), getPromptTitle(i, bundle), bundle);
        updateUiShowAction(i, i2);
        if (!this.isAudioOpen || this.currentAudio == i) {
            return;
        }
        soundPlay(i);
    }

    public boolean showMessageBox(String str, String str2, String str3, String str4, String str5, final IDTUICallBack.MessageBoxCallBack messageBoxCallBack) {
        if (this.isAudioOpen) {
            w.b();
        }
        if (this.mBizFragment.hasShowMessageBox() || !this.mBizFragment.onMessageBoxShow(str, str2, str3, str4, str5, new IDTUICallBack.MessageBoxCallBack() { // from class: com.dtf.face.ui.toyger.FaceShowPresenter.9
            @Override // com.dtf.face.api.IDTUICallBack.MessageBoxCallBack
            public void onCancel() {
                FaceShowPresenter.this.pauseFaceScanProcess(false);
                IDTUICallBack.MessageBoxCallBack messageBoxCallBack2 = messageBoxCallBack;
                if (messageBoxCallBack2 != null) {
                    messageBoxCallBack2.onCancel();
                }
            }

            @Override // com.dtf.face.api.IDTUICallBack.MessageBoxCallBack
            public void onOK() {
                FaceShowPresenter.this.pauseFaceScanProcess(false);
                IDTUICallBack.MessageBoxCallBack messageBoxCallBack2 = messageBoxCallBack;
                if (messageBoxCallBack2 != null) {
                    messageBoxCallBack2.onOK();
                }
            }
        })) {
            return false;
        }
        pauseFaceScanProcess(true);
        return true;
    }

    public void startPhotinus() {
        initPhotinusView();
        this.mBizFragment.onPhotinusBegin();
    }

    public void startPreview() {
        CameraSurfaceView cameraSurfaceView;
        int i = this.pageStatus;
        showAvatar(i == 2 || i == -1, false);
        ToygerPresenter toygerPresenter = ToygerPresenter.getInstance();
        if (toygerPresenter != null && (cameraSurfaceView = this.mCameraSurfaceView) != null) {
            cameraSurfaceView.setVisibility(0);
            CameraConstants.CAMERA_MIN_WIDTH = 640;
            this.mCameraSurfaceView.init(this.mActivity, true, true, null);
            this.mCameraSurfaceView.setCameraCallback(toygerPresenter);
        }
        this.mBizFragment.onCameraPreviewBegin(0);
    }

    public void stopPreview() {
        CameraSurfaceView cameraSurfaceView = this.mCameraSurfaceView;
        if (cameraSurfaceView != null) {
            cameraSurfaceView.getCameraInterface(new ICamCallback<ICameraInterface>() { // from class: com.dtf.face.ui.toyger.FaceShowPresenter.18
                @Override // com.dtf.face.camera.ICamCallback
                public void onResult(ICameraInterface iCameraInterface) {
                    if (iCameraInterface != null) {
                        iCameraInterface.stopPreview();
                    }
                    FaceShowPresenter.this.mBizFragment.onCameraPreviewEnd();
                }
            });
        }
    }

    public void sendErrorCode(String str, String str2) {
        Message messageObtain = Message.obtain();
        messageObtain.what = ToygerConst.TOYGER_UI_MSG_ERROR_CODE;
        if (str2 != null) {
            str = str + CODE_SPLIT_SIGN + str2;
        }
        messageObtain.obj = str;
        this.uiControlHandler.sendMessage(messageObtain);
    }

    public void soundPlay(int i) {
        if (i == 1) {
            this.audioFileName = "dtf_integrity";
        } else if (i == 2) {
            this.audioFileName = "dtf_closer";
        } else if (i == 3) {
            this.audioFileName = "dtf_away";
        } else if (i == 5 || i == 6) {
            this.audioFileName = "dtf_angle";
        } else if (i == 8) {
            this.audioFileName = "dtf_light";
        } else if (i == 19) {
            this.audioFileName = "dtf_too_more_face";
        } else if (i == 11) {
            this.audioFileName = "dtf_blink";
        } else if (i == 12) {
            this.audioFileName = "dtf_stay";
        } else if (i == 14) {
            this.audioFileName = "dtf_left_yaw";
        } else if (i != 15) {
            return;
        } else {
            this.audioFileName = "dtf_right_yaw";
        }
        w.b();
        this.uiControlHandler.removeCallbacks(this.audioRunnable);
        this.uiControlHandler.postDelayed(this.audioRunnable, 16L);
        this.currentAudio = i;
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0055  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x005f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public String getPromptTitle(int i, Bundle bundle) {
        int i2;
        String str;
        int i3;
        String str2;
        if (i == 14) {
            i2 = R.string.dtf_left_yaw_guide;
            str = "leftYaw";
        } else if (i == 15) {
            i2 = R.string.dtf_right_yaw_guide;
            str = "rightYaw";
        } else {
            if (i != 100) {
                switch (i) {
                    case 1:
                        i2 = R.string.dtf_no_face;
                        str = "faceNotFound";
                        break;
                    case 2:
                        i2 = R.string.dtf_distance_too_far;
                        str = "faceTooFar";
                        break;
                    case 3:
                        i2 = R.string.dtf_distance_too_close;
                        str = "faceTooClose";
                        break;
                    case 4:
                        i2 = R.string.dtf_face_not_in_center;
                        str = "faceNotIn";
                        break;
                    case 5:
                    case 6:
                        i2 = R.string.dtf_bad_pitch;
                        str = "badPitch";
                        break;
                    case 7:
                        i2 = R.string.dtf_is_moving;
                        str = "faceIsMoving";
                        break;
                    case 8:
                        i2 = R.string.dtf_bad_brightness;
                        str = "faceBrightless";
                        break;
                    case 9:
                        i2 = R.string.dtf_bad_quality;
                        str = "faceBadQuality";
                        break;
                    case 10:
                        i2 = R.string.dtf_bad_eye_openness;
                        str = "eyesOnScreen";
                        break;
                    case 11:
                        i2 = R.string.dtf_blink_openness;
                        str = "blink";
                        break;
                    case 12:
                        i2 = R.string.dtf_stack_time;
                        str = "stackTime";
                        break;
                    default:
                        switch (i) {
                            case 18:
                                break;
                            case 19:
                                i2 = R.string.dtf_face_too_more;
                                str = "faceTooMore";
                                break;
                            case 20:
                                break;
                            case 21:
                            case 23:
                                i2 = R.string.dtf_has_occlusion;
                                str = "faceOcclusion";
                                break;
                            case 22:
                                i2 = R.string.dtf_has_hat;
                                str = "hasHat";
                                break;
                            default:
                                switch (i) {
                                    case 25:
                                        i2 = R.string.dtf_target_too_far;
                                        str = "targetTooFar";
                                        break;
                                    case 26:
                                        i2 = R.string.dtf_target_too_close;
                                        str = "targetTooClose";
                                        break;
                                    case 27:
                                        i2 = R.string.dtf_calibrate_too_far;
                                        str = "calibrateTooFar";
                                        break;
                                    case 28:
                                        i2 = R.string.dtf_calibrate_too_close;
                                        str = "calibrateTooClose";
                                        break;
                                    case 29:
                                        i2 = R.string.dtf_nearfar_collect;
                                        str = "nearFarCollect";
                                        break;
                                    case 30:
                                        i2 = R.string.dtf_face_not_in_position;
                                        str = "faceNotInPosition";
                                        break;
                                    default:
                                        str2 = "";
                                        i3 = -1;
                                        break;
                                }
                        }
                }
                return MultiLangUtils.getFaceLanguageValue(this.mActivity, str2, i3);
            }
            i2 = R.string.dtf_topText_do_photinus;
            str = "doPhotinus";
        }
        String str3 = str;
        i3 = i2;
        str2 = str3;
        return MultiLangUtils.getFaceLanguageValue(this.mActivity, str2, i3);
    }
}
