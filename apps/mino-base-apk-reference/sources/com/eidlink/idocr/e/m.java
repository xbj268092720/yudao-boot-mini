package com.eidlink.idocr.e;

import android.content.Context;
import android.content.Intent;
import android.nfc.Tag;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import com.eidlink.idocr.sdk.EidLinkSE;
import com.eidlink.idocr.sdk.bean.EidlinkResult;
import com.eidlink.idocr.sdk.listener.OnEidInitListener;
import com.eidlink.idocr.sdk.listener.OnGetResultListener;
import com.eidlink.jni.EIDReadCardJNI;
import java.util.UUID;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: BaseSEImp.java */
/* loaded from: classes.dex */
public abstract class m implements EidLinkSE {
    public OnGetResultListener a;
    public OnEidInitListener b;
    public final Handler c = new a(Looper.getMainLooper());

    /* compiled from: BaseSEImp.java */
    public class a extends Handler {
        public a(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            String str;
            String str2;
            switch (message.what) {
                case 10000001:
                    if (m.this.a != null && !s.G) {
                        b0.a("读卡开始", b0.d);
                        m.this.a.onStart();
                        break;
                    }
                    break;
                case 10000002:
                    if (m.this.a != null && !s.G) {
                        b0.a("指令执行", b0.d);
                        m.this.a.onApdu();
                        break;
                    }
                    break;
                case 10000003:
                    if (m.this.a != null && !s.G) {
                        b0.a("read_card_status：" + message.arg1, b0.d);
                        m.this.a.onCardState(s.X);
                        break;
                    }
                    break;
                case 20000000:
                    OnEidInitListener onEidInitListener = m.this.b;
                    if (onEidInitListener != null) {
                        onEidInitListener.onSuccess();
                        break;
                    }
                    break;
                case 21111111:
                    if (m.this.b != null) {
                        int i = message.arg1;
                        b0.a("初始化失败，错误码:" + i, b0.d);
                        m.this.b.onFailed(i);
                        break;
                    }
                    break;
                case 30000003:
                    if (m.this.a != null && !s.G) {
                        EidlinkResult eidlinkResult = (EidlinkResult) message.obj;
                        b0.a(" msg.obj:" + s.m, b0.d);
                        if (!TextUtils.isEmpty(s.m)) {
                            if (s.h && !TextUtils.isEmpty(s.i) && s.m.length() == 40) {
                                s.m = s.m.substring(0, 18) + s.i + s.m.substring(20);
                            }
                            eidlinkResult.setReqId(s.m);
                        }
                        b0.a(" msg.obj:" + s.m, b0.d);
                        if (s.y && !TextUtils.isEmpty(eidlinkResult.getData()) && (eidlinkResult.getData().startsWith("AAAAAA9669050800009001000400") || eidlinkResult.getData().startsWith("aaaaaa9669050800009001000400"))) {
                            if (eidlinkResult.getData().startsWith("AAAAAA9669050800009001000400AAAAAA9669050800009001000400")) {
                                eidlinkResult.setData(eidlinkResult.getData().replace("AAAAAA9669050800009001000400AAAAAA9669050800009001000400", "AAAAAA9669050800009001000400"));
                            }
                            eidlinkResult.setIdentity(g0.b(eidlinkResult.getData()));
                        } else if ((!s.y && !TextUtils.isEmpty(eidlinkResult.getData()) && eidlinkResult.getData().length() == 512) || (!s.y && !TextUtils.isEmpty(eidlinkResult.getData()) && eidlinkResult.getData().length() == 514)) {
                            eidlinkResult.setIdentity(g0.b(eidlinkResult.getData()));
                        }
                        b0.a("读卡成功，reqId:" + eidlinkResult.getReqId(), b0.d);
                        s.i = null;
                        m.this.a.onSuccess(eidlinkResult);
                        m.this.release();
                        break;
                    }
                    break;
                case 30000004:
                    if (m.this.a != null && !s.G) {
                        EidlinkResult eidlinkResult2 = (EidlinkResult) message.obj;
                        b0.a(" msg.obj:" + s.m, b0.d);
                        if (s.y && !TextUtils.isEmpty(eidlinkResult2.getData()) && (eidlinkResult2.getData().startsWith("AAAAAA9669050800009001000400") || eidlinkResult2.getData().startsWith("aaaaaa9669050800009001000400"))) {
                            if (eidlinkResult2.getData().startsWith("AAAAAA9669050800009001000400AAAAAA9669050800009001000400")) {
                                eidlinkResult2.setData(eidlinkResult2.getData().replace("AAAAAA9669050800009001000400AAAAAA9669050800009001000400", "AAAAAA9669050800009001000400"));
                            }
                            eidlinkResult2.setIdentity(g0.b(eidlinkResult2.getData()));
                        } else if ((!s.y && !TextUtils.isEmpty(eidlinkResult2.getData()) && eidlinkResult2.getData().length() == 512) || (!s.y && !TextUtils.isEmpty(eidlinkResult2.getData()) && eidlinkResult2.getData().length() == 514)) {
                            eidlinkResult2.setIdentity(g0.b(eidlinkResult2.getData()));
                        }
                        b0.a("读卡成功，reqId:" + eidlinkResult2.getReqId(), b0.d);
                        s.i = null;
                        m.this.a.onSuccess(eidlinkResult2);
                        m.this.release();
                        break;
                    }
                    break;
                case 50000005:
                    if (m.this.a != null && !s.G) {
                        String str3 = (String) message.obj;
                        b0.a("读卡成功，json:" + str3, b0.d);
                        try {
                            JSONObject jSONObject = new JSONObject(str3);
                            str = (String) jSONObject.get("reqID");
                            try {
                                str2 = (String) jSONObject.get("packetData");
                            } catch (JSONException e) {
                                e = e;
                                b0.a(e);
                                str2 = null;
                                s.i = null;
                                m.this.a.onSuccess(new EidlinkResult(str, str2));
                                m.this.release();
                                return;
                            }
                        } catch (JSONException e2) {
                            e = e2;
                            str = null;
                        }
                        s.i = null;
                        m.this.a.onSuccess(new EidlinkResult(str, str2));
                        m.this.release();
                    }
                    break;
                case 90000009:
                    if (m.this.a != null && !s.G) {
                        int i2 = message.arg1;
                        b0.a("读卡失败，错误码:" + i2, b0.d);
                        s.i = null;
                        m.this.a.onFailed(i2, x.a(i2), TextUtils.isEmpty(s.m) ? "" : "jlbizid" + s.m);
                        m.this.release();
                        break;
                    }
                    break;
                case 90000010:
                    if (m.this.a != null && !s.G) {
                        String str4 = (String) message.obj;
                        b0.a("读卡失败，错误信息:" + str4, b0.d);
                        s.i = null;
                        m.this.a.onFailed(message.arg1, str4, "");
                        m.this.release();
                        break;
                    }
                    break;
            }
        }
    }

