package io.rong.imlib;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;
import io.rong.imlib.model.SubscribeEvent;
import io.rong.imlib.model.SubscribeInfoEvent;
import java.util.List;

/* loaded from: classes2.dex */
public interface IOnSubscribeEventListener extends IInterface {
    public static final String DESCRIPTOR = "io.rong.imlib.IOnSubscribeEventListener";

    public static class Default implements IOnSubscribeEventListener {
        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }

        @Override // io.rong.imlib.IOnSubscribeEventListener
        public void onEventChange(List<SubscribeInfoEvent> subscribeEvents) throws RemoteException {
        }

        @Override // io.rong.imlib.IOnSubscribeEventListener
        public void onSubscriptionChangedOnOtherDevices(List<SubscribeEvent> subscribeEvents) throws RemoteException {
        }

        @Override // io.rong.imlib.IOnSubscribeEventListener
        public void onSubscriptionDetailSyncCompleted(int subscribeType) throws RemoteException {
        }

        @Override // io.rong.imlib.IOnSubscribeEventListener
        public void onSubscriptionSyncCompleted() throws RemoteException {
        }
    }

    void onEventChange(List<SubscribeInfoEvent> subscribeEvents) throws RemoteException;

    void onSubscriptionChangedOnOtherDevices(List<SubscribeEvent> subscribeEvents) throws RemoteException;

    void onSubscriptionDetailSyncCompleted(int subscribeType) throws RemoteException;

    void onSubscriptionSyncCompleted() throws RemoteException;

    public static abstract class Stub extends Binder implements IOnSubscribeEventListener {
        static final int TRANSACTION_onEventChange = 1;
        static final int TRANSACTION_onSubscriptionChangedOnOtherDevices = 2;
        static final int TRANSACTION_onSubscriptionDetailSyncCompleted = 4;
        static final int TRANSACTION_onSubscriptionSyncCompleted = 3;

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        public Stub() {
            attachInterface(this, IOnSubscribeEventListener.DESCRIPTOR);
        }

        public static IOnSubscribeEventListener asInterface(IBinder obj) {
            if (obj == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = obj.queryLocalInterface(IOnSubscribeEventListener.DESCRIPTOR);
            if (iInterfaceQueryLocalInterface != null && (iInterfaceQueryLocalInterface instanceof IOnSubscribeEventListener)) {
                return (IOnSubscribeEventListener) iInterfaceQueryLocalInterface;
            }
            return new Proxy(obj);
        }

        @Override // android.os.Binder
        public boolean onTransact(int code, Parcel data, Parcel reply, int flags) throws RemoteException {
            if (code >= 1 && code <= 16777215) {
                data.enforceInterface(IOnSubscribeEventListener.DESCRIPTOR);
            }
            if (code == 1598968902) {
                reply.writeString(IOnSubscribeEventListener.DESCRIPTOR);
                return true;
            }
            if (code == 1) {
                onEventChange(data.createTypedArrayList(SubscribeInfoEvent.CREATOR));
                reply.writeNoException();
            } else if (code == 2) {
                onSubscriptionChangedOnOtherDevices(data.createTypedArrayList(SubscribeEvent.CREATOR));
                reply.writeNoException();
            } else if (code == 3) {
                onSubscriptionSyncCompleted();
                reply.writeNoException();
            } else if (code == 4) {
                onSubscriptionDetailSyncCompleted(data.readInt());
                reply.writeNoException();
            } else {
                return super.onTransact(code, data, reply, flags);
            }
            return true;
        }

        private static class Proxy implements IOnSubscribeEventListener {
            private IBinder mRemote;

            public String getInterfaceDescriptor() {
                return IOnSubscribeEventListener.DESCRIPTOR;
            }

            Proxy(IBinder remote) {
                this.mRemote = remote;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            @Override // io.rong.imlib.IOnSubscribeEventListener
            public void onEventChange(List<SubscribeInfoEvent> subscribeEvents) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IOnSubscribeEventListener.DESCRIPTOR);
                    _Parcel.writeTypedList(parcelObtain, subscribeEvents, 0);
                    this.mRemote.transact(1, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // io.rong.imlib.IOnSubscribeEventListener
            public void onSubscriptionChangedOnOtherDevices(List<SubscribeEvent> subscribeEvents) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IOnSubscribeEventListener.DESCRIPTOR);
                    _Parcel.writeTypedList(parcelObtain, subscribeEvents, 0);
                    this.mRemote.transact(2, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // io.rong.imlib.IOnSubscribeEventListener
            public void onSubscriptionSyncCompleted() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IOnSubscribeEventListener.DESCRIPTOR);
                    this.mRemote.transact(3, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // io.rong.imlib.IOnSubscribeEventListener
            public void onSubscriptionDetailSyncCompleted(int subscribeType) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IOnSubscribeEventListener.DESCRIPTOR);
                    parcelObtain.writeInt(subscribeType);
                    this.mRemote.transact(4, parcelObtain, parcelObtain2, 0);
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
