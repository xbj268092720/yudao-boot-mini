package com.eidlink.idocr.e;

import android.content.Context;
import android.content.Intent;
import android.nfc.Tag;
import android.text.TextUtils;
import com.eidlink.idocr.sdk.EidLinkSE;
import com.eidlink.idocr.sdk.bean.EidlinkInitParams;
import com.eidlink.idocr.sdk.listener.EidLinkReadCardCallBack;
import com.eidlink.idocr.sdk.listener.EidLogCallBack;
import com.eidlink.idocr.sdk.listener.OnCardPlaceListener;
import com.eidlink.idocr.sdk.listener.OnEidInitListener;
import com.eidlink.idocr.sdk.listener.OnEidOpenListener;
import com.eidlink.idocr.sdk.listener.OnGetEidStatusListener;
import com.eidlink.idocr.sdk.listener.OnGetResultListener;
import com.eidlink.idocr.sdk.place.CardPlaceUtils;
import com.eidlink.jni.EIDReadCardJNI;
import io.rong.rtslog.RtsLogConst;

/* compiled from: EidLinkSEImp.java */
/* loaded from: classes.dex */
public class f extends m {
    public static f d;

    public static f d() {
        if (d == null) {
            synchronized (f.class) {
                if (d == null) {
                    d = new f();
                }
            }
        }
        return d;
    }

    public EidLinkSE a(EidlinkInitParams eidlinkInitParams, OnEidInitListener onEidInitListener) {
        b0.a(" init", b0.d);
        a(eidlinkInitParams.getContext(), eidlinkInitParams.getAppid().trim(), eidlinkInitParams.getIp().trim(), eidlinkInitParams.getPort(), eidlinkInitParams.getEnvIdCode(), onEidInitListener);
        return d;
    }

    @Override // com.eidlink.idocr.sdk.EidLinkSE
    public void eidAuth(String str, String str2, OnGetResultListener onGetResultListener) {
        b0.a("eidAuth--dataToSign", b0.d);
        a(str, str2, (String) null, (String) null, "1", onGetResultListener);
    }

    @Override // com.eidlink.idocr.sdk.EidLinkSE
    public void eidGetAppeidcode(OnGetResultListener onGetResultListener) {
        a(onGetResultListener);
        b0.a("eidGetAppeidcode", b0.d);
        h.getInstance().a();
    }

    @Override // com.eidlink.idocr.sdk.EidLinkSE
    public void eidIsOpen(Context context, OnGetEidStatusListener onGetEidStatusListener) {
        b0.a("eidIsOpen", b0.d);
        o.getInstance().a(context.getApplicationContext(), false, onGetEidStatusListener);
    }

    @Override // com.eidlink.idocr.sdk.EidLinkSE
    public void eidSign(String str, String str2, OnGetResultListener onGetResultListener) {
        b0.a("eidSign", b0.d);
        a(str, str2, (String) null, (String) null, "2", onGetResultListener);
    }

    @Override // com.eidlink.idocr.sdk.EidLinkSE
    public void eidToOpen(OnEidOpenListener onEidOpenListener) {
        b0.a("eidToOpen", b0.d);
        o.getInstance().a(onEidOpenListener);
    }

    @Override // com.eidlink.idocr.sdk.EidLinkSE
    public void enableCustomSn(boolean z) {
        if (!z) {
            s.C = null;
            s.z = 0;
        }
        s.A = z;
    }

    @Override // com.eidlink.idocr.sdk.EidLinkSE
    public void enableHttpReadTravel(boolean z) {
        s.B = z;
    }

    @Override // com.eidlink.idocr.sdk.EidLinkSE
    public void getCardPlace(int i, OnCardPlaceListener onCardPlaceListener) {
        b0.a("读卡中，调用了手动关闭SDK方法" + z.a() + RtsLogConst.COMMA + z.b(), b0.d);
        s.Y = true;
        CardPlaceUtils.getCardPlace(s.L, i, s.Q, s.R, onCardPlaceListener);
    }

    @Override // com.eidlink.idocr.sdk.EidLinkSE
    public void getEidLog(EidLogCallBack eidLogCallBack) {
        b0.a("getEidLog", b0.d);
        b0.b = true;
        b0.e = eidLogCallBack;
    }

    @Override // com.eidlink.idocr.sdk.EidLinkSE
    public void readCardBT(int i, EidLinkReadCardCallBack eidLinkReadCardCallBack, String str, OnGetResultListener onGetResultListener) {
        b0.a("readCardBT--type", b0.d);
        if (s.F) {
            return;
        }
        b0.a("进行了一次读卡：", b0.c);
        if (onGetResultListener != null) {
            s.F = true;
            a(onGetResultListener);
            a(str);
            g.getInstance().a(i, eidLinkReadCardCallBack, str);
        }
    }

    @Override // com.eidlink.idocr.sdk.EidLinkSE
    public void readIDCard(Intent intent, OnGetResultListener onGetResultListener) {
        b0.a("readIDCard--intent", b0.d);
        a(0, null, onGetResultListener, intent);
    }

