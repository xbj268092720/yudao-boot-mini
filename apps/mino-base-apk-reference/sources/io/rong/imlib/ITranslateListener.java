package io.rong.imlib;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;
import io.rong.imlib.model.TranslateItem;
import java.util.List;

/* loaded from: classes2.dex */
public interface ITranslateListener extends IInterface {
    public static final String DESCRIPTOR = "io.rong.imlib.ITranslateListener";

    public static class Default implements ITranslateListener {
        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }

        @Override // io.rong.imlib.ITranslateListener
        public void onAutoTranslateStateDidChange(boolean enabled) throws RemoteException {
        }

        @Override // io.rong.imlib.ITranslateListener
        public void onTranslationDidFinished(List<TranslateItem> items) throws RemoteException {
        }

        @Override // io.rong.imlib.ITranslateListener
        public void onTranslationLanguageDidChange(String language) throws RemoteException {
        }
    }

    void onAutoTranslateStateDidChange(boolean enabled) throws RemoteException;

    void onTranslationDidFinished(List<TranslateItem> items) throws RemoteException;

    void onTranslationLanguageDidChange(String language) throws RemoteException;

    public static abstract class Stub extends Binder implements ITranslateListener {
        static final int TRANSACTION_onAutoTranslateStateDidChange = 3;
        static final int TRANSACTION_onTranslationDidFinished = 1;
        static final int TRANSACTION_onTranslationLanguageDidChange = 2;

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        public Stub() {
            attachInterface(this, ITranslateListener.DESCRIPTOR);
        }

        public static ITranslateListener asInterface(IBinder obj) {
            if (obj == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = obj.queryLocalInterface(ITranslateListener.DESCRIPTOR);
            if (iInterfaceQueryLocalInterface != null && (iInterfaceQueryLocalInterface instanceof ITranslateListener)) {
                return (ITranslateListener) iInterfaceQueryLocalInterface;
            }
            return new Proxy(obj);
        }

        @Override // android.os.Binder
        public boolean onTransact(int code, Parcel data, Parcel reply, int flags) throws RemoteException {
            if (code >= 1 && code <= 16777215) {
                data.enforceInterface(ITranslateListener.DESCRIPTOR);
            }
            if (code == 1598968902) {
                reply.writeString(ITranslateListener.DESCRIPTOR);
                return true;
            }
            if (code == 1) {
                onTranslationDidFinished(data.createTypedArrayList(TranslateItem.CREATOR));
                reply.writeNoException();
            } else if (code == 2) {
                onTranslationLanguageDidChange(data.readString());
                reply.writeNoException();
            } else if (code == 3) {
                onAutoTranslateStateDidChange(data.readInt() != 0);
                reply.writeNoException();
            } else {
                return super.onTransact(code, data, reply, flags);
            }
            return true;
        }

        private static class Proxy implements ITranslateListener {
            private IBinder mRemote;

            public String getInterfaceDescriptor() {
                return ITranslateListener.DESCRIPTOR;
            }

            Proxy(IBinder remote) {
                this.mRemote = remote;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            @Override // io.rong.imlib.ITranslateListener
            public void onTranslationDidFinished(List<TranslateItem> items) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(ITranslateListener.DESCRIPTOR);
                    _Parcel.writeTypedList(parcelObtain, items, 0);
                    this.mRemote.transact(1, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // io.rong.imlib.ITranslateListener
            public void onTranslationLanguageDidChange(String language) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(ITranslateListener.DESCRIPTOR);
                    parcelObtain.writeString(language);
                    this.mRemote.transact(2, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // io.rong.imlib.ITranslateListener
            public void onAutoTranslateStateDidChange(boolean enabled) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(ITranslateListener.DESCRIPTOR);
                    parcelObtain.writeInt(enabled ? 1 : 0);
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
