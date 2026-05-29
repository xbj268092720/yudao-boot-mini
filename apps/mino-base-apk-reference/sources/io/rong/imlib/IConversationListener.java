package io.rong.imlib;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* loaded from: classes2.dex */
public interface IConversationListener extends IInterface {
    public static final String DESCRIPTOR = "io.rong.imlib.IConversationListener";

    public static class Default implements IConversationListener {
        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }

        @Override // io.rong.imlib.IConversationListener
        public void onConversationPulled(int code) throws RemoteException {
        }

        @Override // io.rong.imlib.IConversationListener
        public void onConversationSync() throws RemoteException {
        }
    }

    void onConversationPulled(int code) throws RemoteException;

    void onConversationSync() throws RemoteException;

    public static abstract class Stub extends Binder implements IConversationListener {
        static final int TRANSACTION_onConversationPulled = 2;
        static final int TRANSACTION_onConversationSync = 1;

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        public Stub() {
            attachInterface(this, IConversationListener.DESCRIPTOR);
        }

        public static IConversationListener asInterface(IBinder obj) {
            if (obj == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = obj.queryLocalInterface(IConversationListener.DESCRIPTOR);
            if (iInterfaceQueryLocalInterface != null && (iInterfaceQueryLocalInterface instanceof IConversationListener)) {
                return (IConversationListener) iInterfaceQueryLocalInterface;
            }
            return new Proxy(obj);
        }

        @Override // android.os.Binder
        public boolean onTransact(int code, Parcel data, Parcel reply, int flags) throws RemoteException {
            if (code >= 1 && code <= 16777215) {
                data.enforceInterface(IConversationListener.DESCRIPTOR);
            }
            if (code == 1598968902) {
                reply.writeString(IConversationListener.DESCRIPTOR);
                return true;
            }
            if (code == 1) {
                onConversationSync();
                reply.writeNoException();
            } else if (code == 2) {
                onConversationPulled(data.readInt());
                reply.writeNoException();
            } else {
                return super.onTransact(code, data, reply, flags);
            }
            return true;
        }

        private static class Proxy implements IConversationListener {
            private IBinder mRemote;

            public String getInterfaceDescriptor() {
                return IConversationListener.DESCRIPTOR;
            }

            Proxy(IBinder remote) {
                this.mRemote = remote;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            @Override // io.rong.imlib.IConversationListener
            public void onConversationSync() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IConversationListener.DESCRIPTOR);
                    this.mRemote.transact(1, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // io.rong.imlib.IConversationListener
            public void onConversationPulled(int code) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IConversationListener.DESCRIPTOR);
                    parcelObtain.writeInt(code);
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
