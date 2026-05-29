package io.rong.imlib;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;
import io.rong.imlib.model.Message;

/* loaded from: classes2.dex */
public interface ISendMediaMessageCallback extends IInterface {
    public static final String DESCRIPTOR = "io.rong.imlib.ISendMediaMessageCallback";

    public static class Default implements ISendMediaMessageCallback {
        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }

        @Override // io.rong.imlib.ISendMediaMessageCallback
        public void onAttached(Message message) throws RemoteException {
        }

        @Override // io.rong.imlib.ISendMediaMessageCallback
        public void onCanceled(Message message) throws RemoteException {
        }

        @Override // io.rong.imlib.ISendMediaMessageCallback
        public void onError(Message message, int coreErrorCode) throws RemoteException {
        }

        @Override // io.rong.imlib.ISendMediaMessageCallback
        public void onProgress(Message message, int progress) throws RemoteException {
        }

        @Override // io.rong.imlib.ISendMediaMessageCallback
        public void onSuccess(Message message) throws RemoteException {
        }
    }

    void onAttached(Message message) throws RemoteException;

    void onCanceled(Message message) throws RemoteException;

    void onError(Message message, int coreErrorCode) throws RemoteException;

    void onProgress(Message message, int progress) throws RemoteException;

    void onSuccess(Message message) throws RemoteException;

    public static abstract class Stub extends Binder implements ISendMediaMessageCallback {
        static final int TRANSACTION_onAttached = 1;
        static final int TRANSACTION_onCanceled = 5;
        static final int TRANSACTION_onError = 4;
        static final int TRANSACTION_onProgress = 2;
        static final int TRANSACTION_onSuccess = 3;

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        public Stub() {
            attachInterface(this, ISendMediaMessageCallback.DESCRIPTOR);
        }

        public static ISendMediaMessageCallback asInterface(IBinder obj) {
            if (obj == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = obj.queryLocalInterface(ISendMediaMessageCallback.DESCRIPTOR);
            if (iInterfaceQueryLocalInterface != null && (iInterfaceQueryLocalInterface instanceof ISendMediaMessageCallback)) {
                return (ISendMediaMessageCallback) iInterfaceQueryLocalInterface;
            }
            return new Proxy(obj);
        }

        @Override // android.os.Binder
        public boolean onTransact(int code, Parcel data, Parcel reply, int flags) throws RemoteException {
            if (code >= 1 && code <= 16777215) {
                data.enforceInterface(ISendMediaMessageCallback.DESCRIPTOR);
            }
            if (code == 1598968902) {
                reply.writeString(ISendMediaMessageCallback.DESCRIPTOR);
                return true;
            }
            if (code == 1) {
                onAttached((Message) _Parcel.readTypedObject(data, Message.CREATOR));
                reply.writeNoException();
            } else if (code == 2) {
                onProgress((Message) _Parcel.readTypedObject(data, Message.CREATOR), data.readInt());
                reply.writeNoException();
            } else if (code == 3) {
                onSuccess((Message) _Parcel.readTypedObject(data, Message.CREATOR));
                reply.writeNoException();
            } else if (code == 4) {
                onError((Message) _Parcel.readTypedObject(data, Message.CREATOR), data.readInt());
                reply.writeNoException();
            } else if (code == 5) {
                onCanceled((Message) _Parcel.readTypedObject(data, Message.CREATOR));
                reply.writeNoException();
            } else {
                return super.onTransact(code, data, reply, flags);
            }
            return true;
        }

        private static class Proxy implements ISendMediaMessageCallback {
            private IBinder mRemote;

            public String getInterfaceDescriptor() {
                return ISendMediaMessageCallback.DESCRIPTOR;
            }

            Proxy(IBinder remote) {
                this.mRemote = remote;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            @Override // io.rong.imlib.ISendMediaMessageCallback
            public void onAttached(Message message) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(ISendMediaMessageCallback.DESCRIPTOR);
                    _Parcel.writeTypedObject(parcelObtain, message, 0);
                    this.mRemote.transact(1, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // io.rong.imlib.ISendMediaMessageCallback
            public void onProgress(Message message, int progress) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(ISendMediaMessageCallback.DESCRIPTOR);
                    _Parcel.writeTypedObject(parcelObtain, message, 0);
                    parcelObtain.writeInt(progress);
                    this.mRemote.transact(2, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // io.rong.imlib.ISendMediaMessageCallback
            public void onSuccess(Message message) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(ISendMediaMessageCallback.DESCRIPTOR);
                    _Parcel.writeTypedObject(parcelObtain, message, 0);
                    this.mRemote.transact(3, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // io.rong.imlib.ISendMediaMessageCallback
            public void onError(Message message, int coreErrorCode) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(ISendMediaMessageCallback.DESCRIPTOR);
                    _Parcel.writeTypedObject(parcelObtain, message, 0);
                    parcelObtain.writeInt(coreErrorCode);
                    this.mRemote.transact(4, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // io.rong.imlib.ISendMediaMessageCallback
            public void onCanceled(Message message) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(ISendMediaMessageCallback.DESCRIPTOR);
                    _Parcel.writeTypedObject(parcelObtain, message, 0);
                    this.mRemote.transact(5, parcelObtain, parcelObtain2, 0);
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
