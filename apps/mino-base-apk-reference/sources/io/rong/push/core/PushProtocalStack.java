package io.rong.push.core;

import androidx.core.view.MotionEventCompat;
import com.google.common.primitives.SignedBytes;
import com.google.common.primitives.UnsignedBytes;
import io.rong.push.common.RLog;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.Closeable;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

/* loaded from: classes3.dex */
public class PushProtocalStack {

    public static class ConnAckMessage extends Message {
        public static final int MESSAGE_LENGTH = 2;
        private ConnectionStatus status;
        private String userId;

        public enum ConnectionStatus {
            ACCEPTED,
            UNACCEPTABLE_PROTOCOL_VERSION,
            IDENTIFIER_REJECTED,
            SERVER_UNAVAILABLE,
            BAD_USERNAME_OR_PASSWORD,
            NOT_AUTHORIZED,
            REDIRECT
        }

        public ConnAckMessage() {
            super(Message.Type.CONNACK);
        }

        public ConnAckMessage(Message.Header header) throws IOException {
            super(header);
        }

        public ConnAckMessage(ConnectionStatus status) {
            super(Message.Type.CONNACK);
            if (status == null) {
                throw new IllegalArgumentException("The status of ConnAskMessage can't be null");
            }
            this.status = status;
        }

        @Override // io.rong.push.core.PushProtocalStack.Message
        protected int messageLength() {
            String str = this.userId;
            if (str == null || str.isEmpty()) {
                return 2;
            }
            return 2 + FormatUtil.toWMtpString(this.userId).length;
        }

        @Override // io.rong.push.core.PushProtocalStack.Message
        protected void readMessage(InputStream in, int msgLength) throws IOException {
            in.read();
            switch (in.read()) {
                case 0:
                    this.status = ConnectionStatus.ACCEPTED;
                    break;
                case 1:
                    this.status = ConnectionStatus.UNACCEPTABLE_PROTOCOL_VERSION;
                    break;
                case 2:
                    this.status = ConnectionStatus.IDENTIFIER_REJECTED;
                    break;
                case 3:
                    this.status = ConnectionStatus.SERVER_UNAVAILABLE;
                    break;
                case 4:
                    this.status = ConnectionStatus.BAD_USERNAME_OR_PASSWORD;
                    break;
                case 5:
                    this.status = ConnectionStatus.NOT_AUTHORIZED;
                    break;
                case 6:
                    this.status = ConnectionStatus.REDIRECT;
                    break;
                default:
                    RLog.e("PushProtocol", "Unsupported CONNACK code");
                    this.status = ConnectionStatus.REDIRECT;
                    break;
            }
            if (msgLength > 2) {
                this.userId = new DataInputStream(in).readUTF();
            }
        }

        @Override // io.rong.push.core.PushProtocalStack.Message
        protected void writeMessage(OutputStream out) throws IOException {
            out.write(0);
            switch (AnonymousClass1.$SwitchMap$io$rong$push$core$PushProtocalStack$ConnAckMessage$ConnectionStatus[this.status.ordinal()]) {
                case 1:
                    out.write(0);
                    break;
                case 2:
                    out.write(1);
                    break;
                case 3:
                    out.write(2);
                    break;
                case 4:
                    out.write(3);
                    break;
                case 5:
                    out.write(4);
                    break;
                case 6:
                    out.write(5);
                    break;
                case 7:
                    out.write(6);
                    break;
                default:
                    RLog.e("PushProtocol", "Unsupported CONNACK message status: " + this.status);
                    break;
            }
            String str = this.userId;
            if (str == null || str.isEmpty()) {
                return;
            }
            DataOutputStream dataOutputStream = new DataOutputStream(out);
            dataOutputStream.writeUTF(this.userId);
            dataOutputStream.flush();
        }

        public ConnectionStatus getStatus() {
            return this.status;
        }

        public void setUserId(String userId) {
            this.userId = userId;
        }

        public String getUserId() {
            return this.userId;
        }

        @Override // io.rong.push.core.PushProtocalStack.Message
        public void setDup(boolean dup) {
            throw new UnsupportedOperationException("CONNACK messages don't use the DUP flag.");
        }

        @Override // io.rong.push.core.PushProtocalStack.Message
        public void setRetained(boolean retain) {
            throw new UnsupportedOperationException("CONNACK messages don't use the RETAIN flag.");
        }

