package com.eidlink.idocr.e;

import android.content.Context;
import android.text.TextUtils;
import androidx.vectordrawable.graphics.drawable.PathInterpolatorCompat;
import com.eidlink.idocr.sdk.bean.BusinessDataBean;
import com.eidlink.jni.EIDReadCardJNI;
import com.ypx.imagepicker.bean.ImageSet;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.ConnectException;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.net.SocketException;
import java.net.UnknownHostException;
import java.util.Arrays;

/* compiled from: NetManager.java */
/* loaded from: classes.dex */
public class q {
    public static q d;
    public Socket a;
    public OutputStream b = null;
    public InputStream c = null;

    /* compiled from: NetManager.java */
    public class a implements b {
        public a(q qVar) {
        }

        @Override // com.eidlink.idocr.e.b
        public void a(String str) {
        }

        @Override // com.eidlink.idocr.e.b
        public void a(String str, String str2) {
            b0.a("上传读卡监控成功" + str2, b0.c);
        }
    }

    public static q c() {
        if (d == null) {
            synchronized (q.class) {
                if (d == null) {
                    d = new q();
                }
            }
        }
        return d;
    }

    public void a() {
        b0.a("closeTcpsocket", b0.d);
        try {
            InputStream inputStream = this.c;
            if (inputStream != null) {
                inputStream.close();
            }
        } catch (IOException e) {
            b0.a("closeTcpsocket:" + e.getMessage(), b0.c);
        }
        try {
            OutputStream outputStream = this.b;
            if (outputStream != null) {
                outputStream.close();
            }
        } catch (IOException e2) {
            b0.a("closeTcpsocket:" + e2.getMessage(), b0.c);
        }
        try {
            Socket socket = this.a;
            if (socket != null) {
                socket.close();
            }
        } catch (IOException e3) {
            b0.a("closeTcpsocket:" + e3.getMessage(), b0.c);
        }
    }

    public int b() throws IOException {
        try {
            b0.a("TcpManager tcpInit  serverIP " + s.L + "    serverPort  " + s.M, b0.d);
            Socket socket = new Socket();
            this.a = socket;
            socket.connect(new InetSocketAddress(s.L, s.M), PathInterpolatorCompat.MAX_NUM_POINTS);
            if (!this.a.isConnected()) {
                b0.a("TcpManager  tcpInit timoconnect ", b0.d);
                this.a.connect(new InetSocketAddress(s.L, s.M), 2000);
            }
            this.a.setSoTimeout(5000);
            this.a.setTcpNoDelay(true);
            this.b = this.a.getOutputStream();
            this.c = this.a.getInputStream();
            return 0;
        } catch (ConnectException e) {
            b0.a("TcpManager  tcp init ConnectException： " + e.toString(), b0.c);
            return -20001;
        } catch (SocketException e2) {
            b0.a("TcpManager  tcp init SocketException： " + e2.toString(), b0.c);
            return -22003;
        } catch (UnknownHostException e3) {
            b0.a("TcpManager  tcp init UnknownHostException： " + e3.toString(), b0.c);
            return -20001;
        } catch (Exception e4) {
            b0.a("TcpManager  tcp init Exception： " + e4.toString(), b0.c);
            return -22003;
        }
    }

    public String c(byte[] bArr) throws IOException {
        String str = ImageSet.ID_ALL_MEDIA;
        byte[] bArr2 = new byte[1423];
        try {
            b0.a("    tcpSend   in    " + v.a(bArr), b0.c);
            try {
                Arrays.fill(bArr2, (byte) 0);
                a(this.b, bArr);
                this.a.setSoTimeout(5000);
                int i = this.c.read(bArr2);
                byte[] bArr3 = new byte[i];
                System.arraycopy(bArr2, 0, bArr3, 0, i);
                String strA = i != 0 ? n.a().a(v.a(bArr3)) : ImageSet.ID_ALL_MEDIA;
                b0.a(" eidSendOUT  st 2  " + strA, b0.c);
                b0.a("  tcpSend  st out  " + strA + "   relen   " + i, b0.c);
                str = strA;
            } catch (ConnectException unused) {
                str = "-20001";
            } catch (IOException unused2) {
                str = "-22003";
            } catch (Exception e) {
                try {
                    b0.a(" tcpSend Send OUT Exception:  " + e.toString(), b0.c);
                } catch (Exception unused3) {
                }
            }
        } catch (Exception unused4) {
            str = "";
        }
        a(str);
        return str;
    }