    @Override // com.eidlink.idocr.sdk.EidLinkSE
    public void readIDCard_private(String str, int i, EidLinkReadCardCallBack eidLinkReadCardCallBack, OnGetResultListener onGetResultListener) {
        b0.a("readIDCard--type", b0.d);
        if (s.F) {
            return;
        }
        b0.a("进行了一次读卡：", b0.c);
        if (onGetResultListener != null) {
            s.F = true;
            a(onGetResultListener);
            g.getInstance().b(str, i, eidLinkReadCardCallBack);
        }
    }

    @Override // com.eidlink.idocr.sdk.EidLinkSE
    public void readTravel(EidLinkReadCardCallBack eidLinkReadCardCallBack, String str, String str2, String str3, boolean z, OnGetResultListener onGetResultListener) {
        b0.a("readTravel", b0.d);
        if (s.F) {
            return;
        }
        b0.a("进行了一次读卡：", b0.c);
        if (s.F) {
            return;
        }
        b0.a("进行了一次读卡：", b0.c);
        if (onGetResultListener != null) {
            s.F = true;
            a(onGetResultListener);
            s.G = false;
            if (!TextUtils.isEmpty(str)) {
                str = str.toUpperCase();
            }
            j.getInstance().a(eidLinkReadCardCallBack, str, str2, str3, z);
        }
    }

    @Override // com.eidlink.idocr.sdk.EidLinkSE
    public void readWalletEC(String str, String str2, OnGetResultListener onGetResultListener) {
        b0.a("readWalletEC--sequenceId:" + str, b0.d);
        if (onGetResultListener == null) {
            return;
        }
        a(onGetResultListener);
        k.getInstance().a(str, str2);
    }

    @Override // com.eidlink.idocr.sdk.EidLinkSE
    public void release() {
        b0.a("release", b0.d);
        try {
            s.m = "";
            s.G = true;
            s.F = false;
            p.getInstance().a();
            q.c().a();
            this.a = null;
            s.X = 0;
        } catch (Exception e) {
            b0.a(e);
        }
    }

    @Override // com.eidlink.idocr.sdk.EidLinkSE
    public void setCustomSnValue(String str) {
        if (TextUtils.isEmpty(str) || str.length() > 17 || !d0.b(str)) {
            d(-13002);
            s.C = null;
        } else {
            s.C = str;
            s.A = true;
            s.z = 0;
        }
    }

    @Override // com.eidlink.idocr.sdk.EidLinkSE
    public boolean setDeviceType(int i) {
        b0.a("setDeviceType:" + i, b0.d);
        s.z = i;
        s.C = null;
        if (i == -1) {
            return true;
        }
        if (i != 1) {
            return (i != 0 || s.k == null || TextUtils.isEmpty(w.a())) ? false : true;
        }
        String strD = w.d();
        return (TextUtils.isEmpty(strD) || strD.contains("unknown") || strD.toUpperCase().equals("UNKNOWN")) ? false : true;
    }

    @Override // com.eidlink.idocr.sdk.EidLinkSE
    public void setGetDataFromSdk(boolean z) {
        b0.a("setGetDataFromSdk", b0.d);
        s.x = z;
    }

    @Override // com.eidlink.idocr.sdk.EidLinkSE
    public void setHttpReadTravelPort(int i) {
        s.N = i;
    }

    @Override // com.eidlink.idocr.sdk.EidLinkSE
    public void setNeedAddress(boolean z) {
        s.h = z;
    }

    @Override // com.eidlink.idocr.sdk.EidLinkSE
    public void setReadCount(int i) {
        b0.a("setReadCount--count", b0.d);
        if (i <= 0) {
            s.o = 3;
        } else if (i < 10) {
            s.o = i;
        } else {
            s.o = 3;
        }
    }

    @Override // com.eidlink.idocr.sdk.EidLinkSE
    public void setReadLength(int i) {
        b0.a("setReadLength--length", b0.d);
        if (i < 20 || i > 250) {
            d(-13009);
        } else {
            s.n = i;
        }
    }

    @Override // com.eidlink.idocr.sdk.EidLinkSE
    public void setReadPicture(boolean z) {
        b0.a("setReadPicture", b0.d);
        s.y = z;
    }

    @Override // com.eidlink.idocr.sdk.EidLinkSE
    public void setReadType(int i) {
        if (i == 0) {
            s.f = false;
        } else {
            s.f = true;
        }
    }

    @Override // com.eidlink.idocr.sdk.EidLinkSE
    public void setUseNewVersion(boolean z) {
        if (z) {
            s.S = 18;
            s.h = true;
        } else {
            s.S = 8;
            s.h = false;
        }
    }

    @Override // com.eidlink.idocr.sdk.EidLinkSE
    public String sm4Encrypt(String str) {
        StringBuffer stringBuffer = new StringBuffer();
        try {
            int length = str.length() / 2000;
            int i = 0;
            while (i < length + 1) {
                stringBuffer.append(EIDReadCardJNI.getInstance().encryptJNI(i == length ? str.substring(i * 2000) : str.substring(i * 2000, (i + 1) * 2000), 1, 26814));
                i++;
            }
        } catch (Exception unused) {
        }
        return stringBuffer.toString();
    }

