package baseverify;

import android.text.TextUtils;
import android.util.Pair;
import baseverify.e;
import com.dtf.face.ToygerConfig;
import com.dtf.face.config.OSSConfig;
import com.dtf.face.log.RecordConst;
import com.dtf.face.log.RecordService;
import com.dtf.face.utils.DownloadUtil;
import com.dtf.face.utils.FileUtil;
import com.dtf.face.utils.MiscUtil;
import com.dtf.face.utils.ModelDownloadUtil;
import com.dtf.face.utils.OSSUploadUtils;
import java.io.File;

/* loaded from: classes.dex */
public class g implements Runnable {
    public final /* synthetic */ Pair a;
    public final /* synthetic */ e.b b;

    public g(e.b bVar, Pair pair) {
        this.b = bVar;
        this.a = pair;
    }

    @Override // java.lang.Runnable
    public void run() {
        String str;
        try {
            Object obj = this.a.first;
            if (((File) obj) != null) {
                byte[] bArrFileToBytes = FileUtil.fileToBytes((File) obj);
                if (bArrFileToBytes != null) {
                    OSSConfig oSSConfig = ToygerConfig.getInstance().getOSSConfig();
                    str = "";
                    if (oSSConfig != null) {
                        OSSUploadUtils.OssInteralCB ossInteralCBOssUploadFile = OSSUploadUtils.ossUploadFile(oSSConfig.OssEndPoint, oSSConfig.AccessKeyId, oSSConfig.AccessKeySecret, oSSConfig.SecurityToken, oSSConfig.BucketName, MiscUtil.genOssFileName(oSSConfig.FileNamePrefix, ((File) this.a.first).getName(), ""), bArrFileToBytes);
                        RecordService.getInstance().recordEvent(2, "inValidModelUpload", "uploadResult", String.valueOf(ossInteralCBOssUploadFile.success), "presignedUrl", ossInteralCBOssUploadFile.presignedUrl);
                    } else {
                        RecordService.getInstance().recordEvent(2, "inValidModelUpload", "msg", "ossConfig is null");
                    }
                } else {
                    str = "bytes is null";
                }
            } else {
                str = "file is null";
            }
            if (!TextUtils.isEmpty(str)) {
                RecordService.getInstance().recordEvent(2, "inValidModelUpload", RecordConst.LOG_ERR_MSG, str);
            }
        } catch (Throwable th) {
            RecordService.getInstance().recordException(th);
        }
        e.b bVar = this.b;
        ModelDownloadUtil.cleanModel(bVar.c, bVar.d);
        bVar.onError(DownloadUtil.ERR_CODE_INVALID_MODEL, "Null file", null);
    }
}
