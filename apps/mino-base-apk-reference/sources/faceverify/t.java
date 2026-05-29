package faceverify;

import android.hardware.Camera;
import com.dtf.face.camera.ICamCallback;
import com.dtf.face.log.RecordConst;
import com.dtf.face.log.RecordService;

/* loaded from: classes2.dex */
public class t implements ICamCallback<Camera.Parameters> {
    public final /* synthetic */ m a;

    public t(m mVar) {
        this.a = mVar;
    }

    @Override // com.dtf.face.camera.ICamCallback
    public void onResult(Camera.Parameters parameters) {
        Camera.Parameters parameters2 = parameters;
        if (parameters2 != null) {
            if (!"whiteBalanceFormer".equals(this.a.e)) {
                parameters2.setWhiteBalance(this.a.e);
            }
            int i = this.a.d;
            if (i != -1) {
                parameters2.setZoom(i);
            }
            try {
                this.a.a(parameters2);
            } catch (Throwable th) {
                RecordService.getInstance().recordEvent(4, "cameraError", RecordConst.LOG_ERR_MSG, RecordService.getStackTraceString(th));
            }
        }
    }
}