        @Override // io.rong.push.core.PushProtocalStack.Message
        public void setQos(QoS qos) {
            throw new UnsupportedOperationException("CONNACK messages don't use the QoS flags.");
        }
    }

    public static class ConnectMessage extends Message {
        private static int CONNECT_HEADER_SIZE = 12;
        private boolean cleanSession;
        private String clientId;
        private boolean hasPassword;
        private boolean hasUsername;
        private boolean hasWill;
        private int keepAlive;
        private String password;
        private String protocolId;
        private byte protocolVersion;
        private boolean retainWill;
        private String username;
        private String will;
        private QoS willQoS;
        private String willTopic;

        public ConnectMessage() {
            super(Message.Type.CONNECT);
            this.protocolId = "MQIsdp";
            this.protocolVersion = (byte) 3;
        }

        public ConnectMessage(Message.Header header) throws IOException {
            super(header);
            this.protocolId = "MQIsdp";
            this.protocolVersion = (byte) 3;
        }

        public ConnectMessage(String clientId, boolean cleanSession, int keepAlive) {
            super(Message.Type.CONNECT);
            this.protocolId = "MQIsdp";
            this.protocolVersion = (byte) 3;
            if (clientId == null || clientId.length() > 64) {
                throw new IllegalArgumentException("Client id cannot be null and must be at most 64 characters long: " + clientId);
            }
            this.clientId = clientId;
            this.cleanSession = cleanSession;
            this.keepAlive = keepAlive;
        }

        @Override // io.rong.push.core.PushProtocalStack.Message
        protected int messageLength() {
            return FormatUtil.toWMtpString(this.clientId).length + FormatUtil.toWMtpString(this.willTopic).length + FormatUtil.toWMtpString(this.will).length + FormatUtil.toWMtpString(this.username).length + FormatUtil.toWMtpString(this.password).length + CONNECT_HEADER_SIZE;
        }

        @Override // io.rong.push.core.PushProtocalStack.Message
        protected void readMessage(InputStream in, int msgLength) throws IOException {
            DataInputStream dataInputStream = new DataInputStream(in);
            this.protocolId = dataInputStream.readUTF();
            this.protocolVersion = dataInputStream.readByte();
            byte b = dataInputStream.readByte();
            this.hasUsername = (b & 128) > 0;
            this.hasPassword = (b & SignedBytes.MAX_POWER_OF_TWO) > 0;
            int i = b & 32;
            this.retainWill = i > 0;
            this.willQoS = QoS.valueOf((b >> 3) & 3);
            this.hasWill = (b & 4) > 0;
            this.cleanSession = i > 0;
            this.keepAlive = (dataInputStream.read() * 256) + dataInputStream.read();
            this.clientId = dataInputStream.readUTF();
            if (this.hasWill) {
                this.willTopic = dataInputStream.readUTF();
                this.will = dataInputStream.readUTF();
            }
            if (this.hasUsername) {
                try {
                    this.username = dataInputStream.readUTF();
                } catch (EOFException unused) {
                }
            }
            if (this.hasPassword) {
                try {
                    this.password = dataInputStream.readUTF();
                } catch (EOFException unused2) {
                }
            }
        }

        @Override // io.rong.push.core.PushProtocalStack.Message
        protected void writeMessage(OutputStream out) throws IOException {
            DataOutputStream dataOutputStream = new DataOutputStream(out);
            dataOutputStream.writeUTF(this.protocolId);
            dataOutputStream.write(this.protocolVersion);
            int i = (this.cleanSession ? 2 : 0) | (this.hasWill ? 4 : 0);
            QoS qoS = this.willQoS;
            dataOutputStream.write((byte) (i | (qoS == null ? 0 : qoS.val << 3) | (this.retainWill ? 32 : 0) | (this.hasPassword ? 64 : 0) | (this.hasUsername ? 128 : 0)));
            dataOutputStream.writeChar(this.keepAlive);
            dataOutputStream.writeUTF(this.clientId);
            if (this.hasWill) {
                dataOutputStream.writeUTF(this.willTopic);
                dataOutputStream.writeUTF(this.will);
            }
            if (this.hasUsername) {
                dataOutputStream.writeUTF(this.username);
            }
            if (this.hasPassword) {
                dataOutputStream.writeUTF(this.password);
            }
            dataOutputStream.flush();
        }

        public void setCredentials(String username) {
            setCredentials(username, null);
        }

