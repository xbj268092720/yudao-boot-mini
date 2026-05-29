package com.eidlink.idocr.e;

import android.os.Handler;
import android.os.Message;
import android.text.TextUtils;

/* compiled from: MyConnectionHandler.java */
/* loaded from: classes.dex */
public class n0 extends Handler {
    public p0 a;

    public n0(p0 p0Var) {
        this.a = p0Var;
    }

    @Override // android.os.Handler
    public void handleMessage(Message message) {
        if (message.what == -1) {
            this.a.a();
            return;
        }
        String str = (String) message.obj;
        if (TextUtils.isEmpty(str)) {
            this.a.a();
        } else {
            this.a.a(str);
        }
    }
}
