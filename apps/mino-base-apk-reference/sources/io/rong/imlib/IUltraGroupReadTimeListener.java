package io.rong.imlib;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* loaded from: classes2.dex */
public interface IUltraGroupReadTimeListener extends IInterface {
    public static final String DESCRIPTOR = "io.rong.imlib.IUltraGroupReadTimeListener";

    public static class Default implements IUltraGroupReadTimeListener {
        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }

        @Override // io.rong.imlib.IUltraGroupReadTimeListener
        public void onUltraGroupReadTimeReceived(String targetId, String channelId, long time) throws RemoteException {
        }
    }

    void onUltraGroupReadTimeReceived(String targetId, String channelId, long time) throws RemoteException;

    public static abstract class Stub extends Binder implements IUltraGroupReadTimeListener {
        static final int TRANSACTION_onUltraGroupReadTimeReceived = 1;

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        public Stub() {
            attachInterface(this, IUltraGroupReadTimeListener.DESCRIPTOR);
        }

        public static IUltraGroupReadTimeListener asInterface(IBinder obj) {
            if (obj == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = obj.queryLocalInterface(IUltraGroupReadTimeListener.DESCRIPTOR);
            if (iInterfaceQueryLocalInterface != null && (iInterfaceQueryLocalInterface instanceof IUltraGroupReadTimeListener)) {
                return (IUltraGroupReadTimeListener) iInterfaceQueryLocalInterface;
            }
            return new Proxy(obj);
        }

        @Override // android.os.Binder
        public boolean onTransact(int code, Parcel data, Parcel reply, int flags) throws RemoteException {
            if (code >= 1 && code <= 16777215) {
                data.enforceInterface(IUltraGroupReadTimeListener.DESCRIPTOR);
            }
            if (code == 1598968902) {
                reply.writeString(IUltraGroupReadTimeListener.DESCRIPTOR);
                return true;
            }
            if (code == 1) {
                onUltraGroupReadTimeReceived(data.readString(), data.readString(), data.readLong());
                reply.writeNoException();
                return true;
            }
            return super.onTransact(code, data, reply, flags);
        }

        private static class Proxy implements IUltraGroupReadTimeListener {
            private IBinder mRemote;

            public String getInterfaceDescriptor() {
                return IUltraGroupReadTimeListener.DESCRIPTOR;
            }

            Proxy(IBinder remote) {
                this.mRemote = remote;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            @Override // io.rong.imlib.IUltraGroupReadTimeListener
            public void onUltraGroupReadTimeReceived(String targetId, String channelId, long time) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IUltraGroupReadTimeListener.DESCRIPTOR);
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
        }
    }
}