        public void setCredentials(String username, String password) {
            if ((username == null || username.isEmpty()) && password != null && !password.isEmpty()) {
                throw new IllegalArgumentException("It is not valid to supply a password without supplying a username.");
            }
            this.username = username;
            this.password = password;
            this.hasUsername = username != null;
            this.hasPassword = password != null;
        }

        public void setWill(String willTopic, String will) {
            setWill(willTopic, will, QoS.AT_MOST_ONCE, false);
        }

        public void setWill(String willTopic, String will, QoS willQoS, boolean retainWill) {
            if (!((willTopic == null) ^ (will == null))) {
                if (!((will == null) ^ (willQoS == null))) {
                    this.willTopic = willTopic;
                    this.will = will;
                    this.willQoS = willQoS;
                    this.retainWill = retainWill;
                    this.hasWill = willTopic != null;
                    return;
                }
            }
            throw new IllegalArgumentException("Can't set willTopic, will or willQoS value independently");
        }

        @Override // io.rong.push.core.PushProtocalStack.Message
        public void setDup(boolean dup) {
            throw new UnsupportedOperationException("CONNECT messages don't use the DUP flag.");
        }

        @Override // io.rong.push.core.PushProtocalStack.Message
        public void setRetained(boolean retain) {
            throw new UnsupportedOperationException("CONNECT messages don't use the RETAIN flag.");
        }

        @Override // io.rong.push.core.PushProtocalStack.Message
        public void setQos(QoS qos) {
            throw new UnsupportedOperationException("CONNECT messages don't use the QoS flags.");
        }

        public String getProtocolId() {
            return this.protocolId;
        }

        public byte getProtocolVersion() {
            return this.protocolVersion;
        }

        public String getClientId() {
            return this.clientId;
        }

        public int getKeepAlive() {
            return this.keepAlive;
        }

        public String getUsername() {
            return this.username;
        }

        public String getPassword() {
            return this.password;
        }

        public boolean isCleanSession() {
            return this.cleanSession;
        }

        public String getWillTopic() {
            return this.willTopic;
        }

        public String getWill() {
            return this.will;
        }

        public QoS getWillQoS() {
            return this.willQoS;
        }

        public boolean isWillRetained() {
            return this.retainWill;
        }

        public boolean hasUsername() {
            return this.hasUsername;
        }

        public boolean hasPassword() {
            return this.hasPassword;
        }

        public boolean hasWill() {
            return this.hasWill;
        }
    }

    public static class DisconnectMessage extends Message {
        public static final int MESSAGE_LENGTH = 2;
        private DisconnectionStatus status;

        public enum DisconnectionStatus {
            RECONNECT,
            OTHER_DEVICE_LOGIN,
            CLOSURE
        }

        @Override // io.rong.push.core.PushProtocalStack.Message
        protected int messageLength() {
            return 2;
        }

        public DisconnectMessage(Message.Header header) throws IOException {
            super(header);
        }

        public DisconnectMessage(DisconnectionStatus status) {
            super(Message.Type.DISCONNECT);
            if (status == null) {
                throw new IllegalArgumentException("The status of ConnAskMessage can't be null");
            }
            this.status = status;
        }

        public DisconnectMessage() {
            super(Message.Type.DISCONNECT);
        }

        @Override // io.rong.push.core.PushProtocalStack.Message
        protected void readMessage(InputStream in, int msgLength) throws IOException {
            in.read();
            int i = in.read();
            if (i == 0) {
                this.status = DisconnectionStatus.RECONNECT;
                return;
            }
            if (i == 1) {
                this.status = DisconnectionStatus.OTHER_DEVICE_LOGIN;
            } else if (i == 2) {
                this.status = DisconnectionStatus.CLOSURE;
            } else {
                RLog.e("PushProtocol", "Unsupported DisconnectMessage status: " + i);
            }
        }

        @Override // io.rong.push.core.PushProtocalStack.Message
        protected void writeMessage(OutputStream out) throws IOException {
            out.write(0);
            int i = AnonymousClass1.$SwitchMap$io$rong$push$core$PushProtocalStack$DisconnectMessage$DisconnectionStatus[this.status.ordinal()];
            if (i == 1) {
                out.write(0);
                return;
            }
            if (i == 2) {
                out.write(1);
            } else if (i == 3) {
                out.write(2);
            } else {
                RLog.e("PushProtocol", "Unsupported DisconnectMessage code.");
            }
        }

        public DisconnectionStatus getStatus() {
            return this.status;
        }

