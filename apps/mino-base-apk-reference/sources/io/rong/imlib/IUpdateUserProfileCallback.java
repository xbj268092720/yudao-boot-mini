package io.rong.imlib;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import java.util.List;

/* loaded from: classes2.dex */
public interface IUpdateUserProfileCallback extends IInterface {
    public static final String DESCRIPTOR = "io.rong.imlib.IUpdateUserProfileCallback";

    public static class Default implements IUpdateUserProfileCallback {
        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }

        @Override // io.rong.imlib.IUpdateUserProfileCallback
        public void onCallback() throws RemoteException {
        }

        @Override // io.rong.imlib.IUpdateUserProfileCallback
        public void onFail(int errorCode, List<String> errorKey) throws RemoteException {
        }
    }

    void onCallback() throws RemoteException;

    void onFail(int errorCode, List<String> errorKey) throws RemoteException;

    public static abstract class Stub extends Binder implements IUpdateUserProfileCallback {
        static final int TRANSACTION_onCallback = 1;
        static final int TRANSACTION_onFail = 2;

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        public Stub() {
            attachInterface(this, IUpdateUserProfileCallback.DESCRIPTOR);
        }

        public static IUpdateUserProfileCallback asInterface(IBinder obj) {
            if (obj == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = obj.queryLocalInterface(IUpdateUserProfileCallback.DESCRIPTOR);
            if (iInterfaceQueryLocalInterface != null && (iInterfaceQueryLocalInterface instanceof IUpdateUserProfileCallback)) {
                return (IUpdateUserProfileCallback) iInterfaceQueryLocalInterface;
            }
            return new Proxy(obj);
        }

        @Override // android.os.Binder
        public boolean onTransact(int code, Parcel data, Parcel reply, int flags) throws RemoteException {
            if (code >= 1 && code <= 16777215) {
                data.enforceInterface(IUpdateUserProfileCallback.DESCRIPTOR);
            }
            if (code == 1598968902) {
                reply.writeString(IUpdateUserProfileCallback.DESCRIPTOR);
                return true;
            }
            if (code == 1) {
                onCallback();
                reply.writeNoException();
            } else if (code == 2) {
                onFail(data.readInt(), data.createStringArrayList());
                reply.writeNoException();
            } else {
                return super.onTransact(code, data, reply, flags);
            }
            return true;
        }

        private static class Proxy implements IUpdateUserProfileCallback {
            private IBinder mRemote;

            public String getInterfaceDescriptor() {
                return IUpdateUserProfileCallback.DESCRIPTOR;
            }

            Proxy(IBinder remote) {
                this.mRemote = remote;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            @Override // io.rong.imlib.IUpdateUserProfileCallback
            public void onCallback() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IUpdateUserProfileCallback.DESCRIPTOR);
                    this.mRemote.transact(1, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // io.rong.imlib.IUpdateUserProfileCallback
            public void onFail(int errorCode, List<String> errorKey) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IUpdateUserProfileCallback.DESCRIPTOR);
                    parcelObtain.writeInt(errorCode);
                    parcelObtain.writeStringList(errorKey);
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
