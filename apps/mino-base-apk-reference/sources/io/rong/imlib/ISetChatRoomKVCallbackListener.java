package io.rong.imlib;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import java.util.Map;

/* loaded from: classes2.dex */
public interface ISetChatRoomKVCallbackListener extends IInterface {
    public static final String DESCRIPTOR = "io.rong.imlib.ISetChatRoomKVCallbackListener";

    public static class Default implements ISetChatRoomKVCallbackListener {
        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }

        @Override // io.rong.imlib.ISetChatRoomKVCallbackListener
        public void onError(int coreErrorCode, Map data) throws RemoteException {
        }

        @Override // io.rong.imlib.ISetChatRoomKVCallbackListener
        public void onSuccess() throws RemoteException {
        }
    }

    void onError(int coreErrorCode, Map data) throws RemoteException;

    void onSuccess() throws RemoteException;

    public static abstract class Stub extends Binder implements ISetChatRoomKVCallbackListener {
        static final int TRANSACTION_onError = 2;
        static final int TRANSACTION_onSuccess = 1;

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        public Stub() {
            attachInterface(this, ISetChatRoomKVCallbackListener.DESCRIPTOR);
        }

        public static ISetChatRoomKVCallbackListener asInterface(IBinder obj) {
            if (obj == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = obj.queryLocalInterface(ISetChatRoomKVCallbackListener.DESCRIPTOR);
            if (iInterfaceQueryLocalInterface != null && (iInterfaceQueryLocalInterface instanceof ISetChatRoomKVCallbackListener)) {
                return (ISetChatRoomKVCallbackListener) iInterfaceQueryLocalInterface;
            }
            return new Proxy(obj);
        }

        @Override // android.os.Binder
        public boolean onTransact(int code, Parcel data, Parcel reply, int flags) throws RemoteException {
            if (code >= 1 && code <= 16777215) {
                data.enforceInterface(ISetChatRoomKVCallbackListener.DESCRIPTOR);
            }
            if (code == 1598968902) {
                reply.writeString(ISetChatRoomKVCallbackListener.DESCRIPTOR);
                return true;
            }
            if (code == 1) {
                onSuccess();
                reply.writeNoException();
            } else if (code == 2) {
                onError(data.readInt(), data.readHashMap(getClass().getClassLoader()));
                reply.writeNoException();
            } else {
                return super.onTransact(code, data, reply, flags);
            }
            return true;
        }

        private static class Proxy implements ISetChatRoomKVCallbackListener {
            private IBinder mRemote;

            public String getInterfaceDescriptor() {
                return ISetChatRoomKVCallbackListener.DESCRIPTOR;
            }

            Proxy(IBinder remote) {
                this.mRemote = remote;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            @Override // io.rong.imlib.ISetChatRoomKVCallbackListener
            public void onSuccess() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(ISetChatRoomKVCallbackListener.DESCRIPTOR);
                    this.mRemote.transact(1, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // io.rong.imlib.ISetChatRoomKVCallbackListener
            public void onError(int coreErrorCode, Map data) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(ISetChatRoomKVCallbackListener.DESCRIPTOR);
                    parcelObtain.writeInt(coreErrorCode);
                    parcelObtain.writeMap(data);
                    this.mRemote.transact(2, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }
        }
    }
}