        @Override // io.rong.push.core.PushProtocalStack.Message
        public void setDup(boolean dup) {
            throw new UnsupportedOperationException("DISCONNECT message does not support the DUP flag");
        }

        @Override // io.rong.push.core.PushProtocalStack.Message
        public void setQos(QoS qos) {
            throw new UnsupportedOperationException("DISCONNECT message does not support the QoS flag");
        }

        @Override // io.rong.push.core.PushProtocalStack.Message
        public void setRetained(boolean retain) {
            throw new UnsupportedOperationException("DISCONNECT message does not support the RETAIN flag");
        }
    }

    public static abstract class Message {
        private final Header header;
        private byte headerCode;

        protected int messageLength() {
            return 0;
        }

        protected void readMessage(InputStream in, int msgLength) throws IOException {
        }

        protected void writeMessage(OutputStream out) throws IOException {
        }

        public enum Type {
            CONNECT(1),
            CONNACK(2),
            PUBLISH(3),
            PUBACK(4),
            QUERY(5),
            QUERYACK(6),
            QUERYCON(7),
            SUBSCRIBE(8),
            SUBACK(9),
            UNSUBSCRIBE(10),
            UNSUBACK(11),
            PINGREQ(12),
            PINGRESP(13),
            DISCONNECT(14);

            private final int val;

            Type(int val) {
                this.val = val;
            }

            static Type valueOf(int i) {
                for (Type type : values()) {
                    if (type.val == i) {
                        return type;
                    }
                }
                return null;
            }
        }

        public static class Header {
            private boolean dup;
            private QoS qos;
            private boolean retain;
            private Type type;

            /* synthetic */ Header(Type type, boolean z, QoS qoS, boolean z2, AnonymousClass1 anonymousClass1) {
                this(type, z, qoS, z2);
            }

            private Header(Type type, boolean retain, QoS qos, boolean dup) {
                QoS qoS = QoS.AT_MOST_ONCE;
                this.type = type;
                this.retain = retain;
                this.qos = qos;
                this.dup = dup;
            }

            public Header(byte flags) {
                this.qos = QoS.AT_MOST_ONCE;
                this.retain = (flags & 1) > 0;
                this.qos = QoS.valueOf((flags & 6) >> 1);
                this.dup = (flags & 8) > 0;
                this.type = Type.valueOf((flags >> 4) & 15);
            }

            public Type getType() {
                return this.type;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public byte encode() {
                return (byte) (((byte) (((byte) (((byte) (this.type.val << 4)) | (this.retain ? 1 : 0))) | (this.qos.val << 1))) | (this.dup ? (byte) 8 : (byte) 0));
            }

            public String toString() {
                return "Header [type=" + this.type + ", retain=" + this.retain + ", qos=" + this.qos + ", dup=" + this.dup + "]";
            }
        }

        public Message(Type type) {
            this.header = new Header(type, false, QoS.AT_MOST_ONCE, false, null);
        }

        public Message(Header header) throws IOException {
            this.header = header;
        }

        final void read(InputStream in) throws IOException {
            readMessage(in, readMsgLength(in));
        }

        public final void write(OutputStream out) throws IOException {
            byte bEncode = this.header.encode();
            this.headerCode = bEncode;
            out.write(bEncode);
            writeMsgCode(out);
            writeMsgLength(out);
            writeMessage(out);
        }

        private int readMsgLength(InputStream in) throws IOException {
            int i;
            int i2 = 0;
            int i3 = 1;
            do {
                i = in.read();
                i2 += (i & 127) * i3;
                i3 *= 128;
            } while ((i & 128) > 0);
            return i2;
        }

        private void writeMsgLength(OutputStream out) throws IOException {
            int iMessageLength = messageLength();
            do {
                byte b = (byte) (iMessageLength & 127);
                iMessageLength >>= 7;
                if (iMessageLength > 0) {
                    b = (byte) (b | 128);
                }
                out.write(b);
            } while (iMessageLength > 0);
        }

        private void writeMsgCode(OutputStream out) throws IOException {
            int iMessageLength = messageLength();
            int i = this.headerCode;
            do {
                byte b = (byte) (iMessageLength & 127);
                iMessageLength >>= 7;
                if (iMessageLength > 0) {
                    b = (byte) (b | 128);
                }
                i ^= b;
            } while (iMessageLength > 0);
            out.write(i);
        }

