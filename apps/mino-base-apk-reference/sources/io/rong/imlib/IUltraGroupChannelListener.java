package io.rong.imlib;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;
import io.rong.imlib.model.UltraGroupChannelChangeTypeInfo;
import io.rong.imlib.model.UltraGroupChannelDisbandedInfo;
import io.rong.imlib.model.UltraGroupChannelUserKickedInfo;
import java.util.List;

/* loaded from: classes2.dex */
public interface IUltraGroupChannelListener extends IInterface {
    public static final String DESCRIPTOR = "io.rong.imlib.IUltraGroupChannelListener";

    public static class Default implements IUltraGroupChannelListener {
        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }

        @Override // io.rong.imlib.IUltraGroupChannelListener
        public void ultraGroupChannelDidDisbanded(List<UltraGroupChannelDisbandedInfo> infoList) throws RemoteException {
        }

        @Override // io.rong.imlib.IUltraGroupChannelListener
        public void ultraGroupChannelTypeDidChanged(List<UltraGroupChannelChangeTypeInfo> infoList) throws RemoteException {
        }

        @Override // io.rong.imlib.IUltraGroupChannelListener
        public void ultraGroupChannelUserDidKicked(List<UltraGroupChannelUserKickedInfo> infoList) throws RemoteException {
        }
    }

    void ultraGroupChannelDidDisbanded(List<UltraGroupChannelDisbandedInfo> infoList) throws RemoteException;

    void ultraGroupChannelTypeDidChanged(List<UltraGroupChannelChangeTypeInfo> infoList) throws RemoteException;

    void ultraGroupChannelUserDidKicked(List<UltraGroupChannelUserKickedInfo> infoList) throws RemoteException;

    public static abstract class Stub extends Binder implements IUltraGroupChannelListener {
        static final int TRANSACTION_ultraGroupChannelDidDisbanded = 3;
        static final int TRANSACTION_ultraGroupChannelTypeDidChanged = 1;
        static final int TRANSACTION_ultraGroupChannelUserDidKicked = 2;

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        public Stub() {
            attachInterface(this, IUltraGroupChannelListener.DESCRIPTOR);
        }

        public static IUltraGroupChannelListener asInterface(IBinder obj) {
            if (obj == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = obj.queryLocalInterface(IUltraGroupChannelListener.DESCRIPTOR);
            if (iInterfaceQueryLocalInterface != null && (iInterfaceQueryLocalInterface instanceof IUltraGroupChannelListener)) {
                return (IUltraGroupChannelListener) iInterfaceQueryLocalInterface;
            }
            return new Proxy(obj);
        }

        @Override // android.os.Binder
        public boolean onTransact(int code, Parcel data, Parcel reply, int flags) throws RemoteException {
            if (code >= 1 && code <= 16777215) {
                data.enforceInterface(IUltraGroupChannelListener.DESCRIPTOR);
            }
            if (code == 1598968902) {
                reply.writeString(IUltraGroupChannelListener.DESCRIPTOR);
                return true;
            }
            if (code == 1) {
                ultraGroupChannelTypeDidChanged(data.createTypedArrayList(UltraGroupChannelChangeTypeInfo.CREATOR));
                reply.writeNoException();
            } else if (code == 2) {
                ultraGroupChannelUserDidKicked(data.createTypedArrayList(UltraGroupChannelUserKickedInfo.CREATOR));
                reply.writeNoException();
            } else if (code == 3) {
                ultraGroupChannelDidDisbanded(data.createTypedArrayList(UltraGroupChannelDisbandedInfo.CREATOR));
                reply.writeNoException();
            } else {
                return super.onTransact(code, data, reply, flags);
            }
            return true;
        }

        private static class Proxy implements IUltraGroupChannelListener {
            private IBinder mRemote;

            public String getInterfaceDescriptor() {
                return IUltraGroupChannelListener.DESCRIPTOR;
            }

            Proxy(IBinder remote) {
                this.mRemote = remote;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            @Override // io.rong.imlib.IUltraGroupChannelListener
            public void ultraGroupChannelTypeDidChanged(List<UltraGroupChannelChangeTypeInfo> infoList) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IUltraGroupChannelListener.DESCRIPTOR);
                    _Parcel.writeTypedList(parcelObtain, infoList, 0);
                    this.mRemote.transact(1, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // io.rong.imlib.IUltraGroupChannelListener
            public void ultraGroupChannelUserDidKicked(List<UltraGroupChannelUserKickedInfo> infoList) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IUltraGroupChannelListener.DESCRIPTOR);
                    _Parcel.writeTypedList(parcelObtain, infoList, 0);
                    this.mRemote.transact(2, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // io.rong.imlib.IUltraGroupChannelListener
            public void ultraGroupChannelDidDisbanded(List<UltraGroupChannelDisbandedInfo> infoList) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IUltraGroupChannelListener.DESCRIPTOR);
                    _Parcel.writeTypedList(parcelObtain, infoList, 0);
                    this.mRemote.transact(3, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }
        }
    }

    public static class _Parcel {
        private static <T> T readTypedObject(Parcel parcel, Parcelable.Creator<T> c) {
            if (parcel.readInt() != 0) {
                return c.createFromParcel(parcel);
            }
            return null;
        }

        private static <T extends Parcelable> void writeTypedObject(Parcel parcel, T value, int parcelableFlags) {
            if (value != null) {
                parcel.writeInt(1);
                value.writeToParcel(parcel, parcelableFlags);
            } else {
                parcel.writeInt(0);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static <T extends Parcelable> void writeTypedList(Parcel parcel, List<T> value, int parcelableFlags) {
            if (value == null) {
                parcel.writeInt(-1);
                return;
            }
            int size = value.size();
            parcel.writeInt(size);
            for (int i = 0; i < size; i++) {
                writeTypedObject(parcel, value.get(i), parcelableFlags);
            }
        }
    }
}
