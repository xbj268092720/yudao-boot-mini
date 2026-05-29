package io.rong.imlib;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;
import io.rong.imlib.model.Message;
import java.util.List;
import java.util.Map;

/* loaded from: classes2.dex */
public interface IMessageExpansionListener extends IInterface {
    public static final String DESCRIPTOR = "io.rong.imlib.IMessageExpansionListener";

    public static class Default implements IMessageExpansionListener {
        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }

        @Override // io.rong.imlib.IMessageExpansionListener
        public void onMessageExpansionRemove(List<String> keyArray, Message message) throws RemoteException {
        }

        @Override // io.rong.imlib.IMessageExpansionListener
        public void onMessageExpansionUpdate(Map expansion, Message message) throws RemoteException {
        }
    }

    void onMessageExpansionRemove(List<String> keyArray, Message message) throws RemoteException;

    void onMessageExpansionUpdate(Map expansion, Message message) throws RemoteException;

    public static abstract class Stub extends Binder implements IMessageExpansionListener {
        static final int TRANSACTION_onMessageExpansionRemove = 2;
        static final int TRANSACTION_onMessageExpansionUpdate = 1;

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        public Stub() {
            attachInterface(this, IMessageExpansionListener.DESCRIPTOR);
        }

        public static IMessageExpansionListener asInterface(IBinder obj) {
            if (obj == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = obj.queryLocalInterface(IMessageExpansionListener.DESCRIPTOR);
            if (iInterfaceQueryLocalInterface != null && (iInterfaceQueryLocalInterface instanceof IMessageExpansionListener)) {
                return (IMessageExpansionListener) iInterfaceQueryLocalInterface;
            }
            return new Proxy(obj);
        }

        @Override // android.os.Binder
        public boolean onTransact(int code, Parcel data, Parcel reply, int flags) throws RemoteException {
            if (code >= 1 && code <= 16777215) {
                data.enforceInterface(IMessageExpansionListener.DESCRIPTOR);
            }
            if (code == 1598968902) {
                reply.writeString(IMessageExpansionListener.DESCRIPTOR);
                return true;
            }
            if (code == 1) {
                onMessageExpansionUpdate(data.readHashMap(getClass().getClassLoader()), (Message) _Parcel.readTypedObject(data, Message.CREATOR));
                reply.writeNoException();
            } else if (code == 2) {
                onMessageExpansionRemove(data.createStringArrayList(), (Message) _Parcel.readTypedObject(data, Message.CREATOR));
                reply.writeNoException();
            } else {
                return super.onTransact(code, data, reply, flags);
            }
            return true;
        }

        private static class Proxy implements IMessageExpansionListener {
            private IBinder mRemote;

            public String getInterfaceDescriptor() {
                return IMessageExpansionListener.DESCRIPTOR;
            }

            Proxy(IBinder remote) {
                this.mRemote = remote;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            @Override // io.rong.imlib.IMessageExpansionListener
            public void onMessageExpansionUpdate(Map expansion, Message message) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IMessageExpansionListener.DESCRIPTOR);
                    parcelObtain.writeMap(expansion);
                    _Parcel.writeTypedObject(parcelObtain, message, 0);
                    this.mRemote.transact(1, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // io.rong.imlib.IMessageExpansionListener
            public void onMessageExpansionRemove(List<String> keyArray, Message message) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IMessageExpansionListener.DESCRIPTOR);
                    parcelObtain.writeStringList(keyArray);
                    _Parcel.writeTypedObject(parcelObtain, message, 0);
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
