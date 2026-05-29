package io.rong.imlib;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* loaded from: classes2.dex */
public interface IGetUserStatusCallback extends IInterface {
    public static final String DESCRIPTOR = "io.rong.imlib.IGetUserStatusCallback";

    public static class Default implements IGetUserStatusCallback {
        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }

        @Override // io.rong.imlib.IGetUserStatusCallback
        public void onComplete(String platformInfo, int status) throws RemoteException {
        }

        @Override // io.rong.imlib.IGetUserStatusCallback
        public void onFailure(int coreErrorCode) throws RemoteException {
        }
    }

    void onComplete(String platformInfo, int status) throws RemoteException;

    void onFailure(int coreErrorCode) throws RemoteException;

    public static abstract class Stub extends Binder implements IGetUserStatusCallback {
        static final int TRANSACTION_onComplete = 1;
        static final int TRANSACTION_onFailure = 2;

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        public Stub() {
            attachInterface(this, IGetUserStatusCallback.DESCRIPTOR);
        }

        public static IGetUserStatusCallback asInterface(IBinder obj) {
            if (obj == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = obj.queryLocalInterface(IGetUserStatusCallback.DESCRIPTOR);
            if (iInterfaceQueryLocalInterface != null && (iInterfaceQueryLocalInterface instanceof IGetUserStatusCallback)) {
                return (IGetUserStatusCallback) iInterfaceQueryLocalInterface;
            }
            return new Proxy(obj);
        }

        @Override // android.os.Binder
        public boolean onTransact(int code, Parcel data, Parcel reply, int flags) throws RemoteException {
            if (code >= 1 && code <= 16777215) {
                data.enforceInterface(IGetUserStatusCallback.DESCRIPTOR);
            }
            if (code == 1598968902) {
                reply.writeString(IGetUserStatusCallback.DESCRIPTOR);
                return true;
            }
            if (code == 1) {
                onComplete(data.readString(), data.readInt());
                reply.writeNoException();
            } else if (code == 2) {
                onFailure(data.readInt());
                reply.writeNoException();
            } else {
                return super.onTransact(code, data, reply, flags);
            }
            return true;
        }

        private static class Proxy implements IGetUserStatusCallback {
            private IBinder mRemote;

            public String getInterfaceDescriptor() {
                return IGetUserStatusCallback.DESCRIPTOR;
            }

            Proxy(IBinder remote) {
                this.mRemote = remote;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            @Override // io.rong.imlib.IGetUserStatusCallback
            public void onComplete(String platformInfo, int status) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IGetUserStatusCallback.DESCRIPTOR);
                    parcelObtain.writeString(platformInfo);
                    parcelObtain.writeInt(status);
                    this.mRemote.transact(1, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // io.rong.imlib.IGetUserStatusCallback
            public void onFailure(int coreErrorCode) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IGetUserStatusCallback.DESCRIPTOR);
                    parcelObtain.writeInt(coreErrorCode);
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
