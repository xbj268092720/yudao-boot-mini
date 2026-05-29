package com.eidlink.idocr.e;

import android.text.TextUtils;
import android.util.Log;
import com.eidlink.idocr.sdk.listener.EidLogCallBack;

/* compiled from: EidLog.java */
/* loaded from: classes.dex */
public class b0 {
    public static boolean a = false;
    public static boolean b = false;
    public static int c = -1;
    public static int d;
    public static EidLogCallBack e;

    public static void a(String str) {
    }

    public static void a(String str, int i) {
        EidLogCallBack eidLogCallBack;
        if (TextUtils.isEmpty(str)) {
            return;
        }
        if (b && (eidLogCallBack = e) != null && i >= 0) {
            eidLogCallBack.onLog(str);
        }
        if (a) {
            while (str.length() > 1994) {
                Log.e("eidlink", str.substring(0, 1994));
                str = str.substring(1994);
            }
            Log.e("eidlink", str);
            try {
                if (s.b) {
                    a(str);
                }
            } catch (Exception unused) {
            }
        }
    }

    public static void a(Exception exc) {
        EidLogCallBack eidLogCallBack;
        if (!b || (eidLogCallBack = e) == null) {
            return;
        }
        eidLogCallBack.onException(exc);
    }
}
