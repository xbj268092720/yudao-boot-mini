package io.rong.imlib;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;
import io.rong.imlib.model.Message;

/* loaded from: classes2.dex */
public interface IModifyMessageCallback extends IInterface {
    public static final String DESCRIPTOR = "io.rong.imlib.IModifyMessageCallback";

    public static class Default implements IModifyMessageCallback {
        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }

        @Override // io.rong.imlib.IModifyMessageCallback
        public void onComplete(int errorCode, Message message) throws RemoteException {
        }
    }

    void onComplete(int errorCode, Message message) throws RemoteException;

    public static abstract class Stub extends Binder implements IModifyMessageCallback {
        static final int TRANSACTION_onComplete = 1;

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        public Stub() {
            attachInterface(this, IModifyMessageCallback.DESCRIPTOR);
        }

        public static IModifyMessageCallback asInterface(IBinder obj) {
            if (obj == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = obj.queryLocalInterface(IModifyMessageCallback.DESCRIPTOR);
            if (iInterfaceQueryLocalInterface != null && (iInterfaceQueryLocalInterface instanceof IModifyMessageCallback)) {
                return (IModifyMessageCallback) iInterfaceQueryLocalInterface;
            }
            return new Proxy(obj);
        }

        @Override // android.os.Binder
        public boolean onTransact(int code, Parcel data, Parcel reply, int flags) throws RemoteException {
            if (code >= 1 && code <= 16777215) {
                data.enforceInterface(IModifyMessageCallback.DESCRIPTOR);
            }
            if (code == 1598968902) {
                reply.writeString(IModifyMessageCallback.DESCRIPTOR);
                return true;
            }
            if (code == 1) {
                onComplete(data.readInt(), (Message) _Parcel.readTypedObject(data, Message.CREATOR));
                reply.writeNoException();
                return true;
            }
            return super.onTransact(code, data, reply, flags);
        }

        private static class Proxy implements IModifyMessageCallback {
            private IBinder mRemote;

            public String getInterfaceDescriptor() {
                return IModifyMessageCallback.DESCRIPTOR;
            }

            Proxy(IBinder remote) {
                this.mRemote = remote;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            @Override // io.rong.imlib.IModifyMessageCallback
            public void onComplete(int errorCode, Message message) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IModifyMessageCallback.DESCRIPTOR);
                    parcelObtain.writeInt(errorCode);
                    _Parcel.writeTypedObject(parcelObtain, message, 0);
                    this.mRemote.transact(1, parcelObtain, parcelObtain2, 0);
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
