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
public interface IUltraGroupMessageChangeListener extends IInterface {
    public static final String DESCRIPTOR = "io.rong.imlib.IUltraGroupMessageChangeListener";

    public static class Default implements IUltraGroupMessageChangeListener {
        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }

        @Override // io.rong.imlib.IUltraGroupMessageChangeListener
        public void onUltraGroupMessageExpansionUpdated(List<Message> messages) throws RemoteException {
        }

        @Override // io.rong.imlib.IUltraGroupMessageChangeListener
        public void onUltraGroupMessageModified(List<Message> messages) throws RemoteException {
        }

        @Override // io.rong.imlib.IUltraGroupMessageChangeListener
        public void onUltraGroupMessageRecalled(List<Message> messages) throws RemoteException {
        }
    }

    void onUltraGroupMessageExpansionUpdated(List<Message> messages) throws RemoteException;

    void onUltraGroupMessageModified(List<Message> messages) throws RemoteException;

    void onUltraGroupMessageRecalled(List<Message> messages) throws RemoteException;

    public static abstract class Stub extends Binder implements IUltraGroupMessageChangeListener {
        static final int TRANSACTION_onUltraGroupMessageExpansionUpdated = 1;
        static final int TRANSACTION_onUltraGroupMessageModified = 2;
        static final int TRANSACTION_onUltraGroupMessageRecalled = 3;

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        public Stub() {
            attachInterface(this, IUltraGroupMessageChangeListener.DESCRIPTOR);
        }

        public static IUltraGroupMessageChangeListener asInterface(IBinder obj) {
            if (obj == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = obj.queryLocalInterface(IUltraGroupMessageChangeListener.DESCRIPTOR);
            if (iInterfaceQueryLocalInterface != null && (iInterfaceQueryLocalInterface instanceof IUltraGroupMessageChangeListener)) {
                return (IUltraGroupMessageChangeListener) iInterfaceQueryLocalInterface;
            }
            return new Proxy(obj);
        }

        @Override // android.os.Binder
        public boolean onTransact(int code, Parcel data, Parcel reply, int flags) throws RemoteException {
            if (code >= 1 && code <= 16777215) {
                data.enforceInterface(IUltraGroupMessageChangeListener.DESCRIPTOR);
            }
            if (code == 1598968902) {
                reply.writeString(IUltraGroupMessageChangeListener.DESCRIPTOR);
                return true;
            }
            if (code == 1) {
                onUltraGroupMessageExpansionUpdated(data.createTypedArrayList(Message.CREATOR));
                reply.writeNoException();
            } else if (code == 2) {
                onUltraGroupMessageModified(data.createTypedArrayList(Message.CREATOR));
                reply.writeNoException();
            } else if (code == 3) {
                onUltraGroupMessageRecalled(data.createTypedArrayList(Message.CREATOR));
                reply.writeNoException();
            } else {
                return super.onTransact(code, data, reply, flags);
            }
            return true;
        }

        private static class Proxy implements IUltraGroupMessageChangeListener {
            private IBinder mRemote;

            public String getInterfaceDescriptor() {
                return IUltraGroupMessageChangeListener.DESCRIPTOR;
            }

            Proxy(IBinder remote) {
                this.mRemote = remote;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            @Override // io.rong.imlib.IUltraGroupMessageChangeListener
            public void onUltraGroupMessageExpansionUpdated(List<Message> messages) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IUltraGroupMessageChangeListener.DESCRIPTOR);
                    _Parcel.writeTypedList(parcelObtain, messages, 0);
                    this.mRemote.transact(1, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // io.rong.imlib.IUltraGroupMessageChangeListener
            public void onUltraGroupMessageModified(List<Message> messages) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IUltraGroupMessageChangeListener.DESCRIPTOR);
                    _Parcel.writeTypedList(parcelObtain, messages, 0);
                    this.mRemote.transact(2, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // io.rong.imlib.IUltraGroupMessageChangeListener
            public void onUltraGroupMessageRecalled(List<Message> messages) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IUltraGroupMessageChangeListener.DESCRIPTOR);
                    _Parcel.writeTypedList(parcelObtain, messages, 0);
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
