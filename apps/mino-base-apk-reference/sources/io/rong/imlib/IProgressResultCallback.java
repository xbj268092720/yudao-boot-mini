package io.rong.imlib;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import java.util.List;

/* loaded from: classes2.dex */
public interface IProgressResultCallback extends IInterface {
    public static final String DESCRIPTOR = "io.rong.imlib.IProgressResultCallback";

    public static class Default implements IProgressResultCallback {
        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }

        @Override // io.rong.imlib.IProgressResultCallback
        public void onComplete() throws RemoteException {
        }

        @Override // io.rong.imlib.IProgressResultCallback
        public void onFailure(int coreErrorCode) throws RemoteException {
        }

        @Override // io.rong.imlib.IProgressResultCallback
        public void onNext(List model) throws RemoteException {
        }
    }

    void onComplete() throws RemoteException;

    void onFailure(int coreErrorCode) throws RemoteException;

    void onNext(List model) throws RemoteException;

    public static abstract class Stub extends Binder implements IProgressResultCallback {
        static final int TRANSACTION_onComplete = 2;
        static final int TRANSACTION_onFailure = 3;
        static final int TRANSACTION_onNext = 1;

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        public Stub() {
            attachInterface(this, IProgressResultCallback.DESCRIPTOR);
        }

        public static IProgressResultCallback asInterface(IBinder obj) {
            if (obj == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = obj.queryLocalInterface(IProgressResultCallback.DESCRIPTOR);
            if (iInterfaceQueryLocalInterface != null && (iInterfaceQueryLocalInterface instanceof IProgressResultCallback)) {
                return (IProgressResultCallback) iInterfaceQueryLocalInterface;
            }
            return new Proxy(obj);
        }

        @Override // android.os.Binder
        public boolean onTransact(int code, Parcel data, Parcel reply, int flags) throws RemoteException {
            if (code >= 1 && code <= 16777215) {
                data.enforceInterface(IProgressResultCallback.DESCRIPTOR);
            }
            if (code == 1598968902) {
                reply.writeString(IProgressResultCallback.DESCRIPTOR);
                return true;
            }
            if (code == 1) {
                onNext(data.readArrayList(getClass().getClassLoader()));
                reply.writeNoException();
            } else if (code == 2) {
                onComplete();
                reply.writeNoException();
            } else if (code == 3) {
                onFailure(data.readInt());
                reply.writeNoException();
            } else {
                return super.onTransact(code, data, reply, flags);
            }
            return true;
        }

        private static class Proxy implements IProgressResultCallback {
            private IBinder mRemote;

            public String getInterfaceDescriptor() {
                return IProgressResultCallback.DESCRIPTOR;
            }

            Proxy(IBinder remote) {
                this.mRemote = remote;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            @Override // io.rong.imlib.IProgressResultCallback
            public void onNext(List model) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IProgressResultCallback.DESCRIPTOR);
                    parcelObtain.writeList(model);
                    this.mRemote.transact(1, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // io.rong.imlib.IProgressResultCallback
            public void onComplete() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IProgressResultCallback.DESCRIPTOR);
                    this.mRemote.transact(2, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // io.rong.imlib.IProgressResultCallback
            public void onFailure(int coreErrorCode) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IProgressResultCallback.DESCRIPTOR);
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
