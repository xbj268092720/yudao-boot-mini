package faceverify;

import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.dtf.face.camera.ICamCallback;
import java.util.HashMap;

/* loaded from: classes2.dex */
public class u implements ICamCallback<String> {
    public final /* synthetic */ HashMap a;
    public final /* synthetic */ String b;
    public final /* synthetic */ m c;

    public u(m mVar, HashMap map, String str) {
        this.c = mVar;
        this.a = map;
        this.b = str;
    }

    @Override // com.dtf.face.camera.ICamCallback
    public void onResult(String str) {
        this.c.r = new JSONObject();
        JSONArray jSONArray = new JSONArray();
        this.c.a(jSONArray, this.a, this.b);
        this.c.r.put("chameleon", (Object) jSONArray);
        this.c.r.put("deviceInfo", (Object) str);
    }
}
