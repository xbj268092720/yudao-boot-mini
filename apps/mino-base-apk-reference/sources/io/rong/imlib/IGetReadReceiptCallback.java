package io.rong.imlib;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;
import io.rong.imlib.model.ReadReceiptUser;
import java.util.List;

/* loaded from: classes2.dex */
public interface IGetReadReceiptCallback extends IInterface {
    public static final String DESCRIPTOR = "io.rong.imlib.IGetReadReceiptCallback";

    public static class Default implements IGetReadReceiptCallback {
        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }

        @Override // io.rong.imlib.IGetReadReceiptCallback
        public void onComplete(List<ReadReceiptUser> readUsers, List<ReadReceiptUser> unReadUsers) throws RemoteException {
        }

        @Override // io.rong.imlib.IGetReadReceiptCallback
        public void onFailure(int coreErrorCode) throws RemoteException {
        }
    }

    void onComplete(List<ReadReceiptUser> readUsers, List<ReadReceiptUser> unReadUsers) throws RemoteException;

    void onFailure(int coreErrorCode) throws RemoteException;

    public static abstract class Stub extends Binder implements IGetReadReceiptCallback {
        static final int TRANSACTION_onComplete = 1;
        static final int TRANSACTION_onFailure = 2;

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        public Stub() {
            attachInterface(this, IGetReadReceiptCallback.DESCRIPTOR);
        }

        public static IGetReadReceiptCallback asInterface(IBinder obj) {
            if (obj == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = obj.queryLocalInterface(IGetReadReceiptCallback.DESCRIPTOR);
            if (iInterfaceQueryLocalInterface != null && (iInterfaceQueryLocalInterface instanceof IGetReadReceiptCallback)) {
                return (IGetReadReceiptCallback) iInterfaceQueryLocalInterface;
            }
            return new Proxy(obj);
        }

        @Override // android.os.Binder
        public boolean onTransact(int code, Parcel data, Parcel reply, int flags) throws RemoteException {
            if (code >= 1 && code <= 16777215) {
                data.enforceInterface(IGetReadReceiptCallback.DESCRIPTOR);
            }
            if (code == 1598968902) {
                reply.writeString(IGetReadReceiptCallback.DESCRIPTOR);
                return true;
            }
            if (code == 1) {
                onComplete(data.createTypedArrayList(ReadReceiptUser.CREATOR), data.createTypedArrayList(ReadReceiptUser.CREATOR));
                reply.writeNoException();
            } else if (code == 2) {
                onFailure(data.readInt());
                reply.writeNoException();
            } else {
                return super.onTransact(code, data, reply, flags);
            }
            return true;
        }

        private static class Proxy implements IGetReadReceiptCallback {
            private IBinder mRemote;

            public String getInterfaceDescriptor() {
                return IGetReadReceiptCallback.DESCRIPTOR;
            }

            Proxy(IBinder remote) {
                this.mRemote = remote;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            @Override // io.rong.imlib.IGetReadReceiptCallback
            public void onComplete(List<ReadReceiptUser> readUsers, List<ReadReceiptUser> unReadUsers) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IGetReadReceiptCallback.DESCRIPTOR);
                    _Parcel.writeTypedList(parcelObtain, readUsers, 0);
                    _Parcel.writeTypedList(parcelObtain, unReadUsers, 0);
                    this.mRemote.transact(1, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // io.rong.imlib.IGetReadReceiptCallback
            public void onFailure(int coreErrorCode) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IGetReadReceiptCallback.DESCRIPTOR);
                    parcelObtain.writeInt(coreErrorCode);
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
