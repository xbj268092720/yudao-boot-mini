package org.dtx.android.manager;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* loaded from: classes3.dex */
public interface IfaaManagerService extends IInterface {
    public static final String KEY_FINGERPRINT_FULLVIEW = "org.ifaa.ext.key.CUSTOM_VIEW";
    public static final String KEY_GET_SENSOR_LOCATION = "org.ifaa.ext.key.GET_SENSOR_LOCATION";
    public static final int TYPE_FACE = 4;
    public static final int TYPE_FINGERPRINT = 1;

    public static abstract class Stub extends Binder implements IfaaManagerService {
        private static final String DESCRIPTOR = "org.ifaa.aidl.manager.IfaaManagerService";
        public static final int TRANSACTION_getDeviceModel = 3;
        public static final int TRANSACTION_getEnabled = 8;
        public static final int TRANSACTION_getExtInfo = 6;
        public static final int TRANSACTION_getIDList = 9;
        public static final int TRANSACTION_getSupportBIOTypes = 1;
        public static final int TRANSACTION_getVersion = 5;
        public static final int TRANSACTION_processCmd = 4;
        public static final int TRANSACTION_setExtInfo = 7;
        public static final int TRANSACTION_startBIOManager = 2;

        public static class Proxy implements IfaaManagerService {
            private IBinder mRemote;

            public Proxy(IBinder iBinder) {
                this.mRemote = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            @Override // org.dtx.android.manager.IfaaManagerService
            public String getDeviceModel() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(3, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readString();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // org.dtx.android.manager.IfaaManagerService
            public int getEnabled(int i) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    parcelObtain.writeInt(i);
                    this.mRemote.transact(8, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readInt();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // org.dtx.android.manager.IfaaManagerService
            public String getExtInfo(int i, String str) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    parcelObtain.writeInt(i);
                    parcelObtain.writeString(str);
                    this.mRemote.transact(6, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readString();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // org.dtx.android.manager.IfaaManagerService
            public int[] getIDList(int i) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    parcelObtain.writeInt(i);
                    this.mRemote.transact(9, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.createIntArray();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            public String getInterfaceDescriptor() {
                return Stub.DESCRIPTOR;
            }

            @Override // org.dtx.android.manager.IfaaManagerService
            public int getSupportBIOTypes() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(1, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readInt();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // org.dtx.android.manager.IfaaManagerService
            public int getVersion() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(5, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readInt();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // org.dtx.android.manager.IfaaManagerService
            public byte[] processCmd(byte[] bArr) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    parcelObtain.writeByteArray(bArr);
                    this.mRemote.transact(4, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    byte[] bArrCreateByteArray = parcelObtain2.createByteArray();
                    parcelObtain2.readByteArray(bArr);
                    return bArrCreateByteArray;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // org.dtx.android.manager.IfaaManagerService
            public void setExtInfo(int i, String str, String str2) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    parcelObtain.writeInt(i);
                    parcelObtain.writeString(str);
                    parcelObtain.writeString(str2);
                    this.mRemote.transact(7, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // org.dtx.android.manager.IfaaManagerService
            public int startBIOManager(int i) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    parcelObtain.writeInt(i);
                    this.mRemote.transact(2, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readInt();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }
        }

        public Stub() {
            attachInterface(this, DESCRIPTOR);
        }

        public static IfaaManagerService asInterface(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface(DESCRIPTOR);
            return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof IfaaManagerService)) ? new Proxy(iBinder) : (IfaaManagerService) iInterfaceQueryLocalInterface;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
            if (i == 1598968902) {
                parcel2.writeString(DESCRIPTOR);
                return true;
            }
            switch (i) {
                case 1:
                    parcel.enforceInterface(DESCRIPTOR);
                    int supportBIOTypes = getSupportBIOTypes();
                    parcel2.writeNoException();
                    parcel2.writeInt(supportBIOTypes);
                    return true;
                case 2:
                    parcel.enforceInterface(DESCRIPTOR);
                    int iStartBIOManager = startBIOManager(parcel.readInt());
                    parcel2.writeNoException();
                    parcel2.writeInt(iStartBIOManager);
                    return true;
                case 3:
                    parcel.enforceInterface(DESCRIPTOR);
                    String deviceModel = getDeviceModel();
                    parcel2.writeNoException();
                    parcel2.writeString(deviceModel);
                    return true;
                case 4:
                    parcel.enforceInterface(DESCRIPTOR);
                    byte[] bArrCreateByteArray = parcel.createByteArray();
                    byte[] bArrProcessCmd = processCmd(bArrCreateByteArray);
                    parcel2.writeNoException();
                    parcel2.writeByteArray(bArrProcessCmd);
                    parcel2.writeByteArray(bArrCreateByteArray);
                    return true;
                case 5:
                    parcel.enforceInterface(DESCRIPTOR);
                    int version = getVersion();
                    parcel2.writeNoException();
                    parcel2.writeInt(version);
                    return true;
                case 6:
                    parcel.enforceInterface(DESCRIPTOR);
                    String extInfo = getExtInfo(parcel.readInt(), parcel.readString());
                    parcel2.writeNoException();
                    parcel2.writeString(extInfo);
                    return true;
                case 7:
                    parcel.enforceInterface(DESCRIPTOR);
                    setExtInfo(parcel.readInt(), parcel.readString(), parcel.readString());
                    parcel2.writeNoException();
                    return true;
                case 8:
                    parcel.enforceInterface(DESCRIPTOR);
                    int enabled = getEnabled(parcel.readInt());
                    parcel2.writeNoException();
                    parcel2.writeInt(enabled);
                    return true;
                case 9:
                    parcel.enforceInterface(DESCRIPTOR);
                    int[] iDList = getIDList(parcel.readInt());
                    parcel2.writeNoException();
                    parcel2.writeIntArray(iDList);
                    return true;
                default:
                    return super.onTransact(i, parcel, parcel2, i2);
            }
        }
    }

    String getDeviceModel() throws RemoteException;

    int getEnabled(int i) throws RemoteException;

    String getExtInfo(int i, String str) throws RemoteException;

    int[] getIDList(int i) throws RemoteException;

    int getSupportBIOTypes() throws RemoteException;

    int getVersion() throws RemoteException;

    byte[] processCmd(byte[] bArr) throws RemoteException;

    void setExtInfo(int i, String str, String str2) throws RemoteException;

    int startBIOManager(int i) throws RemoteException;
}
