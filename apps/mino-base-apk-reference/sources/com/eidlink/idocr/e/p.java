package com.eidlink.idocr.e;

import android.nfc.Tag;
import android.nfc.tech.IsoDep;
import android.nfc.tech.NfcB;
import java.io.IOException;

/* compiled from: MyNfcManager.java */
/* loaded from: classes.dex */
public class p extends l {
    public static p a;
    public static NfcB b;
    public static IsoDep c;

    /* compiled from: MyNfcManager.java */
    public static /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[r.values().length];
            a = iArr;
            try {
                iArr[r.NFC_B.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[r.NFC_ISO_DEP.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    public static p getInstance() {
        if (a == null) {
            synchronized (p.class) {
                if (a == null) {
                    a = new p();
                }
            }
        }
        return a;
    }

    public void a() {
        try {
            try {
                NfcB nfcB = b;
                if (nfcB != null && nfcB.isConnected()) {
                    b.close();
                }
                IsoDep isoDep = c;
                if (isoDep != null && isoDep.isConnected()) {
                    c.close();
                }
                if (b != null) {
                    b = null;
                }
            } catch (Exception e) {
                e.printStackTrace();
                if (b != null) {
                    b = null;
                }
                if (c != null) {
                }
            }
            if (c != null) {
                c = null;
            }
            b0.a("closeNFC", b0.d);
        } catch (Throwable th) {
            if (b != null) {
                b = null;
            }
            if (c != null) {
                c = null;
            }
            b0.a("closeNFC", b0.d);
            throw th;
        }
    }

    public boolean b(Tag tag) {
        for (int i = 0; i < tag.getTechList().length; i++) {
            if (tag.getTechList()[i].equals(IsoDep.class.getName())) {
                return true;
            }
        }
        return false;
    }

    public int a(r rVar, Tag tag) throws IOException {
        try {
            int i = a.a[rVar.ordinal()];
            if (i == 1) {
                NfcB nfcB = NfcB.get(tag);
                b = nfcB;
                nfcB.connect();
                return 0;
            }
            if (i != 2) {
                return 0;
            }
            IsoDep isoDep = IsoDep.get(tag);
            c = isoDep;
            isoDep.connect();
            c.setTimeout(15000);
            return 0;
        } catch (Exception unused) {
            return -53002;
        }
    }

    public byte[] a(r rVar, byte[] bArr) {
        IsoDep isoDep;
        int i = a.a[rVar.ordinal()];
        if (i != 1) {
            return (i == 2 && (isoDep = c) != null) ? isoDep.transceive(bArr) : bArr;
        }
        if (b == null) {
            return bArr;
        }
        b0.a("-----发出指令了----", b0.d);
        return b.transceive(bArr);
    }

    public boolean a(Tag tag) {
        for (int i = 0; i < tag.getTechList().length; i++) {
            if (tag.getTechList()[i].equals(NfcB.class.getName())) {
                return true;
            }
        }
        return false;
    }
}
