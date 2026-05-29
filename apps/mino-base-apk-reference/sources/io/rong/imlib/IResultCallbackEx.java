package io.rong.imlib;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;
import io.rong.imlib.model.RemoteModelWrap;

/* loaded from: classes2.dex */
public interface IResultCallbackEx extends IInterface {
    public static final String DESCRIPTOR = "io.rong.imlib.IResultCallbackEx";

    public static class Default implements IResultCallbackEx {
        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }

        @Override // io.rong.imlib.IResultCallbackEx
        public void onComplete() throws RemoteException {
        }

        @Override // io.rong.imlib.IResultCallbackEx
        public void onFailure(int coreErrorCode) throws RemoteException {
        }

        @Override // io.rong.imlib.IResultCallbackEx
        public void onNext(RemoteModelWrap model, long timestamp, boolean hasMsg) throws RemoteException {
        }
    }

    void onComplete() throws RemoteException;

    void onFailure(int coreErrorCode) throws RemoteException;

    void onNext(RemoteModelWrap model, long timestamp, boolean hasMsg) throws RemoteException;

    public static abstract class Stub extends Binder implements IResultCallbackEx {
        static final int TRANSACTION_onComplete = 3;
        static final int TRANSACTION_onFailure = 2;
        static final int TRANSACTION_onNext = 1;

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        public Stub() {
            attachInterface(this, IResultCallbackEx.DESCRIPTOR);
        }

        public static IResultCallbackEx asInterface(IBinder obj) {
            if (obj == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = obj.queryLocalInterface(IResultCallbackEx.DESCRIPTOR);
            if (iInterfaceQueryLocalInterface != null && (iInterfaceQueryLocalInterface instanceof IResultCallbackEx)) {
                return (IResultCallbackEx) iInterfaceQueryLocalInterface;
            }
            return new Proxy(obj);
        }

        @Override // android.os.Binder
        public boolean onTransact(int code, Parcel data, Parcel reply, int flags) throws RemoteException {
            if (code >= 1 && code <= 16777215) {
                data.enforceInterface(IResultCallbackEx.DESCRIPTOR);
            }
            if (code == 1598968902) {
                reply.writeString(IResultCallbackEx.DESCRIPTOR);
                return true;
            }
            if (code == 1) {
                onNext((RemoteModelWrap) _Parcel.readTypedObject(data, RemoteModelWrap.CREATOR), data.readLong(), data.readInt() != 0);
                reply.writeNoException();
            } else if (code == 2) {
                onFailure(data.readInt());
                reply.writeNoException();
            } else if (code == 3) {
                onComplete();
                reply.writeNoException();
            } else {
                return super.onTransact(code, data, reply, flags);
            }
            return true;
        }

        private static class Proxy implements IResultCallbackEx {
            private IBinder mRemote;

            public String getInterfaceDescriptor() {
                return IResultCallbackEx.DESCRIPTOR;
            }

            Proxy(IBinder remote) {
                this.mRemote = remote;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            @Override // io.rong.imlib.IResultCallbackEx
            public void onNext(RemoteModelWrap model, long timestamp, boolean hasMsg) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IResultCallbackEx.DESCRIPTOR);
                    _Parcel.writeTypedObject(parcelObtain, model, 0);
                    parcelObtain.writeLong(timestamp);
                    parcelObtain.writeInt(hasMsg ? 1 : 0);
                    this.mRemote.transact(1, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // io.rong.imlib.IResultCallbackEx
            public void onFailure(int coreErrorCode) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IResultCallbackEx.DESCRIPTOR);
                    parcelObtain.writeInt(coreErrorCode);
                    this.mRemote.transact(2, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // io.rong.imlib.IResultCallbackEx
            public void onComplete() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IResultCallbackEx.DESCRIPTOR);
                    this.mRemote.transact(3, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }
        }
    }

    public static class _Parcel {
        /* JADX INFO: Access modifiers changed from: private */
        public static <T> T readTypedObject(Parcel parcel, Parcelable.Creator<T> c) {
            if (parcel.readInt() != 0) {
                return c.createFromParcel(parcel);
            }
            return null;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static <T extends Parcelable> void writeTypedObject(Parcel parcel, T value, int parcelableFlags) {
            if (value != null) {
                parcel.writeInt(1);
                value.writeToParcel(parcel, parcelableFlags);
            } else {
                parcel.writeInt(0);
            }
        }
    }
}
