package io.rong.imlib;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* loaded from: classes2.dex */
public interface IOnDatabaseStatusListener extends IInterface {
    public static final String DESCRIPTOR = "io.rong.imlib.IOnDatabaseStatusListener";

    public static class Default implements IOnDatabaseStatusListener {
        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }

        @Override // io.rong.imlib.IOnDatabaseStatusListener
        public void databaseIsUpgrading(int progress) throws RemoteException {
        }

        @Override // io.rong.imlib.IOnDatabaseStatusListener
        public void databaseUpgradeDidComplete(int code) throws RemoteException {
        }

        @Override // io.rong.imlib.IOnDatabaseStatusListener
        public void databaseUpgradeWillStart() throws RemoteException {
        }
    }

    void databaseIsUpgrading(int progress) throws RemoteException;

    void databaseUpgradeDidComplete(int code) throws RemoteException;

    void databaseUpgradeWillStart() throws RemoteException;

    public static abstract class Stub extends Binder implements IOnDatabaseStatusListener {
        static final int TRANSACTION_databaseIsUpgrading = 2;
        static final int TRANSACTION_databaseUpgradeDidComplete = 3;
        static final int TRANSACTION_databaseUpgradeWillStart = 1;

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        public Stub() {
            attachInterface(this, IOnDatabaseStatusListener.DESCRIPTOR);
        }

        public static IOnDatabaseStatusListener asInterface(IBinder obj) {
            if (obj == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = obj.queryLocalInterface(IOnDatabaseStatusListener.DESCRIPTOR);
            if (iInterfaceQueryLocalInterface != null && (iInterfaceQueryLocalInterface instanceof IOnDatabaseStatusListener)) {
                return (IOnDatabaseStatusListener) iInterfaceQueryLocalInterface;
            }
            return new Proxy(obj);
        }

        @Override // android.os.Binder
        public boolean onTransact(int code, Parcel data, Parcel reply, int flags) throws RemoteException {
            if (code >= 1 && code <= 16777215) {
                data.enforceInterface(IOnDatabaseStatusListener.DESCRIPTOR);
            }
            if (code == 1598968902) {
                reply.writeString(IOnDatabaseStatusListener.DESCRIPTOR);
                return true;
            }
            if (code == 1) {
                databaseUpgradeWillStart();
                reply.writeNoException();
            } else if (code == 2) {
                databaseIsUpgrading(data.readInt());
                reply.writeNoException();
            } else if (code == 3) {
                databaseUpgradeDidComplete(data.readInt());
                reply.writeNoException();
            } else {
                return super.onTransact(code, data, reply, flags);
            }
            return true;
        }

        private static class Proxy implements IOnDatabaseStatusListener {
            private IBinder mRemote;

            public String getInterfaceDescriptor() {
                return IOnDatabaseStatusListener.DESCRIPTOR;
            }

            Proxy(IBinder remote) {
                this.mRemote = remote;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            @Override // io.rong.imlib.IOnDatabaseStatusListener
            public void databaseUpgradeWillStart() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IOnDatabaseStatusListener.DESCRIPTOR);
                    this.mRemote.transact(1, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // io.rong.imlib.IOnDatabaseStatusListener
            public void databaseIsUpgrading(int progress) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IOnDatabaseStatusListener.DESCRIPTOR);
                    parcelObtain.writeInt(progress);
                    this.mRemote.transact(2, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // io.rong.imlib.IOnDatabaseStatusListener
            public void databaseUpgradeDidComplete(int code) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IOnDatabaseStatusListener.DESCRIPTOR);
                    parcelObtain.writeInt(code);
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
