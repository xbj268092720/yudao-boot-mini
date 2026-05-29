package io.rong.imlib;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import java.util.List;

/* loaded from: classes2.dex */
public interface IPageResultCallback extends IInterface {
    public static final String DESCRIPTOR = "io.rong.imlib.IPageResultCallback";

    public static class Default implements IPageResultCallback {
        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }

        @Override // io.rong.imlib.IPageResultCallback
        public void onComplete(String pageToken, int totalCount) throws RemoteException {
        }

        @Override // io.rong.imlib.IPageResultCallback
        public void onFailure(int coreErrorCode) throws RemoteException {
        }

        @Override // io.rong.imlib.IPageResultCallback
        public void onNext(List model) throws RemoteException {
        }
    }

    void onComplete(String pageToken, int totalCount) throws RemoteException;

    void onFailure(int coreErrorCode) throws RemoteException;

    void onNext(List model) throws RemoteException;

    public static abstract class Stub extends Binder implements IPageResultCallback {
        static final int TRANSACTION_onComplete = 2;
        static final int TRANSACTION_onFailure = 3;
        static final int TRANSACTION_onNext = 1;

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        public Stub() {
            attachInterface(this, IPageResultCallback.DESCRIPTOR);
        }

        public static IPageResultCallback asInterface(IBinder obj) {
            if (obj == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = obj.queryLocalInterface(IPageResultCallback.DESCRIPTOR);
            if (iInterfaceQueryLocalInterface != null && (iInterfaceQueryLocalInterface instanceof IPageResultCallback)) {
                return (IPageResultCallback) iInterfaceQueryLocalInterface;
            }
            return new Proxy(obj);
        }

        @Override // android.os.Binder
        public boolean onTransact(int code, Parcel data, Parcel reply, int flags) throws RemoteException {
            if (code >= 1 && code <= 16777215) {
                data.enforceInterface(IPageResultCallback.DESCRIPTOR);
            }
            if (code == 1598968902) {
                reply.writeString(IPageResultCallback.DESCRIPTOR);
                return true;
            }
            if (code == 1) {
                onNext(data.readArrayList(getClass().getClassLoader()));
                reply.writeNoException();
            } else if (code == 2) {
                onComplete(data.readString(), data.readInt());
                reply.writeNoException();
            } else if (code == 3) {
                onFailure(data.readInt());
                reply.writeNoException();
            } else {
                return super.onTransact(code, data, reply, flags);
            }
            return true;
        }

        private static class Proxy implements IPageResultCallback {
            private IBinder mRemote;

            public String getInterfaceDescriptor() {
                return IPageResultCallback.DESCRIPTOR;
            }

            Proxy(IBinder remote) {
                this.mRemote = remote;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            @Override // io.rong.imlib.IPageResultCallback
            public void onNext(List model) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IPageResultCallback.DESCRIPTOR);
                    parcelObtain.writeList(model);
                    this.mRemote.transact(1, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // io.rong.imlib.IPageResultCallback
            public void onComplete(String pageToken, int totalCount) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IPageResultCallback.DESCRIPTOR);
                    parcelObtain.writeString(pageToken);
                    parcelObtain.writeInt(totalCount);
                    this.mRemote.transact(2, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // io.rong.imlib.IPageResultCallback
            public void onFailure(int coreErrorCode) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IPageResultCallback.DESCRIPTOR);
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
