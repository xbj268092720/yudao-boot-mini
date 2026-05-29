package io.rong.imlib;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* loaded from: classes2.dex */
public interface IConnectStringCallback extends IInterface {
    public static final String DESCRIPTOR = "io.rong.imlib.IConnectStringCallback";

    public static class Default implements IConnectStringCallback {
        @Override // io.rong.imlib.IConnectStringCallback
        public void OnDatabaseOpened(int code, boolean recreate) throws RemoteException {
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }

        @Override // io.rong.imlib.IConnectStringCallback
        public void onComplete(String string) throws RemoteException {
        }

        @Override // io.rong.imlib.IConnectStringCallback
        public void onFailure(int coreErrorCode) throws RemoteException {
        }
    }

    void OnDatabaseOpened(int code, boolean recreate) throws RemoteException;

    void onComplete(String string) throws RemoteException;

    void onFailure(int coreErrorCode) throws RemoteException;

    public static abstract class Stub extends Binder implements IConnectStringCallback {
        static final int TRANSACTION_OnDatabaseOpened = 3;
        static final int TRANSACTION_onComplete = 1;
        static final int TRANSACTION_onFailure = 2;

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        public Stub() {
            attachInterface(this, IConnectStringCallback.DESCRIPTOR);
        }

        public static IConnectStringCallback asInterface(IBinder obj) {
            if (obj == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = obj.queryLocalInterface(IConnectStringCallback.DESCRIPTOR);
            if (iInterfaceQueryLocalInterface != null && (iInterfaceQueryLocalInterface instanceof IConnectStringCallback)) {
                return (IConnectStringCallback) iInterfaceQueryLocalInterface;
            }
            return new Proxy(obj);
        }

        @Override // android.os.Binder
        public boolean onTransact(int code, Parcel data, Parcel reply, int flags) throws RemoteException {
            if (code >= 1 && code <= 16777215) {
                data.enforceInterface(IConnectStringCallback.DESCRIPTOR);
            }
            if (code == 1598968902) {
                reply.writeString(IConnectStringCallback.DESCRIPTOR);
                return true;
            }
            if (code == 1) {
                onComplete(data.readString());
                reply.writeNoException();
            } else if (code == 2) {
                onFailure(data.readInt());
                reply.writeNoException();
            } else if (code == 3) {
                OnDatabaseOpened(data.readInt(), data.readInt() != 0);
                reply.writeNoException();
            } else {
                return super.onTransact(code, data, reply, flags);
            }
            return true;
        }

        private static class Proxy implements IConnectStringCallback {
            private IBinder mRemote;

            public String getInterfaceDescriptor() {
                return IConnectStringCallback.DESCRIPTOR;
            }

            Proxy(IBinder remote) {
                this.mRemote = remote;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            @Override // io.rong.imlib.IConnectStringCallback
            public void onComplete(String string) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IConnectStringCallback.DESCRIPTOR);
                    parcelObtain.writeString(string);
                    this.mRemote.transact(1, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // io.rong.imlib.IConnectStringCallback
            public void onFailure(int coreErrorCode) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IConnectStringCallback.DESCRIPTOR);
                    parcelObtain.writeInt(coreErrorCode);
                    this.mRemote.transact(2, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // io.rong.imlib.IConnectStringCallback
            public void OnDatabaseOpened(int code, boolean recreate) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IConnectStringCallback.DESCRIPTOR);
                    parcelObtain.writeInt(code);
                    parcelObtain.writeInt(recreate ? 1 : 0);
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