    public void a(Context context, String str, String str2, int i, int i2, OnEidInitListener onEidInitListener) {
        s.G = false;
        this.b = onEidInitListener;
        String strTrim = str.trim();
        if (context == null || TextUtils.isEmpty(str2.trim())) {
            d(-13008);
            return;
        }
        if ((strTrim.length() != 20 && strTrim.length() != 7) || !d0.b(strTrim)) {
            d(-13003);
            return;
        }
        if (!d0.c(str2)) {
            d(-13009);
            return;
        }
        if (i <= 1 || i > 65535) {
            d(-13009);
            return;
        }
        if (!a(i2)) {
            d(-13009);
            return;
        }
        int iScpInit = EIDReadCardJNI.getInstance().scpInit(strTrim, i2, z.a(), z.b());
        if (iScpInit == 0 && (iScpInit = EIDReadCardJNI.getInstance().scpRegisterGtCallback()) == 0) {
            iScpInit = EIDReadCardJNI.getInstance().scpRegisterSocketCallback();
        }
        if (iScpInit != 0) {
            d(iScpInit);
            return;
        }
        s.k = context;
        s.p = 0;
        b0.a("初始化ip:" + str2 + ",length:" + str2.length(), b0.d);
        if (i2 == s.V) {
            s.U = true;
        } else {
            s.U = false;
        }
        s.L = str2;
        s.Q = strTrim;
        s.M = i;
        s.R = i2;
        b();
    }

    public final boolean a(int i) {
        switch (i) {
            case 268:
            case 22616:
            case 26814:
            case 28135:
            case 48810:
            case 52302:
            case 52705:
            case 53807:
            case 59409:
                return true;
            default:
                return false;
        }
    }

    public void b(EidlinkResult eidlinkResult) {
        if (s.G) {
            return;
        }
        if (eidlinkResult != null && !TextUtils.isEmpty(eidlinkResult.getData()) && eidlinkResult.getData().startsWith("41414141414141454444")) {
            eidlinkResult.setData(new String(v.a(eidlinkResult.getData().substring(20))));
        }
        b0.a("~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~读卡成功~~~~~~~~~~~~~~~~~~~~~~~~~~~~~", b0.d);
        Message message = new Message();
        message.what = 30000004;
        message.obj = eidlinkResult;
        this.c.sendMessage(message);
    }

    public void c() {
        b0.a("~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~开始读卡~~~~~~~~~~~~~~~~~~~~~~~~~~~~~", b0.d);
        if (s.G) {
            return;
        }
        this.c.sendEmptyMessage(10000001);
    }

    public void d(int i) {
        s.p = i;
        Message message = new Message();
        message.what = 21111111;
        message.arg1 = i;
        this.c.sendMessage(message);
    }

