package io.rong.imlib;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* loaded from: classes2.dex */
public interface IRLogOtherProgressCallback extends IInterface {
    public static final String DESCRIPTOR = "io.rong.imlib.IRLogOtherProgressCallback";

    public static class Default implements IRLogOtherProgressCallback {
        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }

        @Override // io.rong.imlib.IRLogOtherProgressCallback
        public void setLogLevel(int level) throws RemoteException {
        }

        @Override // io.rong.imlib.IRLogOtherProgressCallback
        public void uploadRLog() throws RemoteException {
        }

        @Override // io.rong.imlib.IRLogOtherProgressCallback
        public void write(String log, int level) throws RemoteException {
        }
    }

    void setLogLevel(int level) throws RemoteException;

    void uploadRLog() throws RemoteException;

    void write(String log, int level) throws RemoteException;

    public static abstract class Stub extends Binder implements IRLogOtherProgressCallback {
        static final int TRANSACTION_setLogLevel = 2;
        static final int TRANSACTION_uploadRLog = 3;
        static final int TRANSACTION_write = 1;

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        public Stub() {
            attachInterface(this, IRLogOtherProgressCallback.DESCRIPTOR);
        }

        public static IRLogOtherProgressCallback asInterface(IBinder obj) {
            if (obj == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = obj.queryLocalInterface(IRLogOtherProgressCallback.DESCRIPTOR);
            if (iInterfaceQueryLocalInterface != null && (iInterfaceQueryLocalInterface instanceof IRLogOtherProgressCallback)) {
                return (IRLogOtherProgressCallback) iInterfaceQueryLocalInterface;
            }
            return new Proxy(obj);
        }

        @Override // android.os.Binder
        public boolean onTransact(int code, Parcel data, Parcel reply, int flags) throws RemoteException {
            if (code >= 1 && code <= 16777215) {
                data.enforceInterface(IRLogOtherProgressCallback.DESCRIPTOR);
            }
            if (code == 1598968902) {
                reply.writeString(IRLogOtherProgressCallback.DESCRIPTOR);
                return true;
            }
            if (code == 1) {
                write(data.readString(), data.readInt());
                reply.writeNoException();
            } else if (code == 2) {
                setLogLevel(data.readInt());
                reply.writeNoException();
            } else if (code == 3) {
                uploadRLog();
                reply.writeNoException();
            } else {
                return super.onTransact(code, data, reply, flags);
            }
            return true;
        }

        private static class Proxy implements IRLogOtherProgressCallback {
            private IBinder mRemote;

            public String getInterfaceDescriptor() {
                return IRLogOtherProgressCallback.DESCRIPTOR;
            }

            Proxy(IBinder remote) {
                this.mRemote = remote;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            @Override // io.rong.imlib.IRLogOtherProgressCallback
            public void write(String log, int level) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IRLogOtherProgressCallback.DESCRIPTOR);
                    parcelObtain.writeString(log);
                    parcelObtain.writeInt(level);
                    this.mRemote.transact(1, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // io.rong.imlib.IRLogOtherProgressCallback
            public void setLogLevel(int level) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IRLogOtherProgressCallback.DESCRIPTOR);
                    parcelObtain.writeInt(level);
                    this.mRemote.transact(2, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // io.rong.imlib.IRLogOtherProgressCallback
            public void uploadRLog() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IRLogOtherProgressCallback.DESCRIPTOR);
                    this.mRemote.transact(3, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }
        }
    }
}
