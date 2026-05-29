package ocrverify;

import android.content.Intent;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import androidx.media3.exoplayer.ExoPlayer;
import com.dtf.face.ToygerConfig;
import com.dtf.face.ToygerConst;
import com.dtf.face.api.IDTResponseCode;
import com.dtf.face.camera.utils.DisplayUtil;
import com.dtf.face.config.OSSConfig;
import com.dtf.face.log.RecordConst;
import com.dtf.face.log.RecordService;
import com.dtf.face.network.APICallback;
import com.dtf.face.network.model.OCRInfo;
import com.dtf.face.network.upload.FileUploadManager;
import com.dtf.face.ocr.ITakePhotoPresenter;
import com.dtf.face.ocr.OCRConst;
import com.dtf.face.ocr.R;
import com.dtf.face.ocr.api.IDTOCRContentFragment;
import com.dtf.face.ocr.api.IOCRCallback;
import com.dtf.face.ocr.entify.ErrorModel;
import com.dtf.face.ocr.ui.OCRActivity;
import com.dtf.face.ocr.verify.DTFOcrFacade;
import com.dtf.face.utils.MiscUtil;
import com.dtf.face.utils.MultiLangUtils;
import com.dtf.face.verify.IOcrResultCallback;
import io.rong.push.common.PushConst;

/* loaded from: classes3.dex */
public class c {
    public OCRActivity a;
    public IDTOCRContentFragment b;
    public ITakePhotoPresenter c;
    public byte[] d = null;
    public Bitmap e = null;
    public int f = 10;
    public boolean g = false;
    public boolean h = false;
    public OCRConst.OCRStage i = OCRConst.OCRStage.DTFOCRVerifyFront;
    public long j = System.currentTimeMillis();
    public Handler k = new Handler(new a());
    public final IOCRCallback l = new b();

