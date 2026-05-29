package io.rong.imlib;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* loaded from: classes2.dex */
public interface PushNotificationListener extends IInterface {
    public static final String DESCRIPTOR = "io.rong.imlib.PushNotificationListener";

    public static class Default implements PushNotificationListener {
        @Override // io.rong.imlib.PushNotificationListener
        public void OnPushNotificationChanged(long version) throws RemoteException {
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }

        @Override // io.rong.imlib.PushNotificationListener
        public void onTagChanged() throws RemoteException {
        }
    }

    void OnPushNotificationChanged(long version) throws RemoteException;

    void onTagChanged() throws RemoteException;

    public static abstract class Stub extends Binder implements PushNotificationListener {
        static final int TRANSACTION_OnPushNotificationChanged = 1;
        static final int TRANSACTION_onTagChanged = 2;

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        public Stub() {
            attachInterface(this, PushNotificationListener.DESCRIPTOR);
        }

        public static PushNotificationListener asInterface(IBinder obj) {
            if (obj == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = obj.queryLocalInterface(PushNotificationListener.DESCRIPTOR);
            if (iInterfaceQueryLocalInterface != null && (iInterfaceQueryLocalInterface instanceof PushNotificationListener)) {
                return (PushNotificationListener) iInterfaceQueryLocalInterface;
            }
            return new Proxy(obj);
        }

        @Override // android.os.Binder
        public boolean onTransact(int code, Parcel data, Parcel reply, int flags) throws RemoteException {
            if (code >= 1 && code <= 16777215) {
                data.enforceInterface(PushNotificationListener.DESCRIPTOR);
            }
            if (code == 1598968902) {
                reply.writeString(PushNotificationListener.DESCRIPTOR);
                return true;
            }
            if (code == 1) {
                OnPushNotificationChanged(data.readLong());
                reply.writeNoException();
            } else if (code == 2) {
                onTagChanged();
                reply.writeNoException();
            } else {
                return super.onTransact(code, data, reply, flags);
            }
            return true;
        }

        private static class Proxy implements PushNotificationListener {
            private IBinder mRemote;

            public String getInterfaceDescriptor() {
                return PushNotificationListener.DESCRIPTOR;
            }

            Proxy(IBinder remote) {
                this.mRemote = remote;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            @Override // io.rong.imlib.PushNotificationListener
            public void OnPushNotificationChanged(long version) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(PushNotificationListener.DESCRIPTOR);
                    parcelObtain.writeLong(version);
                    this.mRemote.transact(1, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // io.rong.imlib.PushNotificationListener
            public void onTagChanged() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(PushNotificationListener.DESCRIPTOR);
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
