package xnn;

import com.dtf.face.utils.MiscUtil;

/* loaded from: classes3.dex */
public class XNNLoader {
    public static String TAG = "XNNLoader";
    public static boolean hasLoaded = false;

    static {
        try {
            System.loadLibrary("xnnloader");
            hasLoaded = true;
        } catch (Throwable th) {
            hasLoaded = MiscUtil.getLoadedSoPath("xnnloader", th) != null;
        }
        if (hasLoaded) {
            return;
        }
        XNNBehavor.seedErr(XNNBehavor.EJAVA_LOADXNNLOADER_FAIL);
    }

    public static native long getSQLContext(byte[] bArr);

    public static native long getxNNContext(byte[] bArr);
}
