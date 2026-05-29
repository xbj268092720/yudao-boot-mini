package com.eidlink.idocr.e;

import android.nfc.Tag;
import android.text.TextUtils;
import android.util.Base64;
import cn.eid.mobile.opensdk.authapi.ReqParams;
import cn.eid.mobile.opensdk.authapi.StringResult;
import cn.eid.mobile.opensdk.authapi.TeIDAbilitiesTag;
import cn.eid.mobile.opensdk.authapi.TeIDAuthEngine;
import cn.eid.mobile.opensdk.authapi.TeIDInfo;
import cn.eid.mobile.opensdk.authapi.TeIDResultCode;
import cn.eid.mobile.opensdk.authapi.TeIDStatus;
import cn.eid.mobile.opensdk.authapi.TeIDStatusList;
import cn.eid.mobile.opensdk.authapi.TeIDType;
import com.eidlink.idocr.sdk.bean.EidlinkResult;
import com.eidlink.jni.EIDReadCardJNI;
import com.google.common.primitives.SignedBytes;
import java.io.IOException;
import net.sf.scuba.smartcards.ISO7816;
import net.sf.scuba.smartcards.ISOFileInfo;

/* compiled from: ReadECCardManager.java */
/* loaded from: classes.dex */
public class h extends l {
    public static h b;
    public h0 a;

