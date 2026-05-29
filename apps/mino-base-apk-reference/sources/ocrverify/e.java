package ocrverify;

import com.dtf.face.log.RecordService;
import com.dtf.face.network.model.OCRInfo;
import com.dtf.face.ocr.OCRConst;
import com.dtf.face.ocr.entify.ErrorModel;
import com.dtf.face.ocr.verify.DTFOcrFacade;
import com.dtf.face.verify.IOcrResultCallback;
import io.rong.imlib.DataBuriedHelper;
import ocrverify.c;

/* loaded from: classes3.dex */
public class e implements Runnable {
    public final /* synthetic */ OCRInfo a;
    public final /* synthetic */ c.d b;

    public e(c.d dVar, OCRInfo oCRInfo) {
        this.b = dVar;
        this.a = oCRInfo;
    }

    @Override // java.lang.Runnable
    public void run() {
        IOcrResultCallback iOcrResultCallback;
        OCRInfo oCRInfo = this.a;
        c.d dVar = this.b;
        oCRInfo.isFront = dVar.a;
        c cVar = c.this;
        cVar.a(false);
        boolean z = oCRInfo != null ? oCRInfo.isFront : true;
        if (z) {
            IOcrResultCallback iOcrResultCallback2 = DTFOcrFacade.ocrListener;
            if (iOcrResultCallback2 != null) {
                iOcrResultCallback2.updateOcrInfo(oCRInfo.name, oCRInfo.num);
            }
        } else {
            cVar.h = true;
        }
        if (!cVar.b() && (iOcrResultCallback = DTFOcrFacade.ocrListener) != null) {
            if (z) {
                iOcrResultCallback.updateFrontBitmap(cVar.d);
            } else {
                iOcrResultCallback.updateBackBitmap(cVar.d);
            }
        }
        if (cVar.b != null) {
            cVar.b.onIdentityResult(oCRInfo, new ErrorModel(OCRConst.RECOGNIZED_SUCCESS));
        }
        RecordService recordService = RecordService.getInstance();
        c.d dVar2 = this.b;
        recordService.recordEvent(2, "zimOCRIdentify", "status", DataBuriedHelper.SUCCESS, "resultCode,", OCRConst.RECOGNIZED_SUCCESS, "source", dVar2.b, "isFront", String.valueOf(dVar2.a), "cost", String.valueOf(System.currentTimeMillis() - this.b.c));
    }
}
