package io.rong.imlib;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;
import io.rong.imlib.model.Message;
import io.rong.imlib.model.UltraGroupChannelChangeTypeInfo;
import io.rong.imlib.model.UltraGroupChannelDisbandedInfo;
import io.rong.imlib.model.UltraGroupChannelUserKickedInfo;
import io.rong.imlib.model.UltraGroupTypingStatusInfo;
import java.util.List;

/* loaded from: classes2.dex */
public interface ReceiveUltraGroupEventListener extends IInterface {
    public static final String DESCRIPTOR = "io.rong.imlib.ReceiveUltraGroupEventListener";

    public static class Default implements ReceiveUltraGroupEventListener {
        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }

        @Override // io.rong.imlib.ReceiveUltraGroupEventListener
        public void onUltraGroupMessageExpansionUpdated(List<Message> messages) throws RemoteException {
        }

        @Override // io.rong.imlib.ReceiveUltraGroupEventListener
        public void onUltraGroupMessageModified(List<Message> messages) throws RemoteException {
        }

        @Override // io.rong.imlib.ReceiveUltraGroupEventListener
        public void onUltraGroupMessageRecalled(List<Message> messages) throws RemoteException {
        }

        @Override // io.rong.imlib.ReceiveUltraGroupEventListener
        public void onUltraGroupReadTimeReceived(String targetId, String channelId, long time) throws RemoteException {
        }

        @Override // io.rong.imlib.ReceiveUltraGroupEventListener
        public void onUltraGroupTypingStatusChanged(List<UltraGroupTypingStatusInfo> infoList) throws RemoteException {
        }

        @Override // io.rong.imlib.ReceiveUltraGroupEventListener
        public void onUltraGroupUserGroupEvent(int eventType, int channelType, String targetId, String channelId, String[] userGroupId) throws RemoteException {
        }

        @Override // io.rong.imlib.ReceiveUltraGroupEventListener
        public void ultraGroupChannelDidDisbanded(List<UltraGroupChannelDisbandedInfo> infoList) throws RemoteException {
        }

        @Override // io.rong.imlib.ReceiveUltraGroupEventListener
        public void ultraGroupChannelTypeDidChanged(List<UltraGroupChannelChangeTypeInfo> infoList) throws RemoteException {
        }

        @Override // io.rong.imlib.ReceiveUltraGroupEventListener
        public void ultraGroupChannelUserDidKicked(List<UltraGroupChannelUserKickedInfo> infoList) throws RemoteException {
        }

