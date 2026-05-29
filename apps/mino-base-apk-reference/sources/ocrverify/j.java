package ocrverify;

import com.dtf.face.api.IDTUICallBack;
import com.dtf.face.ocr.ui.overlay.OcrCommonOverlay;
import com.dtf.face.ui.overlay.CommAlertOverlay;

/* loaded from: classes3.dex */
public class j implements CommAlertOverlay.CommAlertOverlayListener {
    public final /* synthetic */ IDTUICallBack.MessageBoxCallBack a;

    public j(OcrCommonOverlay ocrCommonOverlay, IDTUICallBack.MessageBoxCallBack messageBoxCallBack) {
        this.a = messageBoxCallBack;
    }

    @Override // com.dtf.face.ui.overlay.CommAlertOverlay.CommAlertOverlayListener
    public void onCancel() {
        IDTUICallBack.MessageBoxCallBack messageBoxCallBack = this.a;
        if (messageBoxCallBack != null) {
            messageBoxCallBack.onCancel();
        }
    }

    @Override // com.dtf.face.ui.overlay.CommAlertOverlay.CommAlertOverlayListener
    public void onConfirm() {
        IDTUICallBack.MessageBoxCallBack messageBoxCallBack = this.a;
        if (messageBoxCallBack != null) {
            messageBoxCallBack.onOK();
        }
    }
}
