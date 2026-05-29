package ocrverify;

import android.content.Context;
import com.dtf.face.ToygerConfig;
import com.dtf.face.ocr.OCRConst;
import com.dtf.face.ocr.R;
import com.dtf.face.ocr.entify.ErrorModel;
import com.dtf.face.utils.MultiLangUtils;

/* loaded from: classes3.dex */
public class h implements Runnable {
    public final /* synthetic */ ErrorModel a;
    public final /* synthetic */ String b;

    public h(c cVar, ErrorModel errorModel, String str) {
        this.a = errorModel;
        this.b = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        Context context;
        int i;
        String str;
        this.a.title = MultiLangUtils.getDocLanguageValue(ToygerConfig.getInstance().getContext(), R.string.dtf_ocr_idcard_identity_error, "ocrIdentityErrorTitle");
        this.a.message = MultiLangUtils.getDocLanguageValue(ToygerConfig.getInstance().getContext(), R.string.dtf_ocr_idcard_photo_unsatisfied, "ocrIdentityErrorRequestTitle");
        this.a.passTip = MultiLangUtils.getDocLanguageValue(ToygerConfig.getInstance().getContext(), R.string.dtf_ocr_idcard_photo_unsatisfied_tips, "ocrIdentityErrorRequestMsg");
        ErrorModel errorModel = this.a;
        if (OCRConst.SOURCE_CAMERA.equals(this.b)) {
            context = ToygerConfig.getInstance().getContext();
            i = R.string.dtf_ocr_idcard_re_take_photo;
            str = "ocrIdentityErrorRetry";
        } else {
            context = ToygerConfig.getInstance().getContext();
            i = R.string.dtf_ocr_idcard_re_upload;
            str = "dialogIdentityFailReUpload";
        }
        errorModel.cancelTip = MultiLangUtils.getDocLanguageValue(context, i, str);
    }
}
