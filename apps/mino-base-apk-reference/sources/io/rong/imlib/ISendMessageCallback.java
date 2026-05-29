package io.rong.imlib;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;
import io.rong.imlib.model.Message;

/* loaded from: classes2.dex */
public interface ISendMessageCallback extends IInterface {
    public static final String DESCRIPTOR = "io.rong.imlib.ISendMessageCallback";

    public static class Default implements ISendMessageCallback {
        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }

        @Override // io.rong.imlib.ISendMessageCallback
        public void onAttached(Message message) throws RemoteException {
        }

        @Override // io.rong.imlib.ISendMessageCallback
        public void onError(Message message, int coreErrorCode) throws RemoteException {
        }

        @Override // io.rong.imlib.ISendMessageCallback
        public void onSuccess(Message message) throws RemoteException {
        }
    }

    void onAttached(Message message) throws RemoteException;

    void onError(Message message, int coreErrorCode) throws RemoteException;

    void onSuccess(Message message) throws RemoteException;

    public static abstract class Stub extends Binder implements ISendMessageCallback {
        static final int TRANSACTION_onAttached = 1;
        static final int TRANSACTION_onError = 3;
        static final int TRANSACTION_onSuccess = 2;

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        public Stub() {
            attachInterface(this, ISendMessageCallback.DESCRIPTOR);
        }

        public static ISendMessageCallback asInterface(IBinder obj) {
            if (obj == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = obj.queryLocalInterface(ISendMessageCallback.DESCRIPTOR);
            if (iInterfaceQueryLocalInterface != null && (iInterfaceQueryLocalInterface instanceof ISendMessageCallback)) {
                return (ISendMessageCallback) iInterfaceQueryLocalInterface;
            }
            return new Proxy(obj);
        }

        @Override // android.os.Binder
        public boolean onTransact(int code, Parcel data, Parcel reply, int flags) throws RemoteException {
            if (code >= 1 && code <= 16777215) {
                data.enforceInterface(ISendMessageCallback.DESCRIPTOR);
            }
            if (code == 1598968902) {
                reply.writeString(ISendMessageCallback.DESCRIPTOR);
                return true;
            }
            if (code == 1) {
                onAttached((Message) _Parcel.readTypedObject(data, Message.CREATOR));
                reply.writeNoException();
            } else if (code == 2) {
                onSuccess((Message) _Parcel.readTypedObject(data, Message.CREATOR));
                reply.writeNoException();
            } else if (code == 3) {
                onError((Message) _Parcel.readTypedObject(data, Message.CREATOR), data.readInt());
                reply.writeNoException();
            } else {
                return super.onTransact(code, data, reply, flags);
            }
            return true;
        }

        private static class Proxy implements ISendMessageCallback {
            private IBinder mRemote;

            public String getInterfaceDescriptor() {
                return ISendMessageCallback.DESCRIPTOR;
            }

            Proxy(IBinder remote) {
                this.mRemote = remote;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            @Override // io.rong.imlib.ISendMessageCallback
            public void onAttached(Message message) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(ISendMessageCallback.DESCRIPTOR);
                    _Parcel.writeTypedObject(parcelObtain, message, 0);
                    this.mRemote.transact(1, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // io.rong.imlib.ISendMessageCallback
            public void onSuccess(Message message) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(ISendMessageCallback.DESCRIPTOR);
                    _Parcel.writeTypedObject(parcelObtain, message, 0);
                    this.mRemote.transact(2, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // io.rong.imlib.ISendMessageCallback
            public void onError(Message message, int coreErrorCode) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(ISendMessageCallback.DESCRIPTOR);
                    _Parcel.writeTypedObject(parcelObtain, message, 0);
                    parcelObtain.writeInt(coreErrorCode);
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
