package io.rong.imlib;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import java.util.List;

/* loaded from: classes2.dex */
public interface ISolveServerHostsCallBack extends IInterface {
    public static final String DESCRIPTOR = "io.rong.imlib.ISolveServerHostsCallBack";

    public static class Default implements ISolveServerHostsCallBack {
        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }

        @Override // io.rong.imlib.ISolveServerHostsCallBack
        public void onFailed(int code) throws RemoteException {
        }

        @Override // io.rong.imlib.ISolveServerHostsCallBack
        public void onSuccess(List<String> hosts) throws RemoteException {
        }
    }

    void onFailed(int code) throws RemoteException;

    void onSuccess(List<String> hosts) throws RemoteException;

    public static abstract class Stub extends Binder implements ISolveServerHostsCallBack {
        static final int TRANSACTION_onFailed = 2;
        static final int TRANSACTION_onSuccess = 1;

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        public Stub() {
            attachInterface(this, ISolveServerHostsCallBack.DESCRIPTOR);
        }

        public static ISolveServerHostsCallBack asInterface(IBinder obj) {
            if (obj == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = obj.queryLocalInterface(ISolveServerHostsCallBack.DESCRIPTOR);
            if (iInterfaceQueryLocalInterface != null && (iInterfaceQueryLocalInterface instanceof ISolveServerHostsCallBack)) {
                return (ISolveServerHostsCallBack) iInterfaceQueryLocalInterface;
            }
            return new Proxy(obj);
        }

        @Override // android.os.Binder
        public boolean onTransact(int code, Parcel data, Parcel reply, int flags) throws RemoteException {
            if (code >= 1 && code <= 16777215) {
                data.enforceInterface(ISolveServerHostsCallBack.DESCRIPTOR);
            }
            if (code == 1598968902) {
                reply.writeString(ISolveServerHostsCallBack.DESCRIPTOR);
                return true;
            }
            if (code == 1) {
                onSuccess(data.createStringArrayList());
                reply.writeNoException();
            } else if (code == 2) {
                onFailed(data.readInt());
                reply.writeNoException();
            } else {
                return super.onTransact(code, data, reply, flags);
            }
            return true;
        }

        private static class Proxy implements ISolveServerHostsCallBack {
            private IBinder mRemote;

            public String getInterfaceDescriptor() {
                return ISolveServerHostsCallBack.DESCRIPTOR;
            }

            Proxy(IBinder remote) {
                this.mRemote = remote;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            @Override // io.rong.imlib.ISolveServerHostsCallBack
            public void onSuccess(List<String> hosts) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(ISolveServerHostsCallBack.DESCRIPTOR);
                    parcelObtain.writeStringList(hosts);
                    this.mRemote.transact(1, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // io.rong.imlib.ISolveServerHostsCallBack
            public void onFailed(int code) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(ISolveServerHostsCallBack.DESCRIPTOR);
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
