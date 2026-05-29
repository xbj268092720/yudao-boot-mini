package com.dtf.face.utils;

import android.content.Context;
import android.content.SharedPreferences;

/* loaded from: classes.dex */
public class LocalPreferencesUtil {
    private static SharedPreferences mSharedPreferences;

    public static boolean getBoolean(String str, boolean z) {
        SharedPreferences sharedPreferences = mSharedPreferences;
        return (sharedPreferences == null || str == null) ? z : sharedPreferences.getBoolean(str, z);
    }

    public static String getString(String str, String str2) {
        byte[] bArrBase64Decode;
        SharedPreferences sharedPreferences = mSharedPreferences;
        return (sharedPreferences == null || str == null || (bArrBase64Decode = MiscUtil.base64Decode(sharedPreferences.getString(str, str2))) == null) ? str2 : new String(bArrBase64Decode);
    }

    public static void init(Context context) {
        if (mSharedPreferences == null) {
            mSharedPreferences = context.getSharedPreferences("dtf_prefs", 0);
        }
    }

    public static void putBoolean(String str, boolean z) {
        SharedPreferences sharedPreferences = mSharedPreferences;
        if (sharedPreferences == null || str == null) {
            return;
        }
        SharedPreferences.Editor editorEdit = sharedPreferences.edit();
        editorEdit.putBoolean(str, z);
        editorEdit.apply();
    }

    public static void putString(String str, String str2) {
        SharedPreferences sharedPreferences = mSharedPreferences;
        if (sharedPreferences == null || str == null) {
            return;
        }
        SharedPreferences.Editor editorEdit = sharedPreferences.edit();
        if (str2 == null) {
            editorEdit.remove(str);
        } else {
            editorEdit.putString(str, MiscUtil.base64Encode(str2));
        }
        editorEdit.apply();
    }
}