    public class a implements Handler.Callback {
        public a() {
        }

        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            if (1006 == message.what) {
                c cVar = c.this;
                cVar.d = null;
                Bitmap bitmap = cVar.e;
                if (bitmap != null && !bitmap.isRecycled()) {
                    c.this.e.recycle();
                }
                c cVar2 = c.this;
                cVar2.e = null;
                String str = (String) message.obj;
                IDTOCRContentFragment iDTOCRContentFragment = cVar2.b;
                if (iDTOCRContentFragment != null) {
                    iDTOCRContentFragment.onVerifyEnd();
                }
                OCRActivity oCRActivity = cVar2.a;
                if (oCRActivity != null) {
                    oCRActivity.finish();
                }
                IOcrResultCallback iOcrResultCallback = DTFOcrFacade.ocrListener;
                if (iOcrResultCallback != null) {
                    iOcrResultCallback.sendResAndExit(str);
                }
                RecordService.getInstance().recordEvent(4, "onErrorCode", RecordConst.LOG_ERR_CODE, str, "nextAction", " DTFOcrFacade release()");
                DTFOcrFacade.release();
            }
            return false;
        }
    }

    public class b implements IOCRCallback {
        public b() {
        }

        @Override // com.dtf.face.ocr.api.IOCRCallback
        public boolean checkPermission() {
            OCRActivity oCRActivity = c.this.a;
            if (oCRActivity != null) {
                return oCRActivity.checkAndRequestPermissions();
            }
            return true;
        }

        @Override // com.dtf.face.ocr.api.IOCRCallback
        public void choosePhoto() {
            OCRActivity oCRActivity = c.this.a;
            if (oCRActivity != null) {
                oCRActivity.choosePhoto();
            }
        }

        @Override // com.dtf.face.ocr.api.IOCRCallback
        public OCRConst.OCRStage getCurrentStage() {
            return c.this.i;
        }

        @Override // com.dtf.face.ocr.api.IOCRCallback
        public ITakePhotoPresenter getOCRTakePhotoPresenter() {
            return c.this.c;
        }

        @Override // com.dtf.face.ocr.api.IOCRCallback
        public OCRConst.OCRStage nextStage(ErrorModel errorModel) {
            if (OCRConst.OCRStage.DTFOCRVerifyFront.equals(c.this.i)) {
                if (!c.this.g) {
                    errorModel.errCode.equals(OCRConst.FRONT_NOT_COMPLETED);
                    return c.this.i;
                }
                ToygerConfig.getInstance().setFlowCode("ocrBack");
                c.this.i = OCRConst.OCRStage.DTFOCRVerifyBack;
            } else if (OCRConst.OCRStage.DTFOCRVerifyBack.equals(c.this.i)) {
                c cVar = c.this;
                if (!cVar.h) {
                    errorModel.errCode = OCRConst.BACK_NOT_COMPLETED;
                    return cVar.i;
                }
                cVar.i = OCRConst.OCRStage.DTFOCRVerifyTransition;
                OCRActivity oCRActivity = cVar.a;
                if (oCRActivity != null && oCRActivity.checkAndRequestPermissions()) {
                    c.this.c();
                }
            }
            return c.this.i;
        }

        @Override // com.dtf.face.ocr.api.IOCRCallback
        public void onError(String str) {
            RecordService.getInstance().recordEvent(4, "iOCRCallback", "errorCode", str);
            c.this.a(str);
        }

        @Override // com.dtf.face.ocr.api.IOCRCallback
        public void onExit() {
            RecordService recordService = RecordService.getInstance();
            String[] strArr = new String[2];
            strArr[0] = "loc";
            strArr[1] = OCRConst.OCRStage.DTFOCRVerifyFront.equals(c.this.i) ? "ocrFront" : "ocrBack";
            recordService.recordEvent(4, "userBack", strArr);
            c.this.a(ToygerConst.ZcodeConstants.ZCODE_USER_BACK);
        }

        @Override // com.dtf.face.ocr.api.IOCRCallback
        public void onTakePhotoCloseClick() {
            c.this.b.finishTakePhotoPage();
        }

        @Override // com.dtf.face.ocr.api.IOCRCallback
        public void startOCRIdentify(Bitmap bitmap, String str) {
            byte[] bArrBitmap2Bytes = MiscUtil.bitmap2Bytes(c.this.e);
            c cVar = c.this;
            cVar.getClass();
            cVar.d = MiscUtil.compressBitmap(bArrBitmap2Bytes, 1572864.0d);
            cVar.a(true);
            ToygerConfig.getInstance().setFlowCode(cVar.a() ? "ocrFrontUpload" : "ocrBackUpload");
            if (!cVar.b()) {
                cVar.a(false, cVar.a(), str);
                return;
            }
            IOcrResultCallback iOcrResultCallback = DTFOcrFacade.ocrListener;
            OSSConfig oSSConfig = iOcrResultCallback != null ? iOcrResultCallback.getOSSConfig() : null;
            if (oSSConfig == null) {
                RecordService.getInstance().recordEvent(4, "ocrIdentityError", "type", "oss invalid");
                cVar.a(ToygerConst.ZcodeConstants.ZCODE_SYSTEM_EXC);
            }
            FileUploadManager.getInstance().init();
            if (cVar.a()) {
                FileUploadManager.getInstance().addUploadFile(3, oSSConfig.BucketName, MiscUtil.genOssFileName(oSSConfig.FileNamePrefix, "ocridface", "jpeg"), cVar.d, ToygerConfig.getInstance().getAliyunOssConfig(), false);
            } else {
                FileUploadManager.getInstance().addUploadFile(4, oSSConfig.BucketName, MiscUtil.genOssFileName(oSSConfig.FileNamePrefix, "ocridnationalemblem", "jpeg"), cVar.d, ToygerConfig.getInstance().getAliyunOssConfig(), false);
            }
            FileUploadManager.getInstance().startUploadFiles(new ocrverify.d(cVar, str));
        }

        @Override // com.dtf.face.ocr.api.IOCRCallback
        public String updateOcrInfo(OCRInfo oCRInfo) {
            String str = oCRInfo.certNo;
            int iIsIdCardNoValid = MiscUtil.isIdCardNoValid(str);
            if (iIsIdCardNoValid == 1) {
                return OCRConst.OCR_CERT_NO_EMPTY;
            }
            if (iIsIdCardNoValid == 2) {
                return OCRConst.OCR_CERT_NO_INVALID;
            }
            String str2 = oCRInfo.certName;
            int iIsIdCardNameValid = MiscUtil.isIdCardNameValid(str2);
            if (iIsIdCardNameValid == 1) {
                return OCRConst.OCR_CERT_NAME_EMPTY;
            }
            if (iIsIdCardNameValid == 2) {
                return OCRConst.OCR_CERT_NAME_INVALID;
            }
            IOcrResultCallback iOcrResultCallback = DTFOcrFacade.ocrListener;
            if (iOcrResultCallback != null) {
                iOcrResultCallback.updateOcrInfo(str2, str);
            }
            c.this.g = true;
            return OCRConst.OCR_INFO_VALID;
        }
    }

    /* renamed from: ocrverify.c$c, reason: collision with other inner class name */
    public class RunnableC0127c implements Runnable {
        public RunnableC0127c() {
        }

        /* JADX WARN: Removed duplicated region for block: B:13:0x0029  */
        /* JADX WARN: Removed duplicated region for block: B:14:0x0031  */
        /* JADX WARN: Removed duplicated region for block: B:17:0x003c  */
        /* JADX WARN: Removed duplicated region for block: B:18:0x0059  */
        @Override // java.lang.Runnable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public void run() {
            Bundle extras;
            boolean zEquals;
            IOcrResultCallback iOcrResultCallback;
            c cVar = c.this;
            OCRActivity oCRActivity = cVar.a;
            if (oCRActivity == null) {
                return;
            }
            Intent intent = oCRActivity.getIntent();
            if (intent != null) {
                extras = intent.getExtras();
                if (extras != null) {
                    zEquals = "ext_params_val_screen_land".equals(extras.getString("ext_params_key_screen_orientation"));
                }
                if (DisplayUtil.isExpandedExceptionDevices()) {
                    ToygerConfig.getInstance().setLand(zEquals);
                } else {
                    ToygerConfig.getInstance().setLand(true);
                }
                iOcrResultCallback = DTFOcrFacade.ocrListener;
                if (iOcrResultCallback != null) {
                    RecordService.getInstance().recordEvent(4, "ocrError", "listenerIsNull", Boolean.toString(true));
                    cVar.a("Z7001");
                    return;
                }
                Intent intent2 = new Intent(cVar.a, iOcrResultCallback.getFaceVerifyClazz());
                if (extras != null) {
                    intent2.putExtras(extras);
                }
                cVar.a.startActivity(intent2);
                ToygerConfig.getInstance().setFlowCode("faceStart");
                cVar.a.finish();
                DTFOcrFacade.release();
                return;
            }
            extras = null;
            zEquals = false;
            if (DisplayUtil.isExpandedExceptionDevices()) {
            }
            iOcrResultCallback = DTFOcrFacade.ocrListener;
            if (iOcrResultCallback != null) {
            }
        }
    }

    public class d implements APICallback<OCRInfo> {
        public final /* synthetic */ boolean a;
        public final /* synthetic */ String b;
        public final /* synthetic */ long c;

        public class a implements Runnable {
            public final /* synthetic */ String a;

            public a(String str) {
                this.a = str;
            }

            @Override // java.lang.Runnable
            public void run() {
                d dVar = d.this;
                c cVar = c.this;
                String str = cVar.f <= 0 ? ToygerConst.ZcodeConstants.ZCODE_OCR_IDENTITY_MAX_COUNT : ToygerConst.ZcodeConstants.ZCODE_OCR_IDENTIFY_ERROR;
                String str2 = dVar.b;
                ErrorModel errorModel = new ErrorModel(str);
                cVar.a(false);
                if (ToygerConst.ZcodeConstants.ZCODE_OCR_IDENTITY_MAX_COUNT.equals(str)) {
                    errorModel.title = MultiLangUtils.getDocLanguageValue(ToygerConfig.getInstance().getContext(), R.string.dtf_ocr_identity_too_many_try, "dialogTooManyRetriesTitle");
                    errorModel.message = MultiLangUtils.getDocLanguageValue(ToygerConfig.getInstance().getContext(), R.string.dtf_ocr_exit_and_retry, "dialogTooManyRetriesMsg");
                    errorModel.passTip = MultiLangUtils.getDocLanguageValue(ToygerConfig.getInstance().getContext(), R.string.dtf_message_box_btn_retry_exit, "dialogTooManyRetriesConfirm");
                    errorModel.messageBoxCallBack = new g(cVar, str);
                } else {
                    cVar.f--;
                    cVar.k.post(new h(cVar, errorModel, str2));
                }
                IDTOCRContentFragment iDTOCRContentFragment = cVar.b;
                if (iDTOCRContentFragment != null) {
                    errorModel.source = str2;
                    iDTOCRContentFragment.onIdentityResult(null, errorModel);
                }
                RecordService recordService = RecordService.getInstance();
                d dVar2 = d.this;
                recordService.recordEvent(2, "zimOCRIdentify", "status", "server error", "content", this.a, PushConst.RESULT_CODE, str, "leftCount", String.valueOf(c.this.f), "source", dVar2.b, "isFront", String.valueOf(dVar2.a), "cost", String.valueOf(System.currentTimeMillis() - d.this.c));
            }
        }

        public class b implements Runnable {
            public final /* synthetic */ String a;
            public final /* synthetic */ String b;

            public b(String str, String str2) {
                this.a = str;
                this.b = str2;
            }

            @Override // java.lang.Runnable
            public void run() {
                String str = ToygerConst.ZcodeConstants.ZCODE_NET_OVER_RATE_LIMIT.equals(this.a) ? this.a : ToygerConst.ZcodeConstants.ZCODE_OCR_NET_ERROR;
                d dVar = d.this;
                c cVar = c.this;
                String str2 = dVar.b;
                cVar.a(false);
                IDTOCRContentFragment iDTOCRContentFragment = cVar.b;
                if (iDTOCRContentFragment != null) {
                    iDTOCRContentFragment.onMessageBoxShow(MultiLangUtils.getDocLanguageValue(ToygerConfig.getInstance().getContext(), R.string.dtf_ocr_idcard_identity_timeout, "dialogNetworkTimeOutTitle"), MultiLangUtils.getDocLanguageValue(ToygerConfig.getInstance().getContext(), R.string.dtf_ocr_idcard_identity_timeout_tips, "dialogNetworkTimeOutMsg"), MultiLangUtils.getDocLanguageValue(ToygerConfig.getInstance().getContext(), R.string.dtf_ocr_idcard_re_identity, "dialogNetworkTimeOutConfirm"), MultiLangUtils.getDocLanguageValue(ToygerConfig.getInstance().getContext(), R.string.dtf_message_box_btn_exit, "dialogNetworkTimeOutCancel"), str, new f(cVar, str2, str));
                }
                RecordService recordService = RecordService.getInstance();
                d dVar2 = d.this;
                recordService.recordEvent(2, "zimOCRIdentify", "status", "network error", PushConst.RESULT_CODE, str, "content", this.b, "source", dVar2.b, "isFront", String.valueOf(dVar2.a), "cost", String.valueOf(System.currentTimeMillis() - d.this.c));
            }
        }

        public d(boolean z, String str, long j) {
            this.a = z;
            this.b = str;
            this.c = j;
        }

        @Override // com.dtf.face.network.APICallback
        public void onError(String str, String str2, String str3) {
            if (c.this.a()) {
                c.this.g = false;
            } else {
                c.this.h = false;
            }
            if (!"SERVER".equals(str3)) {
                c.this.k.post(new b(str, str2));
            } else if (!IDTResponseCode.ZIM_RESPONSE_CLIENT_TIME_INVALID.equals(str)) {
                c.this.k.post(new a(str2));
            } else {
                RecordService.getInstance().recordEvent(2, "zimOCRIdentify", "status", "server error", "retCodeSub", str, "source", this.b, "isFront", String.valueOf(this.a), "cost", String.valueOf(System.currentTimeMillis() - this.c));
                c.this.a(IDTResponseCode.ZIM_RESPONSE_CLIENT_TIME_INVALID);
            }
        }

        @Override // com.dtf.face.network.APICallback
        public void onSuccess(OCRInfo oCRInfo) {
            c.this.k.post(new e(this, oCRInfo));
        }
    }

    public void a(String str) {
        Message messageObtain = Message.obtain();
        messageObtain.what = 1006;
        messageObtain.obj = str;
        this.k.sendMessage(messageObtain);
    }

    public final void a(boolean z) {
        IDTOCRContentFragment iDTOCRContentFragment = this.b;
        if (iDTOCRContentFragment != null) {
            if (z) {
                iDTOCRContentFragment.showLoading();
            } else {
                iDTOCRContentFragment.hideLoading();
            }
        }
    }

    public final void a(boolean z, boolean z2, String str) {
        String strBase64Encode;
        String zimId;
        String uploadFileName;
        byte[] bArr;
        d dVar = new d(z2, str, System.currentTimeMillis());
        if (b()) {
            uploadFileName = FileUploadManager.getInstance().getUploadFileName(z2 ? 3 : 4);
            strBase64Encode = (!z || (bArr = this.d) == null) ? null : MiscUtil.base64Encode(bArr);
            zimId = ToygerConfig.getInstance().getZimId();
        } else {
            strBase64Encode = MiscUtil.base64Encode(this.d);
            zimId = ToygerConfig.getInstance().getZimId();
            uploadFileName = strBase64Encode;
        }
        ocrverify.b.a(zimId, uploadFileName, z2, strBase64Encode, str, dVar);
    }

    public boolean a() {
        return OCRConst.OCRStage.DTFOCRVerifyFront == this.i;
    }

    public boolean b() {
        IOcrResultCallback iOcrResultCallback = DTFOcrFacade.ocrListener;
        if (iOcrResultCallback != null) {
            return iOcrResultCallback.needUseOss();
        }
        return false;
    }

    public void c() {
        if (this.i.equals(OCRConst.OCRStage.DTFOCRVerifyTransition)) {
            this.k.postDelayed(new RunnableC0127c(), ExoPlayer.DEFAULT_DETACH_SURFACE_TIMEOUT_MS);
        }
    }
}
