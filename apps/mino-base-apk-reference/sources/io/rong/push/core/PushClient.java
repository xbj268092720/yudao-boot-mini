package io.rong.push.core;

import android.content.Context;
import com.alipay.blueshield.TrustedErrorCode;
import com.alipay.sdk.app.OpenAuthTask;
import io.rong.imlib.RongCoreClient;
import io.rong.push.PushErrorCode;
import io.rong.push.common.RLog;
import io.rong.push.core.PushProtocalStack;
import java.io.IOException;
import java.net.InetSocketAddress;
import java.net.Socket;

/* loaded from: classes3.dex */
public class PushClient {
    private static final String TAG = "PushClient";
    private String appKey;
    private ConnectStatusCallback connectCallback;
    private Context context;
    private String deviceInfo;
    private PushProtocalStack.MessageInputStream in;
    private ClientListener listener;
    private PushProtocalStack.MessageOutputStream out;
    private QueryCallback queryCallback;
    private PushReader reader;
    private boolean running;
    private Socket socket;

    public interface ClientListener {
        void onDisConnected();

        void onMessageArrived(PushProtocalStack.PublishMessage msg);

        void onPingFailure();

        void onPingSuccess();
    }

    public interface ConnectStatusCallback {
        void onConnected();

        void onError();
    }

    public interface QueryCallback {
        void onFailure(PushErrorCode code);

        void onSuccess(String pushType);
    }

    public PushClient(Context context, String appKey, String deviceInfo, ClientListener listener) {
        this.context = context;
        this.listener = listener;
        this.deviceInfo = deviceInfo;
        this.appKey = appKey;
    }

    public void connect(String host, int port, String deviceId, ConnectStatusCallback callback) throws IOException {
        RLog.d(TAG, "connect, deviceId = " + deviceId + ", host = " + host + ", port = " + port);
        if (this.reader != null) {
            Socket socket = this.socket;
            if (socket != null && socket.isConnected()) {
                RLog.d(TAG, "old socket is connected. Ignore this connect event.");
                return;
            } else {
                RLog.d(TAG, "reset old socket.");
                reset();
            }
        }
        try {
            this.socket = new Socket();
            this.socket.connect(new InetSocketAddress(host, port), OpenAuthTask.SYS_ERR);
            this.in = new PushProtocalStack.MessageInputStream(this.socket.getInputStream());
            this.out = new PushProtocalStack.MessageOutputStream(this.socket.getOutputStream());
            this.connectCallback = callback;
            PushProtocalStack.ConnectMessage connectMessage = new PushProtocalStack.ConnectMessage(deviceId, true, TrustedErrorCode.CRYPTO_ERROR_CODE_BASE);
            connectMessage.setWill(this.context.getPackageName(), String.format("%s-%s-%s", "AndroidPush", this.deviceInfo, RongCoreClient.getVersion()));
            connectMessage.setCredentials(this.appKey);
            this.out.writeMessage(connectMessage);
            PushReader pushReader = new PushReader(this, null);
            this.reader = pushReader;
            this.running = true;
            pushReader.start();
        } catch (Exception e) {
            RLog.e(TAG, "connect IOException");
            e.printStackTrace();
            if (callback != null) {
                callback.onError();
            }
        }
    }

    public void ping() {
        PushProtocalStack.MessageOutputStream messageOutputStream;
        try {
            Socket socket = this.socket;
            if (socket != null && socket.isConnected() && (messageOutputStream = this.out) != null) {
                messageOutputStream.writeMessage(new PushProtocalStack.PingReqMessage());
            } else {
                ClientListener clientListener = this.listener;
                if (clientListener != null) {
                    clientListener.onPingFailure();
                }
            }
        } catch (IOException e) {
            RLog.e(TAG, "ping IOException");
            e.printStackTrace();
            ClientListener clientListener2 = this.listener;
            if (clientListener2 != null) {
                clientListener2.onPingFailure();
            }
        }
    }

    public void query(QueryMethod method, String queryInfo, String deviceId, QueryCallback callback) {
        PushProtocalStack.MessageOutputStream messageOutputStream;
        RLog.d(TAG, "query. topic:" + method.getMethodName() + ", queryInfo:" + queryInfo);
        this.queryCallback = callback;
        try {
            Socket socket = this.socket;
            if (socket != null && socket.isConnected() && (messageOutputStream = this.out) != null && this.running) {
                messageOutputStream.writeMessage(new PushProtocalStack.QueryMessage(method.getMethodName(), queryInfo, deviceId));
            } else {
                RLog.e(TAG, "server has disconnected");
                this.queryCallback.onFailure(PushErrorCode.SERVER_DISCONNECTED);
            }
        } catch (IOException e) {
            e.printStackTrace();
            this.queryCallback.onFailure(PushErrorCode.IO_EXCEPTION);
        }
    }

    public void uninit() {
        this.listener = null;
        disconnect();
    }

