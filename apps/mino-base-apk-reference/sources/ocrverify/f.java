package ocrverify;

import com.dtf.face.ToygerConst;
import com.dtf.face.api.IDTUICallBack;
import com.dtf.face.log.RecordService;
import com.dtf.face.ocr.api.IOCRCallback;

/* loaded from: classes3.dex */
public class f implements IDTUICallBack.MessageBoxCallBack {
    public final /* synthetic */ String a;
    public final /* synthetic */ String b;
    public final /* synthetic */ c c;

    public f(c cVar, String str, String str2) {
        this.c = cVar;
        this.a = str;
        this.b = str2;
    }

    @Override // com.dtf.face.api.IDTUICallBack.MessageBoxCallBack
    public void onCancel() {
        RecordService.getInstance().recordEvent(2, "ocrNetError", "status", "user cancel on net error");
        c cVar = this.c;
        String str = this.b;
        String str2 = ToygerConst.ZcodeConstants.ZCODE_NET_OVER_RATE_LIMIT;
        if (!ToygerConst.ZcodeConstants.ZCODE_NET_OVER_RATE_LIMIT.equals(str)) {
            str2 = ToygerConst.ZcodeConstants.ZCODE_OCR_NET_ERROR;
        }
        cVar.a(str2);
    }

    @Override // com.dtf.face.api.IDTUICallBack.MessageBoxCallBack
    public void onOK() {
        c cVar = this.c;
        IOCRCallback iOCRCallback = cVar.l;
        if (iOCRCallback != null) {
            iOCRCallback.startOCRIdentify(cVar.e, this.a);
        }
    }
}