        public final byte[] toBytes() {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            try {
                write(byteArrayOutputStream);
            } catch (IOException unused) {
            }
            return byteArrayOutputStream.toByteArray();
        }

        public void setRetained(boolean retain) {
            this.header.retain = retain;
        }

        public boolean isRetained() {
            return this.header.retain;
        }

        public void setQos(QoS qos) {
            this.header.qos = qos;
        }

        public QoS getQos() {
            return this.header.qos;
        }

        public void setDup(boolean dup) {
            this.header.dup = dup;
        }

        public boolean isDup() {
            return this.header.dup;
        }

        public Type getType() {
            return this.header.type;
        }
    }

    public static class MessageInputStream implements Closeable {
        private InputStream in;

        public MessageInputStream(InputStream in) {
            this.in = in;
        }

        public Message readMessage() throws IOException {
            Message connAckMessage;
            Message.Header header = new Message.Header((byte) this.in.read());
            if (header.getType() == null) {
                return null;
            }
            RLog.i("PushProtocalStack", "receive message type:" + header.getType());
            switch (AnonymousClass1.$SwitchMap$io$rong$push$core$PushProtocalStack$Message$Type[header.getType().ordinal()]) {
                case 1:
                    connAckMessage = new ConnAckMessage(header);
                    break;
                case 2:
                    connAckMessage = new PublishMessage(header);
                    break;
                case 3:
                    connAckMessage = new PingRespMessage(header);
                    break;
                case 4:
                    connAckMessage = new ConnectMessage(header);
                    break;
                case 5:
                    connAckMessage = new PingReqMessage(header);
                    break;
                case 6:
                    connAckMessage = new DisconnectMessage(header);
                    break;
                case 7:
                    connAckMessage = new QueryMessage(header);
                    break;
                case 8:
                    connAckMessage = new QueryAckMessage(header);
                    break;
                default:
                    RLog.e("PushProtocalStack", "No support for deserializing" + header.getType() + "messages");
                    return null;
            }
            this.in.read();
            connAckMessage.read(this.in);
            return connAckMessage;
        }

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            this.in.close();
        }
    }

    /* renamed from: io.rong.push.core.PushProtocalStack$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$io$rong$push$core$PushProtocalStack$ConnAckMessage$ConnectionStatus;
        static final /* synthetic */ int[] $SwitchMap$io$rong$push$core$PushProtocalStack$DisconnectMessage$DisconnectionStatus;
        static final /* synthetic */ int[] $SwitchMap$io$rong$push$core$PushProtocalStack$Message$Type;

