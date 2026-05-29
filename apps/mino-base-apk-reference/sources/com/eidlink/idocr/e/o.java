package com.eidlink.idocr.e;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.util.Log;
import cn.eid.mobile.opensdk.authapi.ReqParams;
import cn.eid.mobile.opensdk.authapi.StringResult;
import cn.eid.mobile.opensdk.authapi.TeIDAuthEngine;
import cn.eid.mobile.opensdk.openapi.resp.TeIDResultCode;
import com.eidlink.idocr.sdk.listener.OnEidOpenListener;
import com.eidlink.idocr.sdk.listener.OnGetEidStatusListener;

/* compiled from: EidManager.java */
/* loaded from: classes.dex */
public class o extends l {
    public static o d;
    public OnGetEidStatusListener a;
    public OnEidOpenListener b;
    public Handler c = new a(Looper.getMainLooper());

    /* compiled from: EidManager.java */
    public class a extends Handler {
        public a(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            int i = message.what;
            if (i == 678) {
                if (o.this.a != null) {
                    o.this.a.isOpened();
                    return;
                }
                return;
            }
            if (i == 688) {
                if (o.this.b != null) {
                    o.this.b.onSuccess();
                }
            } else {
                if (i != 6789) {
                    if (i == 6889 && o.this.b != null) {
                        o.this.b.onFailed((String) message.obj);
                        return;
                    }
                    return;
                }
                if (o.this.a != null) {
                    if (message.obj == null) {
                        o.this.a.onFailed("eID未开通");
                    } else {
                        o.this.a.onFailed((String) message.obj);
                    }
                }
            }
        }
    }

    /* compiled from: EidManager.java */
    public class b implements Runnable {
        public final /* synthetic */ Context a;
        public final /* synthetic */ boolean b;

        /* compiled from: EidManager.java */
        public class a implements OnEidOpenListener {
            public a() {
            }

            @Override // com.eidlink.idocr.sdk.listener.OnEidOpenListener
            public void onFailed(String str) {
                Message messageObtain = Message.obtain();
                messageObtain.what = 6789;
                messageObtain.obj = str;
                o.this.c.sendMessage(messageObtain);
            }

            @Override // com.eidlink.idocr.sdk.listener.OnEidOpenListener
            public void onSuccess() {
                o.this.c.sendEmptyMessage(678);
            }
        }

        public b(Context context, boolean z) {
            this.a = context;
            this.b = z;
        }

        @Override // java.lang.Runnable
        public void run() {
            TeIDAuthEngine teIDAuthEngineEID_GetInstance = TeIDAuthEngine.eID_GetInstance(this.a);
            Log.e("eidmanager_authEngine", teIDAuthEngineEID_GetInstance.toString());
            StringResult stringResult = new StringResult();
            Log.e("eidmanager_AppReqCode", stringResult.toString());
            long jEID_GeteIDAppReqCode = teIDAuthEngineEID_GetInstance.eID_GeteIDAppReqCode(new ReqParams(), stringResult);
            Log.e("eidmanager_ret", jEID_GeteIDAppReqCode + "");
            if (jEID_GeteIDAppReqCode == TeIDResultCode.RC_00.getIndex()) {
                o.this.c.sendEmptyMessage(678);
                return;
            }
            if (this.b) {
                o.this.a(new a());
                return;
            }
            Message messageObtain = Message.obtain();
            messageObtain.what = 6789;
            messageObtain.obj = teIDAuthEngineEID_GetInstance.eID_GetLastError();
            o.this.c.sendMessage(messageObtain);
        }
    }

    /* compiled from: EidManager.java */
    public class c implements Runnable {
        public c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                TeIDAuthEngine teIDAuthEngineEID_GetInstance = TeIDAuthEngine.eID_GetInstance(s.k);
                long jEID_Create = teIDAuthEngineEID_GetInstance.eID_Create(new ReqParams());
                if (TeIDResultCode.RC_00.getIndex() != jEID_Create) {
                    Message messageObtain = Message.obtain();
                    messageObtain.what = 6889;
                    messageObtain.obj = teIDAuthEngineEID_GetInstance.eID_GetLastError() + "[" + TeIDResultCode.getEnum(jEID_Create) + "]";
                    o.this.c.sendMessage(messageObtain);
                } else {
                    o.this.c.sendEmptyMessage(688);
                }
            } catch (Exception e) {
                Message messageObtain2 = Message.obtain();
                messageObtain2.what = 6889;
                messageObtain2.obj = "开通失败";
                o.this.c.sendMessage(messageObtain2);
                b0.a(e);
            }
        }
    }

    public static o getInstance() {
        if (d == null) {
            synchronized (o.class) {
                if (d == null) {
                    d = new o();
                }
            }
        }
        return d;
    }

    public void a(Context context, boolean z, OnGetEidStatusListener onGetEidStatusListener) {
        if (onGetEidStatusListener == null) {
            return;
        }
        this.a = onGetEidStatusListener;
        new Thread(new b(context, z)).start();
    }

    public void a(OnEidOpenListener onEidOpenListener) {
        if (onEidOpenListener == null) {
            return;
        }
        OnEidOpenListener onEidOpenListener2 = this.b;
        if (onEidOpenListener2 == null || onEidOpenListener2 != onEidOpenListener) {
            this.b = onEidOpenListener;
        }
        new Thread(new c()).start();
    }
}
