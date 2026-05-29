package io.rong.imlib;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;
import io.rong.imlib.model.ReadReceiptResponseV5;
import java.util.List;

/* loaded from: classes2.dex */
public interface IMessageReadReceiptV5Listener extends IInterface {
    public static final String DESCRIPTOR = "io.rong.imlib.IMessageReadReceiptV5Listener";

    public static class Default implements IMessageReadReceiptV5Listener {
        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }

        @Override // io.rong.imlib.IMessageReadReceiptV5Listener
        public void onMessageReceiptResponse(List<ReadReceiptResponseV5> list) throws RemoteException {
        }
    }

    void onMessageReceiptResponse(List<ReadReceiptResponseV5> list) throws RemoteException;

    public static abstract class Stub extends Binder implements IMessageReadReceiptV5Listener {
        static final int TRANSACTION_onMessageReceiptResponse = 1;

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        public Stub() {
            attachInterface(this, IMessageReadReceiptV5Listener.DESCRIPTOR);
        }

        public static IMessageReadReceiptV5Listener asInterface(IBinder obj) {
            if (obj == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = obj.queryLocalInterface(IMessageReadReceiptV5Listener.DESCRIPTOR);
            if (iInterfaceQueryLocalInterface != null && (iInterfaceQueryLocalInterface instanceof IMessageReadReceiptV5Listener)) {
                return (IMessageReadReceiptV5Listener) iInterfaceQueryLocalInterface;
            }
            return new Proxy(obj);
        }

        @Override // android.os.Binder
        public boolean onTransact(int code, Parcel data, Parcel reply, int flags) throws RemoteException {
            if (code >= 1 && code <= 16777215) {
                data.enforceInterface(IMessageReadReceiptV5Listener.DESCRIPTOR);
            }
            if (code == 1598968902) {
                reply.writeString(IMessageReadReceiptV5Listener.DESCRIPTOR);
                return true;
            }
            if (code == 1) {
                onMessageReceiptResponse(data.createTypedArrayList(ReadReceiptResponseV5.CREATOR));
                reply.writeNoException();
                return true;
            }
            return super.onTransact(code, data, reply, flags);
        }

        private static class Proxy implements IMessageReadReceiptV5Listener {
            private IBinder mRemote;

            public String getInterfaceDescriptor() {
                return IMessageReadReceiptV5Listener.DESCRIPTOR;
            }

            Proxy(IBinder remote) {
                this.mRemote = remote;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            @Override // io.rong.imlib.IMessageReadReceiptV5Listener
            public void onMessageReceiptResponse(List<ReadReceiptResponseV5> list) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IMessageReadReceiptV5Listener.DESCRIPTOR);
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
