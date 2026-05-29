package io.rong.imlib;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import io.rong.imlib.model.ChatroomKVChangeInfo;
import java.util.Map;

/* loaded from: classes2.dex */
public interface KVStatusDataByBatchListener extends IInterface {
    public static final String DESCRIPTOR = "io.rong.imlib.KVStatusDataByBatchListener";

    public static class Default implements KVStatusDataByBatchListener {
        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }

        @Override // io.rong.imlib.KVStatusDataByBatchListener
        public void onChatRoomKVChanged(String roomId, ChatroomKVChangeInfo[] changeInfos) throws RemoteException {
        }

        @Override // io.rong.imlib.KVStatusDataByBatchListener
        public void onCompleteDataChange(String roomId) throws RemoteException {
        }

        @Override // io.rong.imlib.KVStatusDataByBatchListener
        public void onCompleteDataRemove(String roomId) throws RemoteException {
        }

        @Override // io.rong.imlib.KVStatusDataByBatchListener
        public void onDataSync(String roomId) throws RemoteException {
        }

        @Override // io.rong.imlib.KVStatusDataByBatchListener
        public void onProgressDataChange(Map data) throws RemoteException {
        }

        @Override // io.rong.imlib.KVStatusDataByBatchListener
        public void onProgressDataRemove(Map data) throws RemoteException {
        }
    }

    void onChatRoomKVChanged(String roomId, ChatroomKVChangeInfo[] changeInfos) throws RemoteException;

    void onCompleteDataChange(String roomId) throws RemoteException;

    void onCompleteDataRemove(String roomId) throws RemoteException;

    void onDataSync(String roomId) throws RemoteException;

    void onProgressDataChange(Map data) throws RemoteException;

    void onProgressDataRemove(Map data) throws RemoteException;

    public static abstract class Stub extends Binder implements KVStatusDataByBatchListener {
        static final int TRANSACTION_onChatRoomKVChanged = 6;
        static final int TRANSACTION_onCompleteDataChange = 3;
        static final int TRANSACTION_onCompleteDataRemove = 5;
        static final int TRANSACTION_onDataSync = 1;
        static final int TRANSACTION_onProgressDataChange = 2;
        static final int TRANSACTION_onProgressDataRemove = 4;

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        public Stub() {
            attachInterface(this, KVStatusDataByBatchListener.DESCRIPTOR);
        }

        public static KVStatusDataByBatchListener asInterface(IBinder obj) {
            if (obj == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = obj.queryLocalInterface(KVStatusDataByBatchListener.DESCRIPTOR);
            if (iInterfaceQueryLocalInterface != null && (iInterfaceQueryLocalInterface instanceof KVStatusDataByBatchListener)) {
                return (KVStatusDataByBatchListener) iInterfaceQueryLocalInterface;
            }
            return new Proxy(obj);
        }

        @Override // android.os.Binder
        public boolean onTransact(int code, Parcel data, Parcel reply, int flags) throws RemoteException {
            if (code >= 1 && code <= 16777215) {
                data.enforceInterface(KVStatusDataByBatchListener.DESCRIPTOR);
            }
            if (code == 1598968902) {
                reply.writeString(KVStatusDataByBatchListener.DESCRIPTOR);
                return true;
            }
            switch (code) {
                case 1:
                    onDataSync(data.readString());
                    reply.writeNoException();
                    return true;
                case 2:
                    onProgressDataChange(data.readHashMap(getClass().getClassLoader()));
                    reply.writeNoException();
                    return true;
                case 3:
                    onCompleteDataChange(data.readString());
                    reply.writeNoException();
                    return true;
                case 4:
                    onProgressDataRemove(data.readHashMap(getClass().getClassLoader()));
                    reply.writeNoException();
                    return true;
                case 5:
                    onCompleteDataRemove(data.readString());
                    reply.writeNoException();
                    return true;
                case 6:
                    onChatRoomKVChanged(data.readString(), (ChatroomKVChangeInfo[]) data.createTypedArray(ChatroomKVChangeInfo.CREATOR));
                    reply.writeNoException();
                    return true;
                default:
                    return super.onTransact(code, data, reply, flags);
            }
        }

        private static class Proxy implements KVStatusDataByBatchListener {
            private IBinder mRemote;

            public String getInterfaceDescriptor() {
                return KVStatusDataByBatchListener.DESCRIPTOR;
            }

            Proxy(IBinder remote) {
                this.mRemote = remote;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            @Override // io.rong.imlib.KVStatusDataByBatchListener
            public void onDataSync(String roomId) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(KVStatusDataByBatchListener.DESCRIPTOR);
                    parcelObtain.writeString(roomId);
                    this.mRemote.transact(1, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // io.rong.imlib.KVStatusDataByBatchListener
            public void onProgressDataChange(Map data) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(KVStatusDataByBatchListener.DESCRIPTOR);
                    parcelObtain.writeMap(data);
                    this.mRemote.transact(2, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // io.rong.imlib.KVStatusDataByBatchListener
            public void onCompleteDataChange(String roomId) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(KVStatusDataByBatchListener.DESCRIPTOR);
                    parcelObtain.writeString(roomId);
                    this.mRemote.transact(3, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // io.rong.imlib.KVStatusDataByBatchListener
            public void onProgressDataRemove(Map data) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(KVStatusDataByBatchListener.DESCRIPTOR);
                    parcelObtain.writeMap(data);
                    this.mRemote.transact(4, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // io.rong.imlib.KVStatusDataByBatchListener
            public void onCompleteDataRemove(String roomId) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(KVStatusDataByBatchListener.DESCRIPTOR);
                    parcelObtain.writeString(roomId);
                    this.mRemote.transact(5, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // io.rong.imlib.KVStatusDataByBatchListener
            public void onChatRoomKVChanged(String roomId, ChatroomKVChangeInfo[] changeInfos) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(KVStatusDataByBatchListener.DESCRIPTOR);
                    parcelObtain.writeString(roomId);
                    parcelObtain.writeTypedArray(changeInfos, 0);
                    this.mRemote.transact(6, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }
        }
    }
}
