package com.eidlink.idocr.e;

import java.util.regex.Pattern;

/* compiled from: EidMatchUtil.java */
/* loaded from: classes.dex */
public class d0 {
    public static boolean a(String str) {
        return str.matches("[0-9]+");
    }

    public static boolean b(String str) {
        return Pattern.compile("[0-9A-Za-z]+").matcher(str).matches();
    }

    public static boolean c(String str) {
        return str.matches("^(?=.*[.:])[\\u4E00-\\u9FA5a-zA-Z0-9\\-.:]+$");
    }
}
