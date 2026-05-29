package com.dtf.face.entity;

import android.app.Activity;
import com.dtf.face.ToygerConfig;
import com.dtf.face.ToygerPresenter;
import com.dtf.face.WorkState;
import com.dtf.face.api.IDTUIListener;
import com.dtf.face.config.OSSConfig;
import com.dtf.face.network.model.OCRInfo;
import com.dtf.face.ui.ToygerLandActivity;
import com.dtf.face.ui.ToygerPortActivity;
import com.dtf.face.verify.IOcrResultCallback;

/* loaded from: classes.dex */
public class OCRResultCallBack implements IOcrResultCallback {
    @Override // com.dtf.face.verify.IOcrResultCallback
    public Class<? extends Activity> getFaceVerifyClazz() {
        return ToygerConfig.getInstance().isLand() ? ToygerLandActivity.class : ToygerPortActivity.class;
    }

    @Override // com.dtf.face.verify.IOcrResultCallback
    public OSSConfig getOSSConfig() {
        return ToygerConfig.getInstance().getAliyunOssConfig();
    }

    @Override // com.dtf.face.verify.IOcrResultCallback
    public IDTUIListener getUiCustomListener() {
        return ToygerConfig.getInstance().getUiCustomListener();
    }

    @Override // com.dtf.face.verify.IOcrResultCallback
    public void init() {
        ToygerPresenter.getInstance().setWorkState(WorkState.INIT);
    }

    @Override // com.dtf.face.verify.IOcrResultCallback
    public boolean needUseOss() {
        return ToygerConfig.getInstance().isForceUseOss();
    }

    @Override // com.dtf.face.verify.IOcrResultCallback
    public void sendResAndExit(String str) {
        ToygerPresenter.getInstance().a(str, "");
    }

    @Override // com.dtf.face.verify.IOcrResultCallback
    public void updateBackBitmap(byte[] bArr) {
        ToygerPresenter.getInstance().f.n = bArr;
    }

    @Override // com.dtf.face.verify.IOcrResultCallback
    public void updateFrontBitmap(byte[] bArr) {
        ToygerPresenter.getInstance().f.m = bArr;
    }

    @Override // com.dtf.face.verify.IOcrResultCallback
    public void updateOcrInfo(String str, String str2) {
        OCRInfo oCRInfo = new OCRInfo();
        oCRInfo.name = str;
        oCRInfo.num = str2;
        ToygerPresenter.getInstance().f.o = oCRInfo;
    }
}
