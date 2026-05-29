package com.eidlink.idocr.e;

import android.text.TextUtils;
import com.eidlink.idocr.sdk.bean.EidlinkResult;
import com.eidlink.idocr.sdk.bean.IdentityBean;
import com.eidlink.idocr.sdk.listener.EidLinkReadCardCallBack;
import com.eidlink.jni.EIDReadCardJNI;
import io.rong.rtslog.RtsLogConst;
import org.json.JSONException;

/* compiled from: ReadCardManager.java */
/* loaded from: classes.dex */
public class g extends l {
    public static g a;

    /* compiled from: ReadCardManager.java */
    public class a implements Runnable {
        public a() {
        }

        /* JADX WARN: Removed duplicated region for block: B:45:0x0255  */
        /* JADX WARN: Removed duplicated region for block: B:46:0x026f  */
        @Override // java.lang.Runnable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public void run() {
            int cardJNI = 0;
            EidlinkResult eidlinkResultA = null;
            int i = 0;
            do {
                if (cardJNI > 0) {
                    break;
                }
                try {
                    if (s.G) {
                        break;
                    }
                    g.this.onStart();
                    int iB = q.c().b();
                    if (iB != 0) {
                        cardJNI = iB;
                        break;
                    }
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    b0.a("data_mimeiN time :" + jCurrentTimeMillis, b0.d);
                    s.m = a0.f();
                    if (TextUtils.isEmpty(s.m)) {
                        cardJNI = -13002;
                        break;
                    }
                    b0.a("data_reqid" + s.m, b0.d);
                    b0.a("data_mimei" + s.l, b0.d);
                    EidlinkResult eidlinkResult = new EidlinkResult(s.m);
                    try {
                        if (s.I == 1 || s.U) {
                            b0.a("data_mimeiN" + s.m, b0.d);
                            cardJNI = EIDReadCardJNI.getInstance().readCardJNI(s.Q, s.l, s.m, s.n, jCurrentTimeMillis, s.a, 1, s.s, s.t, s.R, s.T, s.x ? 1 : 0, s.b(), s.v, eidlinkResult, s.y ? 1 : 0, 0, s.A ? 1 : 0);
                            b0.a(" flag= " + cardJNI, b0.c);
                            i++;
                            s.e = i;
                            b0.a("  sendSD  mreqid = " + s.m, b0.c);
                            if (cardJNI != -93003) {
                                b0.a("  while last  " + q.c().a(cardJNI, "0"), b0.c);
                            }
                            q.c().a();
                            eidlinkResultA = eidlinkResult;
                        } else {
                            cardJNI = h.getInstance().a(s.Q, s.m, s.l + v.a(32 - s.l.length()), jCurrentTimeMillis);
                            b0.a("  while last  " + cardJNI + "==", b0.c);
                            b0.a("  while last  " + q.c().a(cardJNI, "2") + "==", b0.c);
                            if (!s.x || h.getInstance().b() == null) {
                                eidlinkResultA = eidlinkResult;
                            } else {
                                eidlinkResultA = g.this.a(h.getInstance().b(), eidlinkResult);
                            }
                        }
                        b0.a("  while 2 flag  " + cardJNI + "  readnum  " + i, b0.c);
                        b0.a(" ParamsManager.readCount: " + s.o, b0.c);
                        if (i >= s.o || s.I == 2) {
                            break;
                        }
                    } catch (Exception unused) {
                        eidlinkResultA = eidlinkResult;
                        if (cardJNI != -93003) {
                            cardJNI = -1;
                        }
                        if (cardJNI <= 0) {
                        }
                    }
                } catch (Exception unused2) {
                }
            } while (g.this.a(cardJNI));
            b0.a(" ParamsManager.!whiteCode(readnum): " + (!g.this.a(cardJNI)), b0.c);
            if (cardJNI <= 0) {
                b0.a("readCard success" + cardJNI, b0.d);
                g.this.onSuccess(eidlinkResultA);
            } else {
                b0.a("readCard failed" + cardJNI, b0.d);
                g.this.onFailed(cardJNI);
            }
        }
    }

    /* compiled from: ReadCardManager.java */
    public class b implements m0 {
        public final /* synthetic */ EidLinkReadCardCallBack a;

        public b(EidLinkReadCardCallBack eidLinkReadCardCallBack) {
            this.a = eidLinkReadCardCallBack;
        }

        @Override // com.eidlink.idocr.e.m0
        public void a(String str) {
            g.this.onSuccess(new EidlinkResult(str));
        }

        @Override // com.eidlink.idocr.e.m0
        public void b(String str) {
            if (str.startsWith("F")) {
                str = new String(v.a(str.replaceAll("F", "")));
            }
            g.this.onFailed(-1, str);
        }

        @Override // com.eidlink.idocr.e.m0
        public String c(String str) {
            return g.this.b(str, this.a);
        }

        @Override // com.eidlink.idocr.e.m0
        public void a() {
            g.this.onFailed(-22003);
        }
    }

    public static g getInstance() {
        if (a == null) {
            synchronized (g.class) {
                if (a == null) {
                    a = new g();
                }
            }
        }
        return a;
    }

    public final boolean a(int i) {
        return i == -1 || i == -93001 || i == -91005 || i == -22003 || i == -35001 || i == -91001 || i == -91006 || i == -91007 || i == -52001 || i == -93003;
    }

    public void b(String str, int i, EidLinkReadCardCallBack eidLinkReadCardCallBack) {
        a(str, i, eidLinkReadCardCallBack);
    }

    public String b(String str, EidLinkReadCardCallBack eidLinkReadCardCallBack) {
        String strA;
        StringBuilder sb = new StringBuilder();
        String[] strArrSplit = str.split(RtsLogConst.COMMA);
        for (int i = 0; i < strArrSplit.length; i++) {
            try {
                try {
                    strA = v.a(eidLinkReadCardCallBack.transceiveTypeB(v.a(strArrSplit[i])));
                } catch (Exception unused) {
                    strA = v.a(eidLinkReadCardCallBack.transceiveTypeB(v.a(strArrSplit[i])));
                }
            } catch (Exception e) {
                e.printStackTrace();
                strA = null;
            }
            sb.append(strA);
        }
        return sb.toString();
    }

    public void a(int i, EidLinkReadCardCallBack eidLinkReadCardCallBack, String str) {
        s.T = v.b(str);
        a(i, eidLinkReadCardCallBack);
    }

    public void a() {
        b0.a("~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~读卡开始~~~~~~~~~~~~~~~~~~~~~~~~~~~~~ip:" + s.L, b0.d);
        new Thread(new a()).start();
    }

    public void a(int i, EidLinkReadCardCallBack eidLinkReadCardCallBack) {
        a("", i, eidLinkReadCardCallBack);
    }

    public final void a(String str, int i, EidLinkReadCardCallBack eidLinkReadCardCallBack) {
        s.G = false;
        s.J = eidLinkReadCardCallBack;
        s.E = false;
        s.H = false;
        s.X = 0;
        s.q = 0;
        try {
            if (eidLinkReadCardCallBack == null) {
                onFailed(-13008);
                return;
            }
            if (i != 1 && i != 2) {
                onFailed(-13009);
                return;
            }
            if (s.d()) {
                s.I = i;
                s.w = System.currentTimeMillis();
                if (TextUtils.isEmpty(str)) {
                    a();
                    return;
                } else {
                    a(str, eidLinkReadCardCallBack);
                    return;
                }
            }
            onFailed(s.p);
        } catch (Exception e) {
            onFailed(-13003);
            b0.a(e);
        }
    }

    public final void a(String str, EidLinkReadCardCallBack eidLinkReadCardCallBack) throws JSONException {
        b0.a("~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~读卡开始~~~~~~~~~~~~~~~~~~~~~~~~~~~~~ip:" + s.L, b0.d);
        b0.a("sn:" + w.c(), b0.d);
        j0.a().b(str, w.c(), new b(eidLinkReadCardCallBack));
    }

    public final EidlinkResult a(h0 h0Var, EidlinkResult eidlinkResult) {
        IdentityBean identityBean = new IdentityBean();
        identityBean.setAddress(h0Var.e);
        identityBean.setBeginTime(h0Var.h);
        identityBean.setBirthDate(h0Var.d);
        identityBean.setClassify("2");
        identityBean.setEndTime(h0Var.i);
        identityBean.setIdnum(h0Var.f);
        identityBean.setIdType("01");
        identityBean.setName(h0Var.a);
        identityBean.setNation(g0.a(Integer.parseInt(h0Var.c)));
        if (h0Var.b.trim().equals("1")) {
            identityBean.setSex("男");
        } else {
            identityBean.setSex("女");
        }
        identityBean.setSigningOrganization(h0Var.g);
        identityBean.setPicture(v.a(h0Var.j));
        eidlinkResult.setIdentity(identityBean);
        return eidlinkResult;
    }
}
