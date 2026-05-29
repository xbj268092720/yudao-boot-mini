package com.alipay.alipaysecuritysdk.api.service.impl;

import android.util.Log;
import com.alibaba.sdk.android.oss.signer.SignParameters;
import com.alipay.alipaysecuritysdk.api.service.LogService;
import com.mobile.auth.BuildConfig;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
public class BaseLogServiceImpl implements LogService {
    public static final int LEVEL_LOG_DEBUG = 1;
    public static final int LEVEL_LOG_ERROR = 3;
    public static final int LEVEL_LOG_INFO = 0;
    public static final int LEVEL_LOG_WARN = 2;
    private static final int MAX_LOG_SIZE = 10000;

    private static String getFileLineMethod() {
        StackTraceElement[] stackTrace = new Exception().getStackTrace();
        int length = stackTrace.length - 1;
        StringBuilder sb = new StringBuilder();
        while (true) {
            if (length <= 0) {
                break;
            }
            if (stackTrace[length - 1].getClassName().toLowerCase().contains(BuildConfig.FLAVOR_type)) {
                sb.append("(");
                sb.append(stackTrace[length].getFileName());
                sb.append(":");
                sb.append(stackTrace[length].getLineNumber());
                sb.append(")");
                sb.append(stackTrace[length].getMethodName());
                break;
            }
            length--;
        }
        return sb.toString();
    }

    private static void out(int i, String str, String str2, boolean z) {
        if (str2 != null && z) {
            for (String str3 : str2.split(SignParameters.NEW_LINE)) {
                for (String str4 : split(str3, 10000)) {
                    if (i == 0) {
                        Log.i(str, String.format("%-60s %s", getFileLineMethod(), str4));
                    } else if (i == 2) {
                        Log.w(str, String.format("%-60s %s", getFileLineMethod(), str4));
                    } else if (i != 3) {
                        Log.d(str, String.format("%-60s %s", getFileLineMethod(), str4));
                    } else {
                        Log.e(str, String.format("%-60s %s", getFileLineMethod(), str4));
                    }
                }
            }
        }
    }

    private static List<String> split(String str, int i) {
        ArrayList arrayList = new ArrayList();
        if (str.length() < i) {
            arrayList.add(str);
            return arrayList;
        }
        int i2 = 0;
        while (i2 < str.length()) {
            int length = i + i2;
            if (length >= str.length()) {
                length = str.length();
            }
            arrayList.add(str.substring(i2, length));
            i2 = length;
        }
        return arrayList;
    }

    @Override // com.alipay.alipaysecuritysdk.api.service.LogService
    public void d(String str, String str2) {
        out(1, str, str2, true);
    }

    @Override // com.alipay.alipaysecuritysdk.api.service.LogService
    public void e(String str, String str2) {
        out(3, str, str2, true);
    }

    @Override // com.alipay.alipaysecuritysdk.api.service.LogService
    public void i(String str, String str2) {
        out(0, str, str2, true);
    }

    @Override // com.alipay.alipaysecuritysdk.api.service.LogService
    public void w(String str, String str2) {
        out(2, str, str2, true);
    }

    @Override // com.alipay.alipaysecuritysdk.api.service.LogService
    public void e(String str, Throwable th) {
        for (StackTraceElement stackTraceElement : th.getStackTrace()) {
            out(3, str, "\t" + stackTraceElement.toString(), true);
        }
    }

    @Override // com.alipay.alipaysecuritysdk.api.service.LogService
    public void w(String str, Throwable th) {
        for (StackTraceElement stackTraceElement : th.getStackTrace()) {
            out(2, str, "\t" + stackTraceElement.toString(), true);
        }
    }

    @Override // com.alipay.alipaysecuritysdk.api.service.LogService
    public void e(String str, String str2, Throwable th) {
        out(3, str, str2, true);
        for (StackTraceElement stackTraceElement : th.getStackTrace()) {
            out(3, str, "\t" + stackTraceElement.toString(), true);
        }
    }
}
