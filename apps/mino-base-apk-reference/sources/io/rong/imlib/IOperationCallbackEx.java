package io.rong.imlib;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* loaded from: classes2.dex */
public interface IOperationCallbackEx extends IInterface {
    public static final String DESCRIPTOR = "io.rong.imlib.IOperationCallbackEx";

    public static class Default implements IOperationCallbackEx {
        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }

        @Override // io.rong.imlib.IOperationCallbackEx
        public void onComplete(int processCode) throws RemoteException {
        }

        @Override // io.rong.imlib.IOperationCallbackEx
        public void onFailure(int coreErrorCode, String context) throws RemoteException {
        }
    }

    void onComplete(int processCode) throws RemoteException;

    void onFailure(int coreErrorCode, String context) throws RemoteException;

    public static abstract class Stub extends Binder implements IOperationCallbackEx {
        static final int TRANSACTION_onComplete = 1;
        static final int TRANSACTION_onFailure = 2;

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        public Stub() {
            attachInterface(this, IOperationCallbackEx.DESCRIPTOR);
        }

        public static IOperationCallbackEx asInterface(IBinder obj) {
            if (obj == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = obj.queryLocalInterface(IOperationCallbackEx.DESCRIPTOR);
            if (iInterfaceQueryLocalInterface != null && (iInterfaceQueryLocalInterface instanceof IOperationCallbackEx)) {
                return (IOperationCallbackEx) iInterfaceQueryLocalInterface;
            }
            return new Proxy(obj);
        }

        @Override // android.os.Binder
        public boolean onTransact(int code, Parcel data, Parcel reply, int flags) throws RemoteException {
            if (code >= 1 && code <= 16777215) {
                data.enforceInterface(IOperationCallbackEx.DESCRIPTOR);
            }
            if (code == 1598968902) {
                reply.writeString(IOperationCallbackEx.DESCRIPTOR);
                return true;
            }
            if (code == 1) {
                onComplete(data.readInt());
                reply.writeNoException();
            } else if (code == 2) {
                onFailure(data.readInt(), data.readString());
                reply.writeNoException();
            } else {
                return super.onTransact(code, data, reply, flags);
            }
            return true;
        }

        private static class Proxy implements IOperationCallbackEx {
            private IBinder mRemote;

            public String getInterfaceDescriptor() {
                return IOperationCallbackEx.DESCRIPTOR;
            }

            Proxy(IBinder remote) {
                this.mRemote = remote;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            @Override // io.rong.imlib.IOperationCallbackEx
            public void onComplete(int processCode) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IOperationCallbackEx.DESCRIPTOR);
                    parcelObtain.writeInt(processCode);
                    this.mRemote.transact(1, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // io.rong.imlib.IOperationCallbackEx
            public void onFailure(int coreErrorCode, String context) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IOperationCallbackEx.DESCRIPTOR);
                    parcelObtain.writeInt(coreErrorCode);
                    parcelObtain.writeString(context);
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
