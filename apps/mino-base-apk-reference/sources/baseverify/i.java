package baseverify;

import com.dtf.face.network.APICallback;
import java.util.Map;

/* loaded from: classes.dex */
public final class i implements APICallback<Map<String, Object>> {
    public final /* synthetic */ Map a;
    public final /* synthetic */ String b;

    public i(Map map, String str) {
        this.a = map;
        this.b = str;
    }

    @Override // com.dtf.face.network.APICallback
    public void onError(String str, String str2, String str3) {
        APICallback aPICallback = (APICallback) this.a.get("logCallback");
        if (aPICallback != null) {
            aPICallback.onError(str, this.b, str3);
        }
    }

    @Override // com.dtf.face.network.APICallback
    public void onSuccess(Map<String, Object> map) {
        APICallback aPICallback = (APICallback) this.a.get("logCallback");
        if (aPICallback != null) {
            aPICallback.onSuccess(this.b);
        }
    }
}