        @Override // io.rong.imlib.ReceiveUltraGroupEventListener
        public void ultraGroupConversationListDidSync(long time) throws RemoteException {
        }
    }

    void onUltraGroupMessageExpansionUpdated(List<Message> messages) throws RemoteException;

    void onUltraGroupMessageModified(List<Message> messages) throws RemoteException;

    void onUltraGroupMessageRecalled(List<Message> messages) throws RemoteException;

    void onUltraGroupReadTimeReceived(String targetId, String channelId, long time) throws RemoteException;

    void onUltraGroupTypingStatusChanged(List<UltraGroupTypingStatusInfo> infoList) throws RemoteException;

    void onUltraGroupUserGroupEvent(int eventType, int channelType, String targetId, String channelId, String[] userGroupId) throws RemoteException;

    void ultraGroupChannelDidDisbanded(List<UltraGroupChannelDisbandedInfo> infoList) throws RemoteException;

    void ultraGroupChannelTypeDidChanged(List<UltraGroupChannelChangeTypeInfo> infoList) throws RemoteException;

    void ultraGroupChannelUserDidKicked(List<UltraGroupChannelUserKickedInfo> infoList) throws RemoteException;

    void ultraGroupConversationListDidSync(long time) throws RemoteException;

    public static abstract class Stub extends Binder implements ReceiveUltraGroupEventListener {
        static final int TRANSACTION_onUltraGroupMessageExpansionUpdated = 3;
        static final int TRANSACTION_onUltraGroupMessageModified = 4;
        static final int TRANSACTION_onUltraGroupMessageRecalled = 5;
        static final int TRANSACTION_onUltraGroupReadTimeReceived = 1;
        static final int TRANSACTION_onUltraGroupTypingStatusChanged = 2;
        static final int TRANSACTION_onUltraGroupUserGroupEvent = 10;
        static final int TRANSACTION_ultraGroupChannelDidDisbanded = 8;
        static final int TRANSACTION_ultraGroupChannelTypeDidChanged = 6;
        static final int TRANSACTION_ultraGroupChannelUserDidKicked = 7;
        static final int TRANSACTION_ultraGroupConversationListDidSync = 9;

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        public Stub() {
            attachInterface(this, ReceiveUltraGroupEventListener.DESCRIPTOR);
        }

        public static ReceiveUltraGroupEventListener asInterface(IBinder obj) {
            if (obj == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = obj.queryLocalInterface(ReceiveUltraGroupEventListener.DESCRIPTOR);
            if (iInterfaceQueryLocalInterface != null && (iInterfaceQueryLocalInterface instanceof ReceiveUltraGroupEventListener)) {
                return (ReceiveUltraGroupEventListener) iInterfaceQueryLocalInterface;
            }
            return new Proxy(obj);
        }

        @Override // android.os.Binder
        public boolean onTransact(int code, Parcel data, Parcel reply, int flags) throws RemoteException {
            if (code >= 1 && code <= 16777215) {
                data.enforceInterface(ReceiveUltraGroupEventListener.DESCRIPTOR);
            }
            if (code == 1598968902) {
                reply.writeString(ReceiveUltraGroupEventListener.DESCRIPTOR);
                return true;
            }
            switch (code) {
                case 1:
                    onUltraGroupReadTimeReceived(data.readString(), data.readString(), data.readLong());
                    reply.writeNoException();
                    return true;
                case 2:
                    onUltraGroupTypingStatusChanged(data.createTypedArrayList(UltraGroupTypingStatusInfo.CREATOR));
                    reply.writeNoException();
                    return true;
                case 3:
                    onUltraGroupMessageExpansionUpdated(data.createTypedArrayList(Message.CREATOR));
                    reply.writeNoException();
                    return true;
                case 4:
                    onUltraGroupMessageModified(data.createTypedArrayList(Message.CREATOR));
                    reply.writeNoException();
                    return true;
                case 5:
                    onUltraGroupMessageRecalled(data.createTypedArrayList(Message.CREATOR));
                    reply.writeNoException();
                    return true;
                case 6:
                    ultraGroupChannelTypeDidChanged(data.createTypedArrayList(UltraGroupChannelChangeTypeInfo.CREATOR));
                    reply.writeNoException();
                    return true;
                case 7:
                    ultraGroupChannelUserDidKicked(data.createTypedArrayList(UltraGroupChannelUserKickedInfo.CREATOR));
                    reply.writeNoException();
                    return true;
                case 8:
                    ultraGroupChannelDidDisbanded(data.createTypedArrayList(UltraGroupChannelDisbandedInfo.CREATOR));
                    reply.writeNoException();
                    return true;
                case 9:
                    ultraGroupConversationListDidSync(data.readLong());
                    reply.writeNoException();
                    return true;
                case 10:
                    onUltraGroupUserGroupEvent(data.readInt(), data.readInt(), data.readString(), data.readString(), data.createStringArray());
                    reply.writeNoException();
                    return true;
                default:
                    return super.onTransact(code, data, reply, flags);
            }
        }

        private static class Proxy implements ReceiveUltraGroupEventListener {
            private IBinder mRemote;

            public String getInterfaceDescriptor() {
                return ReceiveUltraGroupEventListener.DESCRIPTOR;
            }

            Proxy(IBinder remote) {
                this.mRemote = remote;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            @Override // io.rong.imlib.ReceiveUltraGroupEventListener
            public void onUltraGroupReadTimeReceived(String targetId, String channelId, long time) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(ReceiveUltraGroupEventListener.DESCRIPTOR);
                    parcelObtain.writeString(targetId);
                    parcelObtain.writeString(channelId);
                    parcelObtain.writeLong(time);
                    this.mRemote.transact(1, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // io.rong.imlib.ReceiveUltraGroupEventListener
            public void onUltraGroupTypingStatusChanged(List<UltraGroupTypingStatusInfo> infoList) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(ReceiveUltraGroupEventListener.DESCRIPTOR);
                    _Parcel.writeTypedList(parcelObtain, infoList, 0);
                    this.mRemote.transact(2, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // io.rong.imlib.ReceiveUltraGroupEventListener
            public void onUltraGroupMessageExpansionUpdated(List<Message> messages) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(ReceiveUltraGroupEventListener.DESCRIPTOR);
                    _Parcel.writeTypedList(parcelObtain, messages, 0);
                    this.mRemote.transact(3, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // io.rong.imlib.ReceiveUltraGroupEventListener
            public void onUltraGroupMessageModified(List<Message> messages) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(ReceiveUltraGroupEventListener.DESCRIPTOR);
                    _Parcel.writeTypedList(parcelObtain, messages, 0);
                    this.mRemote.transact(4, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // io.rong.imlib.ReceiveUltraGroupEventListener
            public void onUltraGroupMessageRecalled(List<Message> messages) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(ReceiveUltraGroupEventListener.DESCRIPTOR);
                    _Parcel.writeTypedList(parcelObtain, messages, 0);
                    this.mRemote.transact(5, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // io.rong.imlib.ReceiveUltraGroupEventListener
            public void ultraGroupChannelTypeDidChanged(List<UltraGroupChannelChangeTypeInfo> infoList) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(ReceiveUltraGroupEventListener.DESCRIPTOR);
                    _Parcel.writeTypedList(parcelObtain, infoList, 0);
                    this.mRemote.transact(6, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // io.rong.imlib.ReceiveUltraGroupEventListener
            public void ultraGroupChannelUserDidKicked(List<UltraGroupChannelUserKickedInfo> infoList) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(ReceiveUltraGroupEventListener.DESCRIPTOR);
                    _Parcel.writeTypedList(parcelObtain, infoList, 0);
                    this.mRemote.transact(7, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // io.rong.imlib.ReceiveUltraGroupEventListener
            public void ultraGroupChannelDidDisbanded(List<UltraGroupChannelDisbandedInfo> infoList) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(ReceiveUltraGroupEventListener.DESCRIPTOR);
                    _Parcel.writeTypedList(parcelObtain, infoList, 0);
                    this.mRemote.transact(8, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // io.rong.imlib.ReceiveUltraGroupEventListener
            public void ultraGroupConversationListDidSync(long time) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(ReceiveUltraGroupEventListener.DESCRIPTOR);
                    parcelObtain.writeLong(time);
                    this.mRemote.transact(9, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // io.rong.imlib.ReceiveUltraGroupEventListener
            public void onUltraGroupUserGroupEvent(int eventType, int channelType, String targetId, String channelId, String[] userGroupId) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(ReceiveUltraGroupEventListener.DESCRIPTOR);
                    parcelObtain.writeInt(eventType);
                    parcelObtain.writeInt(channelType);
                    parcelObtain.writeString(targetId);
                    parcelObtain.writeString(channelId);
                    parcelObtain.writeStringArray(userGroupId);
                    this.mRemote.transact(10, parcelObtain, parcelObtain2, 0);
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
