package io.rong.imlib;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;
import io.rong.imlib.model.ReadReceiptInfoV5;
import java.util.List;

/* loaded from: classes2.dex */
public interface IGetReadReceiptCountCallback extends IInterface {
    public static final String DESCRIPTOR = "io.rong.imlib.IGetReadReceiptCountCallback";

    public static class Default implements IGetReadReceiptCountCallback {
        @Override // io.rong.imlib.IGetReadReceiptCountCallback
        public void OnGetReadReceiptCountComplete(int code, List<ReadReceiptInfoV5> list) throws RemoteException {
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }
    }

    void OnGetReadReceiptCountComplete(int code, List<ReadReceiptInfoV5> list) throws RemoteException;

    public static abstract class Stub extends Binder implements IGetReadReceiptCountCallback {
        static final int TRANSACTION_OnGetReadReceiptCountComplete = 1;

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        public Stub() {
            attachInterface(this, IGetReadReceiptCountCallback.DESCRIPTOR);
        }

        public static IGetReadReceiptCountCallback asInterface(IBinder obj) {
            if (obj == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = obj.queryLocalInterface(IGetReadReceiptCountCallback.DESCRIPTOR);
            if (iInterfaceQueryLocalInterface != null && (iInterfaceQueryLocalInterface instanceof IGetReadReceiptCountCallback)) {
                return (IGetReadReceiptCountCallback) iInterfaceQueryLocalInterface;
            }
            return new Proxy(obj);
        }

        @Override // android.os.Binder
        public boolean onTransact(int code, Parcel data, Parcel reply, int flags) throws RemoteException {
            if (code >= 1 && code <= 16777215) {
                data.enforceInterface(IGetReadReceiptCountCallback.DESCRIPTOR);
            }
            if (code == 1598968902) {
                reply.writeString(IGetReadReceiptCountCallback.DESCRIPTOR);
                return true;
            }
            if (code == 1) {
                OnGetReadReceiptCountComplete(data.readInt(), data.createTypedArrayList(ReadReceiptInfoV5.CREATOR));
                reply.writeNoException();
                return true;
            }
            return super.onTransact(code, data, reply, flags);
        }

        private static class Proxy implements IGetReadReceiptCountCallback {
            private IBinder mRemote;

            public String getInterfaceDescriptor() {
                return IGetReadReceiptCountCallback.DESCRIPTOR;
            }

            Proxy(IBinder remote) {
                this.mRemote = remote;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            @Override // io.rong.imlib.IGetReadReceiptCountCallback
            public void OnGetReadReceiptCountComplete(int code, List<ReadReceiptInfoV5> list) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IGetReadReceiptCountCallback.DESCRIPTOR);
                    parcelObtain.writeInt(code);
                    _Parcel.writeTypedList(parcelObtain, list, 0);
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
