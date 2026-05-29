package com.eidlink.idocr.e;

import android.text.TextUtils;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: MyNfcUtils.java */
/* loaded from: classes.dex */
public class j0 {
    public static j0 b;
    public String a;

    /* compiled from: MyNfcUtils.java */
    public class b implements l0 {
        public final /* synthetic */ m0 a;
        public final /* synthetic */ String b;

        public b(m0 m0Var, String str) {
            this.a = m0Var;
            this.b = str;
        }

        @Override // com.eidlink.idocr.e.l0
        public void a(String str) {
            this.a.a(str);
        }

        @Override // com.eidlink.idocr.e.l0
        public void onFailed(String str) {
            this.a.b(str);
        }

        @Override // com.eidlink.idocr.e.l0
        public void a(String str, String str2) throws JSONException {
            j0.this.a = str;
            String strC = this.a.c(str2);
            if (TextUtils.isEmpty(strC)) {
                this.a.b("指令返回为空");
            } else {
                j0.this.a(this.b, strC, this.a);
            }
        }

        @Override // com.eidlink.idocr.e.l0
        public void a() {
            this.a.a();
        }
    }

    public void b(String str, String str2, m0 m0Var) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("deviceId", str2);
            jSONObject.put("readLen", "80");
            if (s.y) {
                jSONObject.put("readPhoto", "02");
            } else {
                jSONObject.put("readPhoto", "01");
            }
        } catch (JSONException unused) {
        }
        k0.a(str, jSONObject, new a(str, m0Var));
    }

    /* compiled from: MyNfcUtils.java */
    public class a implements l0 {
        public final /* synthetic */ String a;
        public final /* synthetic */ m0 b;

        public a(String str, m0 m0Var) {
            this.a = str;
            this.b = m0Var;
        }

        @Override // com.eidlink.idocr.e.l0
        public void a(String str) {
        }

        @Override // com.eidlink.idocr.e.l0
        public void a(String str, String str2) throws JSONException {
            j0.this.a = str;
            j0.this.a(this.a, this.b.c(str2), this.b);
        }

        @Override // com.eidlink.idocr.e.l0
        public void onFailed(String str) {
            this.b.b(str);
        }

        @Override // com.eidlink.idocr.e.l0
        public void a() {
            this.b.a();
        }
    }

    public static j0 a() {
        if (b == null) {
            b = new j0();
        }
        return b;
    }

    public final void a(String str, String str2, m0 m0Var) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("data", str2);
        } catch (JSONException unused) {
        }
        k0.a(str, jSONObject, this.a, new b(m0Var, str));
    }
}
