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
public interface IMessageModifiedListener extends IInterface {
    public static final String DESCRIPTOR = "io.rong.imlib.IMessageModifiedListener";

    public static class Default implements IMessageModifiedListener {
        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }

        @Override // io.rong.imlib.IMessageModifiedListener
        public void onMessageModified(List<Message> messages) throws RemoteException {
        }

        @Override // io.rong.imlib.IMessageModifiedListener
        public void onModifiedMessageSyncCompleted() throws RemoteException {
        }
    }

    void onMessageModified(List<Message> messages) throws RemoteException;

    void onModifiedMessageSyncCompleted() throws RemoteException;

    public static abstract class Stub extends Binder implements IMessageModifiedListener {
        static final int TRANSACTION_onMessageModified = 1;
        static final int TRANSACTION_onModifiedMessageSyncCompleted = 2;

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        public Stub() {
            attachInterface(this, IMessageModifiedListener.DESCRIPTOR);
        }

        public static IMessageModifiedListener asInterface(IBinder obj) {
            if (obj == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = obj.queryLocalInterface(IMessageModifiedListener.DESCRIPTOR);
            if (iInterfaceQueryLocalInterface != null && (iInterfaceQueryLocalInterface instanceof IMessageModifiedListener)) {
                return (IMessageModifiedListener) iInterfaceQueryLocalInterface;
            }
            return new Proxy(obj);
        }

        @Override // android.os.Binder
        public boolean onTransact(int code, Parcel data, Parcel reply, int flags) throws RemoteException {
            if (code >= 1 && code <= 16777215) {
                data.enforceInterface(IMessageModifiedListener.DESCRIPTOR);
            }
            if (code == 1598968902) {
                reply.writeString(IMessageModifiedListener.DESCRIPTOR);
                return true;
            }
            if (code == 1) {
                onMessageModified(data.createTypedArrayList(Message.CREATOR));
                reply.writeNoException();
            } else if (code == 2) {
                onModifiedMessageSyncCompleted();
                reply.writeNoException();
            } else {
                return super.onTransact(code, data, reply, flags);
            }
            return true;
        }

        private static class Proxy implements IMessageModifiedListener {
            private IBinder mRemote;

            public String getInterfaceDescriptor() {
                return IMessageModifiedListener.DESCRIPTOR;
            }

            Proxy(IBinder remote) {
                this.mRemote = remote;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            @Override // io.rong.imlib.IMessageModifiedListener
            public void onMessageModified(List<Message> messages) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IMessageModifiedListener.DESCRIPTOR);
                    _Parcel.writeTypedList(parcelObtain, messages, 0);
                    this.mRemote.transact(1, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // io.rong.imlib.IMessageModifiedListener
            public void onModifiedMessageSyncCompleted() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IMessageModifiedListener.DESCRIPTOR);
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
