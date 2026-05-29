package io.rong.imlib;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* loaded from: classes2.dex */
public interface ILongSendMessageCallback extends IInterface {
    public static final String DESCRIPTOR = "io.rong.imlib.ILongSendMessageCallback";

    public static class Default implements ILongSendMessageCallback {
        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }

        @Override // io.rong.imlib.ILongSendMessageCallback
        public void onComplete(long result) throws RemoteException {
        }

        @Override // io.rong.imlib.ILongSendMessageCallback
        public void onFailure(long result, int coreErrorCode) throws RemoteException {
        }
    }

    void onComplete(long result) throws RemoteException;

    void onFailure(long result, int coreErrorCode) throws RemoteException;

    public static abstract class Stub extends Binder implements ILongSendMessageCallback {
        static final int TRANSACTION_onComplete = 1;
        static final int TRANSACTION_onFailure = 2;

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        public Stub() {
            attachInterface(this, ILongSendMessageCallback.DESCRIPTOR);
        }

        public static ILongSendMessageCallback asInterface(IBinder obj) {
            if (obj == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = obj.queryLocalInterface(ILongSendMessageCallback.DESCRIPTOR);
            if (iInterfaceQueryLocalInterface != null && (iInterfaceQueryLocalInterface instanceof ILongSendMessageCallback)) {
                return (ILongSendMessageCallback) iInterfaceQueryLocalInterface;
            }
            return new Proxy(obj);
        }

        @Override // android.os.Binder
        public boolean onTransact(int code, Parcel data, Parcel reply, int flags) throws RemoteException {
            if (code >= 1 && code <= 16777215) {
                data.enforceInterface(ILongSendMessageCallback.DESCRIPTOR);
            }
            if (code == 1598968902) {
                reply.writeString(ILongSendMessageCallback.DESCRIPTOR);
                return true;
            }
            if (code == 1) {
                onComplete(data.readLong());
                reply.writeNoException();
            } else if (code == 2) {
                onFailure(data.readLong(), data.readInt());
                reply.writeNoException();
            } else {
                return super.onTransact(code, data, reply, flags);
            }
            return true;
        }

        private static class Proxy implements ILongSendMessageCallback {
            private IBinder mRemote;

            public String getInterfaceDescriptor() {
                return ILongSendMessageCallback.DESCRIPTOR;
            }

            Proxy(IBinder remote) {
                this.mRemote = remote;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            @Override // io.rong.imlib.ILongSendMessageCallback
            public void onComplete(long result) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(ILongSendMessageCallback.DESCRIPTOR);
                    parcelObtain.writeLong(result);
                    this.mRemote.transact(1, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // io.rong.imlib.ILongSendMessageCallback
            public void onFailure(long result, int coreErrorCode) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(ILongSendMessageCallback.DESCRIPTOR);
                    parcelObtain.writeLong(result);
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
