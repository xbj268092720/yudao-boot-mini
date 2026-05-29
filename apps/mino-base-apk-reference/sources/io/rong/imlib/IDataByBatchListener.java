package io.rong.imlib;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import java.util.Map;

/* loaded from: classes2.dex */
public interface IDataByBatchListener extends IInterface {
    public static final String DESCRIPTOR = "io.rong.imlib.IDataByBatchListener";

    public static class Default implements IDataByBatchListener {
        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }

        @Override // io.rong.imlib.IDataByBatchListener
        public void onComplete() throws RemoteException {
        }

        @Override // io.rong.imlib.IDataByBatchListener
        public void onError(int status) throws RemoteException {
        }

        @Override // io.rong.imlib.IDataByBatchListener
        public void onProgress(Map data) throws RemoteException {
        }
    }

    void onComplete() throws RemoteException;

    void onError(int status) throws RemoteException;

    void onProgress(Map data) throws RemoteException;

    public static abstract class Stub extends Binder implements IDataByBatchListener {
        static final int TRANSACTION_onComplete = 2;
        static final int TRANSACTION_onError = 3;
        static final int TRANSACTION_onProgress = 1;

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        public Stub() {
            attachInterface(this, IDataByBatchListener.DESCRIPTOR);
        }

        public static IDataByBatchListener asInterface(IBinder obj) {
            if (obj == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = obj.queryLocalInterface(IDataByBatchListener.DESCRIPTOR);
            if (iInterfaceQueryLocalInterface != null && (iInterfaceQueryLocalInterface instanceof IDataByBatchListener)) {
                return (IDataByBatchListener) iInterfaceQueryLocalInterface;
            }
            return new Proxy(obj);
        }

        @Override // android.os.Binder
        public boolean onTransact(int code, Parcel data, Parcel reply, int flags) throws RemoteException {
            if (code >= 1 && code <= 16777215) {
                data.enforceInterface(IDataByBatchListener.DESCRIPTOR);
            }
            if (code == 1598968902) {
                reply.writeString(IDataByBatchListener.DESCRIPTOR);
                return true;
            }
            if (code == 1) {
                onProgress(data.readHashMap(getClass().getClassLoader()));
                reply.writeNoException();
            } else if (code == 2) {
                onComplete();
                reply.writeNoException();
            } else if (code == 3) {
                onError(data.readInt());
                reply.writeNoException();
            } else {
                return super.onTransact(code, data, reply, flags);
            }
            return true;
        }

        private static class Proxy implements IDataByBatchListener {
            private IBinder mRemote;

            public String getInterfaceDescriptor() {
                return IDataByBatchListener.DESCRIPTOR;
            }

            Proxy(IBinder remote) {
                this.mRemote = remote;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            @Override // io.rong.imlib.IDataByBatchListener
            public void onProgress(Map data) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IDataByBatchListener.DESCRIPTOR);
                    parcelObtain.writeMap(data);
                    this.mRemote.transact(1, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // io.rong.imlib.IDataByBatchListener
            public void onComplete() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IDataByBatchListener.DESCRIPTOR);
                    this.mRemote.transact(2, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // io.rong.imlib.IDataByBatchListener
            public void onError(int status) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IDataByBatchListener.DESCRIPTOR);
                    parcelObtain.writeInt(status);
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
