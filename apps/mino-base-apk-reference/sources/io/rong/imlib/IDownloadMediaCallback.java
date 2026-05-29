package io.rong.imlib;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* loaded from: classes2.dex */
public interface IDownloadMediaCallback extends IInterface {
    public static final String DESCRIPTOR = "io.rong.imlib.IDownloadMediaCallback";

    public static class Default implements IDownloadMediaCallback {
        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }

        @Override // io.rong.imlib.IDownloadMediaCallback
        public void onComplete(String url) throws RemoteException {
        }

        @Override // io.rong.imlib.IDownloadMediaCallback
        public void onFailure(int coreErrorCode) throws RemoteException {
        }

        @Override // io.rong.imlib.IDownloadMediaCallback
        public void onProgress(int progress) throws RemoteException {
        }
    }

    void onComplete(String url) throws RemoteException;

    void onFailure(int coreErrorCode) throws RemoteException;

    void onProgress(int progress) throws RemoteException;

    public static abstract class Stub extends Binder implements IDownloadMediaCallback {
        static final int TRANSACTION_onComplete = 1;
        static final int TRANSACTION_onFailure = 2;
        static final int TRANSACTION_onProgress = 3;

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        public Stub() {
            attachInterface(this, IDownloadMediaCallback.DESCRIPTOR);
        }

        public static IDownloadMediaCallback asInterface(IBinder obj) {
            if (obj == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = obj.queryLocalInterface(IDownloadMediaCallback.DESCRIPTOR);
            if (iInterfaceQueryLocalInterface != null && (iInterfaceQueryLocalInterface instanceof IDownloadMediaCallback)) {
                return (IDownloadMediaCallback) iInterfaceQueryLocalInterface;
            }
            return new Proxy(obj);
        }

        @Override // android.os.Binder
        public boolean onTransact(int code, Parcel data, Parcel reply, int flags) throws RemoteException {
            if (code >= 1 && code <= 16777215) {
                data.enforceInterface(IDownloadMediaCallback.DESCRIPTOR);
            }
            if (code == 1598968902) {
                reply.writeString(IDownloadMediaCallback.DESCRIPTOR);
                return true;
            }
            if (code == 1) {
                onComplete(data.readString());
                reply.writeNoException();
            } else if (code == 2) {
                onFailure(data.readInt());
                reply.writeNoException();
            } else if (code == 3) {
                onProgress(data.readInt());
                reply.writeNoException();
            } else {
                return super.onTransact(code, data, reply, flags);
            }
            return true;
        }

        private static class Proxy implements IDownloadMediaCallback {
            private IBinder mRemote;

            public String getInterfaceDescriptor() {
                return IDownloadMediaCallback.DESCRIPTOR;
            }

            Proxy(IBinder remote) {
                this.mRemote = remote;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            @Override // io.rong.imlib.IDownloadMediaCallback
            public void onComplete(String url) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IDownloadMediaCallback.DESCRIPTOR);
                    parcelObtain.writeString(url);
                    this.mRemote.transact(1, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // io.rong.imlib.IDownloadMediaCallback
            public void onFailure(int coreErrorCode) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IDownloadMediaCallback.DESCRIPTOR);
                    parcelObtain.writeInt(coreErrorCode);
                    this.mRemote.transact(2, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // io.rong.imlib.IDownloadMediaCallback
            public void onProgress(int progress) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IDownloadMediaCallback.DESCRIPTOR);
                    parcelObtain.writeInt(progress);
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
