package com.mobile.auth.gatewayauth.detectnet;

import android.text.TextUtils;
import com.alibaba.sdk.android.oss.signer.SignParameters;
import com.mobile.auth.gatewayauth.ExceptionProcessor;
import face.security.device.api.FaceSecCode;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.InetAddress;
import java.net.UnknownHostException;

/* loaded from: classes2.dex */
public class d {
    public static c a(c cVar, String str) {
        String str2 = "unknown host";
        try {
            if (str.contains("0% packet loss")) {
                int iIndexOf = str.indexOf("/mdev = ");
                int iIndexOf2 = str.indexOf(" ms\n", iIndexOf);
                if (iIndexOf != -1 && iIndexOf2 != -1) {
                    String[] strArrSplit = str.substring(iIndexOf + 8, iIndexOf2).split("/");
                    cVar.a(true);
                    cVar.a((int) Float.parseFloat(strArrSplit[1]));
                    return cVar;
                }
                str2 = "Error: " + str;
            } else if (str.contains("100% packet loss")) {
                str2 = "100% packet loss";
            } else if (str.contains("% packet loss")) {
                str2 = "partial packet loss";
            } else if (!str.contains("unknown host")) {
                str2 = "unknown error in getPingStats";
            }
            cVar.b(str2);
            cVar.a(FaceSecCode.SC_NETWORK_ERROR);
            return cVar;
        } catch (Throwable th) {
            try {
                ExceptionProcessor.processException(th);
                return null;
            } catch (Throwable th2) {
                ExceptionProcessor.processException(th2);
                return null;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00e2 A[Catch: all -> 0x012d, TRY_LEAVE, TryCatch #7 {all -> 0x012d, blocks: (B:3:0x0001, B:5:0x000c, B:7:0x0027, B:9:0x002d, B:10:0x0047, B:12:0x0058, B:17:0x0067, B:18:0x008c, B:29:0x00b4, B:33:0x00c5, B:34:0x00cf, B:36:0x00de, B:35:0x00d3, B:38:0x00e2, B:39:0x00f0, B:41:0x00f6, B:45:0x0104, B:44:0x0101, B:28:0x0098, B:15:0x0061, B:48:0x010e), top: B:62:0x0001, inners: #4, #6 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static c a(String str, int i) {
        Process processExec;
        int iExitValue;
        c cVarA;
        String str2;
        try {
            if (TextUtils.isEmpty(str)) {
                c cVar = new c();
                cVar.a(str).b("网络地址为空").a(10001).a(false).a(-1L);
                return cVar;
            }
            try {
                InetAddress byName = InetAddress.getByName(str);
                if (byName == null) {
                    new c().a(str).b("地址初始化失败").a(10001).a(false).a(-1L);
                }
                StringBuilder sb = new StringBuilder();
                Runtime runtime = Runtime.getRuntime();
                String hostAddress = byName.getHostAddress();
                String str3 = "ping";
                if (hostAddress == null) {
                    hostAddress = byName.getHostName();
                } else if (b.c(hostAddress)) {
                    str3 = "ping6";
                }
                try {
                    processExec = runtime.exec(str3 + " -c 1 -W " + i + " " + hostAddress);
                } catch (IOException | InterruptedException e) {
                    e = e;
                    processExec = null;
                }
                try {
                    processExec.waitFor();
                } catch (IOException e2) {
                    e = e2;
                    new c().a(str).b(e.getMessage()).a(FaceSecCode.SC_UNKNOWN_ERROR).a(false).a(-1L);
                    iExitValue = processExec.exitValue();
                    c cVar2 = new c();
                    cVar2.a(str);
                    if (iExitValue != 0) {
                    }
                } catch (InterruptedException e3) {
                    e = e3;
                    new c().a(str).b(e.getMessage()).a(FaceSecCode.SC_UNKNOWN_ERROR).a(false).a(-1L);
                    iExitValue = processExec.exitValue();
                    c cVar22 = new c();
                    cVar22.a(str);
                    if (iExitValue != 0) {
                    }
                }
                iExitValue = processExec.exitValue();
                c cVar222 = new c();
                cVar222.a(str);
                if (iExitValue != 0) {
                    if (iExitValue != 1) {
                        cVarA = cVar222.a(false).a(FaceSecCode.SC_UNKNOWN_ERROR);
                        str2 = "failed, exit = 2";
                    } else {
                        cVarA = cVar222.a(false).a(FaceSecCode.SC_UNKNOWN_ERROR);
                        str2 = "failed, exit = 1";
                    }
                    cVarA.b(str2);
                    processExec.destroy();
                    return cVar222;
                }
                BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(processExec.getInputStream()));
                while (true) {
                    try {
                        String line = bufferedReader.readLine();
                        if (line == null) {
                            break;
                        }
                        sb.append(line).append(SignParameters.NEW_LINE);
                    } catch (IOException e4) {
                        e4.printStackTrace();
                    }
                }
                return a(cVar222, sb.toString());
            } catch (UnknownHostException e5) {
                c cVar3 = new c();
                cVar3.a(str).b(e5.getMessage()).a(FaceSecCode.SC_NOT_PERMISSION).a(false).a(-1L);
                return cVar3;
            }
        } catch (Throwable th) {
            try {
                ExceptionProcessor.processException(th);
                return null;
            } catch (Throwable th2) {
                ExceptionProcessor.processException(th2);
                return null;
            }
        }
    }
}