    /* compiled from: ReadECCardManager.java */
    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() throws IOException {
            String strC = h.this.c();
            b0.a("appeid" + strC, b0.c);
            if (TextUtils.isEmpty(strC)) {
                h.this.onFailed(-99012);
                return;
            }
            int iB = q.c().b();
            if (iB != 0) {
                h.this.onFailed(iB);
                return;
            }
            b0.a("tcp连接状态:" + iB, b0.d);
            long jCurrentTimeMillis = System.currentTimeMillis();
            s.m = a0.f();
            if (TextUtils.isEmpty(s.m)) {
                h.this.onFailed(-13002);
                return;
            }
            EidlinkResult eidlinkResult = new EidlinkResult(s.m);
            int iA = h.this.a(s.Q, strC, s.m, s.l + v.a(32 - s.l.length()), jCurrentTimeMillis);
            b0.a("  while 2 flag  " + iA, b0.c);
            if (iA > 0) {
                b0.a("getAppeidCode success" + iA, b0.d);
                h.this.onSuccess(eidlinkResult);
            } else {
                b0.a("getAppeidCode failed" + iA, b0.d);
                h.this.onFailed(iA);
            }
        }
    }

    public static h getInstance() {
        if (b == null) {
            synchronized (h.class) {
                if (b == null) {
                    b = new h();
                }
            }
        }
        return b;
    }

    public h0 b() {
        h0 h0Var = this.a;
        if (h0Var != null) {
            return h0Var;
        }
        return null;
    }

    public final String c() {
        TeIDAuthEngine teIDAuthEngineEID_GetInstance = TeIDAuthEngine.eID_GetInstance(s.k);
        ReqParams reqParams = new ReqParams();
        TeIDStatusList teIDStatusList = new TeIDStatusList();
        if (TeIDResultCode.RC_00.getIndex() != teIDAuthEngineEID_GetInstance.eID_GeteIDStatusList(reqParams, teIDStatusList)) {
            b0.a("eID状况列表为空：" + teIDAuthEngineEID_GetInstance.eID_GetLastError(), b0.c);
            return "";
        }
        b0.a("eID状况列表如下：\n\n", b0.c);
        int i = 1;
        for (TeIDStatus teIDStatus : teIDStatusList.statusList) {
            int i2 = i + 1;
            b0.a("eID载体 " + i + " ---->\n\n", b0.c);
            b0.a("eID载体设备/厂商标识：" + teIDStatus.getIssuer() + "\n\n", b0.c);
            TeIDType teIDType = teIDStatus.geteIDType();
            if (teIDType != null) {
                b0.a("eID通信类型：" + teIDType.toString() + "\n\n", b0.c);
            } else {
                b0.a("eID通信类型：无" + teIDType.toString() + "\n\n", b0.c);
            }
            TeIDAbilitiesTag teIDAbilitiesTag = teIDStatus.geteIDAbilitiesTag();
            if (teIDAbilitiesTag != null) {
                b0.a("eID能力标识：" + teIDAbilitiesTag.getMeaning() + "(" + teIDAbilitiesTag.toString() + " | 0x" + Long.toHexString(teIDAbilitiesTag.getIndex()) + ")" + teIDType.toString() + "\n\n", b0.c);
            } else {
                b0.a("eID能力标识：无\n\n", b0.c);
            }
            if (TeIDResultCode.RC_00.getIndex() == teIDAuthEngineEID_GetInstance.eID_GeteIDAppReqCode(teIDStatus, new StringResult())) {
                TeIDInfo teIDInfo = teIDStatus.geteIDInfo();
                if (teIDInfo != null) {
                    b0.a("eID载体相关信息：" + teIDInfo.toJSONString() + "\n\n", b0.c);
                    return teIDInfo.getIdcarrier();
                }
                b0.a("eID载体相关信息：无：\n\n", b0.c);
            } else {
                b0.a("eID应用请求码获取失败：" + teIDAuthEngineEID_GetInstance.eID_GetLastError() + "\n\n", b0.c);
            }
            i = i2;
        }
        return "";
    }

    public synchronized void a(Tag tag) {
        b0.a("读取ECCard", b0.d);
        s.T = null;
        s.E = true;
        s.H = false;
        s.q = 0;
        s.I = 2;
        try {
            if (p.c == null) {
                int iA = p.getInstance().a(r.NFC_ISO_DEP, tag);
                if (iA == 0) {
                    s.w = System.currentTimeMillis();
                    b0.a("NfcReadECCard--mlen:" + s.n + "   mip " + s.L, b0.c);
                    g.getInstance().a();
                } else {
                    onFailed(iA);
                }
            }
        } catch (Exception e) {
            onFailed(-93003);
            b0.a(e);
        }
    }

    public final int b(String str) {
        String strReplace;
        String[] strArrSplit = str.split(com.alipay.sdk.m.y.l.b);
        String str2 = strArrSplit[0];
        String str3 = strArrSplit[1];
        b0.a(" incmd " + str2, b0.c);
        b0.a("outcmd  " + str3, b0.c);
        byte[] bArrDecode = Base64.decode(str3, 2);
        b0.a("out cmd    = " + v.a(bArrDecode), b0.c);
        String str4 = new String(bArrDecode, "UTF-8");
        b0.a("out cam hex : ".concat(str4), b0.c);
        byte[] bArrApduFun = EIDReadCardJNI.getInstance().apduFun(v.a(str4), true);
        b0.a("out cmd  " + v.a(bArrApduFun), b0.c);
        if (bArrApduFun[bArrApduFun.length - 2] != -112 && bArrApduFun[bArrApduFun.length - 3] != -112) {
            return -33001;
        }
        byte[] bArrDecode2 = Base64.decode(str2, 2);
        b0.a("in cmd    = " + v.a(bArrDecode2), b0.c);
        String str5 = new String(bArrDecode2, "UTF-8");
        b0.a("change Hex : ".concat(str4), b0.c);
        byte[] bArrApduFun2 = EIDReadCardJNI.getInstance().apduFun(v.a(str5), true);
        b0.a("in cmd  response   " + v.a(bArrApduFun2), b0.c);
        String strA = v.a(bArrApduFun2);
        if (strA.contains("9000698500")) {
            strReplace = strA.replace("9000698500", "");
        } else if (strA.contains("900000")) {
            strReplace = strA.replace("900000", "");
        } else {
            if (!strA.contains("9000")) {
                return -13012;
            }
            strReplace = strA.replace("9000", "");
        }
        return a(Base64.encodeToString(v.a(strReplace), 2));
    }

    public int a(String str, String str2, String str3, long j) {
        int iA;
        try {
            b0.a(" ------------------------  电子 证照 start ------------------------- ", b0.d);
            iA = n.a().a(str, str2, str3, j);
        } catch (Exception e) {
            e = e;
        }
        try {
            if (iA == 0) {
                byte[] bArr = {0, -92, 4, 0, 8, ISOFileInfo.A0, 0, 0, 0, 3, 69, 73, ISO7816.INS_REHABILITATE_CHV};
                byte[] bArr2 = {0, -92, 0, 0, 2, SignedBytes.MAX_POWER_OF_TWO, 0};
                byte[] bArr3 = {0, ISO7816.INS_READ_BINARY, 0, 8, 8};
                byte[] bArr4 = {0, -124, 0, 0, 16};
                byte[] bArrApduFun = EIDReadCardJNI.getInstance().apduFun(bArr, true);
                if (bArrApduFun.length > 4 && (bArrApduFun[bArrApduFun.length - 2] == -112 || bArrApduFun[bArrApduFun.length - 3] == -112)) {
                    b0.a("   apdu   return       " + v.a(bArrApduFun) + "  out.length " + bArrApduFun.length + " out.length-1=" + ((int) bArrApduFun[bArrApduFun.length - 2]) + " out.length=" + ((int) bArrApduFun[bArrApduFun.length - 2]) + " out.length-3=" + ((int) bArrApduFun[bArrApduFun.length - 3]), b0.c);
                    byte[] bArrApduFun2 = EIDReadCardJNI.getInstance().apduFun(bArr2, true);
                    b0.a("      apdu1   return      " + v.a(bArrApduFun2), b0.c);
                    if (bArrApduFun2[bArrApduFun2.length - 2] != -112 && bArrApduFun2[bArrApduFun2.length - 3] != -112) {
                        b0.a("readEC错误2", b0.c);
                        return -13012;
                    }
                    byte[] bArrApduFun3 = EIDReadCardJNI.getInstance().apduFun(bArr3, true);
                    b0.a("      apdu2   return      " + v.a(bArrApduFun3), b0.c);
                    if (bArrApduFun3[bArrApduFun3.length - 2] != -112 && bArrApduFun3[bArrApduFun3.length - 3] != -112) {
                        b0.a("readEC错误1", b0.c);
                        return -13012;
                    }
                    byte[] bArr5 = new byte[8];
                    System.arraycopy(bArrApduFun3, 0, bArr5, 0, 8);
                    String strEncodeToString = Base64.encodeToString(bArr5, 2);
                    b0.a("    idcc    " + strEncodeToString, b0.c);
                    byte[] bArrApduFun4 = EIDReadCardJNI.getInstance().apduFun(bArr4, true);
                    b0.a("      apdu3   return      " + v.a(bArrApduFun4), b0.c);
                    if (bArrApduFun4[bArrApduFun4.length - 2] != -112 && bArrApduFun4[bArrApduFun4.length - 3] != -112) {
                        b0.a("readEC错误", b0.c);
                        return -13012;
                    }
                    byte[] bArr6 = new byte[16];
                    System.arraycopy(bArrApduFun4, 0, bArr6, 0, 16);
                    String strA = v.a(bArr6);
                    b0.a("    random    " + strA, b0.c);
                    String strA2 = q.c().a(v.a(v.d(strEncodeToString + com.alipay.sdk.m.y.l.b + strA)));
                    b0.a("   result        " + strA2, b0.c);
                    String strC = v.c(strA2);
                    b0.a("   resultStr        " + strC, b0.c);
                    if (!TextUtils.isEmpty(strC) && strC.length() > 10) {
                        return b(strC);
                    }
                    b0.a(" 错误码  resultStr  2 " + strC, b0.c);
                    if (strC.equals("22003") || strC.equals("20002")) {
                        strC = "-" + strC;
                    }
                    b0.a(" 错误码  resultStr  2 " + strC, b0.c);
                    return Integer.parseInt(strC.replaceAll("F", "-"));
                }
                b0.a("readEC错误3", b0.c);
                return -13012;
            }
            b0.a("readEC错误4:" + iA, b0.c);
            return iA;
        } catch (Exception e2) {
            e = e2;
            b0.a(e);
            return -13012;
        }
    }

    public void a() {
        b0.a("~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~获取appeidcode~~~~~~~~~~~~~~~~~~~~~~~~~~~~~ip:" + s.L, b0.d);
        new Thread(new a()).start();
    }

    public int a(String str, String str2, String str3, String str4, long j) {
        try {
            b0.a(" ------------------------  获取appeidcode start ------------------------- ", b0.d);
            int iB = n.a().b(str, str3, str4, j);
            if (iB != 0) {
                return iB;
            }
            String strEidSendOUT = EIDReadCardJNI.getInstance().eidSendOUT(v.a(EIDReadCardJNI.getInstance().encryptJNI(v.d(str2), 1, s.R)));
            if (TextUtils.isEmpty(strEidSendOUT)) {
                return -99012;
            }
            if (strEidSendOUT.equals("3230303032")) {
                return -20002;
            }
            if (strEidSendOUT.equals("3232303033")) {
                return -22003;
            }
            String strC = v.c(v.a(EIDReadCardJNI.getInstance().SM4DecryptJNI(strEidSendOUT, 0)));
            b0.a("  resultStr   " + strC, b0.d);
            if (!TextUtils.isEmpty(strC) && strC.equals("ffffff000c8600900021fefe")) {
                return 999;
            }
            if (strC.equals("22003") || strC.equals("20002")) {
                strC = "-" + strC;
            }
            b0.a(" 错误码  resultStr  datas2 " + strC, b0.d);
            if (!TextUtils.isEmpty(strC) && !TextUtils.isEmpty(strC.replaceAll("F", "-"))) {
                return Integer.parseInt(strC.replaceAll("F", "-"));
            }
            b0.a("getAppeidCode:返回为空" + strC, b0.d);
            return -99012;
        } catch (Exception e) {
            b0.a(e);
            return -99012;
        }
    }

    public final int a(String str) throws NumberFormatException {
        try {
            byte[] bArrApduFun = EIDReadCardJNI.getInstance().apduFun(new byte[]{0, -92, 0, 0, 2, SignedBytes.MAX_POWER_OF_TWO, 1}, true);
            b0.a("CipherData返回   " + v.a(bArrApduFun), b0.c);
            if (bArrApduFun[bArrApduFun.length - 2] != -112 && bArrApduFun[bArrApduFun.length - 3] != -112) {
                return -13012;
            }
            byte[] bArrApduFun2 = EIDReadCardJNI.getInstance().apduFun(new byte[]{0, ISO7816.INS_READ_BINARY, 0, 0, 2}, true);
            b0.a("CipherData数据返回   " + v.a(bArrApduFun2), b0.c);
            if (bArrApduFun2[bArrApduFun2.length - 2] != -112 && bArrApduFun2[bArrApduFun2.length - 3] != -112) {
                return -13012;
            }
            byte[] bArr = new byte[2];
            System.arraycopy(bArrApduFun2, 0, bArr, 0, 2);
            int i = Integer.parseInt(v.a(bArr), 16);
            b0.a("  输出 去90  datalenth= " + i, b0.c);
            return a(i, str);
        } catch (Exception e) {
            b0.a(e);
            return -13012;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:68:0x01e4 A[EDGE_INSN: B:68:0x01e4->B:34:0x01e4 BREAK  A[LOOP:0: B:3:0x0009->B:69:?], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:69:? A[LOOP:0: B:3:0x0009->B:69:?, LOOP_END, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int a(int i, String str) throws IOException {
        char c;
        String str2;
        String str3;
        byte[] bArr = new byte[i];
        int i2 = i / 128;
        int i3 = 0;
        while (2 < i) {
            int i4 = i3 * 128;
            Integer numValueOf = Integer.valueOf(2 + i4);
            if (i - numValueOf.intValue() < 128) {
                Integer numValueOf2 = Integer.valueOf((i - numValueOf.intValue()) + 2);
                b0.a("last  " + numValueOf2, b0.c);
                String hexString = Integer.toHexString(numValueOf.intValue());
                String hexString2 = Integer.toHexString(numValueOf2.intValue());
                b0.a("sss  " + hexString, b0.c);
                if (hexString2.length() == 1) {
                    str3 = "00B00" + hexString + "0" + Integer.toHexString(numValueOf2.intValue());
                } else {
                    str3 = "00B00" + hexString + Integer.toHexString(numValueOf2.intValue());
                }
                b0.a("apdu    " + str3, b0.c);
                byte[] bArrApduFun = EIDReadCardJNI.getInstance().apduFun(v.a(str3), true);
                b0.a("getData数据返回   " + v.a(bArrApduFun), b0.c);
                if (v.a(bArrApduFun).contains("900000")) {
                    System.arraycopy(bArrApduFun, 0, bArr, i4, bArrApduFun.length - 3);
                } else {
                    if (!v.a(bArrApduFun).contains("9000")) {
                        c = 52524;
                        break;
                    }
                    System.arraycopy(bArrApduFun, 0, bArr, i4, bArrApduFun.length - 2);
                }
                i3++;
                b0.a("num " + i3 + "  data " + v.a(bArr), b0.c);
                if (i2 >= i3) {
                    break;
                }
            } else {
                String hexString3 = Integer.toHexString(numValueOf.intValue());
                if (hexString3.length() == 1) {
                    str2 = "00B0000" + hexString3 + "80";
                } else if (hexString3.length() == 3) {
                    str2 = "00B00" + hexString3 + "80";
                } else {
                    str2 = "00B000" + hexString3 + "80";
                }
                b0.a("apdu    " + str2, b0.c);
                byte[] bArrApduFun2 = EIDReadCardJNI.getInstance().apduFun(v.a(str2), true);
                b0.a("apdu  " + str2 + "getData数据返回   " + v.a(bArrApduFun2), b0.c);
                if (v.a(bArrApduFun2).contains("900000")) {
                    System.arraycopy(bArrApduFun2, 0, bArr, i4, bArrApduFun2.length - 3);
                } else {
                    if (!v.a(bArrApduFun2).contains("9000")) {
                        c = 52524;
                        break;
                    }
                    System.arraycopy(bArrApduFun2, 0, bArr, i4, bArrApduFun2.length - 2);
                }
                i3++;
                b0.a("num " + i3 + "  data " + v.a(bArr), b0.c);
                if (i2 >= i3) {
                }
            }
        }
        c = 0;
        if (c != 0) {
            return -13012;
        }
        String str4 = str + com.alipay.sdk.m.y.l.b + Base64.encodeToString(bArr, 2);
        b0.a("     getData   s " + str4, b0.c);
        String strSubstring = str4.substring(0, str4.length() / 2);
        String strSubstring2 = str4.substring(str4.length() / 2);
        b0.a("     arrStr    " + strSubstring, b0.c);
        b0.a("     arrStr2    " + strSubstring2, b0.c);
        String strC = v.c(EIDReadCardJNI.getInstance().eidSendOUT(v.a(v.d(strSubstring))));
        b0.a("  resultStrData   " + strC, b0.c);
        if (!TextUtils.isEmpty(strC) && strC.startsWith("000000")) {
            if (s.x) {
                this.a = q.c().b(v.a(v.d(strSubstring2)));
                b0.a(" eidSendOUT  st data  " + this.a.toString(), b0.c);
                return 999;
            }
            String strA = q.c().a(v.a(v.d(strSubstring2)));
            b0.a("     getData   retu1 " + strA, b0.c);
            b0.a(" ------------------------  电子 证照 end ------------------------- ", b0.d);
            String strC2 = v.c(strA);
            b0.a("  resultStr1==   " + strC2, b0.c);
            if (!TextUtils.isEmpty(strC2) && strC2.equals("ffffff000c8600900021fefe")) {
                return 999;
            }
            if (strC2.equals("22003") || strC2.equals("20002")) {
                String str5 = "-" + strC;
            }
            b0.a(" 错误码  resultStr  datas2 " + strC2, b0.d);
            return Integer.parseInt(strC2.replaceAll("F", "-"));
        }
        if (strC.equals("22003") || strC.equals("20002")) {
            strC = "-" + strC;
        }
        b0.a(" 错误码  resultStr  datas1 " + strC, b0.c);
        return Integer.parseInt(strC.replaceAll("F", "-"));
    }
}
