package io.rong.imlib;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* loaded from: classes2.dex */
public interface IRTCHeartbeatListenerEx extends IInterface {
    public static final String DESCRIPTOR = "io.rong.imlib.IRTCHeartbeatListenerEx";

    public static class Default implements IRTCHeartbeatListenerEx {
        @Override // io.rong.imlib.IRTCHeartbeatListenerEx
        public void OnRTCHeartbeat(int code, String roomId) throws RemoteException {
        }

        @Override // io.rong.imlib.IRTCHeartbeatListenerEx
        public void OnRTCHeartbeatSend(String roomId, int seqId) throws RemoteException {
        }

        @Override // io.rong.imlib.IRTCHeartbeatListenerEx
        public void OnRTCHeartbeatWithSeqId(int code, String roomId, int seqId, long version) throws RemoteException {
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }
    }

    void OnRTCHeartbeat(int code, String roomId) throws RemoteException;

    void OnRTCHeartbeatSend(String roomId, int seqId) throws RemoteException;

    void OnRTCHeartbeatWithSeqId(int code, String roomId, int seqId, long version) throws RemoteException;

    public static abstract class Stub extends Binder implements IRTCHeartbeatListenerEx {
        static final int TRANSACTION_OnRTCHeartbeat = 1;
        static final int TRANSACTION_OnRTCHeartbeatSend = 2;
        static final int TRANSACTION_OnRTCHeartbeatWithSeqId = 3;

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        public Stub() {
            attachInterface(this, IRTCHeartbeatListenerEx.DESCRIPTOR);
        }

        public static IRTCHeartbeatListenerEx asInterface(IBinder obj) {
            if (obj == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = obj.queryLocalInterface(IRTCHeartbeatListenerEx.DESCRIPTOR);
            if (iInterfaceQueryLocalInterface != null && (iInterfaceQueryLocalInterface instanceof IRTCHeartbeatListenerEx)) {
                return (IRTCHeartbeatListenerEx) iInterfaceQueryLocalInterface;
            }
            return new Proxy(obj);
        }

        @Override // android.os.Binder
        public boolean onTransact(int code, Parcel data, Parcel reply, int flags) throws RemoteException {
            if (code >= 1 && code <= 16777215) {
                data.enforceInterface(IRTCHeartbeatListenerEx.DESCRIPTOR);
            }
            if (code == 1598968902) {
                reply.writeString(IRTCHeartbeatListenerEx.DESCRIPTOR);
                return true;
            }
            if (code == 1) {
                OnRTCHeartbeat(data.readInt(), data.readString());
                reply.writeNoException();
            } else if (code == 2) {
                OnRTCHeartbeatSend(data.readString(), data.readInt());
                reply.writeNoException();
            } else if (code == 3) {
                OnRTCHeartbeatWithSeqId(data.readInt(), data.readString(), data.readInt(), data.readLong());
                reply.writeNoException();
            } else {
                return super.onTransact(code, data, reply, flags);
            }
            return true;
        }

        private static class Proxy implements IRTCHeartbeatListenerEx {
            private IBinder mRemote;

            public String getInterfaceDescriptor() {
                return IRTCHeartbeatListenerEx.DESCRIPTOR;
            }

            Proxy(IBinder remote) {
                this.mRemote = remote;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            @Override // io.rong.imlib.IRTCHeartbeatListenerEx
            public void OnRTCHeartbeat(int code, String roomId) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IRTCHeartbeatListenerEx.DESCRIPTOR);
                    parcelObtain.writeInt(code);
                    parcelObtain.writeString(roomId);
                    this.mRemote.transact(1, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // io.rong.imlib.IRTCHeartbeatListenerEx
            public void OnRTCHeartbeatSend(String roomId, int seqId) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IRTCHeartbeatListenerEx.DESCRIPTOR);
                    parcelObtain.writeString(roomId);
                    parcelObtain.writeInt(seqId);
                    this.mRemote.transact(2, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // io.rong.imlib.IRTCHeartbeatListenerEx
            public void OnRTCHeartbeatWithSeqId(int code, String roomId, int seqId, long version) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IRTCHeartbeatListenerEx.DESCRIPTOR);
                    parcelObtain.writeInt(code);
                    parcelObtain.writeString(roomId);
                    parcelObtain.writeInt(seqId);
                    parcelObtain.writeLong(version);
                    this.mRemote.transact(3, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }
        }
    }
}
