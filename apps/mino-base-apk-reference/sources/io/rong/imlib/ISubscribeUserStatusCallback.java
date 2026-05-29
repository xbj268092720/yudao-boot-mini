package io.rong.imlib;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* loaded from: classes2.dex */
public interface ISubscribeUserStatusCallback extends IInterface {
    public static final String DESCRIPTOR = "io.rong.imlib.ISubscribeUserStatusCallback";

    public static class Default implements ISubscribeUserStatusCallback {
        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }

        @Override // io.rong.imlib.ISubscribeUserStatusCallback
        public void onStatusReceived(String objName, String content) throws RemoteException {
        }
    }

    void onStatusReceived(String objName, String content) throws RemoteException;

    public static abstract class Stub extends Binder implements ISubscribeUserStatusCallback {
        static final int TRANSACTION_onStatusReceived = 1;

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        public Stub() {
            attachInterface(this, ISubscribeUserStatusCallback.DESCRIPTOR);
        }

        public static ISubscribeUserStatusCallback asInterface(IBinder obj) {
            if (obj == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = obj.queryLocalInterface(ISubscribeUserStatusCallback.DESCRIPTOR);
            if (iInterfaceQueryLocalInterface != null && (iInterfaceQueryLocalInterface instanceof ISubscribeUserStatusCallback)) {
                return (ISubscribeUserStatusCallback) iInterfaceQueryLocalInterface;
            }
            return new Proxy(obj);
        }

        @Override // android.os.Binder
        public boolean onTransact(int code, Parcel data, Parcel reply, int flags) throws RemoteException {
            if (code >= 1 && code <= 16777215) {
                data.enforceInterface(ISubscribeUserStatusCallback.DESCRIPTOR);
            }
            if (code == 1598968902) {
                reply.writeString(ISubscribeUserStatusCallback.DESCRIPTOR);
                return true;
            }
            if (code == 1) {
                onStatusReceived(data.readString(), data.readString());
                reply.writeNoException();
                return true;
            }
            return super.onTransact(code, data, reply, flags);
        }

        private static class Proxy implements ISubscribeUserStatusCallback {
            private IBinder mRemote;

            public String getInterfaceDescriptor() {
                return ISubscribeUserStatusCallback.DESCRIPTOR;
            }

            Proxy(IBinder remote) {
                this.mRemote = remote;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            @Override // io.rong.imlib.ISubscribeUserStatusCallback
            public void onStatusReceived(String objName, String content) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(ISubscribeUserStatusCallback.DESCRIPTOR);
                    parcelObtain.writeString(objName);
                    parcelObtain.writeString(content);
                    this.mRemote.transact(1, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }
        }
    }
}