    @Override // com.eidlink.idocr.sdk.EidLinkSE
    public void stopReadingCard() {
        if (s.F) {
            c(-56001);
            s.H = true;
            b0.a("读卡中，调用了手动关闭SDK方法", b0.d);
        }
    }

    @Override // com.eidlink.idocr.sdk.EidLinkSE
    public void eidSign(String str, OnGetResultListener onGetResultListener) {
        b0.a("eidSign--dataToBeDisplayed", b0.d);
        eidSign(null, str, onGetResultListener);
    }

    @Override // com.eidlink.idocr.sdk.EidLinkSE
    public void readIDCard(Tag tag, OnGetResultListener onGetResultListener) {
        b0.a("readIDCard--tag", b0.d);
        a(0, tag, onGetResultListener);
    }

    public final void a(String str, String str2, String str3, String str4, String str5, OnGetResultListener onGetResultListener) {
        b0.a("eidSignAuth--dataToSign", b0.d);
        if (onGetResultListener == null) {
            return;
        }
        a(onGetResultListener);
        k.getInstance().a(str, str2, str3, str4, str5);
    }

    @Override // com.eidlink.idocr.sdk.EidLinkSE
    public void eidAuth(String str, OnGetResultListener onGetResultListener) {
        b0.a("eidAuth--dataToBeDisplayed", b0.d);
        eidAuth(null, str, onGetResultListener);
    }

    @Override // com.eidlink.idocr.sdk.EidLinkSE
    public void eidIsOpen(Context context, boolean z, OnGetEidStatusListener onGetEidStatusListener) {
        b0.a("eidIsOpen", b0.d);
        o.getInstance().a(context.getApplicationContext(), z, onGetEidStatusListener);
    }

    @Override // com.eidlink.idocr.sdk.EidLinkSE
    public void readIDCard(int i, Intent intent, OnGetResultListener onGetResultListener) {
        b0.a("readIDCard--type--intent", b0.d);
        a(i, null, onGetResultListener, intent);
    }

    @Override // com.eidlink.idocr.sdk.EidLinkSE
    public void readIDCard(int i, Tag tag, OnGetResultListener onGetResultListener) {
        a(i, tag, onGetResultListener);
    }

    @Override // com.eidlink.idocr.sdk.EidLinkSE
    public void readIDCard(int i, EidLinkReadCardCallBack eidLinkReadCardCallBack, OnGetResultListener onGetResultListener) {
        b0.a("readIDCard--type--EidLinkReadCardCallBack", b0.d);
        if (s.F) {
            return;
        }
        b0.a("进行了一次读卡：", b0.c);
        if (onGetResultListener != null) {
            s.F = true;
            a(onGetResultListener);
            g.getInstance().a(i, eidLinkReadCardCallBack);
        }
    }

    @Override // com.eidlink.idocr.sdk.EidLinkSE
    public void readWalletEC(String str, String str2, String str3, OnGetResultListener onGetResultListener) {
        b0.a("readWalletEC--sequenceId:" + str, b0.d);
        if (onGetResultListener == null) {
            return;
        }
        a(onGetResultListener);
        k.getInstance().a(str, str2, str3);
    }

    public final void a(String str) {
        b0.a("setDeviceSn" + str, b0.c);
        if (TextUtils.isEmpty(str)) {
            s.C = null;
        } else if (str.length() > 17) {
            s.C = str.substring(str.length() - 17);
            s.z = 0;
        } else {
            s.C = str;
            s.z = 0;
        }
    }

    @Override // com.eidlink.idocr.sdk.EidLinkSE
    public void readWalletEC(String str, OnGetResultListener onGetResultListener) {
        b0.a("readWalletEC", b0.d);
        readWalletEC(null, str, onGetResultListener);
    }

    @Override // com.eidlink.idocr.sdk.EidLinkSE
    public void readTravel(Tag tag, String str, String str2, String str3, boolean z, OnGetResultListener onGetResultListener) {
        b0.a("readTravel--tag", b0.d);
        if (s.F) {
            return;
        }
        b0.a("进行了一次读卡：", b0.c);
        if (onGetResultListener != null) {
            s.F = true;
            a(onGetResultListener);
            s.G = false;
            if (!TextUtils.isEmpty(str)) {
                str = str.toUpperCase();
            }
            j.getInstance().a(tag, str, str2, str3, z);
        }
    }

    @Override // com.eidlink.idocr.sdk.EidLinkSE
    public void readTravel(String str, String str2, String str3, boolean z, EidLinkReadCardCallBack eidLinkReadCardCallBack, OnGetResultListener onGetResultListener) {
        b0.a("readTravel--tag", b0.d);
        if (s.F) {
            return;
        }
        b0.a("进行了一次读卡：", b0.c);
        if (onGetResultListener != null) {
            s.F = true;
            a(onGetResultListener);
            s.G = false;
            if (!TextUtils.isEmpty(str)) {
                str = str.toUpperCase();
            }
            j.getInstance().a(eidLinkReadCardCallBack, str, str2, str3, z);
        }
    }
}
