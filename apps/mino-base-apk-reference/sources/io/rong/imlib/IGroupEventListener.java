package io.rong.imlib;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;
import io.rong.imlib.model.GroupApplicationInfo;
import io.rong.imlib.model.GroupInfo;
import io.rong.imlib.model.GroupMemberInfo;
import java.util.List;

/* loaded from: classes2.dex */
public interface IGroupEventListener extends IInterface {
    public static final String DESCRIPTOR = "io.rong.imlib.IGroupEventListener";

    public static class Default implements IGroupEventListener {
        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }

        @Override // io.rong.imlib.IGroupEventListener
        public void onGroupApplicationEvent(GroupApplicationInfo info) throws RemoteException {
        }

        @Override // io.rong.imlib.IGroupEventListener
        public void onGroupFollowsChangedSync(String groupId, int operationType, List<String> userIds, long operationTime) throws RemoteException {
        }

        @Override // io.rong.imlib.IGroupEventListener
        public void onGroupInfoChanged(GroupMemberInfo operatorInfo, GroupInfo fullGroupInfo, GroupInfo changeGroupInfo, List<String> updateKeys, long operationTime) throws RemoteException {
        }

        @Override // io.rong.imlib.IGroupEventListener
        public void onGroupMemberInfoChanged(String groupId, GroupMemberInfo nOperatorInfo, GroupMemberInfo nMemberInfo, long operationTime) throws RemoteException {
        }

        @Override // io.rong.imlib.IGroupEventListener
        public void onGroupOperation(String groupId, GroupMemberInfo operatorInfo, GroupInfo groupInfo, int operationType, List<GroupMemberInfo> memberInfos, long operationTime) throws RemoteException {
        }

