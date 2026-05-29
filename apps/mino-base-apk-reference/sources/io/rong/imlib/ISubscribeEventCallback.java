package io.rong.imlib;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import java.util.List;

/* loaded from: classes2.dex */
public interface ISubscribeEventCallback extends IInterface {
    public static final String DESCRIPTOR = "io.rong.imlib.ISubscribeEventCallback";

    public static class Default implements ISubscribeEventCallback {
        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }

        @Override // io.rong.imlib.ISubscribeEventCallback
        public void onError(int errorCode, List<String> t) throws RemoteException {
        }

        @Override // io.rong.imlib.ISubscribeEventCallback
        public void onSuccess() throws RemoteException {
        }
    }

    void onError(int errorCode, List<String> t) throws RemoteException;

    void onSuccess() throws RemoteException;

    public static abstract class Stub extends Binder implements ISubscribeEventCallback {
        static final int TRANSACTION_onError = 2;
        static final int TRANSACTION_onSuccess = 1;

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        public Stub() {
            attachInterface(this, ISubscribeEventCallback.DESCRIPTOR);
        }

        public static ISubscribeEventCallback asInterface(IBinder obj) {
            if (obj == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = obj.queryLocalInterface(ISubscribeEventCallback.DESCRIPTOR);
            if (iInterfaceQueryLocalInterface != null && (iInterfaceQueryLocalInterface instanceof ISubscribeEventCallback)) {
                return (ISubscribeEventCallback) iInterfaceQueryLocalInterface;
            }
            return new Proxy(obj);
        }

        @Override // android.os.Binder
        public boolean onTransact(int code, Parcel data, Parcel reply, int flags) throws RemoteException {
            if (code >= 1 && code <= 16777215) {
                data.enforceInterface(ISubscribeEventCallback.DESCRIPTOR);
            }
            if (code == 1598968902) {
                reply.writeString(ISubscribeEventCallback.DESCRIPTOR);
                return true;
            }
            if (code == 1) {
                onSuccess();
                reply.writeNoException();
            } else if (code == 2) {
                onError(data.readInt(), data.createStringArrayList());
                reply.writeNoException();
            } else {
                return super.onTransact(code, data, reply, flags);
            }
            return true;
        }

        private static class Proxy implements ISubscribeEventCallback {
            private IBinder mRemote;

            public String getInterfaceDescriptor() {
                return ISubscribeEventCallback.DESCRIPTOR;
            }

            Proxy(IBinder remote) {
                this.mRemote = remote;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            @Override // io.rong.imlib.ISubscribeEventCallback
            public void onSuccess() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(ISubscribeEventCallback.DESCRIPTOR);
                    this.mRemote.transact(1, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // io.rong.imlib.ISubscribeEventCallback
            public void onError(int errorCode, List<String> t) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(ISubscribeEventCallback.DESCRIPTOR);
                    parcelObtain.writeInt(errorCode);
                    parcelObtain.writeStringList(t);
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
