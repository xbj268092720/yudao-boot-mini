package ocrverify;

import com.dtf.face.api.IDTUICallBack;

/* loaded from: classes3.dex */
public class g implements IDTUICallBack.MessageBoxCallBack {
    public final /* synthetic */ String a;
    public final /* synthetic */ c b;

    public g(c cVar, String str) {
        this.b = cVar;
        this.a = str;
    }

    @Override // com.dtf.face.api.IDTUICallBack.MessageBoxCallBack
    public void onCancel() {
    }

    @Override // com.dtf.face.api.IDTUICallBack.MessageBoxCallBack
    public void onOK() {
        this.b.a(this.a);
    }
}