    public void c(int i) {
        if (s.G) {
            return;
        }
        b0.a("~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~读卡失败~~~~~~~~~~~~~~~~~~~~~~~~~~~~~错误码:" + i, b0.d);
        Message message = new Message();
        message.what = 90000009;
        message.arg1 = i;
        this.c.sendMessage(message);
    }

    public void b() {
        s.d = UUID.randomUUID().toString().replace("-", "");
        this.c.sendEmptyMessage(20000000);
    }

    public void b(int i) {
        b0.a("~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~卡片状态~~~~~~~~~~~~~~~~~~~~~~~~~~~~~" + i, b0.d);
        b0.a("~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~卡片状态13~~~~~~~~~~~~~~~~~~~~~~~~~~~~~" + s.X, b0.d);
        if (s.G || s.X == i) {
            return;
        }
        s.X = i;
        this.c.sendEmptyMessage(10000003);
    }

    public void a(OnGetResultListener onGetResultListener) {
        if (onGetResultListener != this.a) {
            this.a = onGetResultListener;
        }
    }

    public void a() {
        b0.a("~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~指令执行~~~~~~~~~~~~~~~~~~~~~~~~~~~~~", b0.d);
        if (s.G) {
            return;
        }
        this.c.sendEmptyMessage(10000002);
    }

    public void a(EidlinkResult eidlinkResult) {
        if (s.G) {
            return;
        }
        if (eidlinkResult != null && !TextUtils.isEmpty(eidlinkResult.getData()) && eidlinkResult.getData().startsWith("41414141414141454444")) {
            eidlinkResult.setData(new String(v.a(eidlinkResult.getData().substring(20))));
        }
        b0.a("~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~读卡成功~~~~~~~~~~~~~~~~~~~~~~~~~~~~~", b0.d);
        Message message = new Message();
        message.what = 30000003;
        message.obj = eidlinkResult;
        this.c.sendMessage(message);
    }

    public void a(int i, String str) {
        if (s.G) {
            return;
        }
        b0.a("~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~读卡失败~~~~~~~~~~~~~~~~~~~~~~~~~~~~~错误码:" + i, b0.d);
        Message message = new Message();
        message.what = 90000010;
        message.obj = str;
        this.c.sendMessage(message);
    }

    public void a(String str, String str2) throws JSONException {
        if (s.G) {
            return;
        }
        if (!TextUtils.isEmpty(str) && s.h && !TextUtils.isEmpty(s.i) && s.m.length() == 40) {
            str = str.substring(0, 18) + s.i + str.substring(20);
        }
        b0.a("~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~eID签名成功~~~~~~~~~~~~~~~~~~~~~~~~~~~~~", b0.d);
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("reqID", str);
            jSONObject.put("packetData", str2);
        } catch (Exception e) {
            b0.a(e);
        }
        Message message = new Message();
        message.what = 50000005;
        message.obj = jSONObject.toString();
        this.c.sendMessage(message);
    }

    public void a(int i, Tag tag, OnGetResultListener onGetResultListener) {
        a(i, tag, onGetResultListener, null);
    }

    /* JADX WARN: Code restructure failed: missing block: B:41:0x0081, code lost:
    
        if (com.eidlink.idocr.e.p.getInstance().b(r5) != false) goto L42;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void a(int i, Tag tag, OnGetResultListener onGetResultListener, Intent intent) {
        int i2;
        b0.a("二代证处理类：", b0.c);
        try {
            if (s.F) {
                return;
            }
            b0.a("进行了一次读卡：", b0.c);
            if (onGetResultListener != null) {
                boolean z = true;
                s.F = true;
                a(onGetResultListener);
                int i3 = 0;
                s.G = false;
                if (tag == null) {
                    if (intent != null && intent.getParcelableExtra("android.nfc.extra.TAG") != null) {
                        tag = (Tag) intent.getParcelableExtra("android.nfc.extra.TAG");
                    }
                    c(-13008);
                    return;
                }
                if (!s.d()) {
                    c(s.p);
                    return;
                }
                if (tag == null) {
                    c(-13008);
                    return;
                }
                if (i != 0) {
                    if (i != 1) {
                        if (i != 2) {
                            i2 = -13009;
                            z = false;
                            i3 = i2;
                        } else if (p.getInstance().b(tag)) {
                            z = false;
                        }
                    } else if (p.getInstance().a(tag)) {
                    }
                    i2 = -93002;
                    z = false;
                    i3 = i2;
                } else if (!p.getInstance().a(tag)) {
                }
                if (i3 != 0) {
                    c(i3);
                } else if (z) {
                    i.getInstance().a(tag);
                } else {
                    h.getInstance().a(tag);
                }
            }
        } catch (Exception unused) {
            c(-93003);
        }
    }
}
