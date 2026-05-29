package io.rong.imlib;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import java.util.List;
import java.util.Map;

/* loaded from: classes2.dex */
public interface IProgressExResultCallback extends IInterface {
    public static final String DESCRIPTOR = "io.rong.imlib.IProgressExResultCallback";

    public static class Default implements IProgressExResultCallback {
        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }

        @Override // io.rong.imlib.IProgressExResultCallback
        public void onComplete(Map map) throws RemoteException {
        }

        @Override // io.rong.imlib.IProgressExResultCallback
        public void onFailure(int coreErrorCode) throws RemoteException {
        }

        @Override // io.rong.imlib.IProgressExResultCallback
        public void onNext(List model) throws RemoteException {
        }
    }

    void onComplete(Map map) throws RemoteException;

    void onFailure(int coreErrorCode) throws RemoteException;

    void onNext(List model) throws RemoteException;

    public static abstract class Stub extends Binder implements IProgressExResultCallback {
        static final int TRANSACTION_onComplete = 2;
        static final int TRANSACTION_onFailure = 3;
        static final int TRANSACTION_onNext = 1;

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        public Stub() {
            attachInterface(this, IProgressExResultCallback.DESCRIPTOR);
        }

        public static IProgressExResultCallback asInterface(IBinder obj) {
            if (obj == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = obj.queryLocalInterface(IProgressExResultCallback.DESCRIPTOR);
            if (iInterfaceQueryLocalInterface != null && (iInterfaceQueryLocalInterface instanceof IProgressExResultCallback)) {
                return (IProgressExResultCallback) iInterfaceQueryLocalInterface;
            }
            return new Proxy(obj);
        }

        @Override // android.os.Binder
        public boolean onTransact(int code, Parcel data, Parcel reply, int flags) throws RemoteException {
            if (code >= 1 && code <= 16777215) {
                data.enforceInterface(IProgressExResultCallback.DESCRIPTOR);
            }
            if (code == 1598968902) {
                reply.writeString(IProgressExResultCallback.DESCRIPTOR);
                return true;
            }
            if (code == 1) {
                onNext(data.readArrayList(getClass().getClassLoader()));
                reply.writeNoException();
            } else if (code == 2) {
                onComplete(data.readHashMap(getClass().getClassLoader()));
                reply.writeNoException();
            } else if (code == 3) {
                onFailure(data.readInt());
                reply.writeNoException();
            } else {
                return super.onTransact(code, data, reply, flags);
            }
            return true;
        }

        private static class Proxy implements IProgressExResultCallback {
            private IBinder mRemote;

            public String getInterfaceDescriptor() {
                return IProgressExResultCallback.DESCRIPTOR;
            }

            Proxy(IBinder remote) {
                this.mRemote = remote;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            @Override // io.rong.imlib.IProgressExResultCallback
            public void onNext(List model) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IProgressExResultCallback.DESCRIPTOR);
                    parcelObtain.writeList(model);
                    this.mRemote.transact(1, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // io.rong.imlib.IProgressExResultCallback
            public void onComplete(Map map) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IProgressExResultCallback.DESCRIPTOR);
                    parcelObtain.writeMap(map);
                    this.mRemote.transact(2, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // io.rong.imlib.IProgressExResultCallback
            public void onFailure(int coreErrorCode) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IProgressExResultCallback.DESCRIPTOR);
                    parcelObtain.writeInt(coreErrorCode);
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
