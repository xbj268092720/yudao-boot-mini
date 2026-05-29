package io.rong.imlib;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* loaded from: classes2.dex */
public interface IConnectionStatusListener extends IInterface {
    public static final String DESCRIPTOR = "io.rong.imlib.IConnectionStatusListener";

    public static class Default implements IConnectionStatusListener {
        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }

        @Override // io.rong.imlib.IConnectionStatusListener
        public void onChanged(int status) throws RemoteException {
        }
    }

    void onChanged(int status) throws RemoteException;

    public static abstract class Stub extends Binder implements IConnectionStatusListener {
        static final int TRANSACTION_onChanged = 1;

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        public Stub() {
            attachInterface(this, IConnectionStatusListener.DESCRIPTOR);
        }

        public static IConnectionStatusListener asInterface(IBinder obj) {
            if (obj == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = obj.queryLocalInterface(IConnectionStatusListener.DESCRIPTOR);
            if (iInterfaceQueryLocalInterface != null && (iInterfaceQueryLocalInterface instanceof IConnectionStatusListener)) {
                return (IConnectionStatusListener) iInterfaceQueryLocalInterface;
            }
            return new Proxy(obj);
        }

        @Override // android.os.Binder
        public boolean onTransact(int code, Parcel data, Parcel reply, int flags) throws RemoteException {
            if (code >= 1 && code <= 16777215) {
                data.enforceInterface(IConnectionStatusListener.DESCRIPTOR);
            }
            if (code == 1598968902) {
                reply.writeString(IConnectionStatusListener.DESCRIPTOR);
                return true;
            }
            if (code == 1) {
                onChanged(data.readInt());
                reply.writeNoException();
                return true;
            }
            return super.onTransact(code, data, reply, flags);
        }

        private static class Proxy implements IConnectionStatusListener {
            private IBinder mRemote;

            public String getInterfaceDescriptor() {
                return IConnectionStatusListener.DESCRIPTOR;
            }

            Proxy(IBinder remote) {
                this.mRemote = remote;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            @Override // io.rong.imlib.IConnectionStatusListener
            public void onChanged(int status) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IConnectionStatusListener.DESCRIPTOR);
                    parcelObtain.writeInt(status);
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
