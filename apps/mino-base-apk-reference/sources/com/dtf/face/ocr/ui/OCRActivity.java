package com.dtf.face.ocr.ui;

import android.app.Fragment;
import android.app.FragmentManager;
import android.app.FragmentTransaction;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.RectF;
import android.net.Uri;
import android.os.Bundle;
import android.os.ParcelFileDescriptor;
import android.provider.MediaStore;
import android.text.TextUtils;
import com.dtf.face.ToygerConfig;
import com.dtf.face.ToygerConst;
import com.dtf.face.camera.utils.DisplayUtil;
import com.dtf.face.log.RecordConst;
import com.dtf.face.log.RecordService;
import com.dtf.face.ocr.OCRConst;
import com.dtf.face.ocr.OCRCustomConfigUtil;
import com.dtf.face.ocr.R;
import com.dtf.face.ocr.api.IDTOCRContentFragment;
import com.dtf.face.ocr.ui.Fragment.OCRContentFragment;
import com.dtf.face.ocr.ui.Fragment.OCRTakePhotoPresenter;
import com.dtf.face.ocr.verify.DTFOcrFacade;
import com.dtf.face.ui.FaceBaseActivity;
import com.dtf.face.utils.MiscUtil;
import com.dtf.face.utils.MultiLangUtils;
import com.dtf.face.verify.IOcrResultCallback;
import java.io.IOException;
import java.util.List;
import ocrverify.c;
import ocrverify.i;

/* loaded from: classes.dex */
public class OCRActivity extends FaceBaseActivity {
    public static final int CHOOSE_REQUEST = 188;
    private Fragment ocrContentFragment;
    private final c ocrPresenter = new c();
    public boolean fromSettings = false;

    public void choosePhoto() {
        startActivityForResult(new Intent("android.intent.action.PICK", MediaStore.Images.Media.EXTERNAL_CONTENT_URI), 188);
    }

    public void fixStatusBar(boolean z, boolean z2) {
        this.isActivityLight = z;
        this.hasKeyboard = z2;
        DisplayUtil.fixStatusBar(getWindow(), ToygerConfig.getInstance().isEnableImmersive(), z, z2, this.needTransparentBar);
    }

    public Fragment getOCRContentFragment() throws IllegalAccessException, InstantiationException {
        int i = R.id.fl_ocr_content_container;
        Class<? extends Fragment> ocrContentFragment = OCRCustomConfigUtil.getInstance().getOcrContentFragment();
        Fragment fragmentFindFragmentByTag = null;
        if (ocrContentFragment != null && !Fragment.class.isAssignableFrom(ocrContentFragment)) {
            ocrContentFragment = null;
        }
        if (ocrContentFragment == null) {
            ocrContentFragment = OCRContentFragment.class;
        }
        try {
            String str = getClass().getSimpleName() + ":" + i + ":" + ocrContentFragment;
            FragmentManager fragmentManager = getFragmentManager();
            FragmentTransaction fragmentTransactionBeginTransaction = fragmentManager.beginTransaction();
            fragmentFindFragmentByTag = fragmentManager.findFragmentByTag(str);
            if (fragmentFindFragmentByTag != null) {
                fragmentTransactionBeginTransaction.attach(fragmentFindFragmentByTag);
            } else {
                Fragment fragmentNewInstance = ocrContentFragment.newInstance();
                try {
                    if (fragmentNewInstance instanceof IDTOCRContentFragment) {
                        fragmentTransactionBeginTransaction.replace(i, fragmentNewInstance, str);
                    } else {
                        RecordService.getInstance().recordEvent(4, "invalidOCRContentFragment", RecordConst.LOG_ERR_MSG, fragmentNewInstance.getClass().getName());
                        invalidFragmentExit();
                    }
                    fragmentFindFragmentByTag = fragmentNewInstance;
                } catch (Exception e) {
                    e = e;
                    fragmentFindFragmentByTag = fragmentNewInstance;
                    RecordService.getInstance().recordEvent(2, "OCRContentFragmentInit", "msg", RecordService.getStackTraceString(e));
                    return fragmentFindFragmentByTag;
                }
            }
            fragmentTransactionBeginTransaction.commitAllowingStateLoss();
        } catch (Exception e2) {
            e = e2;
        }
        return fragmentFindFragmentByTag;
    }

    public void invalidFragmentExit() {
        this.ocrPresenter.a("Z7001");
    }

    @Override // android.app.Activity
    public void onActivityResult(int i, int i2, Intent intent) throws IOException {
        Uri data;
        if (i == 188 && i2 == -1 && (data = intent.getData()) != null) {
            try {
                ParcelFileDescriptor parcelFileDescriptorOpenFileDescriptor = getContentResolver().openFileDescriptor(data, "r");
                Bitmap bitmapDecodeFileDescriptor = BitmapFactory.decodeFileDescriptor(parcelFileDescriptorOpenFileDescriptor.getFileDescriptor());
                parcelFileDescriptorOpenFileDescriptor.close();
                onPhotoTakeCompleted(bitmapDecodeFileDescriptor, null, OCRConst.SOURCE_PHOTO);
            } catch (Exception e) {
                RecordService.getInstance().recordException(e);
            }
        }
    }

