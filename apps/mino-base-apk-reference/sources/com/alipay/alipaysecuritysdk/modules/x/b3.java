package com.alipay.alipaysecuritysdk.modules.x;

import com.alipay.edge.face.EdgeException;
import com.alipay.edge.impl.EdgeNativeImplBridge;
import java.util.HashMap;

/* compiled from: CryptoComponent.java */
/* loaded from: classes.dex */
public class b3 implements c3 {
    public static final Object a = new Object();
    public boolean b = false;

    @Override // com.alipay.alipaysecuritysdk.modules.x.c3
    public byte[] a(byte[] bArr) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        try {
            try {
                if (this.b) {
                    return (byte[]) EdgeNativeImplBridge.scpInvokeEvent(-1791144970, bArr);
                }
                z.a.e("SEC_SDK-ttm", "Dynamic decrypt fail: ", new EdgeException(3));
                HashMap map = new HashMap();
                map.put("stee_use_time", String.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
                map.put("stee_rtv", String.valueOf(3));
                map.put("stee_data_len", String.valueOf(bArr.length));
                h.a("stee", "uncopy_dec", map);
                return null;
            } catch (EdgeException e) {
                int errorCode = e.getErrorCode();
                if (errorCode != 0) {
                    z.a.e("SEC_SDK-ttm", "Dynamic decrypt fail: ", new EdgeException(errorCode));
                }
                HashMap map2 = new HashMap();
                map2.put("stee_use_time", String.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
                map2.put("stee_rtv", String.valueOf(errorCode));
                map2.put("stee_data_len", String.valueOf(bArr.length));
                h.a("stee", "uncopy_dec", map2);
                return null;
            }
        } finally {
            HashMap map3 = new HashMap();
            map3.put("stee_use_time", String.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
            map3.put("stee_rtv", String.valueOf(0));
            map3.put("stee_data_len", String.valueOf(bArr.length));
            h.a("stee", "uncopy_dec", map3);
        }
    }

    @Override // com.alipay.alipaysecuritysdk.modules.x.d3
    public int b() {
        if (this.b) {
            return 0;
        }
        synchronized (a) {
            int iC = c();
            if (iC != 0) {
                return iC;
            }
            this.b = true;
            return iC;
        }
    }

    public final int c() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        int i = 0;
        try {
            try {
                int iIntValue = ((Integer) EdgeNativeImplBridge.scpInvokeEvent(314226050, new Object[0])).intValue();
                if (iIntValue != 2009 && iIntValue != 2010 && iIntValue != 2011) {
                    i = iIntValue;
                }
                HashMap map = new HashMap();
                map.put("stee_use_time", String.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
                map.put("stee_rtv", String.valueOf(iIntValue));
                h.a("stee", "crypto_init", map);
                return i;
            } catch (EdgeException e) {
                int errorCode = e.getErrorCode();
                HashMap map2 = new HashMap();
                map2.put("stee_use_time", String.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
                map2.put("stee_rtv", String.valueOf(0));
                h.a("stee", "crypto_init", map2);
                return errorCode;
            }
        } catch (Throwable th) {
            HashMap map3 = new HashMap();
            map3.put("stee_use_time", String.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
            map3.put("stee_rtv", String.valueOf(0));
            h.a("stee", "crypto_init", map3);
            throw th;
        }
    }

    @Override // com.alipay.alipaysecuritysdk.modules.x.c3
    public byte[] b(byte[] bArr) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        try {
            try {
                if (!this.b) {
                    z.a.e("SEC_SDK-ttm", "dynamic encrypt fail: ", new EdgeException(3));
                    HashMap map = new HashMap();
                    map.put("stee_use_time", String.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
                    map.put("stee_rtv", String.valueOf(3));
                    map.put("stee_data_len", String.valueOf(bArr.length));
                    h.a("stee", "uncopy_enc", map);
                    return null;
                }
                return (byte[]) EdgeNativeImplBridge.scpInvokeEvent(-607803491, bArr);
            } catch (EdgeException e) {
                int errorCode = e.getErrorCode();
                if (errorCode != 0) {
                    z.a.e("SEC_SDK-ttm", "dynamic encrypt fail: ", new EdgeException(errorCode));
                }
                HashMap map2 = new HashMap();
                map2.put("stee_use_time", String.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
                map2.put("stee_rtv", String.valueOf(errorCode));
                map2.put("stee_data_len", String.valueOf(bArr.length));
                h.a("stee", "uncopy_enc", map2);
                return null;
            }
        } finally {
            HashMap map3 = new HashMap();
            map3.put("stee_use_time", String.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
            map3.put("stee_rtv", String.valueOf(0));
            map3.put("stee_data_len", String.valueOf(bArr.length));
            h.a("stee", "uncopy_enc", map3);
        }
    }

    @Override // com.alipay.alipaysecuritysdk.modules.x.d3
    public void a() {
        try {
            EdgeNativeImplBridge.scpInvokeEvent(-1413028800, new Object[0]);
        } catch (EdgeException e) {
            e.printStackTrace();
        }
    }
}