        static {
            int[] iArr = new int[Message.Type.values().length];
            $SwitchMap$io$rong$push$core$PushProtocalStack$Message$Type = iArr;
            try {
                iArr[Message.Type.CONNACK.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$io$rong$push$core$PushProtocalStack$Message$Type[Message.Type.PUBLISH.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$io$rong$push$core$PushProtocalStack$Message$Type[Message.Type.PINGRESP.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$io$rong$push$core$PushProtocalStack$Message$Type[Message.Type.CONNECT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$io$rong$push$core$PushProtocalStack$Message$Type[Message.Type.PINGREQ.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                $SwitchMap$io$rong$push$core$PushProtocalStack$Message$Type[Message.Type.DISCONNECT.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                $SwitchMap$io$rong$push$core$PushProtocalStack$Message$Type[Message.Type.QUERY.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                $SwitchMap$io$rong$push$core$PushProtocalStack$Message$Type[Message.Type.QUERYACK.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            int[] iArr2 = new int[DisconnectMessage.DisconnectionStatus.values().length];
            $SwitchMap$io$rong$push$core$PushProtocalStack$DisconnectMessage$DisconnectionStatus = iArr2;
            try {
                iArr2[DisconnectMessage.DisconnectionStatus.RECONNECT.ordinal()] = 1;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                $SwitchMap$io$rong$push$core$PushProtocalStack$DisconnectMessage$DisconnectionStatus[DisconnectMessage.DisconnectionStatus.OTHER_DEVICE_LOGIN.ordinal()] = 2;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                $SwitchMap$io$rong$push$core$PushProtocalStack$DisconnectMessage$DisconnectionStatus[DisconnectMessage.DisconnectionStatus.CLOSURE.ordinal()] = 3;
            } catch (NoSuchFieldError unused11) {
            }
            int[] iArr3 = new int[ConnAckMessage.ConnectionStatus.values().length];
            $SwitchMap$io$rong$push$core$PushProtocalStack$ConnAckMessage$ConnectionStatus = iArr3;
            try {
                iArr3[ConnAckMessage.ConnectionStatus.ACCEPTED.ordinal()] = 1;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                $SwitchMap$io$rong$push$core$PushProtocalStack$ConnAckMessage$ConnectionStatus[ConnAckMessage.ConnectionStatus.UNACCEPTABLE_PROTOCOL_VERSION.ordinal()] = 2;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                $SwitchMap$io$rong$push$core$PushProtocalStack$ConnAckMessage$ConnectionStatus[ConnAckMessage.ConnectionStatus.IDENTIFIER_REJECTED.ordinal()] = 3;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                $SwitchMap$io$rong$push$core$PushProtocalStack$ConnAckMessage$ConnectionStatus[ConnAckMessage.ConnectionStatus.SERVER_UNAVAILABLE.ordinal()] = 4;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                $SwitchMap$io$rong$push$core$PushProtocalStack$ConnAckMessage$ConnectionStatus[ConnAckMessage.ConnectionStatus.BAD_USERNAME_OR_PASSWORD.ordinal()] = 5;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                $SwitchMap$io$rong$push$core$PushProtocalStack$ConnAckMessage$ConnectionStatus[ConnAckMessage.ConnectionStatus.NOT_AUTHORIZED.ordinal()] = 6;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                $SwitchMap$io$rong$push$core$PushProtocalStack$ConnAckMessage$ConnectionStatus[ConnAckMessage.ConnectionStatus.REDIRECT.ordinal()] = 7;
            } catch (NoSuchFieldError unused18) {
            }
        }
    }

    public static class MessageOutputStream {
        private final OutputStream out;

        public MessageOutputStream(OutputStream out) {
            this.out = out;
        }

        public void writeMessage(Message msg) throws IOException {
            msg.write(this.out);
            this.out.flush();
        }

        public void close() throws IOException {
            this.out.close();
        }
    }

    public static class PingReqMessage extends Message {
        public PingReqMessage() {
            super(Message.Type.PINGREQ);
        }

        public PingReqMessage(Message.Header header) throws IOException {
            super(header);
        }

        @Override // io.rong.push.core.PushProtocalStack.Message
        public void setDup(boolean dup) {
            throw new UnsupportedOperationException("PINGREQ message does not support the DUP flag");
        }

        @Override // io.rong.push.core.PushProtocalStack.Message
        public void setQos(QoS qos) {
            throw new UnsupportedOperationException("PINGREQ message does not support the QoS flag");
        }

        @Override // io.rong.push.core.PushProtocalStack.Message
        public void setRetained(boolean retain) {
            throw new UnsupportedOperationException("PINGREQ message does not support the RETAIN flag");
        }
    }

    public static class PingRespMessage extends Message {
        public PingRespMessage(Message.Header header) throws IOException {
            super(header);
        }

        public PingRespMessage() {
            super(Message.Type.PINGRESP);
        }
    }

    public static class PublishMessage extends RetryableMessage {
        private byte[] data;
        private int date;
        private String targetId;
        private String topic;

        @Override // io.rong.push.core.PushProtocalStack.RetryableMessage, io.rong.push.core.PushProtocalStack.Message
        protected int messageLength() {
            return 0;
        }

        public PublishMessage(Message.Header header) throws IOException {
            super(header);
        }

        @Override // io.rong.push.core.PushProtocalStack.RetryableMessage, io.rong.push.core.PushProtocalStack.Message
        protected void writeMessage(OutputStream out) throws IOException {
            super.writeMessage(out);
        }

        @Override // io.rong.push.core.PushProtocalStack.RetryableMessage, io.rong.push.core.PushProtocalStack.Message
        protected void readMessage(InputStream in, int msgLength) throws IOException {
            DataInputStream dataInputStream = new DataInputStream(in);
            dataInputStream.readLong();
            this.date = dataInputStream.readInt();
            this.topic = dataInputStream.readUTF();
            this.targetId = dataInputStream.readUTF();
            int length = FormatUtil.toWMtpString(this.topic).length + 14 + FormatUtil.toWMtpString(this.targetId).length;
            super.readMessage(in, msgLength);
            if (msgLength >= length) {
                byte[] bArr = new byte[msgLength - length];
                this.data = bArr;
                if (dataInputStream.read(bArr) == -1) {
                    RLog.e("PushProtocal", "dis.read value is -1");
                    return;
                }
                return;
            }
            RLog.e("PushProtocal", "error msgLength. msgLength:" + msgLength + "pos:" + length);
        }

        public String getTopic() {
            return this.topic;
        }

        public byte[] getData() {
            return this.data;
        }

        public int getServerTime() {
            return this.date;
        }

        public String getTargetId() {
            return this.targetId;
        }

        public String getDataAsString() {
            byte[] bArr = this.data;
            if (bArr == null) {
                return null;
            }
            return FormatUtil.toString(bArr);
        }
    }

    public enum QoS {
        AT_MOST_ONCE(0),
        AT_LEAST_ONCE(1),
        EXACTLY_ONCE(2),
        DEFAULT(3);

        public final int val;

        QoS(int val) {
            this.val = val;
        }

        static QoS valueOf(int i) {
            for (QoS qoS : values()) {
                if (qoS.val == i) {
                    return qoS;
                }
            }
            throw new IllegalArgumentException("Not a valid QoS number: " + i);
        }
    }

    public static abstract class RetryableMessage extends Message {
        private int messageId;

        @Override // io.rong.push.core.PushProtocalStack.Message
        protected int messageLength() {
            return 2;
        }

        public RetryableMessage(Message.Header header) throws IOException {
            super(header);
        }

        public RetryableMessage(Message.Type type) {
            super(type);
        }

        @Override // io.rong.push.core.PushProtocalStack.Message
        protected void writeMessage(OutputStream out) throws IOException {
            int messageId = getMessageId();
            out.write((messageId & MotionEventCompat.ACTION_POINTER_INDEX_MASK) >> 8);
            out.write(messageId & 255);
        }

        @Override // io.rong.push.core.PushProtocalStack.Message
        protected void readMessage(InputStream in, int msgLength) throws IOException {
            setMessageId((in.read() * 255) + in.read());
        }

        public void setMessageId(int messageId) {
            this.messageId = messageId;
        }

        public int getMessageId() {
            return this.messageId;
        }
    }

    public static class FormatUtil {
        public static String dumpByteArray(byte[] bytes) {
            StringBuilder sb = new StringBuilder();
            for (int i = 0; i < bytes.length; i++) {
                int i2 = bytes[i] & UnsignedBytes.MAX_VALUE;
                sb.append(String.format("%1$02d: %2$08d %3$1c %3$d\n", Integer.valueOf(i), Integer.valueOf(Integer.parseInt(Integer.toBinaryString(i2))), Integer.valueOf(i2)));
            }
            return sb.toString();
        }

        public static byte[] toWMtpString(String s) throws IOException {
            if (s == null) {
                return new byte[0];
            }
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            DataOutputStream dataOutputStream = new DataOutputStream(byteArrayOutputStream);
            try {
                dataOutputStream.writeUTF(s);
                dataOutputStream.flush();
                return byteArrayOutputStream.toByteArray();
            } catch (IOException unused) {
                return new byte[0];
            }
        }

        public static String toString(byte[] data) {
            try {
                return new DataInputStream(new ByteArrayInputStream(data)).readUTF();
            } catch (IOException unused) {
                return null;
            }
        }
    }

    public static class QueryMessage extends RetryableMessage {
        private byte[] data;
        private long signature;
        private String targetId;
        private String topic;

        public QueryMessage(String topic, String msg, String targetId) {
            this(topic, FormatUtil.toWMtpString(msg), targetId);
        }

        public QueryMessage(String topic, byte[] data, String targetId) {
            super(Message.Type.QUERY);
            this.topic = topic;
            this.targetId = targetId;
            this.data = data;
            this.signature = 255L;
        }

        public QueryMessage(Message.Header header) throws IOException {
            super(header);
        }

        @Override // io.rong.push.core.PushProtocalStack.RetryableMessage, io.rong.push.core.PushProtocalStack.Message
        protected int messageLength() {
            return FormatUtil.toWMtpString(this.topic).length + 8 + FormatUtil.toWMtpString(this.targetId).length + 2 + this.data.length;
        }

        @Override // io.rong.push.core.PushProtocalStack.RetryableMessage, io.rong.push.core.PushProtocalStack.Message
        protected void writeMessage(OutputStream out) throws IOException {
            DataOutputStream dataOutputStream = new DataOutputStream(out);
            dataOutputStream.writeLong(this.signature);
            dataOutputStream.writeUTF(this.topic);
            dataOutputStream.writeUTF(this.targetId);
            dataOutputStream.flush();
            super.writeMessage(out);
            dataOutputStream.write(this.data);
            dataOutputStream.flush();
        }

        @Override // io.rong.push.core.PushProtocalStack.RetryableMessage, io.rong.push.core.PushProtocalStack.Message
        protected void readMessage(InputStream in, int msgLength) throws IOException {
            DataInputStream dataInputStream = new DataInputStream(in);
            this.signature = dataInputStream.readLong();
            this.topic = dataInputStream.readUTF();
            this.targetId = dataInputStream.readUTF();
            int length = 8 + FormatUtil.toWMtpString(this.topic).length + FormatUtil.toWMtpString(this.targetId).length;
            super.readMessage(in, msgLength);
            byte[] bArr = new byte[msgLength - (length + 2)];
            this.data = bArr;
            if (dataInputStream.read(bArr) == -1) {
                RLog.e("PushProtocal", "dis.read value is -1");
            }
        }

        public String getTopic() {
            return this.topic;
        }

        public byte[] getData() {
            return this.data;
        }

        public String getTargetId() {
            return this.targetId;
        }

        public String getDataAsString() {
            return new String(this.data);
        }
    }

    public static class QueryAckMessage extends RetryableMessage {
        private static final int msgLen = 8;
        private byte[] data;
        private int date;
        private int status;

        public enum QueryStatus {
            STATUS_ERROR(0),
            STATUS_OK(1),
            STATUS_NODBCONF(2),
            STATUS_PARAMERROR(3);

            private int value;

            QueryStatus(int val) {
                this.value = val;
            }

            public int get() {
                return this.value;
            }
        }

        public QueryAckMessage(int messageId, int status, byte[] data) {
            this(messageId);
            this.data = data;
            this.date = (int) (System.currentTimeMillis() / 1000);
            this.status = status;
        }

        public QueryAckMessage(int messageId) {
            super(Message.Type.QUERYACK);
            setMessageId(messageId);
        }

        public QueryAckMessage(Message.Header header) throws IOException {
            super(header);
        }

        @Override // io.rong.push.core.PushProtocalStack.RetryableMessage, io.rong.push.core.PushProtocalStack.Message
        protected int messageLength() {
            byte[] bArr = this.data;
            if (bArr == null || bArr.length <= 0) {
                return 8;
            }
            return 8 + bArr.length;
        }

        @Override // io.rong.push.core.PushProtocalStack.RetryableMessage, io.rong.push.core.PushProtocalStack.Message
        protected void writeMessage(OutputStream out) throws IOException {
            super.writeMessage(out);
            DataOutputStream dataOutputStream = new DataOutputStream(out);
            dataOutputStream.writeInt(this.date);
            dataOutputStream.writeInt(this.status);
            byte[] bArr = this.data;
            if (bArr != null && bArr.length > 0) {
                dataOutputStream.write(bArr);
            }
            dataOutputStream.flush();
        }

        @Override // io.rong.push.core.PushProtocalStack.RetryableMessage, io.rong.push.core.PushProtocalStack.Message
        protected void readMessage(InputStream in, int msgLength) throws IOException {
            super.readMessage(in, msgLength);
            DataInputStream dataInputStream = new DataInputStream(in);
            this.date = dataInputStream.readInt();
            this.status = dataInputStream.readInt();
            if (msgLength > 1024) {
                throw new IOException("[PushProtocalStack] Length of message is too large :  " + msgLength);
            }
            if (msgLength > 8) {
                byte[] bArr = new byte[msgLength - 8];
                this.data = bArr;
                if (dataInputStream.read(bArr) == -1) {
                    RLog.e("PushProtocal", "dis.read value is -1");
                }
            }
        }

        public int getStatus() {
            return this.status;
        }

        @Override // io.rong.push.core.PushProtocalStack.Message
        public void setDup(boolean dup) {
            throw new UnsupportedOperationException("PubAck messages don't use the DUP flag.");
        }

        @Override // io.rong.push.core.PushProtocalStack.Message
        public void setQos(QoS qos) {
            throw new UnsupportedOperationException("PubAck messages don't use the QoS flags.");
        }

        public String getDataAsString() {
            byte[] bArr = this.data;
            if (bArr != null) {
                return FormatUtil.toString(bArr);
            }
            return null;
        }
    }
}