    public String a(int i, String str) throws IOException {
        String strEncryptJNI;
        if (s.R == s.V) {
            return "";
        }
        try {
            long jCurrentTimeMillis = System.currentTimeMillis() - s.w;
            b0.a("  sendSD  mreqid = " + s.m, b0.c);
            if (!TextUtils.isEmpty(s.m) && s.h && !TextUtils.isEmpty(s.i) && s.m.length() == 40) {
                s.m = s.m.substring(0, 18) + s.i + s.m.substring(20);
            }
            b0.a("  sendSD  mreqid = " + s.m, b0.c);
            s.w = f0.a(f0.b(s.w));
            Context context = s.k;
            String str2 = s.Q;
            String str3 = s.m;
            long j = s.w;
            int i2 = i;
            if (i2 == 999) {
                i2 = 0;
            }
            String strA = z.a(context, str2, str3, j, i2, jCurrentTimeMillis, str, s.s);
            b0.a("  sendSD  s11 = " + strA, b0.c);
            if ("0".equals(str)) {
                strEncryptJNI = EIDReadCardJNI.getInstance().encryptJNI("DBDBDDBB" + v.d(strA), 1, s.R);
            } else if ("1".equals(str)) {
                strEncryptJNI = EIDReadCardJNI.getInstance().encryptJNI("DBDBDDBB" + v.d(strA), 1, s.R);
            } else {
                strEncryptJNI = "DBDBDDBB" + EIDReadCardJNI.getInstance().encryptJNI(v.d(strA), 1, s.R);
            }
            b0.a("  sendSD  str = " + strEncryptJNI, b0.c);
            a(this.b, v.a(strEncryptJNI));
            this.c.read(new byte[10]);
        } catch (Exception e) {
            b0.a("sendSD:" + e.getMessage(), b0.c);
        }
        return "";
    }

    public h0 b(byte[] bArr) throws IOException {
        byte[] bArr2 = new byte[1423];
        b0.a("    eidSendOUT   in    " + v.a(bArr), b0.c);
        try {
            Arrays.fill(bArr2, (byte) 0);
            a(this.b, bArr);
            this.a.setSoTimeout(5000);
            int i = this.c.read(bArr2);
            b0.a(" eidSendOUT  relen   " + i + "     recv_buf  " + v.a(bArr2), b0.c);
            byte[] bArr3 = new byte[i];
            System.arraycopy(bArr2, 0, bArr3, 0, i);
            byte[] bArrSM4DecryptJNI = EIDReadCardJNI.getInstance().SM4DecryptJNI(v.a(bArr3), 0);
            b0.a(v.a(bArrSM4DecryptJNI), b0.c);
            b0.a("relen   relen    " + v.a(bArrSM4DecryptJNI), b0.c);
            b0.a(v.a(bArrSM4DecryptJNI), b0.c);
            return new i0().a(bArrSM4DecryptJNI);
        } catch (SocketException e) {
            b0.a(e);
            return null;
        } catch (Exception e2) {
            b0.a("eidSendOUT Exception:  " + e2.getMessage(), b0.c);
            return null;
        }
    }

    public void b(int i, String str) {
        BusinessDataBean businessDataBean;
        try {
            long jCurrentTimeMillis = System.currentTimeMillis() - s.w;
            if (!TextUtils.isEmpty(s.m) && s.h && !TextUtils.isEmpty(s.i) && s.m.length() == 40) {
                s.m = s.m.substring(0, 18) + s.i + s.m.substring(20);
            }
            String strA = z.a(s.k, s.Q, s.m, s.w, i == 999 ? 0 : i, jCurrentTimeMillis, str, s.s);
            b0.a("  sendSD  s11 = " + strA, b0.c);
            String strEncryptJNI = EIDReadCardJNI.getInstance().encryptJNI("DBDBDDBB" + v.d(strA), 1, s.R);
            b0.a("  sendSD  str = " + strEncryptJNI, b0.c);
            businessDataBean = new BusinessDataBean();
            businessDataBean.setBusiness_data(strEncryptJNI);
            businessDataBean.setBiz_time(f0.a(System.currentTimeMillis()));
            businessDataBean.setFlag("02");
            businessDataBean.setToken(e0.a(s.k, e0.c));
        } catch (Exception e) {
            e = e;
        }
        try {
            e.a(businessDataBean, new a(this));
        } catch (Exception e2) {
            e = e2;
            b0.a("sendSD:" + e.getMessage(), b0.c);
        }
    }

