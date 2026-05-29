package io.rong.imlib;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;
import io.rong.imlib.model.Message;

/* loaded from: classes2.dex */
public interface OnReceiveMessageListener extends IInterface {
    public static final String DESCRIPTOR = "io.rong.imlib.OnReceiveMessageListener";

    public static class Default implements OnReceiveMessageListener {
        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }

        @Override // io.rong.imlib.OnReceiveMessageListener
        public void onOfflineMessageSyncCompleted() throws RemoteException {
        }

        @Override // io.rong.imlib.OnReceiveMessageListener
        public boolean onReceived(Message message, int left, boolean offline, boolean hasMsg, int cmdLeft) throws RemoteException {
            return false;
        }
    }

    void onOfflineMessageSyncCompleted() throws RemoteException;

    boolean onReceived(Message message, int left, boolean offline, boolean hasMsg, int cmdLeft) throws RemoteException;

    public static abstract class Stub extends Binder implements OnReceiveMessageListener {
        static final int TRANSACTION_onOfflineMessageSyncCompleted = 2;
        static final int TRANSACTION_onReceived = 1;

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        public Stub() {
            attachInterface(this, OnReceiveMessageListener.DESCRIPTOR);
        }

        public static OnReceiveMessageListener asInterface(IBinder obj) {
            if (obj == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = obj.queryLocalInterface(OnReceiveMessageListener.DESCRIPTOR);
            if (iInterfaceQueryLocalInterface != null && (iInterfaceQueryLocalInterface instanceof OnReceiveMessageListener)) {
                return (OnReceiveMessageListener) iInterfaceQueryLocalInterface;
            }
            return new Proxy(obj);
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
            if (i >= 1 && i <= 16777215) {
                parcel.enforceInterface(OnReceiveMessageListener.DESCRIPTOR);
            }
            if (i == 1598968902) {
                parcel2.writeString(OnReceiveMessageListener.DESCRIPTOR);
                return true;
            }
            if (i == 1) {
                boolean zOnReceived = onReceived((Message) _Parcel.readTypedObject(parcel, Message.CREATOR), parcel.readInt(), parcel.readInt() != 0, parcel.readInt() != 0, parcel.readInt());
                parcel2.writeNoException();
                parcel2.writeInt(zOnReceived ? 1 : 0);
            } else if (i == 2) {
                onOfflineMessageSyncCompleted();
                parcel2.writeNoException();
            } else {
                return super.onTransact(i, parcel, parcel2, i2);
            }
            return true;
        }

        private static class Proxy implements OnReceiveMessageListener {
            private IBinder mRemote;

            public String getInterfaceDescriptor() {
                return OnReceiveMessageListener.DESCRIPTOR;
            }

            Proxy(IBinder remote) {
                this.mRemote = remote;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            @Override // io.rong.imlib.OnReceiveMessageListener
            public boolean onReceived(Message message, int left, boolean offline, boolean hasMsg, int cmdLeft) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(OnReceiveMessageListener.DESCRIPTOR);
                    _Parcel.writeTypedObject(parcelObtain, message, 0);
                    parcelObtain.writeInt(left);
                    parcelObtain.writeInt(offline ? 1 : 0);
                    parcelObtain.writeInt(hasMsg ? 1 : 0);
                    parcelObtain.writeInt(cmdLeft);
                    this.mRemote.transact(1, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readInt() != 0;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // io.rong.imlib.OnReceiveMessageListener
            public void onOfflineMessageSyncCompleted() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(OnReceiveMessageListener.DESCRIPTOR);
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
