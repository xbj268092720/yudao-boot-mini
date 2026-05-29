package com.eidlink.idocr.e;

import android.content.Context;
import android.text.TextUtils;
import com.eidlink.idocr.sdk.listener.EidLinkReadCardCallBack;
import org.json.JSONObject;

/* compiled from: ParamsManager.java */
/* loaded from: classes.dex */
public class s {
    public static boolean A = false;
    public static boolean B = true;
    public static String C = null;
    public static JSONObject D = null;
    public static boolean E = true;
    public static boolean F = false;
    public static boolean G = false;
    public static boolean H = false;
    public static int I = 0;
    public static EidLinkReadCardCallBack J = null;
    public static String K = null;
    public static String L = null;
    public static int M = 0;
    public static int N = 0;
    public static int O = 0;
    public static String P = null;
    public static String Q = null;
    public static int R = 0;
    public static int S = 18;
    public static String T = null;
    public static boolean U = false;
    public static int V = 48810;
    public static String W = null;
    public static int X = 0;
    public static boolean Y = false;
    public static int a = 0;
    public static boolean b = false;
    public static boolean c = true;
    public static String d = null;
    public static int e = 0;
    public static boolean f = false;
    public static String g = "";
    public static boolean h = true;
    public static String i = null;
    public static boolean j = true;
    public static Context k = null;
    public static String l = "";
    public static String m = "";
    public static int n = 128;
    public static int o = 3;
    public static int p = 0;
    public static int q = 0;
    public static boolean r = false;
    public static int s = 0;
    public static String t = "";
    public static String u = null;
    public static String v = "100000";
    public static long w = 0;
    public static boolean x = false;
    public static boolean y = true;
    public static int z = -1;

    public static String a() {
        Context context;
        try {
            if (TextUtils.isEmpty(W) && (context = k) != null) {
                W = u.a(context);
            }
            return W;
        } catch (Exception unused) {
            return W;
        } catch (Throwable unused2) {
            return W;
        }
    }

    public static String b() {
        String strA = a();
        if (TextUtils.isEmpty(strA)) {
            return "FFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFF";
        }
        String strB = r0.b(strA.getBytes());
        if (strB.length() > 32) {
            strB = strB.substring(32);
        }
        b0.a("sm3Str" + strB, b0.c);
        return TextUtils.isEmpty(strB) ? "FFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFF" : strB.toUpperCase();
    }

    public static int c() {
        int i2;
        if (U || (i2 = S) == 0) {
            return 8;
        }
        return i2;
    }

    public static boolean d() {
        return p >= 0;
    }
}
