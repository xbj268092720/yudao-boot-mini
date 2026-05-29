package io.rong.imlib;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import java.util.Map;

/* loaded from: classes2.dex */
public interface IRtcIODataListener extends IInterface {
    public static final String DESCRIPTOR = "io.rong.imlib.IRtcIODataListener";

    public static class Default implements IRtcIODataListener {
        @Override // io.rong.imlib.IRtcIODataListener
        public void OnError(int status) throws RemoteException {
        }

        @Override // io.rong.imlib.IRtcIODataListener
        public void OnSuccess(Map data) throws RemoteException {
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }
    }

    void OnError(int status) throws RemoteException;

    void OnSuccess(Map data) throws RemoteException;

    public static abstract class Stub extends Binder implements IRtcIODataListener {
        static final int TRANSACTION_OnError = 2;
        static final int TRANSACTION_OnSuccess = 1;

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        public Stub() {
            attachInterface(this, IRtcIODataListener.DESCRIPTOR);
        }

        public static IRtcIODataListener asInterface(IBinder obj) {
            if (obj == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = obj.queryLocalInterface(IRtcIODataListener.DESCRIPTOR);
            if (iInterfaceQueryLocalInterface != null && (iInterfaceQueryLocalInterface instanceof IRtcIODataListener)) {
                return (IRtcIODataListener) iInterfaceQueryLocalInterface;
            }
            return new Proxy(obj);
        }

        @Override // android.os.Binder
        public boolean onTransact(int code, Parcel data, Parcel reply, int flags) throws RemoteException {
            if (code >= 1 && code <= 16777215) {
                data.enforceInterface(IRtcIODataListener.DESCRIPTOR);
            }
            if (code == 1598968902) {
                reply.writeString(IRtcIODataListener.DESCRIPTOR);
                return true;
            }
            if (code == 1) {
                OnSuccess(data.readHashMap(getClass().getClassLoader()));
                reply.writeNoException();
            } else if (code == 2) {
                OnError(data.readInt());
                reply.writeNoException();
            } else {
                return super.onTransact(code, data, reply, flags);
            }
            return true;
        }

        private static class Proxy implements IRtcIODataListener {
            private IBinder mRemote;

            public String getInterfaceDescriptor() {
                return IRtcIODataListener.DESCRIPTOR;
            }

            Proxy(IBinder remote) {
                this.mRemote = remote;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            @Override // io.rong.imlib.IRtcIODataListener
            public void OnSuccess(Map data) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IRtcIODataListener.DESCRIPTOR);
                    parcelObtain.writeMap(data);
                    this.mRemote.transact(1, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // io.rong.imlib.IRtcIODataListener
            public void OnError(int status) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IRtcIODataListener.DESCRIPTOR);
                    parcelObtain.writeInt(status);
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
