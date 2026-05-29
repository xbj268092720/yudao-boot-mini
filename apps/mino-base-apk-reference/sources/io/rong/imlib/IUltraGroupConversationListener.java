package io.rong.imlib;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* loaded from: classes2.dex */
public interface IUltraGroupConversationListener extends IInterface {
    public static final String DESCRIPTOR = "io.rong.imlib.IUltraGroupConversationListener";

    public static class Default implements IUltraGroupConversationListener {
        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }

        @Override // io.rong.imlib.IUltraGroupConversationListener
        public void ultraGroupConversationListDidSync() throws RemoteException {
        }
    }

    void ultraGroupConversationListDidSync() throws RemoteException;

    public static abstract class Stub extends Binder implements IUltraGroupConversationListener {
        static final int TRANSACTION_ultraGroupConversationListDidSync = 1;

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        public Stub() {
            attachInterface(this, IUltraGroupConversationListener.DESCRIPTOR);
        }

        public static IUltraGroupConversationListener asInterface(IBinder obj) {
            if (obj == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = obj.queryLocalInterface(IUltraGroupConversationListener.DESCRIPTOR);
            if (iInterfaceQueryLocalInterface != null && (iInterfaceQueryLocalInterface instanceof IUltraGroupConversationListener)) {
                return (IUltraGroupConversationListener) iInterfaceQueryLocalInterface;
            }
            return new Proxy(obj);
        }

        @Override // android.os.Binder
        public boolean onTransact(int code, Parcel data, Parcel reply, int flags) throws RemoteException {
            if (code >= 1 && code <= 16777215) {
                data.enforceInterface(IUltraGroupConversationListener.DESCRIPTOR);
            }
            if (code == 1598968902) {
                reply.writeString(IUltraGroupConversationListener.DESCRIPTOR);
                return true;
            }
            if (code == 1) {
                ultraGroupConversationListDidSync();
                reply.writeNoException();
                return true;
            }
            return super.onTransact(code, data, reply, flags);
        }

        private static class Proxy implements IUltraGroupConversationListener {
            private IBinder mRemote;

            public String getInterfaceDescriptor() {
                return IUltraGroupConversationListener.DESCRIPTOR;
            }

            Proxy(IBinder remote) {
                this.mRemote = remote;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            @Override // io.rong.imlib.IUltraGroupConversationListener
            public void ultraGroupConversationListDidSync() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IUltraGroupConversationListener.DESCRIPTOR);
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
