package io.agora.iris;

import android.content.Context;
import android.os.Environment;
import java.io.File;
import java.util.Arrays;
import java.util.List;

/* loaded from: classes2.dex */
public class IrisApiEngine {
    private IrisEventHandler eventHandler;
    private long nativeHandle = CreateIrisApiEngine();

    private native String CallIrisApi(long j, String str, String str2, Object obj) throws Exception;

    private native String CallIrisApi(long j, String str, String str2, byte[][] bArr) throws Exception;

    private native long CreateIrisApiEngine();

    private native void DestroyIrisApiEngine(long j);

    private static native void EnableUseJsonArray(boolean z);

    public static native void FreeJObjectByAddress(long j);

    public static native long GetJObjectAddress(Object obj);

    static {
        System.loadLibrary("AgoraRtcWrapper");
    }

    public IrisApiEngine(Context context) {
    }

    public void setEventHandler(IrisEventHandler irisEventHandler) {
        synchronized (this) {
            this.eventHandler = irisEventHandler;
        }
    }

    public void destroy() {
        DestroyIrisApiEngine(this.nativeHandle);
        this.nativeHandle = 0L;
    }

    public long getNativeHandle() {
        return this.nativeHandle;
    }

    public String callIrisApi(String str, String str2, List<byte[]> list) throws Exception {
        byte[][] bArr;
        long j = this.nativeHandle;
        if (list != null) {
            bArr = (byte[][]) list.toArray(new byte[0][]);
        } else {
            bArr = null;
        }
        return CallIrisApi(j, str, str2, bArr);
    }

    public String callIrisApi(String str, String str2, Object obj) throws Exception {
        return CallIrisApi(this.nativeHandle, str, str2, obj);
    }

    public static void enableUseJsonArray(boolean z) {
        EnableUseJsonArray(z);
    }

    protected void OnEvent(String str, String str2, byte[][] bArr) {
        synchronized (this) {
            IrisEventHandler irisEventHandler = this.eventHandler;
            if (irisEventHandler != null) {
                irisEventHandler.OnEvent(str, str2, bArr == null ? null : Arrays.asList(bArr));
            }
        }
    }

    private static String getAppPrivateStorageDir(Context context) {
        File externalFilesDir;
        if ("mounted".equals(Environment.getExternalStorageState()) && (externalFilesDir = context.getExternalFilesDir(null)) != null) {
            return externalFilesDir.getAbsolutePath();
        }
        return context.getFilesDir().getAbsolutePath();
    }
}
