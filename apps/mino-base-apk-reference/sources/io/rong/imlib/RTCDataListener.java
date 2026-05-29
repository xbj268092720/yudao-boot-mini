package io.rong.imlib;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import java.util.List;

/* loaded from: classes2.dex */
public interface RTCDataListener extends IInterface {
    public static final String DESCRIPTOR = "io.rong.imlib.RTCDataListener";

    public static class Default implements RTCDataListener {
        @Override // io.rong.imlib.RTCDataListener
        public void OnError(int status) throws RemoteException {
        }

        @Override // io.rong.imlib.RTCDataListener
        public void OnSuccess(List data) throws RemoteException {
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }
    }

    void OnError(int status) throws RemoteException;

    void OnSuccess(List data) throws RemoteException;

    public static abstract class Stub extends Binder implements RTCDataListener {
        static final int TRANSACTION_OnError = 2;
        static final int TRANSACTION_OnSuccess = 1;

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        public Stub() {
            attachInterface(this, RTCDataListener.DESCRIPTOR);
        }

        public static RTCDataListener asInterface(IBinder obj) {
            if (obj == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = obj.queryLocalInterface(RTCDataListener.DESCRIPTOR);
            if (iInterfaceQueryLocalInterface != null && (iInterfaceQueryLocalInterface instanceof RTCDataListener)) {
                return (RTCDataListener) iInterfaceQueryLocalInterface;
            }
            return new Proxy(obj);
        }

        @Override // android.os.Binder
        public boolean onTransact(int code, Parcel data, Parcel reply, int flags) throws RemoteException {
            if (code >= 1 && code <= 16777215) {
                data.enforceInterface(RTCDataListener.DESCRIPTOR);
            }
            if (code == 1598968902) {
                reply.writeString(RTCDataListener.DESCRIPTOR);
                return true;
            }
            if (code == 1) {
                OnSuccess(data.readArrayList(getClass().getClassLoader()));
                reply.writeNoException();
            } else if (code == 2) {
                OnError(data.readInt());
                reply.writeNoException();
            } else {
                return super.onTransact(code, data, reply, flags);
            }
            return true;
        }

        private static class Proxy implements RTCDataListener {
            private IBinder mRemote;

            public String getInterfaceDescriptor() {
                return RTCDataListener.DESCRIPTOR;
            }

            Proxy(IBinder remote) {
                this.mRemote = remote;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            @Override // io.rong.imlib.RTCDataListener
            public void OnSuccess(List data) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(RTCDataListener.DESCRIPTOR);
                    parcelObtain.writeList(data);
                    this.mRemote.transact(1, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // io.rong.imlib.RTCDataListener
            public void OnError(int status) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(RTCDataListener.DESCRIPTOR);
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
