package faceverify;

import com.dtf.face.camera.ICamCallback;
import com.dtf.face.config.Chameleon;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* loaded from: classes2.dex */
public class s implements ICamCallback<List<String>> {
    public final /* synthetic */ Set a;
    public final /* synthetic */ Map b;
    public final /* synthetic */ Map c;
    public final /* synthetic */ Chameleon d;
    public final /* synthetic */ ICamCallback e;
    public final /* synthetic */ m f;

    public s(m mVar, Set set, Map map, Map map2, Chameleon chameleon, ICamCallback iCamCallback) {
        this.f = mVar;
        this.a = set;
        this.b = map;
        this.c = map2;
        this.d = chameleon;
        this.e = iCamCallback;
    }

    @Override // com.dtf.face.camera.ICamCallback
    public void onResult(List<String> list) {
        List<String> list2 = list;
        String[] strArr = {""};
        for (String str : this.a) {
            String str2 = (String) this.b.get(str);
            if (list2.contains(str2)) {
                this.c.put(str, str2);
            }
        }
        if (this.c.size() == 0) {
            strArr[0] = "no valid whiteBalance";
        } else {
            m mVar = this.f;
            mVar.k = m.a(mVar, this.c);
            m mVar2 = this.f;
            mVar2.l = (String) this.c.get(mVar2.k);
        }
        this.f.a(new r(this, this.d.videoZoom, strArr));
    }
}
