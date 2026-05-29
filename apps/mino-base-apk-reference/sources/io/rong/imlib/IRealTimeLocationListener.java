package io.rong.imlib;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* loaded from: classes2.dex */
public interface IRealTimeLocationListener extends IInterface {
    public static final String DESCRIPTOR = "io.rong.imlib.IRealTimeLocationListener";

    public static class Default implements IRealTimeLocationListener {
        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }

        @Override // io.rong.imlib.IRealTimeLocationListener
        public void onError(int coreErrorCode) throws RemoteException {
        }

        @Override // io.rong.imlib.IRealTimeLocationListener
        public void onParticipantsJoin(String userId) throws RemoteException {
        }

        @Override // io.rong.imlib.IRealTimeLocationListener
        public void onParticipantsQuit(String userId) throws RemoteException {
        }

        @Override // io.rong.imlib.IRealTimeLocationListener
        public void onReceiveLocation(double latitude, double longitude, String userId) throws RemoteException {
        }

        @Override // io.rong.imlib.IRealTimeLocationListener
        public void onStatusChange(int status) throws RemoteException {
        }
    }

    void onError(int coreErrorCode) throws RemoteException;

    void onParticipantsJoin(String userId) throws RemoteException;

    void onParticipantsQuit(String userId) throws RemoteException;

    void onReceiveLocation(double latitude, double longitude, String userId) throws RemoteException;

    void onStatusChange(int status) throws RemoteException;

    public static abstract class Stub extends Binder implements IRealTimeLocationListener {
        static final int TRANSACTION_onError = 5;
        static final int TRANSACTION_onParticipantsJoin = 3;
        static final int TRANSACTION_onParticipantsQuit = 4;
        static final int TRANSACTION_onReceiveLocation = 2;
        static final int TRANSACTION_onStatusChange = 1;

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        public Stub() {
            attachInterface(this, IRealTimeLocationListener.DESCRIPTOR);
        }

        public static IRealTimeLocationListener asInterface(IBinder obj) {
            if (obj == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = obj.queryLocalInterface(IRealTimeLocationListener.DESCRIPTOR);
            if (iInterfaceQueryLocalInterface != null && (iInterfaceQueryLocalInterface instanceof IRealTimeLocationListener)) {
                return (IRealTimeLocationListener) iInterfaceQueryLocalInterface;
            }
            return new Proxy(obj);
        }

        @Override // android.os.Binder
        public boolean onTransact(int code, Parcel data, Parcel reply, int flags) throws RemoteException {
            if (code >= 1 && code <= 16777215) {
                data.enforceInterface(IRealTimeLocationListener.DESCRIPTOR);
            }
            if (code == 1598968902) {
                reply.writeString(IRealTimeLocationListener.DESCRIPTOR);
                return true;
            }
            if (code == 1) {
                onStatusChange(data.readInt());
                reply.writeNoException();
            } else if (code == 2) {
                onReceiveLocation(data.readDouble(), data.readDouble(), data.readString());
                reply.writeNoException();
            } else if (code == 3) {
                onParticipantsJoin(data.readString());
                reply.writeNoException();
            } else if (code == 4) {
                onParticipantsQuit(data.readString());
                reply.writeNoException();
            } else if (code == 5) {
                onError(data.readInt());
                reply.writeNoException();
            } else {
                return super.onTransact(code, data, reply, flags);
            }
            return true;
        }

        private static class Proxy implements IRealTimeLocationListener {
            private IBinder mRemote;

            public String getInterfaceDescriptor() {
                return IRealTimeLocationListener.DESCRIPTOR;
            }

            Proxy(IBinder remote) {
                this.mRemote = remote;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            @Override // io.rong.imlib.IRealTimeLocationListener
            public void onStatusChange(int status) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IRealTimeLocationListener.DESCRIPTOR);
                    parcelObtain.writeInt(status);
                    this.mRemote.transact(1, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // io.rong.imlib.IRealTimeLocationListener
            public void onReceiveLocation(double latitude, double longitude, String userId) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IRealTimeLocationListener.DESCRIPTOR);
                    parcelObtain.writeDouble(latitude);
                    parcelObtain.writeDouble(longitude);
                    parcelObtain.writeString(userId);
                    this.mRemote.transact(2, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // io.rong.imlib.IRealTimeLocationListener
            public void onParticipantsJoin(String userId) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IRealTimeLocationListener.DESCRIPTOR);
                    parcelObtain.writeString(userId);
                    this.mRemote.transact(3, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // io.rong.imlib.IRealTimeLocationListener
            public void onParticipantsQuit(String userId) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IRealTimeLocationListener.DESCRIPTOR);
                    parcelObtain.writeString(userId);
                    this.mRemote.transact(4, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // io.rong.imlib.IRealTimeLocationListener
            public void onError(int coreErrorCode) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IRealTimeLocationListener.DESCRIPTOR);
                    parcelObtain.writeInt(coreErrorCode);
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
