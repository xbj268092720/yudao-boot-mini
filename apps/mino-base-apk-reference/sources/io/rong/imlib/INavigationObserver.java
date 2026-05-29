package io.rong.imlib;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* loaded from: classes2.dex */
public interface INavigationObserver extends IInterface {
    public static final String DESCRIPTOR = "io.rong.imlib.INavigationObserver";

    public static class Default implements INavigationObserver {
        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }

        @Override // io.rong.imlib.INavigationObserver
        public void onError(String userId, int errorCode) throws RemoteException {
        }

        @Override // io.rong.imlib.INavigationObserver
        public void onSuccess(String userId) throws RemoteException {
        }

        @Override // io.rong.imlib.INavigationObserver
        public void onUpdate(String reason) throws RemoteException {
        }
    }

    void onError(String userId, int errorCode) throws RemoteException;

    void onSuccess(String userId) throws RemoteException;

    void onUpdate(String reason) throws RemoteException;

    public static abstract class Stub extends Binder implements INavigationObserver {
        static final int TRANSACTION_onError = 3;
        static final int TRANSACTION_onSuccess = 1;
        static final int TRANSACTION_onUpdate = 2;

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        public Stub() {
            attachInterface(this, INavigationObserver.DESCRIPTOR);
        }

        public static INavigationObserver asInterface(IBinder obj) {
            if (obj == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = obj.queryLocalInterface(INavigationObserver.DESCRIPTOR);
            if (iInterfaceQueryLocalInterface != null && (iInterfaceQueryLocalInterface instanceof INavigationObserver)) {
                return (INavigationObserver) iInterfaceQueryLocalInterface;
            }
            return new Proxy(obj);
        }

        @Override // android.os.Binder
        public boolean onTransact(int code, Parcel data, Parcel reply, int flags) throws RemoteException {
            if (code >= 1 && code <= 16777215) {
                data.enforceInterface(INavigationObserver.DESCRIPTOR);
            }
            if (code == 1598968902) {
                reply.writeString(INavigationObserver.DESCRIPTOR);
                return true;
            }
            if (code == 1) {
                onSuccess(data.readString());
                reply.writeNoException();
            } else if (code == 2) {
                onUpdate(data.readString());
                reply.writeNoException();
            } else if (code == 3) {
                onError(data.readString(), data.readInt());
                reply.writeNoException();
            } else {
                return super.onTransact(code, data, reply, flags);
            }
            return true;
        }

        private static class Proxy implements INavigationObserver {
            private IBinder mRemote;

            public String getInterfaceDescriptor() {
                return INavigationObserver.DESCRIPTOR;
            }

            Proxy(IBinder remote) {
                this.mRemote = remote;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            @Override // io.rong.imlib.INavigationObserver
            public void onSuccess(String userId) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(INavigationObserver.DESCRIPTOR);
                    parcelObtain.writeString(userId);
                    this.mRemote.transact(1, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // io.rong.imlib.INavigationObserver
            public void onUpdate(String reason) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(INavigationObserver.DESCRIPTOR);
                    parcelObtain.writeString(reason);
                    this.mRemote.transact(2, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // io.rong.imlib.INavigationObserver
            public void onError(String userId, int errorCode) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(INavigationObserver.DESCRIPTOR);
                    parcelObtain.writeString(userId);
                    parcelObtain.writeInt(errorCode);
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
