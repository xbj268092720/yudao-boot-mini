package ocrverify;

import com.dtf.face.ToygerConst;
import com.dtf.face.log.RecordConst;
import com.dtf.face.log.RecordService;
import com.dtf.face.network.upload.FileUploadManager;

/* loaded from: classes3.dex */
public class d implements FileUploadManager.IUploadListener {
    public final /* synthetic */ String a;
    public final /* synthetic */ c b;

    public d(c cVar, String str) {
        this.b = cVar;
        this.a = str;
    }

    @Override // com.dtf.face.network.upload.FileUploadManager.IUploadListener
    public void onErrorMessage(String[] strArr) {
        if (strArr != null) {
            RecordService.getInstance().recordEvent(2, "uploadFilesError", strArr);
        }
    }

    @Override // com.dtf.face.network.upload.FileUploadManager.IUploadListener
    public void onFinish(int i, int i2, String str, String[] strArr) {
        if (i == i2) {
            c cVar = this.b;
            cVar.a(false, cVar.a(), this.a);
        }
    }

    @Override // com.dtf.face.network.upload.FileUploadManager.IUploadListener
    public boolean onUploadError(int i, String str, String str2, String str3) {
        if ("InvalidAccessKeyId".equalsIgnoreCase(str3)) {
            this.b.a(ToygerConst.ZcodeConstants.ZCODE_OSS_TOKEN_INVALID);
            return true;
        }
        RecordService.getInstance().recordEvent(4, "ossUploadFileError", "idx", "" + i, "fileName", str2, RecordConst.LOG_ERR_MSG, str3);
        c cVar = this.b;
        cVar.a(true, cVar.a(), this.a);
        return false;
    }

    @Override // com.dtf.face.network.upload.FileUploadManager.IUploadListener
    public boolean onUploadSuccess(int i, String str, String str2) {
        return false;
    }
}