    @Override // android.app.Activity
    public void onBackPressed() {
        IDTOCRContentFragment iDTOCRContentFragment = this.ocrPresenter.b;
        if (iDTOCRContentFragment != null) {
            iDTOCRContentFragment.onBackPressed();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.dtf.face.ui.FaceBaseActivity, android.app.Activity
    public void onCreate(Bundle bundle) throws IllegalAccessException, InstantiationException {
        this.hasKeyboard = true;
        super.onCreate(bundle);
        setContentView(R.layout.dtf_activity_ocr);
        c cVar = this.ocrPresenter;
        cVar.a = this;
        cVar.c = new OCRTakePhotoPresenter();
        IOcrResultCallback iOcrResultCallback = DTFOcrFacade.ocrListener;
        if (iOcrResultCallback != null) {
            iOcrResultCallback.init();
        }
        ToygerConfig.getInstance().setFlowCode("ocrFront");
        IDTOCRContentFragment iDTOCRContentFragment = cVar.b;
        if (iDTOCRContentFragment != null) {
            iDTOCRContentFragment.onVerifyBegin();
        }
        Fragment oCRContentFragment = getOCRContentFragment();
        if (oCRContentFragment == 0 || !(oCRContentFragment instanceof IDTOCRContentFragment)) {
            return;
        }
        IDTOCRContentFragment iDTOCRContentFragment2 = (IDTOCRContentFragment) oCRContentFragment;
        if (this.ocrContentFragment == null) {
            this.ocrContentFragment = oCRContentFragment;
        }
        c cVar2 = this.ocrPresenter;
        cVar2.b = iDTOCRContentFragment2;
        iDTOCRContentFragment2.setOCRCallback(cVar2.l);
    }

    @Override // com.dtf.face.ui.FaceBaseActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        c cVar = this.ocrPresenter;
        cVar.k.removeCallbacks(null);
        cVar.k.removeMessages(0);
        cVar.d = null;
        RecordService.getInstance().recordEvent(2, "destroyOCRActivity", "cost", String.valueOf(Long.toString(System.currentTimeMillis() - cVar.j)));
        OCRCustomConfigUtil.getInstance().release();
    }

    public void onPhotoTakeCompleted(Bitmap bitmap, RectF rectF, String str) {
        c cVar = this.ocrPresenter;
        if (cVar.b != null) {
            if (OCRConst.SOURCE_CAMERA.equals(str)) {
                cVar.e = MiscUtil.cropBitmap(cVar.c.getBitmapTaken(), rectF);
            } else if (OCRConst.SOURCE_PHOTO.equals(str)) {
                cVar.e = bitmap;
            } else {
                RecordService recordService = RecordService.getInstance();
                String[] strArr = new String[2];
                strArr[0] = "source";
                strArr[1] = TextUtils.isEmpty(str) ? "NULL" : str;
                recordService.recordEvent(4, "ocrSourceError", strArr);
            }
            cVar.b.onPhotoTakenCompleted(bitmap, rectF, str);
        }
    }

    @Override // com.dtf.face.ui.FaceBaseActivity
    public void onRequestPermissionsEnd(List<String> list) {
        super.onRequestPermissionsEnd(list);
        c cVar = this.ocrPresenter;
        cVar.getClass();
        if (list == null || list.size() <= 0) {
            if (OCRConst.OCRStage.DTFOCRVerifyTransition.equals(cVar.i)) {
                cVar.c();
                return;
            }
            IDTOCRContentFragment iDTOCRContentFragment = cVar.b;
            if (iDTOCRContentFragment != null) {
                iDTOCRContentFragment.onPermissionGranted();
                return;
            }
            return;
        }
        RecordService.getInstance().recordEvent(2, "ocrError", "status", "No permission");
        if (cVar.b != null) {
            String docLanguageValue = MultiLangUtils.getDocLanguageValue(ToygerConfig.getInstance().getContext(), R.string.dtf_ocr_camera_permission_warm_tip, "dialogNoPermissionTitle");
            String docLanguageValue2 = MultiLangUtils.getDocLanguageValue(ToygerConfig.getInstance().getContext(), R.string.dtf_camera_permission_open_hint, "dialogNoPermissionMsg");
            String docLanguageValue3 = MultiLangUtils.getDocLanguageValue(ToygerConfig.getInstance().getContext(), R.string.dtf_permission_setting_refuse, "dialogNoPermissionCancel");
            cVar.b.onMessageBoxShow(docLanguageValue, docLanguageValue2, MultiLangUtils.getDocLanguageValue(ToygerConfig.getInstance().getContext(), R.string.dtf_permission_setting, "dialogNoPermissionToSet"), docLanguageValue3, ToygerConst.ZcodeConstants.ZCODE_NO_CAMERA_PERMISSION, new i(cVar));
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public void onWindowFocusChanged(boolean z) {
        super.onWindowFocusChanged(z);
        if (this.fromSettings && z) {
            if (checkAndRequestPermissions()) {
                this.ocrPresenter.c();
            }
            this.fromSettings = false;
        }
    }
}
