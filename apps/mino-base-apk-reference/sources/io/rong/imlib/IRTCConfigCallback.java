package io.rong.imlib;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* loaded from: classes2.dex */
public interface IRTCConfigCallback extends IInterface {
    public static final String DESCRIPTOR = "io.rong.imlib.IRTCConfigCallback";

    public static class Default implements IRTCConfigCallback {
        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }

        @Override // io.rong.imlib.IRTCConfigCallback
        public void onError(int status) throws RemoteException {
        }

        @Override // io.rong.imlib.IRTCConfigCallback
        public void onSuccess(String config, long version) throws RemoteException {
        }
    }

    void onError(int status) throws RemoteException;

    void onSuccess(String config, long version) throws RemoteException;

    public static abstract class Stub extends Binder implements IRTCConfigCallback {
        static final int TRANSACTION_onError = 2;
        static final int TRANSACTION_onSuccess = 1;

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        public Stub() {
            attachInterface(this, IRTCConfigCallback.DESCRIPTOR);
        }

        public static IRTCConfigCallback asInterface(IBinder obj) {
            if (obj == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = obj.queryLocalInterface(IRTCConfigCallback.DESCRIPTOR);
            if (iInterfaceQueryLocalInterface != null && (iInterfaceQueryLocalInterface instanceof IRTCConfigCallback)) {
                return (IRTCConfigCallback) iInterfaceQueryLocalInterface;
            }
            return new Proxy(obj);
        }

        @Override // android.os.Binder
        public boolean onTransact(int code, Parcel data, Parcel reply, int flags) throws RemoteException {
            if (code >= 1 && code <= 16777215) {
                data.enforceInterface(IRTCConfigCallback.DESCRIPTOR);
            }
            if (code == 1598968902) {
                reply.writeString(IRTCConfigCallback.DESCRIPTOR);
                return true;
            }
            if (code == 1) {
                onSuccess(data.readString(), data.readLong());
                reply.writeNoException();
            } else if (code == 2) {
                onError(data.readInt());
                reply.writeNoException();
            } else {
                return super.onTransact(code, data, reply, flags);
            }
            return true;
        }

        private static class Proxy implements IRTCConfigCallback {
            private IBinder mRemote;

            public String getInterfaceDescriptor() {
                return IRTCConfigCallback.DESCRIPTOR;
            }

            Proxy(IBinder remote) {
                this.mRemote = remote;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            @Override // io.rong.imlib.IRTCConfigCallback
            public void onSuccess(String config, long version) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IRTCConfigCallback.DESCRIPTOR);
                    parcelObtain.writeString(config);
                    parcelObtain.writeLong(version);
                    this.mRemote.transact(1, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // io.rong.imlib.IRTCConfigCallback
            public void onError(int status) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IRTCConfigCallback.DESCRIPTOR);
                    parcelObtain.writeInt(status);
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
