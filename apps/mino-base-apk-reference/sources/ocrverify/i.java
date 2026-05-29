package ocrverify;

import com.dtf.face.ToygerConst;
import com.dtf.face.api.IDTUICallBack;
import com.dtf.face.ocr.ui.OCRActivity;

/* loaded from: classes3.dex */
public class i implements IDTUICallBack.MessageBoxCallBack {
    public final /* synthetic */ c a;

    public i(c cVar) {
        this.a = cVar;
    }

    @Override // com.dtf.face.api.IDTUICallBack.MessageBoxCallBack
    public void onCancel() {
        this.a.a(ToygerConst.ZcodeConstants.ZCODE_NO_CAMERA_PERMISSION);
    }

    @Override // com.dtf.face.api.IDTUICallBack.MessageBoxCallBack
    public void onOK() {
        OCRActivity oCRActivity = this.a.a;
        if (oCRActivity != null) {
            oCRActivity.fromSettings = true;
            oCRActivity.gotoAPPSettings();
        }
    }
}
