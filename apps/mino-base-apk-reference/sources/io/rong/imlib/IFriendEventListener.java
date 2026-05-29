package io.rong.imlib;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import java.util.List;
import java.util.Map;

/* loaded from: classes2.dex */
public interface IFriendEventListener extends IInterface {
    public static final String DESCRIPTOR = "io.rong.imlib.IFriendEventListener";

    public static class Default implements IFriendEventListener {
        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }

        @Override // io.rong.imlib.IFriendEventListener
        public void onFriendAdd(int directionType, String userId, String name, String portrait, long operationTime) throws RemoteException {
        }

        @Override // io.rong.imlib.IFriendEventListener
        public void onFriendApplicationStatusChanged(String userId, int applicationType, int status, int directionType, long operationTime, String extra) throws RemoteException {
        }

        @Override // io.rong.imlib.IFriendEventListener
        public void onFriendCleared(long operationTime) throws RemoteException {
        }

        @Override // io.rong.imlib.IFriendEventListener
        public void onFriendDelete(int directionType, List<String> userIds, long operationTime) throws RemoteException {
        }

        @Override // io.rong.imlib.IFriendEventListener
        public void onFriendInfoChangedSync(String userId, String remark, Map extProfile, long time) throws RemoteException {
        }
    }

    void onFriendAdd(int directionType, String userId, String name, String portrait, long operationTime) throws RemoteException;

    void onFriendApplicationStatusChanged(String userId, int applicationType, int status, int directionType, long operationTime, String extra) throws RemoteException;

    void onFriendCleared(long operationTime) throws RemoteException;

    void onFriendDelete(int directionType, List<String> userIds, long operationTime) throws RemoteException;

    void onFriendInfoChangedSync(String userId, String remark, Map extProfile, long time) throws RemoteException;

    public static abstract class Stub extends Binder implements IFriendEventListener {
        static final int TRANSACTION_onFriendAdd = 1;
        static final int TRANSACTION_onFriendApplicationStatusChanged = 3;
        static final int TRANSACTION_onFriendCleared = 4;
        static final int TRANSACTION_onFriendDelete = 2;
        static final int TRANSACTION_onFriendInfoChangedSync = 5;

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        public Stub() {
            attachInterface(this, IFriendEventListener.DESCRIPTOR);
        }

        public static IFriendEventListener asInterface(IBinder obj) {
            if (obj == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = obj.queryLocalInterface(IFriendEventListener.DESCRIPTOR);
            if (iInterfaceQueryLocalInterface != null && (iInterfaceQueryLocalInterface instanceof IFriendEventListener)) {
                return (IFriendEventListener) iInterfaceQueryLocalInterface;
            }
            return new Proxy(obj);
        }

        @Override // android.os.Binder
        public boolean onTransact(int code, Parcel data, Parcel reply, int flags) throws RemoteException {
            if (code >= 1 && code <= 16777215) {
                data.enforceInterface(IFriendEventListener.DESCRIPTOR);
            }
            if (code == 1598968902) {
                reply.writeString(IFriendEventListener.DESCRIPTOR);
                return true;
            }
            if (code == 1) {
                onFriendAdd(data.readInt(), data.readString(), data.readString(), data.readString(), data.readLong());
                reply.writeNoException();
            } else if (code == 2) {
                onFriendDelete(data.readInt(), data.createStringArrayList(), data.readLong());
                reply.writeNoException();
            } else if (code == 3) {
                onFriendApplicationStatusChanged(data.readString(), data.readInt(), data.readInt(), data.readInt(), data.readLong(), data.readString());
                reply.writeNoException();
            } else if (code == 4) {
                onFriendCleared(data.readLong());
                reply.writeNoException();
            } else if (code == 5) {
                onFriendInfoChangedSync(data.readString(), data.readString(), data.readHashMap(getClass().getClassLoader()), data.readLong());
                reply.writeNoException();
            } else {
                return super.onTransact(code, data, reply, flags);
            }
            return true;
        }

        private static class Proxy implements IFriendEventListener {
            private IBinder mRemote;

            public String getInterfaceDescriptor() {
                return IFriendEventListener.DESCRIPTOR;
            }

            Proxy(IBinder remote) {
                this.mRemote = remote;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            @Override // io.rong.imlib.IFriendEventListener
            public void onFriendAdd(int directionType, String userId, String name, String portrait, long operationTime) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IFriendEventListener.DESCRIPTOR);
                    parcelObtain.writeInt(directionType);
                    parcelObtain.writeString(userId);
                    parcelObtain.writeString(name);
                    parcelObtain.writeString(portrait);
                    parcelObtain.writeLong(operationTime);
                    this.mRemote.transact(1, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // io.rong.imlib.IFriendEventListener
            public void onFriendDelete(int directionType, List<String> userIds, long operationTime) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IFriendEventListener.DESCRIPTOR);
                    parcelObtain.writeInt(directionType);
                    parcelObtain.writeStringList(userIds);
                    parcelObtain.writeLong(operationTime);
                    this.mRemote.transact(2, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // io.rong.imlib.IFriendEventListener
            public void onFriendApplicationStatusChanged(String userId, int applicationType, int status, int directionType, long operationTime, String extra) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IFriendEventListener.DESCRIPTOR);
                    parcelObtain.writeString(userId);
                    parcelObtain.writeInt(applicationType);
                    parcelObtain.writeInt(status);
                    parcelObtain.writeInt(directionType);
                    parcelObtain.writeLong(operationTime);
                    parcelObtain.writeString(extra);
                    this.mRemote.transact(3, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // io.rong.imlib.IFriendEventListener
            public void onFriendCleared(long operationTime) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IFriendEventListener.DESCRIPTOR);
                    parcelObtain.writeLong(operationTime);
                    this.mRemote.transact(4, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // io.rong.imlib.IFriendEventListener
            public void onFriendInfoChangedSync(String userId, String remark, Map extProfile, long time) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IFriendEventListener.DESCRIPTOR);
                    parcelObtain.writeString(userId);
                    parcelObtain.writeString(remark);
                    parcelObtain.writeMap(extProfile);
                    parcelObtain.writeLong(time);
                    this.mRemote.transact(5, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }
        }
    }
}
