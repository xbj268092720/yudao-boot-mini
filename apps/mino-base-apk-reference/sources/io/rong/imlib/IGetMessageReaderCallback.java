package io.rong.imlib;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;
import io.rong.imlib.model.GroupMessageReader;
import java.util.List;

/* loaded from: classes2.dex */
public interface IGetMessageReaderCallback extends IInterface {
    public static final String DESCRIPTOR = "io.rong.imlib.IGetMessageReaderCallback";

    public static class Default implements IGetMessageReaderCallback {
        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }

        @Override // io.rong.imlib.IGetMessageReaderCallback
        public void onError(int status) throws RemoteException {
        }

        @Override // io.rong.imlib.IGetMessageReaderCallback
        public void onSuccess(int totalCount, List<GroupMessageReader> users) throws RemoteException {
        }
    }

    void onError(int status) throws RemoteException;

    void onSuccess(int totalCount, List<GroupMessageReader> users) throws RemoteException;

    public static abstract class Stub extends Binder implements IGetMessageReaderCallback {
        static final int TRANSACTION_onError = 2;
        static final int TRANSACTION_onSuccess = 1;

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        public Stub() {
            attachInterface(this, IGetMessageReaderCallback.DESCRIPTOR);
        }

        public static IGetMessageReaderCallback asInterface(IBinder obj) {
            if (obj == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = obj.queryLocalInterface(IGetMessageReaderCallback.DESCRIPTOR);
            if (iInterfaceQueryLocalInterface != null && (iInterfaceQueryLocalInterface instanceof IGetMessageReaderCallback)) {
                return (IGetMessageReaderCallback) iInterfaceQueryLocalInterface;
            }
            return new Proxy(obj);
        }

        @Override // android.os.Binder
        public boolean onTransact(int code, Parcel data, Parcel reply, int flags) throws RemoteException {
            if (code >= 1 && code <= 16777215) {
                data.enforceInterface(IGetMessageReaderCallback.DESCRIPTOR);
            }
            if (code == 1598968902) {
                reply.writeString(IGetMessageReaderCallback.DESCRIPTOR);
                return true;
            }
            if (code == 1) {
                onSuccess(data.readInt(), data.createTypedArrayList(GroupMessageReader.CREATOR));
                reply.writeNoException();
            } else if (code == 2) {
                onError(data.readInt());
                reply.writeNoException();
            } else {
                return super.onTransact(code, data, reply, flags);
            }
            return true;
        }

        private static class Proxy implements IGetMessageReaderCallback {
            private IBinder mRemote;

            public String getInterfaceDescriptor() {
                return IGetMessageReaderCallback.DESCRIPTOR;
            }

            Proxy(IBinder remote) {
                this.mRemote = remote;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            @Override // io.rong.imlib.IGetMessageReaderCallback
            public void onSuccess(int totalCount, List<GroupMessageReader> users) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IGetMessageReaderCallback.DESCRIPTOR);
                    parcelObtain.writeInt(totalCount);
                    _Parcel.writeTypedList(parcelObtain, users, 0);
                    this.mRemote.transact(1, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // io.rong.imlib.IGetMessageReaderCallback
            public void onError(int status) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IGetMessageReaderCallback.DESCRIPTOR);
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
