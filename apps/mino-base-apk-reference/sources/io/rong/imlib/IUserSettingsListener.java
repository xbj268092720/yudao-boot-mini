package io.rong.imlib;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* loaded from: classes2.dex */
public interface IUserSettingsListener extends IInterface {
    public static final String DESCRIPTOR = "io.rong.imlib.IUserSettingsListener";

    public static class Default implements IUserSettingsListener {
        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }

        @Override // io.rong.imlib.IUserSettingsListener
        public void onUserSettingsSync(int code) throws RemoteException {
        }
    }

    void onUserSettingsSync(int code) throws RemoteException;

    public static abstract class Stub extends Binder implements IUserSettingsListener {
        static final int TRANSACTION_onUserSettingsSync = 1;

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        public Stub() {
            attachInterface(this, IUserSettingsListener.DESCRIPTOR);
        }

        public static IUserSettingsListener asInterface(IBinder obj) {
            if (obj == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = obj.queryLocalInterface(IUserSettingsListener.DESCRIPTOR);
            if (iInterfaceQueryLocalInterface != null && (iInterfaceQueryLocalInterface instanceof IUserSettingsListener)) {
                return (IUserSettingsListener) iInterfaceQueryLocalInterface;
            }
            return new Proxy(obj);
        }

        @Override // android.os.Binder
        public boolean onTransact(int code, Parcel data, Parcel reply, int flags) throws RemoteException {
            if (code >= 1 && code <= 16777215) {
                data.enforceInterface(IUserSettingsListener.DESCRIPTOR);
            }
            if (code == 1598968902) {
                reply.writeString(IUserSettingsListener.DESCRIPTOR);
                return true;
            }
            if (code == 1) {
                onUserSettingsSync(data.readInt());
                reply.writeNoException();
                return true;
            }
            return super.onTransact(code, data, reply, flags);
        }

        private static class Proxy implements IUserSettingsListener {
            private IBinder mRemote;

            public String getInterfaceDescriptor() {
                return IUserSettingsListener.DESCRIPTOR;
            }

            Proxy(IBinder remote) {
                this.mRemote = remote;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            @Override // io.rong.imlib.IUserSettingsListener
            public void onUserSettingsSync(int code) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IUserSettingsListener.DESCRIPTOR);
                    parcelObtain.writeInt(code);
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