    public void disconnect() {
        ClientListener clientListener;
        RLog.d(TAG, "disconnect");
        try {
            try {
                PushReader pushReader = this.reader;
                if (pushReader != null) {
                    pushReader.interrupt();
                }
                PushProtocalStack.MessageInputStream messageInputStream = this.in;
                if (messageInputStream != null) {
                    messageInputStream.close();
                }
                PushProtocalStack.MessageOutputStream messageOutputStream = this.out;
                if (messageOutputStream != null) {
                    messageOutputStream.close();
                }
                Socket socket = this.socket;
                if (socket != null) {
                    socket.close();
                }
                this.running = false;
                this.reader = null;
                this.in = null;
                this.out = null;
                this.socket = null;
                clientListener = this.listener;
                if (clientListener == null) {
                    return;
                }
            } catch (Exception e) {
                RLog.e(TAG, "disconnect IOException : " + e.getMessage());
                this.running = false;
                this.reader = null;
                this.in = null;
                this.out = null;
                this.socket = null;
                clientListener = this.listener;
                if (clientListener == null) {
                    return;
                }
            }
            clientListener.onDisConnected();
        } catch (Throwable th) {
            this.running = false;
            this.reader = null;
            this.in = null;
            this.out = null;
            this.socket = null;
            ClientListener clientListener2 = this.listener;
            if (clientListener2 != null) {
                clientListener2.onDisConnected();
            }
            throw th;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void reset() {
        RLog.d(TAG, "reset");
        try {
            try {
                PushReader pushReader = this.reader;
                if (pushReader != null) {
                    pushReader.interrupt();
                }
                PushProtocalStack.MessageInputStream messageInputStream = this.in;
                if (messageInputStream != null) {
                    messageInputStream.close();
                }
                PushProtocalStack.MessageOutputStream messageOutputStream = this.out;
                if (messageOutputStream != null) {
                    messageOutputStream.close();
                }
                Socket socket = this.socket;
                if (socket != null) {
                    socket.close();
                }
            } catch (Exception e) {
                RLog.e(TAG, "reset IOException : " + e.getMessage());
            }
        } finally {
            this.running = false;
            this.reader = null;
            this.socket = null;
            this.in = null;
            this.out = null;
        }
    }

    /* renamed from: io.rong.push.core.PushClient$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$io$rong$push$core$PushProtocalStack$Message$Type;

        static {
            int[] iArr = new int[PushProtocalStack.Message.Type.values().length];
            $SwitchMap$io$rong$push$core$PushProtocalStack$Message$Type = iArr;
            try {
                iArr[PushProtocalStack.Message.Type.CONNACK.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$io$rong$push$core$PushProtocalStack$Message$Type[PushProtocalStack.Message.Type.PINGRESP.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$io$rong$push$core$PushProtocalStack$Message$Type[PushProtocalStack.Message.Type.QUERYACK.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$io$rong$push$core$PushProtocalStack$Message$Type[PushProtocalStack.Message.Type.PUBLISH.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$io$rong$push$core$PushProtocalStack$Message$Type[PushProtocalStack.Message.Type.DISCONNECT.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void handleMessage(PushProtocalStack.Message msg) throws IOException {
        ClientListener clientListener;
        if (msg == null) {
            return;
        }
        RLog.d(TAG, "handleMessage, msg type = " + msg.getType());
        int i = AnonymousClass1.$SwitchMap$io$rong$push$core$PushProtocalStack$Message$Type[msg.getType().ordinal()];
        if (i == 1) {
            ConnectStatusCallback connectStatusCallback = this.connectCallback;
            if (connectStatusCallback != null) {
                connectStatusCallback.onConnected();
                return;
            }
            return;
        }
        if (i == 2) {
            ClientListener clientListener2 = this.listener;
            if (clientListener2 != null) {
                clientListener2.onPingSuccess();
                return;
            }
            return;
        }
        if (i == 3) {
            PushProtocalStack.QueryAckMessage queryAckMessage = (PushProtocalStack.QueryAckMessage) msg;
            int status = queryAckMessage.getStatus();
            RLog.d(TAG, "queryAck status:" + status + "content:" + queryAckMessage.getDataAsString());
            if (this.queryCallback != null) {
                if (status == PushProtocalStack.QueryAckMessage.QueryStatus.STATUS_OK.get()) {
                    this.queryCallback.onSuccess(queryAckMessage.getDataAsString());
                    return;
                } else {
                    this.queryCallback.onFailure(PushErrorCode.NOT_REGISTER_IN_ADMIN);
                    return;
                }
            }
            return;
        }
        if (i != 4) {
            if (i == 5 && (clientListener = this.listener) != null) {
                clientListener.onDisConnected();
                return;
            }
            return;
        }
        ClientListener clientListener3 = this.listener;
        if (clientListener3 != null) {
            clientListener3.onMessageArrived((PushProtocalStack.PublishMessage) msg);
        }
    }

    private class PushReader extends Thread {
        private PushReader() {
        }

        /* synthetic */ PushReader(PushClient pushClient, AnonymousClass1 anonymousClass1) {
            this();
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() throws InterruptedException {
            PushProtocalStack.Message message = null;
            while (PushClient.this.running) {
                try {
                    Thread.sleep(100L);
                    if (PushClient.this.in != null) {
                        message = PushClient.this.in.readMessage();
                    }
                    if (message != null) {
                        PushClient.this.handleMessage(message);
                    }
                } catch (IOException e) {
                    RLog.e(PushClient.TAG, "PushReader IOException. " + e.getMessage());
                    if (PushClient.this.listener != null) {
                        PushClient.this.listener.onDisConnected();
                        return;
                    }
                    return;
                } catch (InterruptedException e2) {
                    RLog.e(PushClient.TAG, "PushReader IOException. " + e2.getMessage());
                    if (PushClient.this.listener != null) {
                        PushClient.this.listener.onDisConnected();
                    }
                    Thread.currentThread().interrupt();
                    return;
                }
            }
        }
    }

    public enum QueryMethod {
        GET_PUSH_TYPE("getPushType"),
        SET_TOKEN("setToken");

        private String methodName;

        QueryMethod(String name) {
            this.methodName = name;
        }

        public String getMethodName() {
            return this.methodName;
        }
    }
}
