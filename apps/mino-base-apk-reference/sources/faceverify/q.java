package faceverify;

import android.hardware.Camera;
import com.dtf.face.camera.ICamCallback;

/* loaded from: classes2.dex */
public class q implements ICamCallback<Camera.Parameters> {
    public final /* synthetic */ ICamCallback a;
    public final /* synthetic */ m b;

    public q(m mVar, ICamCallback iCamCallback) {
        this.b = mVar;
        this.a = iCamCallback;
    }

    @Override // com.dtf.face.camera.ICamCallback
    public void onResult(Camera.Parameters parameters) {
        Camera.Parameters parameters2 = parameters;
        if (parameters2 == null) {
            this.a.onResult(Boolean.FALSE);
        } else {
            this.b.b(new p(this, parameters2));
        }
    }
}
