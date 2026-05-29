package io.rong.imlib;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;
import io.rong.imlib.model.Message;
import io.rong.imlib.model.StreamMessageChunkInfo;

/* loaded from: classes2.dex */
public interface IStreamMessageRequestEventListener extends IInterface {
    public static final String DESCRIPTOR = "io.rong.imlib.IStreamMessageRequestEventListener";

    public static class Default implements IStreamMessageRequestEventListener {
        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }

        @Override // io.rong.imlib.IStreamMessageRequestEventListener
        public void onComplete(String messageUid, int coreErrorCode) throws RemoteException {
        }

        @Override // io.rong.imlib.IStreamMessageRequestEventListener
        public void onData(Message message, StreamMessageChunkInfo info) throws RemoteException {
        }

        @Override // io.rong.imlib.IStreamMessageRequestEventListener
        public void onInit(String messageUid) throws RemoteException {
        }
    }

    void onComplete(String messageUid, int coreErrorCode) throws RemoteException;

    void onData(Message message, StreamMessageChunkInfo info) throws RemoteException;

    void onInit(String messageUid) throws RemoteException;

    public static abstract class Stub extends Binder implements IStreamMessageRequestEventListener {
        static final int TRANSACTION_onComplete = 3;
        static final int TRANSACTION_onData = 2;
        static final int TRANSACTION_onInit = 1;

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        public Stub() {
            attachInterface(this, IStreamMessageRequestEventListener.DESCRIPTOR);
        }

        public static IStreamMessageRequestEventListener asInterface(IBinder obj) {
            if (obj == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = obj.queryLocalInterface(IStreamMessageRequestEventListener.DESCRIPTOR);
            if (iInterfaceQueryLocalInterface != null && (iInterfaceQueryLocalInterface instanceof IStreamMessageRequestEventListener)) {
                return (IStreamMessageRequestEventListener) iInterfaceQueryLocalInterface;
            }
            return new Proxy(obj);
        }

        @Override // android.os.Binder
        public boolean onTransact(int code, Parcel data, Parcel reply, int flags) throws RemoteException {
            if (code >= 1 && code <= 16777215) {
                data.enforceInterface(IStreamMessageRequestEventListener.DESCRIPTOR);
            }
            if (code == 1598968902) {
                reply.writeString(IStreamMessageRequestEventListener.DESCRIPTOR);
                return true;
            }
            if (code == 1) {
                onInit(data.readString());
                reply.writeNoException();
            } else if (code == 2) {
                onData((Message) _Parcel.readTypedObject(data, Message.CREATOR), (StreamMessageChunkInfo) _Parcel.readTypedObject(data, StreamMessageChunkInfo.CREATOR));
                reply.writeNoException();
            } else if (code == 3) {
                onComplete(data.readString(), data.readInt());
                reply.writeNoException();
            } else {
                return super.onTransact(code, data, reply, flags);
            }
            return true;
        }

        private static class Proxy implements IStreamMessageRequestEventListener {
            private IBinder mRemote;

            public String getInterfaceDescriptor() {
                return IStreamMessageRequestEventListener.DESCRIPTOR;
            }

            Proxy(IBinder remote) {
                this.mRemote = remote;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            @Override // io.rong.imlib.IStreamMessageRequestEventListener
            public void onInit(String messageUid) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IStreamMessageRequestEventListener.DESCRIPTOR);
                    parcelObtain.writeString(messageUid);
                    this.mRemote.transact(1, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // io.rong.imlib.IStreamMessageRequestEventListener
            public void onData(Message message, StreamMessageChunkInfo info) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IStreamMessageRequestEventListener.DESCRIPTOR);
                    _Parcel.writeTypedObject(parcelObtain, message, 0);
                    _Parcel.writeTypedObject(parcelObtain, info, 0);
                    this.mRemote.transact(2, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // io.rong.imlib.IStreamMessageRequestEventListener
            public void onComplete(String messageUid, int coreErrorCode) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IStreamMessageRequestEventListener.DESCRIPTOR);
                    parcelObtain.writeString(messageUid);
                    parcelObtain.writeInt(coreErrorCode);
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
        /* JADX INFO: Access modifiers changed from: private */
        public static <T> T readTypedObject(Parcel parcel, Parcelable.Creator<T> c) {
            if (parcel.readInt() != 0) {
                return c.createFromParcel(parcel);
            }
            return null;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static <T extends Parcelable> void writeTypedObject(Parcel parcel, T value, int parcelableFlags) {
            if (value != null) {
                parcel.writeInt(1);
                value.writeToParcel(parcel, parcelableFlags);
            } else {
                parcel.writeInt(0);
            }
        }
    }
}
