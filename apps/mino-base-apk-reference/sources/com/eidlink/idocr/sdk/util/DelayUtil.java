package com.eidlink.idocr.sdk.util;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.util.Log;
import androidx.vectordrawable.graphics.drawable.PathInterpolatorCompat;
import com.eidlink.idocr.e.b0;
import com.eidlink.idocr.e.s;
import com.eidlink.idocr.e.v;
import com.eidlink.idocr.sdk.listener.OnGetDelayListener;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.net.SocketTimeoutException;

/* loaded from: classes.dex */
public class DelayUtil {
    public static long average;
    public static int failedTime;
    public static OnGetDelayListener mListener;
    public static Socket msocket;
    public static Handler mHandler = new Handler(Looper.getMainLooper()) { // from class: com.eidlink.idocr.sdk.util.DelayUtil.1
        @Override // android.os.Handler
        public void handleMessage(Message message) {
            super.handleMessage(message);
            if (DelayUtil.mListener != null) {
                if (message.arg1 > 0) {
                    s.g = message.arg1 + "";
                } else {
                    s.g = "0";
                }
                DelayUtil.mListener.onSuccess(message.arg1);
            }
        }
    };
    public static String mIp = "idocrap.eidlink.com";
    public static int mPort = 9999;
    public static OutputStream socketOut = null;
    public static InputStream socketIn = null;

    public static void closeTcpsocket() throws IOException {
        b0.a("closeTcpsocket", b0.d);
        InputStream inputStream = socketIn;
        if (inputStream != null) {
            inputStream.close();
        }
        OutputStream outputStream = socketOut;
        if (outputStream != null) {
            outputStream.close();
        }
        Socket socket = msocket;
        if (socket != null) {
            socket.close();
        }
    }

    public static void getDelayTime(String str, int i, int i2, OnGetDelayListener onGetDelayListener) {
        mIp = str;
        mPort = i;
        getDelayTime(i2, onGetDelayListener);
    }

    public static void sendcardtran(OutputStream outputStream, byte[] bArr) throws IOException {
        if (bArr == null || outputStream == null) {
            return;
        }
        outputStream.write(bArr, 0, bArr.length);
        outputStream.flush();
    }

    public static int tcpInit(String str, int i) throws IOException {
        try {
            Socket socket = new Socket();
            msocket = socket;
            socket.connect(new InetSocketAddress(str, i), PathInterpolatorCompat.MAX_NUM_POINTS);
            if (!msocket.isConnected()) {
                msocket.connect(new InetSocketAddress(str, i), 2000);
            }
            msocket.setSoTimeout(5000);
            msocket.setTcpNoDelay(true);
            socketOut = msocket.getOutputStream();
            socketIn = msocket.getInputStream();
            return 0;
        } catch (SocketTimeoutException e) {
            b0.a(e);
            return -20003;
        } catch (Exception e2) {
            b0.a(e2);
            return -20004;
        }
    }

    public static void getDelayTime(final int i, OnGetDelayListener onGetDelayListener) {
        b0.a("~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~时延开始~~~~~~~~~~~~~~~~~~~~~~~~~~~~~", b0.d);
        if (onGetDelayListener == null) {
            Log.e("eidlink", "DelayUtil方法调用错误，参数不能为空");
            return;
        }
        mListener = onGetDelayListener;
        if (i > 0 && i <= 5) {
            new Thread(new Runnable() { // from class: com.eidlink.idocr.sdk.util.DelayUtil.2
                /* JADX WARN: Removed duplicated region for block: B:20:0x0080  */
                @Override // java.lang.Runnable
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                */
                public void run() throws IOException {
                    long unused = DelayUtil.average = 0L;
                    byte[] bArrA = v.a("48454C4C574F5244");
                    int iTcpInit = DelayUtil.tcpInit(DelayUtil.mIp, DelayUtil.mPort);
                    b0.a("tcpflag:" + iTcpInit, b0.d);
                    if (iTcpInit < 0) {
                        Message message = new Message();
                        message.arg1 = iTcpInit;
                        DelayUtil.mHandler.sendMessage(message);
                        return;
                    }
                    int i2 = 0;
                    int unused2 = DelayUtil.failedTime = 0;
                    long j = 0;
                    while (true) {
                        if (i2 >= i) {
                            break;
                        }
                        long jSendTCP = DelayUtil.sendTCP(bArrA);
                        if (jSendTCP < 0) {
                            Message message2 = new Message();
                            message2.arg1 = (int) jSendTCP;
                            DelayUtil.mHandler.sendMessage(message2);
                            break;
                        }
                        j += jSendTCP;
                        i2++;
                    }
                    if (j > 0) {
                        if (DelayUtil.failedTime != 0) {
                            if (DelayUtil.failedTime < i) {
                                long unused3 = DelayUtil.average = j / (r2 - DelayUtil.failedTime);
                            } else if (j != 0) {
                                long unused4 = DelayUtil.average = j / i;
                            }
                            Message message3 = new Message();
                            message3.arg1 = (int) DelayUtil.average;
                            DelayUtil.mHandler.sendMessage(message3);
                            b0.a("~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~时延结束~~~~~~~~~~~~~~~~~~~~~~~~~~~~~总:" + j + "  -  平均:" + DelayUtil.average, b0.d);
                        }
                    }
                    try {
                        DelayUtil.closeTcpsocket();
                    } catch (IOException unused5) {
                    }
                }
            }).start();
        } else {
            onGetDelayListener.onFailed(-13011);
        }
    }

    public static long sendTCP(byte[] bArr) throws IOException {
        long jCurrentTimeMillis;
        byte[] bArr2 = new byte[2];
        try {
            long jCurrentTimeMillis2 = System.currentTimeMillis();
            b0.a("  Delay sendTCP in  " + v.a(bArr), b0.d);
            sendcardtran(socketOut, bArr);
            msocket.setSoTimeout(5000);
            int i = socketIn.read(bArr2);
            if ("4F4B".equals(v.a(bArr2)) && i == 2) {
                jCurrentTimeMillis = System.currentTimeMillis() - jCurrentTimeMillis2;
            } else {
                failedTime++;
                jCurrentTimeMillis = 0;
            }
            b0.a("  Delay sendTCP out  " + v.a(bArr2) + "   length " + i + "  时间  " + jCurrentTimeMillis, b0.d);
            return jCurrentTimeMillis;
        } catch (SocketTimeoutException e) {
            b0.a(e);
            return -20003L;
        } catch (Exception e2) {
            b0.a(e2);
            return -20004L;
        }
    }
}
