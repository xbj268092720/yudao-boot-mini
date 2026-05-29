package io.rong.imlib;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* loaded from: classes2.dex */
public interface IRTCHeartbeatListener extends IInterface {
    public static final String DESCRIPTOR = "io.rong.imlib.IRTCHeartbeatListener";

    public static class Default implements IRTCHeartbeatListener {
        @Override // io.rong.imlib.IRTCHeartbeatListener
        public void OnRTCHeartbeat(int code, String roomId) throws RemoteException {
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }
    }

    void OnRTCHeartbeat(int code, String roomId) throws RemoteException;

    public static abstract class Stub extends Binder implements IRTCHeartbeatListener {
        static final int TRANSACTION_OnRTCHeartbeat = 1;

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        public Stub() {
            attachInterface(this, IRTCHeartbeatListener.DESCRIPTOR);
        }

        public static IRTCHeartbeatListener asInterface(IBinder obj) {
            if (obj == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = obj.queryLocalInterface(IRTCHeartbeatListener.DESCRIPTOR);
            if (iInterfaceQueryLocalInterface != null && (iInterfaceQueryLocalInterface instanceof IRTCHeartbeatListener)) {
                return (IRTCHeartbeatListener) iInterfaceQueryLocalInterface;
            }
            return new Proxy(obj);
        }

        @Override // android.os.Binder
        public boolean onTransact(int code, Parcel data, Parcel reply, int flags) throws RemoteException {
            if (code >= 1 && code <= 16777215) {
                data.enforceInterface(IRTCHeartbeatListener.DESCRIPTOR);
            }
            if (code == 1598968902) {
                reply.writeString(IRTCHeartbeatListener.DESCRIPTOR);
                return true;
            }
            if (code == 1) {
                OnRTCHeartbeat(data.readInt(), data.readString());
                reply.writeNoException();
                return true;
            }
            return super.onTransact(code, data, reply, flags);
        }

        private static class Proxy implements IRTCHeartbeatListener {
            private IBinder mRemote;

            public String getInterfaceDescriptor() {
                return IRTCHeartbeatListener.DESCRIPTOR;
            }

            Proxy(IBinder remote) {
                this.mRemote = remote;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            @Override // io.rong.imlib.IRTCHeartbeatListener
            public void OnRTCHeartbeat(int code, String roomId) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IRTCHeartbeatListener.DESCRIPTOR);
                    parcelObtain.writeInt(code);
                    parcelObtain.writeString(roomId);
                    this.mRemote.transact(1, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }
        }
    }
}
