package io.rong.imlib;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import java.util.List;

/* loaded from: classes2.dex */
public interface IExamineCallback extends IInterface {
    public static final String DESCRIPTOR = "io.rong.imlib.IExamineCallback";

    public static class Default implements IExamineCallback {
        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }

        @Override // io.rong.imlib.IExamineCallback
        public void onComplete(int processCode) throws RemoteException {
        }

        @Override // io.rong.imlib.IExamineCallback
        public void onFailure(int coreErrorCode, List<String> errorKeys) throws RemoteException {
        }
    }

    void onComplete(int processCode) throws RemoteException;

    void onFailure(int coreErrorCode, List<String> errorKeys) throws RemoteException;

    public static abstract class Stub extends Binder implements IExamineCallback {
        static final int TRANSACTION_onComplete = 1;
        static final int TRANSACTION_onFailure = 2;

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        public Stub() {
            attachInterface(this, IExamineCallback.DESCRIPTOR);
        }

        public static IExamineCallback asInterface(IBinder obj) {
            if (obj == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = obj.queryLocalInterface(IExamineCallback.DESCRIPTOR);
            if (iInterfaceQueryLocalInterface != null && (iInterfaceQueryLocalInterface instanceof IExamineCallback)) {
                return (IExamineCallback) iInterfaceQueryLocalInterface;
            }
            return new Proxy(obj);
        }

        @Override // android.os.Binder
        public boolean onTransact(int code, Parcel data, Parcel reply, int flags) throws RemoteException {
            if (code >= 1 && code <= 16777215) {
                data.enforceInterface(IExamineCallback.DESCRIPTOR);
            }
            if (code == 1598968902) {
                reply.writeString(IExamineCallback.DESCRIPTOR);
                return true;
            }
            if (code == 1) {
                onComplete(data.readInt());
                reply.writeNoException();
            } else if (code == 2) {
                onFailure(data.readInt(), data.createStringArrayList());
                reply.writeNoException();
            } else {
                return super.onTransact(code, data, reply, flags);
            }
            return true;
        }

        private static class Proxy implements IExamineCallback {
            private IBinder mRemote;

            public String getInterfaceDescriptor() {
                return IExamineCallback.DESCRIPTOR;
            }

            Proxy(IBinder remote) {
                this.mRemote = remote;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            @Override // io.rong.imlib.IExamineCallback
            public void onComplete(int processCode) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IExamineCallback.DESCRIPTOR);
                    parcelObtain.writeInt(processCode);
                    this.mRemote.transact(1, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // io.rong.imlib.IExamineCallback
            public void onFailure(int coreErrorCode, List<String> errorKeys) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IExamineCallback.DESCRIPTOR);
                    parcelObtain.writeInt(coreErrorCode);
                    parcelObtain.writeStringList(errorKeys);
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