    public String a(byte[] bArr) throws IOException {
        String strA;
        int i;
        int i2;
        byte[] bArr2 = new byte[1423];
        byte[] bArr3 = new byte[2000];
        b0.a("    eidSendOUT   in    " + v.a(bArr), b0.c);
        int length = bArr.length;
        try {
            Arrays.fill(bArr2, (byte) 0);
            Arrays.fill(bArr3, (byte) 0);
            long jCurrentTimeMillis = System.currentTimeMillis();
            a(this.b, bArr);
            this.a.setSoTimeout(5000);
            this.a.setKeepAlive(true);
            this.a.setTcpNoDelay(true);
            if (length == 1104 && s.y && s.x) {
                b0.a("TCP   命中 读照片/返信息", b0.c);
                i2 = 0;
                do {
                    i = this.c.read(bArr2);
                    if (i == -1) {
                        break;
                    }
                    System.arraycopy(bArr2, 0, bArr3, i2, i);
                    i2 += i;
                    if (1296 <= i2) {
                        break;
                    }
                } while (i2 > 16);
            } else if ((length == 1104 && !s.y && s.x) || (length == 592 && s.x)) {
                b0.a("TCP   命中 不读照片/返信息", b0.c);
                i2 = 0;
                do {
                    i = this.c.read(bArr2);
                    if (i == -1) {
                        break;
                    }
                    System.arraycopy(bArr2, 0, bArr3, i2, i);
                    i2 += i;
                    if (272 <= i2) {
                        break;
                    }
                } while (i2 > 16);
            } else {
                b0.a("M   命中 其他", b0.c);
                i = this.c.read(bArr2);
                System.arraycopy(bArr2, 0, bArr3, 0, i);
                i2 = i + 0;
            }
            byte[] bArr4 = new byte[i2];
            System.arraycopy(bArr3, 0, bArr4, 0, i2);
            strA = n.a().a(v.a(bArr4));
            b0.a("  eidSendOUT  st out  " + strA + "   relen   " + i + "   etime  " + (System.currentTimeMillis() - jCurrentTimeMillis), b0.c);
        } catch (ConnectException unused) {
            strA = v.a("20001".getBytes());
        } catch (IOException unused2) {
            strA = v.a("22003".getBytes());
        } catch (Exception e) {
            b0.a("eidSendOUT Exception:  " + e.getMessage(), b0.c);
            strA = "";
        }
        b0.a("   st value  " + strA, b0.c);
        return strA;
    }

    public final void a(String str) {
        if (!s.h || TextUtils.isEmpty(str) || str.length() < 8 || !str.startsWith("000000")) {
            return;
        }
        s.i = str.substring(6, 8);
        b0.a("tag_address" + s.i, b0.c);
    }

    public final void a(OutputStream outputStream, byte[] bArr) throws IOException {
        if (bArr == null || outputStream == null) {
            return;
        }
        try {
            outputStream.write(bArr, 0, bArr.length);
            outputStream.flush();
        } catch (IOException e) {
            b0.a("tcpSend sendcardtran:" + e.getMessage(), b0.c);
        }
    }

    public int a(String str, String str2, String str3, long j, String str4) throws IOException {
        StringBuilder sb = new StringBuilder("04");
        sb.append(EIDReadCardJNI.getInstance().encryptJNI("", 2, s.R));
        sb.append("FFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFF");
        sb.append(v.d(str + str2 + str3));
        sb.append(f0.a(j));
        sb.append("00");
        sb.append(s.v);
        sb.append(str4);
        sb.append("0000");
        b0.a("timo  didtime" + s.t, b0.c);
        sb.append(s.t);
        sb.append(s.s);
        if (TextUtils.isEmpty(s.T)) {
            sb.append("46464646464646464646464646464646464646460");
        } else {
            sb.append(s.T + "0");
        }
        sb.append(s.b());
        b0.a("  timo   sendBizData     sb    " + sb.toString(), b0.c);
        String strA = a(v.a(sb.toString()));
        b0.a("     sendBizData     sb retu   " + strA, b0.c);
        if (!TextUtils.isEmpty(strA) && strA.startsWith("000000")) {
            return 0;
        }
        if (strA.equals("22003") || strA.equals("20002")) {
            strA = "-" + strA;
        }
        b0.a(" 错误码  resultStr  2 " + strA, b0.c);
        return Integer.parseInt(strA.replaceAll("F", "-"));
    }
}
