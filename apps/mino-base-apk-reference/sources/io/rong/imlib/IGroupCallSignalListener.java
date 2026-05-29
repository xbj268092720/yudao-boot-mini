package io.rong.imlib;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import java.util.Map;

/* loaded from: classes2.dex */
public interface IGroupCallSignalListener extends IInterface {
    public static final String DESCRIPTOR = "io.rong.imlib.IGroupCallSignalListener";

    public static class Default implements IGroupCallSignalListener {
        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }

        @Override // io.rong.imlib.IGroupCallSignalListener
        public void onCallSignalReceived(Map map) throws RemoteException {
        }
    }

    void onCallSignalReceived(Map map) throws RemoteException;

    public static abstract class Stub extends Binder implements IGroupCallSignalListener {
        static final int TRANSACTION_onCallSignalReceived = 1;

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        public Stub() {
            attachInterface(this, IGroupCallSignalListener.DESCRIPTOR);
        }

        public static IGroupCallSignalListener asInterface(IBinder obj) {
            if (obj == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = obj.queryLocalInterface(IGroupCallSignalListener.DESCRIPTOR);
            if (iInterfaceQueryLocalInterface != null && (iInterfaceQueryLocalInterface instanceof IGroupCallSignalListener)) {
                return (IGroupCallSignalListener) iInterfaceQueryLocalInterface;
            }
            return new Proxy(obj);
        }

        @Override // android.os.Binder
        public boolean onTransact(int code, Parcel data, Parcel reply, int flags) throws RemoteException {
            if (code >= 1 && code <= 16777215) {
                data.enforceInterface(IGroupCallSignalListener.DESCRIPTOR);
            }
            if (code == 1598968902) {
                reply.writeString(IGroupCallSignalListener.DESCRIPTOR);
                return true;
            }
            if (code == 1) {
                onCallSignalReceived(data.readHashMap(getClass().getClassLoader()));
                reply.writeNoException();
                return true;
            }
            return super.onTransact(code, data, reply, flags);
        }

        private static class Proxy implements IGroupCallSignalListener {
            private IBinder mRemote;

            public String getInterfaceDescriptor() {
                return IGroupCallSignalListener.DESCRIPTOR;
            }

            Proxy(IBinder remote) {
                this.mRemote = remote;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            @Override // io.rong.imlib.IGroupCallSignalListener
            public void onCallSignalReceived(Map map) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IGroupCallSignalListener.DESCRIPTOR);
                    parcelObtain.writeMap(map);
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
