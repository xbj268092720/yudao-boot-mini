package io.rong.imlib;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* loaded from: classes2.dex */
public interface IRTCRoomEventListener extends IInterface {
    public static final String DESCRIPTOR = "io.rong.imlib.IRTCRoomEventListener";

    public static class Default implements IRTCRoomEventListener {
        @Override // io.rong.imlib.IRTCRoomEventListener
        public void OnEventReceived(byte[] pbBuffer) throws RemoteException {
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }
    }

    void OnEventReceived(byte[] pbBuffer) throws RemoteException;

    public static abstract class Stub extends Binder implements IRTCRoomEventListener {
        static final int TRANSACTION_OnEventReceived = 1;

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        public Stub() {
            attachInterface(this, IRTCRoomEventListener.DESCRIPTOR);
        }

        public static IRTCRoomEventListener asInterface(IBinder obj) {
            if (obj == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = obj.queryLocalInterface(IRTCRoomEventListener.DESCRIPTOR);
            if (iInterfaceQueryLocalInterface != null && (iInterfaceQueryLocalInterface instanceof IRTCRoomEventListener)) {
                return (IRTCRoomEventListener) iInterfaceQueryLocalInterface;
            }
            return new Proxy(obj);
        }

        @Override // android.os.Binder
        public boolean onTransact(int code, Parcel data, Parcel reply, int flags) throws RemoteException {
            if (code >= 1 && code <= 16777215) {
                data.enforceInterface(IRTCRoomEventListener.DESCRIPTOR);
            }
            if (code == 1598968902) {
                reply.writeString(IRTCRoomEventListener.DESCRIPTOR);
                return true;
            }
            if (code == 1) {
                OnEventReceived(data.createByteArray());
                reply.writeNoException();
                return true;
            }
            return super.onTransact(code, data, reply, flags);
        }

        private static class Proxy implements IRTCRoomEventListener {
            private IBinder mRemote;

            public String getInterfaceDescriptor() {
                return IRTCRoomEventListener.DESCRIPTOR;
            }

            Proxy(IBinder remote) {
                this.mRemote = remote;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            @Override // io.rong.imlib.IRTCRoomEventListener
            public void OnEventReceived(byte[] pbBuffer) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IRTCRoomEventListener.DESCRIPTOR);
                    parcelObtain.writeByteArray(pbBuffer);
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
