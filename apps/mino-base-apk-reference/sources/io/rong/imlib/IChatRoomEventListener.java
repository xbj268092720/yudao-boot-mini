package io.rong.imlib;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* loaded from: classes2.dex */
public interface IChatRoomEventListener extends IInterface {
    public static final String DESCRIPTOR = "io.rong.imlib.IChatRoomEventListener";

    public static class Default implements IChatRoomEventListener {
        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }

        @Override // io.rong.imlib.IChatRoomEventListener
        public void onDestroyed(String roomId, int type) throws RemoteException {
        }
    }

    void onDestroyed(String roomId, int type) throws RemoteException;

    public static abstract class Stub extends Binder implements IChatRoomEventListener {
        static final int TRANSACTION_onDestroyed = 1;

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        public Stub() {
            attachInterface(this, IChatRoomEventListener.DESCRIPTOR);
        }

        public static IChatRoomEventListener asInterface(IBinder obj) {
            if (obj == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = obj.queryLocalInterface(IChatRoomEventListener.DESCRIPTOR);
            if (iInterfaceQueryLocalInterface != null && (iInterfaceQueryLocalInterface instanceof IChatRoomEventListener)) {
                return (IChatRoomEventListener) iInterfaceQueryLocalInterface;
            }
            return new Proxy(obj);
        }

        @Override // android.os.Binder
        public boolean onTransact(int code, Parcel data, Parcel reply, int flags) throws RemoteException {
            if (code >= 1 && code <= 16777215) {
                data.enforceInterface(IChatRoomEventListener.DESCRIPTOR);
            }
            if (code == 1598968902) {
                reply.writeString(IChatRoomEventListener.DESCRIPTOR);
                return true;
            }
            if (code == 1) {
                onDestroyed(data.readString(), data.readInt());
                reply.writeNoException();
                return true;
            }
            return super.onTransact(code, data, reply, flags);
        }

        private static class Proxy implements IChatRoomEventListener {
            private IBinder mRemote;

            public String getInterfaceDescriptor() {
                return IChatRoomEventListener.DESCRIPTOR;
            }

            Proxy(IBinder remote) {
                this.mRemote = remote;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            @Override // io.rong.imlib.IChatRoomEventListener
            public void onDestroyed(String roomId, int type) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IChatRoomEventListener.DESCRIPTOR);
                    parcelObtain.writeString(roomId);
                    parcelObtain.writeInt(type);
                    this.mRemote.transact(1, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }
        }
    }
}