        @Override // io.rong.imlib.IGroupEventListener
        public void onGroupRemarkChangedSync(String groupId, int operationType, String groupRemark, long operationTime) throws RemoteException {
        }
    }

    void onGroupApplicationEvent(GroupApplicationInfo info) throws RemoteException;

    void onGroupFollowsChangedSync(String groupId, int operationType, List<String> userIds, long operationTime) throws RemoteException;

    void onGroupInfoChanged(GroupMemberInfo operatorInfo, GroupInfo fullGroupInfo, GroupInfo changeGroupInfo, List<String> updateKeys, long operationTime) throws RemoteException;

    void onGroupMemberInfoChanged(String groupId, GroupMemberInfo nOperatorInfo, GroupMemberInfo nMemberInfo, long operationTime) throws RemoteException;

    void onGroupOperation(String groupId, GroupMemberInfo operatorInfo, GroupInfo groupInfo, int operationType, List<GroupMemberInfo> memberInfos, long operationTime) throws RemoteException;

    void onGroupRemarkChangedSync(String groupId, int operationType, String groupRemark, long operationTime) throws RemoteException;

    public static abstract class Stub extends Binder implements IGroupEventListener {
        static final int TRANSACTION_onGroupApplicationEvent = 4;
        static final int TRANSACTION_onGroupFollowsChangedSync = 6;
        static final int TRANSACTION_onGroupInfoChanged = 2;
        static final int TRANSACTION_onGroupMemberInfoChanged = 3;
        static final int TRANSACTION_onGroupOperation = 1;
        static final int TRANSACTION_onGroupRemarkChangedSync = 5;

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        public Stub() {
            attachInterface(this, IGroupEventListener.DESCRIPTOR);
        }

        public static IGroupEventListener asInterface(IBinder obj) {
            if (obj == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = obj.queryLocalInterface(IGroupEventListener.DESCRIPTOR);
            if (iInterfaceQueryLocalInterface != null && (iInterfaceQueryLocalInterface instanceof IGroupEventListener)) {
                return (IGroupEventListener) iInterfaceQueryLocalInterface;
            }
            return new Proxy(obj);
        }

        @Override // android.os.Binder
        public boolean onTransact(int code, Parcel data, Parcel reply, int flags) throws RemoteException {
            if (code >= 1 && code <= 16777215) {
                data.enforceInterface(IGroupEventListener.DESCRIPTOR);
            }
            if (code == 1598968902) {
                reply.writeString(IGroupEventListener.DESCRIPTOR);
                return true;
            }
            switch (code) {
                case 1:
                    onGroupOperation(data.readString(), (GroupMemberInfo) _Parcel.readTypedObject(data, GroupMemberInfo.CREATOR), (GroupInfo) _Parcel.readTypedObject(data, GroupInfo.CREATOR), data.readInt(), data.createTypedArrayList(GroupMemberInfo.CREATOR), data.readLong());
                    reply.writeNoException();
                    return true;
                case 2:
                    onGroupInfoChanged((GroupMemberInfo) _Parcel.readTypedObject(data, GroupMemberInfo.CREATOR), (GroupInfo) _Parcel.readTypedObject(data, GroupInfo.CREATOR), (GroupInfo) _Parcel.readTypedObject(data, GroupInfo.CREATOR), data.createStringArrayList(), data.readLong());
                    reply.writeNoException();
                    return true;
                case 3:
                    onGroupMemberInfoChanged(data.readString(), (GroupMemberInfo) _Parcel.readTypedObject(data, GroupMemberInfo.CREATOR), (GroupMemberInfo) _Parcel.readTypedObject(data, GroupMemberInfo.CREATOR), data.readLong());
                    reply.writeNoException();
                    return true;
                case 4:
                    onGroupApplicationEvent((GroupApplicationInfo) _Parcel.readTypedObject(data, GroupApplicationInfo.CREATOR));
                    reply.writeNoException();
                    return true;
                case 5:
                    onGroupRemarkChangedSync(data.readString(), data.readInt(), data.readString(), data.readLong());
                    reply.writeNoException();
                    return true;
                case 6:
                    onGroupFollowsChangedSync(data.readString(), data.readInt(), data.createStringArrayList(), data.readLong());
                    reply.writeNoException();
                    return true;
                default:
                    return super.onTransact(code, data, reply, flags);
            }
        }

        private static class Proxy implements IGroupEventListener {
            private IBinder mRemote;

            public String getInterfaceDescriptor() {
                return IGroupEventListener.DESCRIPTOR;
            }

            Proxy(IBinder remote) {
                this.mRemote = remote;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            @Override // io.rong.imlib.IGroupEventListener
            public void onGroupOperation(String groupId, GroupMemberInfo operatorInfo, GroupInfo groupInfo, int operationType, List<GroupMemberInfo> memberInfos, long operationTime) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IGroupEventListener.DESCRIPTOR);
                    parcelObtain.writeString(groupId);
                    _Parcel.writeTypedObject(parcelObtain, operatorInfo, 0);
                    _Parcel.writeTypedObject(parcelObtain, groupInfo, 0);
                    parcelObtain.writeInt(operationType);
                    _Parcel.writeTypedList(parcelObtain, memberInfos, 0);
                    parcelObtain.writeLong(operationTime);
                    this.mRemote.transact(1, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // io.rong.imlib.IGroupEventListener
            public void onGroupInfoChanged(GroupMemberInfo operatorInfo, GroupInfo fullGroupInfo, GroupInfo changeGroupInfo, List<String> updateKeys, long operationTime) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IGroupEventListener.DESCRIPTOR);
                    _Parcel.writeTypedObject(parcelObtain, operatorInfo, 0);
                    _Parcel.writeTypedObject(parcelObtain, fullGroupInfo, 0);
                    _Parcel.writeTypedObject(parcelObtain, changeGroupInfo, 0);
                    parcelObtain.writeStringList(updateKeys);
                    parcelObtain.writeLong(operationTime);
                    this.mRemote.transact(2, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // io.rong.imlib.IGroupEventListener
            public void onGroupMemberInfoChanged(String groupId, GroupMemberInfo nOperatorInfo, GroupMemberInfo nMemberInfo, long operationTime) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IGroupEventListener.DESCRIPTOR);
                    parcelObtain.writeString(groupId);
                    _Parcel.writeTypedObject(parcelObtain, nOperatorInfo, 0);
                    _Parcel.writeTypedObject(parcelObtain, nMemberInfo, 0);
                    parcelObtain.writeLong(operationTime);
                    this.mRemote.transact(3, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // io.rong.imlib.IGroupEventListener
            public void onGroupApplicationEvent(GroupApplicationInfo info) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IGroupEventListener.DESCRIPTOR);
                    _Parcel.writeTypedObject(parcelObtain, info, 0);
                    this.mRemote.transact(4, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // io.rong.imlib.IGroupEventListener
            public void onGroupRemarkChangedSync(String groupId, int operationType, String groupRemark, long operationTime) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IGroupEventListener.DESCRIPTOR);
                    parcelObtain.writeString(groupId);
                    parcelObtain.writeInt(operationType);
                    parcelObtain.writeString(groupRemark);
                    parcelObtain.writeLong(operationTime);
                    this.mRemote.transact(5, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // io.rong.imlib.IGroupEventListener
            public void onGroupFollowsChangedSync(String groupId, int operationType, List<String> userIds, long operationTime) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IGroupEventListener.DESCRIPTOR);
                    parcelObtain.writeString(groupId);
                    parcelObtain.writeInt(operationType);
                    parcelObtain.writeStringList(userIds);
                    parcelObtain.writeLong(operationTime);
                    this.mRemote.transact(6, parcelObtain, parcelObtain2, 0);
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
