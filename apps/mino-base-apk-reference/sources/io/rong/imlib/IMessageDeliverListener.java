package io.rong.imlib;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;
import io.rong.imlib.model.GroupMessageDeliverInfo;
import io.rong.imlib.model.PrivateMessageDeliverInfo;
import java.util.List;

/* loaded from: classes2.dex */
public interface IMessageDeliverListener extends IInterface {
    public static final String DESCRIPTOR = "io.rong.imlib.IMessageDeliverListener";

    public static class Default implements IMessageDeliverListener {
        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }

        @Override // io.rong.imlib.IMessageDeliverListener
        public void onGroupMessageDelivered(String targetId, String channelId, int totalCount, List<GroupMessageDeliverInfo> groupMessageDeliverInfoList) throws RemoteException {
        }

        @Override // io.rong.imlib.IMessageDeliverListener
        public void onPrivateMessageDelivered(List<PrivateMessageDeliverInfo> messageDeliverInfoList) throws RemoteException {
        }
    }

    void onGroupMessageDelivered(String targetId, String channelId, int totalCount, List<GroupMessageDeliverInfo> groupMessageDeliverInfoList) throws RemoteException;

    void onPrivateMessageDelivered(List<PrivateMessageDeliverInfo> messageDeliverInfoList) throws RemoteException;

    public static abstract class Stub extends Binder implements IMessageDeliverListener {
        static final int TRANSACTION_onGroupMessageDelivered = 2;
        static final int TRANSACTION_onPrivateMessageDelivered = 1;

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        public Stub() {
            attachInterface(this, IMessageDeliverListener.DESCRIPTOR);
        }

        public static IMessageDeliverListener asInterface(IBinder obj) {
            if (obj == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = obj.queryLocalInterface(IMessageDeliverListener.DESCRIPTOR);
            if (iInterfaceQueryLocalInterface != null && (iInterfaceQueryLocalInterface instanceof IMessageDeliverListener)) {
                return (IMessageDeliverListener) iInterfaceQueryLocalInterface;
            }
            return new Proxy(obj);
        }

        @Override // android.os.Binder
        public boolean onTransact(int code, Parcel data, Parcel reply, int flags) throws RemoteException {
            if (code >= 1 && code <= 16777215) {
                data.enforceInterface(IMessageDeliverListener.DESCRIPTOR);
            }
            if (code == 1598968902) {
                reply.writeString(IMessageDeliverListener.DESCRIPTOR);
                return true;
            }
            if (code == 1) {
                onPrivateMessageDelivered(data.createTypedArrayList(PrivateMessageDeliverInfo.CREATOR));
                reply.writeNoException();
            } else if (code == 2) {
                onGroupMessageDelivered(data.readString(), data.readString(), data.readInt(), data.createTypedArrayList(GroupMessageDeliverInfo.CREATOR));
                reply.writeNoException();
            } else {
                return super.onTransact(code, data, reply, flags);
            }
            return true;
        }

        private static class Proxy implements IMessageDeliverListener {
            private IBinder mRemote;

            public String getInterfaceDescriptor() {
                return IMessageDeliverListener.DESCRIPTOR;
            }

            Proxy(IBinder remote) {
                this.mRemote = remote;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            @Override // io.rong.imlib.IMessageDeliverListener
            public void onPrivateMessageDelivered(List<PrivateMessageDeliverInfo> messageDeliverInfoList) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IMessageDeliverListener.DESCRIPTOR);
                    _Parcel.writeTypedList(parcelObtain, messageDeliverInfoList, 0);
                    this.mRemote.transact(1, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // io.rong.imlib.IMessageDeliverListener
            public void onGroupMessageDelivered(String targetId, String channelId, int totalCount, List<GroupMessageDeliverInfo> groupMessageDeliverInfoList) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IMessageDeliverListener.DESCRIPTOR);
                    parcelObtain.writeString(targetId);
                    parcelObtain.writeString(channelId);
                    parcelObtain.writeInt(totalCount);
                    _Parcel.writeTypedList(parcelObtain, groupMessageDeliverInfoList, 0);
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
