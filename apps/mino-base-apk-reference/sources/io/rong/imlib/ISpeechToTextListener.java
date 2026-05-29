package io.rong.imlib;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;
import io.rong.imlib.model.SpeechToTextInfo;

/* loaded from: classes2.dex */
public interface ISpeechToTextListener extends IInterface {
    public static final String DESCRIPTOR = "io.rong.imlib.ISpeechToTextListener";

    public static class Default implements ISpeechToTextListener {
        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }

        @Override // io.rong.imlib.ISpeechToTextListener
        public void onSpeechToTextComplete(SpeechToTextInfo info, String messageUId, int errorCode) throws RemoteException {
        }
    }

    void onSpeechToTextComplete(SpeechToTextInfo info, String messageUId, int errorCode) throws RemoteException;

    public static abstract class Stub extends Binder implements ISpeechToTextListener {
        static final int TRANSACTION_onSpeechToTextComplete = 1;

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        public Stub() {
            attachInterface(this, ISpeechToTextListener.DESCRIPTOR);
        }

        public static ISpeechToTextListener asInterface(IBinder obj) {
            if (obj == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = obj.queryLocalInterface(ISpeechToTextListener.DESCRIPTOR);
            if (iInterfaceQueryLocalInterface != null && (iInterfaceQueryLocalInterface instanceof ISpeechToTextListener)) {
                return (ISpeechToTextListener) iInterfaceQueryLocalInterface;
            }
            return new Proxy(obj);
        }

        @Override // android.os.Binder
        public boolean onTransact(int code, Parcel data, Parcel reply, int flags) throws RemoteException {
            if (code >= 1 && code <= 16777215) {
                data.enforceInterface(ISpeechToTextListener.DESCRIPTOR);
            }
            if (code == 1598968902) {
                reply.writeString(ISpeechToTextListener.DESCRIPTOR);
                return true;
            }
            if (code == 1) {
                onSpeechToTextComplete((SpeechToTextInfo) _Parcel.readTypedObject(data, SpeechToTextInfo.CREATOR), data.readString(), data.readInt());
                reply.writeNoException();
                return true;
            }
            return super.onTransact(code, data, reply, flags);
        }

        private static class Proxy implements ISpeechToTextListener {
            private IBinder mRemote;

            public String getInterfaceDescriptor() {
                return ISpeechToTextListener.DESCRIPTOR;
            }

            Proxy(IBinder remote) {
                this.mRemote = remote;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            @Override // io.rong.imlib.ISpeechToTextListener
            public void onSpeechToTextComplete(SpeechToTextInfo info, String messageUId, int errorCode) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(ISpeechToTextListener.DESCRIPTOR);
                    _Parcel.writeTypedObject(parcelObtain, info, 0);
                    parcelObtain.writeString(messageUId);
                    parcelObtain.writeInt(errorCode);
                    this.mRemote.transact(1, parcelObtain, parcelObtain2, 0);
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
