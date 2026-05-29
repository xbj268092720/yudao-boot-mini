package io.rong.imlib;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* loaded from: classes2.dex */
public interface IGetNotificationQuietHoursCallback extends IInterface {
    public static final String DESCRIPTOR = "io.rong.imlib.IGetNotificationQuietHoursCallback";

    public static class Default implements IGetNotificationQuietHoursCallback {
        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }

        @Override // io.rong.imlib.IGetNotificationQuietHoursCallback
        public void onError(int errorcode) throws RemoteException {
        }

        @Override // io.rong.imlib.IGetNotificationQuietHoursCallback
        public void onSuccess(String startTime, int minutes, String timeZone, int level) throws RemoteException {
        }
    }

    void onError(int errorcode) throws RemoteException;

    void onSuccess(String startTime, int minutes, String timeZone, int level) throws RemoteException;

    public static abstract class Stub extends Binder implements IGetNotificationQuietHoursCallback {
        static final int TRANSACTION_onError = 2;
        static final int TRANSACTION_onSuccess = 1;

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        public Stub() {
            attachInterface(this, IGetNotificationQuietHoursCallback.DESCRIPTOR);
        }

        public static IGetNotificationQuietHoursCallback asInterface(IBinder obj) {
            if (obj == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = obj.queryLocalInterface(IGetNotificationQuietHoursCallback.DESCRIPTOR);
            if (iInterfaceQueryLocalInterface != null && (iInterfaceQueryLocalInterface instanceof IGetNotificationQuietHoursCallback)) {
                return (IGetNotificationQuietHoursCallback) iInterfaceQueryLocalInterface;
            }
            return new Proxy(obj);
        }

        @Override // android.os.Binder
        public boolean onTransact(int code, Parcel data, Parcel reply, int flags) throws RemoteException {
            if (code >= 1 && code <= 16777215) {
                data.enforceInterface(IGetNotificationQuietHoursCallback.DESCRIPTOR);
            }
            if (code == 1598968902) {
                reply.writeString(IGetNotificationQuietHoursCallback.DESCRIPTOR);
                return true;
            }
            if (code == 1) {
                onSuccess(data.readString(), data.readInt(), data.readString(), data.readInt());
                reply.writeNoException();
            } else if (code == 2) {
                onError(data.readInt());
                reply.writeNoException();
            } else {
                return super.onTransact(code, data, reply, flags);
            }
            return true;
        }

        private static class Proxy implements IGetNotificationQuietHoursCallback {
            private IBinder mRemote;

            public String getInterfaceDescriptor() {
                return IGetNotificationQuietHoursCallback.DESCRIPTOR;
            }

            Proxy(IBinder remote) {
                this.mRemote = remote;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            @Override // io.rong.imlib.IGetNotificationQuietHoursCallback
            public void onSuccess(String startTime, int minutes, String timeZone, int level) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IGetNotificationQuietHoursCallback.DESCRIPTOR);
                    parcelObtain.writeString(startTime);
                    parcelObtain.writeInt(minutes);
                    parcelObtain.writeString(timeZone);
                    parcelObtain.writeInt(level);
                    this.mRemote.transact(1, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // io.rong.imlib.IGetNotificationQuietHoursCallback
            public void onError(int errorcode) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IGetNotificationQuietHoursCallback.DESCRIPTOR);
                    parcelObtain.writeInt(errorcode);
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
