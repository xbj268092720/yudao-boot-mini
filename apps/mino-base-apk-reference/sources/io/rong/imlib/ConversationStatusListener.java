package io.rong.imlib;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import io.rong.imlib.model.ConversationStatus;

/* loaded from: classes2.dex */
public interface ConversationStatusListener extends IInterface {
    public static final String DESCRIPTOR = "io.rong.imlib.ConversationStatusListener";

    public static class Default implements ConversationStatusListener {
        @Override // io.rong.imlib.ConversationStatusListener
        public void OnStatusSyncDone(int code) throws RemoteException {
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }

        @Override // io.rong.imlib.ConversationStatusListener
        public void onConversationReadTimeChanged(int conversationType, String targetId, String channelId, long readTime) throws RemoteException {
        }

        @Override // io.rong.imlib.ConversationStatusListener
        public void onConversationTagChanged() throws RemoteException {
        }

        @Override // io.rong.imlib.ConversationStatusListener
        public void onStatusChanged(ConversationStatus[] conversationStatus) throws RemoteException {
        }
    }

    void OnStatusSyncDone(int code) throws RemoteException;

    void onConversationReadTimeChanged(int conversationType, String targetId, String channelId, long readTime) throws RemoteException;

    void onConversationTagChanged() throws RemoteException;

    void onStatusChanged(ConversationStatus[] conversationStatus) throws RemoteException;

    public static abstract class Stub extends Binder implements ConversationStatusListener {
        static final int TRANSACTION_OnStatusSyncDone = 4;
        static final int TRANSACTION_onConversationReadTimeChanged = 3;
        static final int TRANSACTION_onConversationTagChanged = 2;
        static final int TRANSACTION_onStatusChanged = 1;

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        public Stub() {
            attachInterface(this, ConversationStatusListener.DESCRIPTOR);
        }

        public static ConversationStatusListener asInterface(IBinder obj) {
            if (obj == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = obj.queryLocalInterface(ConversationStatusListener.DESCRIPTOR);
            if (iInterfaceQueryLocalInterface != null && (iInterfaceQueryLocalInterface instanceof ConversationStatusListener)) {
                return (ConversationStatusListener) iInterfaceQueryLocalInterface;
            }
            return new Proxy(obj);
        }

        @Override // android.os.Binder
        public boolean onTransact(int code, Parcel data, Parcel reply, int flags) throws RemoteException {
            if (code >= 1 && code <= 16777215) {
                data.enforceInterface(ConversationStatusListener.DESCRIPTOR);
            }
            if (code == 1598968902) {
                reply.writeString(ConversationStatusListener.DESCRIPTOR);
                return true;
            }
            if (code == 1) {
                onStatusChanged((ConversationStatus[]) data.createTypedArray(ConversationStatus.CREATOR));
                reply.writeNoException();
            } else if (code == 2) {
                onConversationTagChanged();
                reply.writeNoException();
            } else if (code == 3) {
                onConversationReadTimeChanged(data.readInt(), data.readString(), data.readString(), data.readLong());
                reply.writeNoException();
            } else if (code == 4) {
                OnStatusSyncDone(data.readInt());
                reply.writeNoException();
            } else {
                return super.onTransact(code, data, reply, flags);
            }
            return true;
        }

        private static class Proxy implements ConversationStatusListener {
            private IBinder mRemote;

            public String getInterfaceDescriptor() {
                return ConversationStatusListener.DESCRIPTOR;
            }

            Proxy(IBinder remote) {
                this.mRemote = remote;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            @Override // io.rong.imlib.ConversationStatusListener
            public void onStatusChanged(ConversationStatus[] conversationStatus) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(ConversationStatusListener.DESCRIPTOR);
                    parcelObtain.writeTypedArray(conversationStatus, 0);
                    this.mRemote.transact(1, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // io.rong.imlib.ConversationStatusListener
            public void onConversationTagChanged() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(ConversationStatusListener.DESCRIPTOR);
                    this.mRemote.transact(2, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // io.rong.imlib.ConversationStatusListener
            public void onConversationReadTimeChanged(int conversationType, String targetId, String channelId, long readTime) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(ConversationStatusListener.DESCRIPTOR);
                    parcelObtain.writeInt(conversationType);
                    parcelObtain.writeString(targetId);
                    parcelObtain.writeString(channelId);
                    parcelObtain.writeLong(readTime);
                    this.mRemote.transact(3, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // io.rong.imlib.ConversationStatusListener
            public void OnStatusSyncDone(int code) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(ConversationStatusListener.DESCRIPTOR);
                    parcelObtain.writeInt(code);
                    this.mRemote.transact(4, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }
        }
    }
}
