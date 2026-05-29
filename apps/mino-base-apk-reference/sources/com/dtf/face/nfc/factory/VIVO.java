package com.dtf.face.nfc.factory;

import android.os.Build;
import android.os.IBinder;
import android.os.Parcel;
import android.util.Log;
import com.dtf.face.log.RecordService;
import io.agora.base.internal.voiceengine.earmonitor.HardwareEarMonitorUtils;

/* loaded from: classes.dex */
public class VIVO {
    /* JADX WARN: Code restructure failed: missing block: B:18:0x008d, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0094, code lost:
    
        throw r0;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean isReaderModeEnabled() {
        boolean z = true;
        if (!Build.MANUFACTURER.equalsIgnoreCase(HardwareEarMonitorUtils.MANUFACTURER_VIVO)) {
            return true;
        }
        try {
            IBinder iBinder = (IBinder) Class.forName("android.os.ServiceManager").getDeclaredMethod("getService", String.class).invoke(null, "nfc");
            Parcel parcelObtain = Parcel.obtain();
            Parcel parcelObtain2 = Parcel.obtain();
            try {
                parcelObtain.writeInterfaceToken("android.nfc.INfcAdapter");
                parcelObtain.writeString(HardwareEarMonitorUtils.MANUFACTURER_VIVO);
                iBinder.transact(6, parcelObtain, parcelObtain2, 0);
                parcelObtain2.readException();
                IBinder strongBinder = parcelObtain2.readStrongBinder();
                parcelObtain = Parcel.obtain();
                parcelObtain2 = Parcel.obtain();
                parcelObtain.writeInterfaceToken("com.vivo.nfc.IVivoNfcAdapter");
                strongBinder.transact(3, parcelObtain, parcelObtain2, 0);
                parcelObtain2.readException();
                if (parcelObtain2.readInt() == 0) {
                    z = false;
                }
                Log.i("AntTest", "No exception end with result: " + z);
                parcelObtain2.recycle();
                parcelObtain.recycle();
            } finally {
            }
        } catch (Throwable th) {
            RecordService.getInstance().recordException(th);
        }
        return z;
    }
}
