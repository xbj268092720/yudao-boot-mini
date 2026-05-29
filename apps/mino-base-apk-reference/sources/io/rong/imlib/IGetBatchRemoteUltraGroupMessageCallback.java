package io.rong.imlib;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;
import io.rong.imlib.model.Message;
import java.util.List;

/* loaded from: classes2.dex */
public interface IGetBatchRemoteUltraGroupMessageCallback extends IInterface {
    public static final String DESCRIPTOR = "io.rong.imlib.IGetBatchRemoteUltraGroupMessageCallback";

    public static class Default implements IGetBatchRemoteUltraGroupMessageCallback {
        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }

        @Override // io.rong.imlib.IGetBatchRemoteUltraGroupMessageCallback
        public void onError(int errorCode) throws RemoteException {
        }

        @Override // io.rong.imlib.IGetBatchRemoteUltraGroupMessageCallback
        public void onSuccess(List<Message> matchedMsgList, List<Message> notMatchedMsgList) throws RemoteException {
        }
    }

    void onError(int errorCode) throws RemoteException;

    void onSuccess(List<Message> matchedMsgList, List<Message> notMatchedMsgList) throws RemoteException;

    public static abstract class Stub extends Binder implements IGetBatchRemoteUltraGroupMessageCallback {
        static final int TRANSACTION_onError = 2;
        static final int TRANSACTION_onSuccess = 1;

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        public Stub() {
            attachInterface(this, IGetBatchRemoteUltraGroupMessageCallback.DESCRIPTOR);
        }

        public static IGetBatchRemoteUltraGroupMessageCallback asInterface(IBinder obj) {
            if (obj == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = obj.queryLocalInterface(IGetBatchRemoteUltraGroupMessageCallback.DESCRIPTOR);
            if (iInterfaceQueryLocalInterface != null && (iInterfaceQueryLocalInterface instanceof IGetBatchRemoteUltraGroupMessageCallback)) {
                return (IGetBatchRemoteUltraGroupMessageCallback) iInterfaceQueryLocalInterface;
            }
            return new Proxy(obj);
        }

        @Override // android.os.Binder
        public boolean onTransact(int code, Parcel data, Parcel reply, int flags) throws RemoteException {
            if (code >= 1 && code <= 16777215) {
                data.enforceInterface(IGetBatchRemoteUltraGroupMessageCallback.DESCRIPTOR);
            }
            if (code == 1598968902) {
                reply.writeString(IGetBatchRemoteUltraGroupMessageCallback.DESCRIPTOR);
                return true;
            }
            if (code == 1) {
                onSuccess(data.createTypedArrayList(Message.CREATOR), data.createTypedArrayList(Message.CREATOR));
                reply.writeNoException();
            } else if (code == 2) {
                onError(data.readInt());
                reply.writeNoException();
            } else {
                return super.onTransact(code, data, reply, flags);
            }
            return true;
        }

        private static class Proxy implements IGetBatchRemoteUltraGroupMessageCallback {
            private IBinder mRemote;

            public String getInterfaceDescriptor() {
                return IGetBatchRemoteUltraGroupMessageCallback.DESCRIPTOR;
            }

            Proxy(IBinder remote) {
                this.mRemote = remote;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            @Override // io.rong.imlib.IGetBatchRemoteUltraGroupMessageCallback
            public void onSuccess(List<Message> matchedMsgList, List<Message> notMatchedMsgList) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IGetBatchRemoteUltraGroupMessageCallback.DESCRIPTOR);
                    _Parcel.writeTypedList(parcelObtain, matchedMsgList, 0);
                    _Parcel.writeTypedList(parcelObtain, notMatchedMsgList, 0);
                    this.mRemote.transact(1, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // io.rong.imlib.IGetBatchRemoteUltraGroupMessageCallback
            public void onError(int errorCode) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IGetBatchRemoteUltraGroupMessageCallback.DESCRIPTOR);
                    parcelObtain.writeInt(errorCode);
                    this.mRemote.transact(2, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }
        }
    }

    public static class _Parcel {
        private static <T> T readTypedObject(Parcel parcel, Parcelable.Creator<T> c) {
            if (parcel.readInt() != 0) {
                return c.createFromParcel(parcel);
            }
            return null;
        }

        private static <T extends Parcelable> void writeTypedObject(Parcel parcel, T value, int parcelableFlags) {
            if (value != null) {
                parcel.writeInt(1);
                value.writeToParcel(parcel, parcelableFlags);
            } else {
                parcel.writeInt(0);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static <T extends Parcelable> void writeTypedList(Parcel parcel, List<T> value, int parcelableFlags) {
            if (value == null) {
                parcel.writeInt(-1);
                return;
            }
            int size = value.size();
            parcel.writeInt(size);
            for (int i = 0; i < size; i++) {
                writeTypedObject(parcel, value.get(i), parcelableFlags);
            }
        }
    }
}
