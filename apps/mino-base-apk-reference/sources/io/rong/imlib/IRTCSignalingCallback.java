package io.rong.imlib;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* loaded from: classes2.dex */
public interface IRTCSignalingCallback extends IInterface {
    public static final String DESCRIPTOR = "io.rong.imlib.IRTCSignalingCallback";

    public static class Default implements IRTCSignalingCallback {
        @Override // io.rong.imlib.IRTCSignalingCallback
        public void OnError(int code) throws RemoteException {
        }

        @Override // io.rong.imlib.IRTCSignalingCallback
        public void OnSuccess(byte[] buffer) throws RemoteException {
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }
    }

    void OnError(int code) throws RemoteException;

    void OnSuccess(byte[] buffer) throws RemoteException;

    public static abstract class Stub extends Binder implements IRTCSignalingCallback {
        static final int TRANSACTION_OnError = 2;
        static final int TRANSACTION_OnSuccess = 1;

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        public Stub() {
            attachInterface(this, IRTCSignalingCallback.DESCRIPTOR);
        }

        public static IRTCSignalingCallback asInterface(IBinder obj) {
            if (obj == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = obj.queryLocalInterface(IRTCSignalingCallback.DESCRIPTOR);
            if (iInterfaceQueryLocalInterface != null && (iInterfaceQueryLocalInterface instanceof IRTCSignalingCallback)) {
                return (IRTCSignalingCallback) iInterfaceQueryLocalInterface;
            }
            return new Proxy(obj);
        }

        @Override // android.os.Binder
        public boolean onTransact(int code, Parcel data, Parcel reply, int flags) throws RemoteException {
            if (code >= 1 && code <= 16777215) {
                data.enforceInterface(IRTCSignalingCallback.DESCRIPTOR);
            }
            if (code == 1598968902) {
                reply.writeString(IRTCSignalingCallback.DESCRIPTOR);
                return true;
            }
            if (code == 1) {
                OnSuccess(data.createByteArray());
                reply.writeNoException();
            } else if (code == 2) {
                OnError(data.readInt());
                reply.writeNoException();
            } else {
                return super.onTransact(code, data, reply, flags);
            }
            return true;
        }

        private static class Proxy implements IRTCSignalingCallback {
            private IBinder mRemote;

            public String getInterfaceDescriptor() {
                return IRTCSignalingCallback.DESCRIPTOR;
            }

            Proxy(IBinder remote) {
                this.mRemote = remote;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            @Override // io.rong.imlib.IRTCSignalingCallback
            public void OnSuccess(byte[] buffer) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IRTCSignalingCallback.DESCRIPTOR);
                    parcelObtain.writeByteArray(buffer);
                    this.mRemote.transact(1, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // io.rong.imlib.IRTCSignalingCallback
            public void OnError(int code) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IRTCSignalingCallback.DESCRIPTOR);
                    parcelObtain.writeInt(code);
                    this.mRemote.transact(2, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }
        }
    }
}
