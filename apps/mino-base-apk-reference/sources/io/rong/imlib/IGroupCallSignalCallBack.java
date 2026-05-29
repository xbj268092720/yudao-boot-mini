package io.rong.imlib;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* loaded from: classes2.dex */
public interface IGroupCallSignalCallBack extends IInterface {
    public static final String DESCRIPTOR = "io.rong.imlib.IGroupCallSignalCallBack";

    public static class Default implements IGroupCallSignalCallBack {
        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }

        @Override // io.rong.imlib.IGroupCallSignalCallBack
        public void onError(int code) throws RemoteException {
        }

        @Override // io.rong.imlib.IGroupCallSignalCallBack
        public void onSuccess(String key, String signalInfo) throws RemoteException {
        }
    }

    void onError(int code) throws RemoteException;

    void onSuccess(String key, String signalInfo) throws RemoteException;

    public static abstract class Stub extends Binder implements IGroupCallSignalCallBack {
        static final int TRANSACTION_onError = 2;
        static final int TRANSACTION_onSuccess = 1;

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        public Stub() {
            attachInterface(this, IGroupCallSignalCallBack.DESCRIPTOR);
        }

        public static IGroupCallSignalCallBack asInterface(IBinder obj) {
            if (obj == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = obj.queryLocalInterface(IGroupCallSignalCallBack.DESCRIPTOR);
            if (iInterfaceQueryLocalInterface != null && (iInterfaceQueryLocalInterface instanceof IGroupCallSignalCallBack)) {
                return (IGroupCallSignalCallBack) iInterfaceQueryLocalInterface;
            }
            return new Proxy(obj);
        }

        @Override // android.os.Binder
        public boolean onTransact(int code, Parcel data, Parcel reply, int flags) throws RemoteException {
            if (code >= 1 && code <= 16777215) {
                data.enforceInterface(IGroupCallSignalCallBack.DESCRIPTOR);
            }
            if (code == 1598968902) {
                reply.writeString(IGroupCallSignalCallBack.DESCRIPTOR);
                return true;
            }
            if (code == 1) {
                onSuccess(data.readString(), data.readString());
                reply.writeNoException();
            } else if (code == 2) {
                onError(data.readInt());
                reply.writeNoException();
            } else {
                return super.onTransact(code, data, reply, flags);
            }
            return true;
        }

        private static class Proxy implements IGroupCallSignalCallBack {
            private IBinder mRemote;

            public String getInterfaceDescriptor() {
                return IGroupCallSignalCallBack.DESCRIPTOR;
            }

            Proxy(IBinder remote) {
                this.mRemote = remote;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            @Override // io.rong.imlib.IGroupCallSignalCallBack
            public void onSuccess(String key, String signalInfo) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IGroupCallSignalCallBack.DESCRIPTOR);
                    parcelObtain.writeString(key);
                    parcelObtain.writeString(signalInfo);
                    this.mRemote.transact(1, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // io.rong.imlib.IGroupCallSignalCallBack
            public void onError(int code) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IGroupCallSignalCallBack.DESCRIPTOR);
                    parcelObtain.writeInt(code);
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
