package faceverify;

import android.hardware.Camera;
import com.dtf.face.camera.ICamCallback;
import com.dtf.face.log.RecordService;
import java.util.Map;

/* loaded from: classes2.dex */
public class r implements ICamCallback<Camera.Parameters> {
    public final /* synthetic */ Map a;
    public final /* synthetic */ String[] b;
    public final /* synthetic */ s c;

    public r(s sVar, Map map, String[] strArr) {
        this.c = sVar;
        this.a = map;
        this.b = strArr;
    }

    @Override // com.dtf.face.camera.ICamCallback
    public void onResult(Camera.Parameters parameters) {
        Camera.Parameters parameters2 = parameters;
        Map map = this.a;
        if (map == null || map.size() <= 0 || parameters2 == null || !parameters2.isZoomSupported()) {
            if (this.a == null) {
                StringBuilder sb = new StringBuilder();
                String[] strArr = this.b;
                strArr[0] = sb.append(strArr[0]).append("zoomConfig is null.").toString();
            } else {
                StringBuilder sb2 = new StringBuilder();
                String[] strArr2 = this.b;
                strArr2[0] = sb2.append(strArr2[0]).append("zoomConfig.size()=").append(this.a.size()).append(".").toString();
            }
            if (parameters2 == null) {
                StringBuilder sb3 = new StringBuilder();
                String[] strArr3 = this.b;
                strArr3[0] = sb3.append(strArr3[0]).append("cameraParams is null.").toString();
            } else {
                StringBuilder sb4 = new StringBuilder();
                String[] strArr4 = this.b;
                strArr4[0] = sb4.append(strArr4[0]).append("cameraParams.isZoomSupported()=").append(parameters2.isZoomSupported()).append(".").toString();
            }
        } else {
            m mVar = this.c.f;
            mVar.m = m.a(mVar, this.a);
            try {
                m mVar2 = this.c.f;
                mVar2.n = (int) (Float.parseFloat((String) this.a.get(mVar2.m)) * parameters2.getMaxZoom());
            } catch (Throwable th) {
                this.b[0] = RecordService.getStackTraceString(th);
            }
        }
        this.c.e.onResult(this.b[0]);
    }
}
