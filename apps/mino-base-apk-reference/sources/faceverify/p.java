package faceverify;

import android.hardware.Camera;
import com.dtf.face.ToygerConfig;
import com.dtf.face.camera.ICamCallback;
import com.dtf.face.config.Chameleon;
import faceverify.m.b;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* loaded from: classes2.dex */
public class p implements ICamCallback<List<String>> {
    public final /* synthetic */ Camera.Parameters a;
    public final /* synthetic */ q b;

    public p(q qVar, Camera.Parameters parameters) {
        this.b = qVar;
        this.a = parameters;
    }

    @Override // com.dtf.face.camera.ICamCallback
    public void onResult(List<String> list) {
        this.b.b.c = list;
        Chameleon chameleon = ToygerConfig.getInstance().getAndroidClientConfig().getColl().chameleon;
        if (chameleon != null) {
            m mVar = this.b.b;
            o oVar = new o(this);
            mVar.getClass();
            HashMap map = new HashMap();
            Map<String, String> map2 = chameleon.whiteBalanceAndroid;
            if (map2 == null || map2.size() <= 0) {
                return;
            }
            s sVar = new s(mVar, map2.keySet(), map2, map, chameleon, oVar);
            List<String> list2 = mVar.c;
            if (list2 != null) {
                sVar.onResult(list2);
            } else {
                mVar.a(mVar.new b(sVar));
            }
        }
    }
}
