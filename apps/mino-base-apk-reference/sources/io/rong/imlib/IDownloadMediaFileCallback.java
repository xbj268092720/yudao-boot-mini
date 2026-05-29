package io.rong.imlib;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* loaded from: classes2.dex */
public interface IDownloadMediaFileCallback extends IInterface {
    public static final String DESCRIPTOR = "io.rong.imlib.IDownloadMediaFileCallback";

    public static class Default implements IDownloadMediaFileCallback {
        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }

        @Override // io.rong.imlib.IDownloadMediaFileCallback
        public void onCanceled() throws RemoteException {
        }

        @Override // io.rong.imlib.IDownloadMediaFileCallback
        public void onComplete(String localPath) throws RemoteException {
        }

        @Override // io.rong.imlib.IDownloadMediaFileCallback
        public void onFailure(int coreErrorCode) throws RemoteException {
        }

        @Override // io.rong.imlib.IDownloadMediaFileCallback
        public void onFileNameChanged(String newFileName) throws RemoteException {
        }

        @Override // io.rong.imlib.IDownloadMediaFileCallback
        public void onProgress(int progress) throws RemoteException {
        }
    }

    void onCanceled() throws RemoteException;

    void onComplete(String localPath) throws RemoteException;

    void onFailure(int coreErrorCode) throws RemoteException;

    void onFileNameChanged(String newFileName) throws RemoteException;

    void onProgress(int progress) throws RemoteException;

    public static abstract class Stub extends Binder implements IDownloadMediaFileCallback {
        static final int TRANSACTION_onCanceled = 5;
        static final int TRANSACTION_onComplete = 2;
        static final int TRANSACTION_onFailure = 3;
        static final int TRANSACTION_onFileNameChanged = 1;
        static final int TRANSACTION_onProgress = 4;

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        public Stub() {
            attachInterface(this, IDownloadMediaFileCallback.DESCRIPTOR);
        }

        public static IDownloadMediaFileCallback asInterface(IBinder obj) {
            if (obj == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = obj.queryLocalInterface(IDownloadMediaFileCallback.DESCRIPTOR);
            if (iInterfaceQueryLocalInterface != null && (iInterfaceQueryLocalInterface instanceof IDownloadMediaFileCallback)) {
                return (IDownloadMediaFileCallback) iInterfaceQueryLocalInterface;
            }
            return new Proxy(obj);
        }

        @Override // android.os.Binder
        public boolean onTransact(int code, Parcel data, Parcel reply, int flags) throws RemoteException {
            if (code >= 1 && code <= 16777215) {
                data.enforceInterface(IDownloadMediaFileCallback.DESCRIPTOR);
            }
            if (code == 1598968902) {
                reply.writeString(IDownloadMediaFileCallback.DESCRIPTOR);
                return true;
            }
            if (code == 1) {
                onFileNameChanged(data.readString());
                reply.writeNoException();
            } else if (code == 2) {
                onComplete(data.readString());
                reply.writeNoException();
            } else if (code == 3) {
                onFailure(data.readInt());
                reply.writeNoException();
            } else if (code == 4) {
                onProgress(data.readInt());
                reply.writeNoException();
            } else if (code == 5) {
                onCanceled();
                reply.writeNoException();
            } else {
                return super.onTransact(code, data, reply, flags);
            }
            return true;
        }

        private static class Proxy implements IDownloadMediaFileCallback {
            private IBinder mRemote;

            public String getInterfaceDescriptor() {
                return IDownloadMediaFileCallback.DESCRIPTOR;
            }

            Proxy(IBinder remote) {
                this.mRemote = remote;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            @Override // io.rong.imlib.IDownloadMediaFileCallback
            public void onFileNameChanged(String newFileName) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IDownloadMediaFileCallback.DESCRIPTOR);
                    parcelObtain.writeString(newFileName);
                    this.mRemote.transact(1, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // io.rong.imlib.IDownloadMediaFileCallback
            public void onComplete(String localPath) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IDownloadMediaFileCallback.DESCRIPTOR);
                    parcelObtain.writeString(localPath);
                    this.mRemote.transact(2, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // io.rong.imlib.IDownloadMediaFileCallback
            public void onFailure(int coreErrorCode) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IDownloadMediaFileCallback.DESCRIPTOR);
                    parcelObtain.writeInt(coreErrorCode);
                    this.mRemote.transact(3, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // io.rong.imlib.IDownloadMediaFileCallback
            public void onProgress(int progress) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IDownloadMediaFileCallback.DESCRIPTOR);
                    parcelObtain.writeInt(progress);
                    this.mRemote.transact(4, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // io.rong.imlib.IDownloadMediaFileCallback
            public void onCanceled() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IDownloadMediaFileCallback.DESCRIPTOR);
                    this.mRemote.transact(5, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }
        }
    }
}
