package xnn;

import android.content.Context;
import android.text.TextUtils;
import com.dtf.face.log.RecordConst;
import com.dtf.face.log.RecordService;
import com.dtf.face.utils.MiscUtil;

/* loaded from: classes3.dex */
public class XNNWrapper {
    private static String TAG = "XNNWrapper";
    private static boolean hasFetchCommonSwitch = false;
    private static int lastUpdateDay = -1;
    private static String libPath;
    private static String libSqlPath;
    private static String libStlPath;
    private static Object mylock = new Object();

    public static long buildSharedModel(String str, String str2) {
        return XNNJNI.buildSharedModel(XNNUtil.convertUnicodeToAscii(str), XNNUtil.convertUnicodeToAscii(str2));
    }

    public static XNNResult classifyImage(long j, int[] iArr, int i, int i2, int[] iArr2) {
        return XNNJNI.classifyImage(j, iArr, i, i2, iArr2, 0);
    }

    public static XNNResult classifyImage(long j, int[] iArr, int i, int i2, int[] iArr2, int i3) {
        return XNNJNI.classifyImage(j, iArr, i, i2, iArr2, i3);
    }

    public static XNNResult classifyYuv(long j, byte[] bArr, int i, int i2, int[] iArr, int i3) {
        return XNNJNI.classifyYuv(j, bArr, i, i2, iArr, i3);
    }

    public static void clearStatus(long j) {
        XNNJNI.clearStatus(j);
    }

    public static XNNResult detectImage(long j, int[] iArr, int i, int i2, int[] iArr2) {
        return XNNJNI.detectImage(j, iArr, i, i2, iArr2, 0);
    }

    public static XNNResult detectImage(long j, int[] iArr, int i, int i2, int[] iArr2, int i3) {
        return XNNJNI.detectImage(j, iArr, i, i2, iArr2, i3);
    }

    public static XNNResult detectImageBGRA(long j, int[] iArr, int i, int i2, int[] iArr2) {
        return XNNJNI.detectImageBGRA(j, iArr, i, i2, iArr2, 0);
    }

    public static XNNResult detectImageBGRA(long j, int[] iArr, int i, int i2, int[] iArr2, int i3) {
        return XNNJNI.detectImageBGRA(j, iArr, i, i2, iArr2, i3);
    }

    public static XNNResult detectYuv(long j, byte[] bArr, int i, int i2, int[] iArr, int i3) {
        return XNNJNI.detectYuv(j, bArr, i, i2, iArr, i3);
    }

    public static boolean exportUpdates(long j, String str) {
        if (j == 0 || TextUtils.isEmpty(str)) {
            return false;
        }
        return XNNJNI.exportUpdates(j, XNNUtil.convertUnicodeToAscii(str));
    }

    public static int fillInput(long j, byte[] bArr, float[] fArr, int i) {
        return XNNJNI.fillInput(j, bArr, fArr, i);
    }

    public static int fillInputBytes(long j, byte[] bArr, byte[] bArr2, int i) {
        if (bArr2 != null) {
            try {
                new String(bArr2);
            } catch (Throwable unused) {
            }
        }
        return XNNJNI.fillInputBytes(j, bArr, bArr2, i);
    }

    public static int fillInputWithType(long j, byte[] bArr, float[] fArr, int i, int i2) {
        return XNNJNI.fillInputWithType(j, bArr, fArr, i, i2);
    }

    public static int forward(long j) {
        return XNNJNI.forward(j);
    }

    public static XNNResult getOutput(long j, byte[] bArr) {
        return XNNJNI.getOutput(j, bArr);
    }

    public static XNNResult getOutputShape(long j, byte[] bArr) {
        return XNNJNI.getOutputShape(j, bArr);
    }

    public static XNNResult getShape(long j, byte[] bArr) {
        return XNNJNI.getShape(j, bArr);
    }

    public static synchronized long getxNNContext(Context context) {
        try {
            RecordService.getInstance().recordEvent(2, TAG, "status", "getXnnContext");
            if (!XNNJNI.isSoLoaded) {
                RecordService.getInstance().recordEvent(4, TAG, RecordConst.LOG_ERR_MSG, "xnnLoadError");
                return 0L;
            }
            if (!XNNLoader.hasLoaded) {
                RecordService.getInstance().recordEvent(4, TAG, RecordConst.LOG_ERR_MSG, "loaderLoadError");
                return 0L;
            }
            if (TextUtils.isEmpty(libPath)) {
                libPath = XNNUtil.findNativeLibraryPath(context, "xnn");
            }
            if (TextUtils.isEmpty(libPath)) {
                String loadedSoPath = MiscUtil.getLoadedSoPath("xnn", null);
                XNNBehavor.seedErr(XNNBehavor.EJAVA_FINDSOPATH_FAIL);
                if (loadedSoPath == null) {
                    return 0L;
                }
                if (!TextUtils.isEmpty(loadedSoPath)) {
                    libPath = loadedSoPath;
                }
            }
            long j = XNNLoader.getxNNContext(XNNUtil.convertUnicodeToAscii(libPath));
            if (j == 0) {
                XNNBehavor.seedErr(XNNBehavor.EJAVA_XNN_CONTEXT_FAIL);
                libPath = null;
            }
            return j;
        } catch (Throwable th) {
            XNNBehavor.seedErr(XNNBehavor.EJAVA_UNKNOWN);
            RecordService.getInstance().recordException(th);
            return 0L;
        }
    }

    public static long init(String str, String str2) {
        if (!XNNJNI.isSoLoaded) {
            return 0L;
        }
        try {
            return XNNJNI.initWithConfiger(XNNUtil.convertUnicodeToAscii(str), XNNUtil.convertUnicodeToAscii(str2));
        } catch (Throwable th) {
            RecordService.getInstance().recordException(th);
            return 0L;
        }
    }

    public static XNNInstance init(String str, String[] strArr, String str2) {
        long jInitWithSharedModel;
        XNNInstance xNNInstance = new XNNInstance();
        try {
        } catch (Throwable th) {
            RecordService.getInstance().recordException(th);
        }
        if (!XNNJNI.isSoLoaded) {
            return xNNInstance;
        }
        if (strArr != null) {
            if (strArr.length > 1) {
                return xNNInstance;
            }
            long jBuildSharedModel = buildSharedModel(str, str2);
            if (jBuildSharedModel != 0) {
                if (patchSharedModel(jBuildSharedModel, strArr[0]) == 0) {
                    releaseSharedModel(jBuildSharedModel);
                    return xNNInstance;
                }
                xNNInstance.sharedModel = jBuildSharedModel;
                jInitWithSharedModel = initWithSharedModel(jBuildSharedModel, str2);
            }
            return xNNInstance;
        }
        jInitWithSharedModel = init(str, str2);
        xNNInstance.f2xnn = jInitWithSharedModel;
        return xNNInstance;
    }

    public static long initWithConfiger(byte[] bArr, byte[] bArr2) {
        if (!XNNJNI.isSoLoaded) {
            return 0L;
        }
        try {
            return XNNJNI.initWithConfiger(bArr, bArr2);
        } catch (Throwable th) {
            RecordService.getInstance().recordException(th);
            return 0L;
        }
    }

    public static long initWithSharedModel(long j, String str) {
        return XNNJNI.initWithSharedModel(j, XNNUtil.convertUnicodeToAscii(str));
    }

    public static boolean loadxNNLibrary() {
        return XNNJNI.loadxNNLibrary();
    }

    public static long patchSharedModel(long j, String str) {
        String str2 = "xpatch_file:" + str;
        return XNNJNI.patchSharedModel(j, XNNUtil.convertUnicodeToAscii(str));
    }

    public static int propagateShape(long j) {
        return XNNJNI.propagateShape(j);
    }

    public static void release(long j) {
        try {
            XNNJNI.release(j);
        } catch (Throwable th) {
            RecordService.getInstance().recordException(th);
        }
    }

    public static void release(XNNInstance xNNInstance) {
        if (xNNInstance != null) {
            long j = xNNInstance.f2xnn;
            if (j != 0) {
                release(j);
                xNNInstance.f2xnn = 0L;
            }
            long j2 = xNNInstance.sharedModel;
            if (j2 != 0) {
                releaseSharedModel(j2);
                xNNInstance.sharedModel = 0L;
            }
        }
    }

    public static void releaseSharedModel(long j) {
        XNNJNI.releaseSharedModel(j);
    }

    public static int setShape(long j, byte[] bArr, int[] iArr, int i) {
        return XNNJNI.setShape(j, bArr, iArr, i);
    }

    public static synchronized void setXCommonConfig(String str) {
        XNNJNI.setXCommonConfig(XNNUtil.convertUnicodeToAscii(str));
    }

    public static boolean train(Context context, long j, String str, String str2, String str3, int i, int i2, int i3) {
        try {
            if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2) || TextUtils.isEmpty(str3) || !XNNJNI.isSoLoaded || !XNNLoader.hasLoaded) {
                return false;
            }
            if (TextUtils.isEmpty(libSqlPath)) {
                libSqlPath = XNNUtil.findNativeLibraryPath(context, "database_sqlcrypto");
            }
            String str4 = "XNNLoader.hasLoaded :" + XNNLoader.hasLoaded;
            if (TextUtils.isEmpty(libSqlPath)) {
                XNNBehavor.seedErr(XNNBehavor.EJAVA_FINDSOPATH_FAIL);
                return false;
            }
            if (TextUtils.isEmpty(libStlPath)) {
                libStlPath = XNNUtil.findNativeLibraryPath(context, "c++_shared");
            }
            if (TextUtils.isEmpty(libStlPath)) {
                XNNBehavor.seedErr(XNNBehavor.EJAVA_FINDSOPATH_FAIL);
                return false;
            }
            long sQLContext = XNNLoader.getSQLContext(XNNUtil.convertUnicodeToAscii(libSqlPath));
            if (sQLContext != 0) {
                return XNNJNI.train(sQLContext, j, XNNUtil.convertUnicodeToAscii(str), XNNUtil.convertUnicodeToAscii("SELECT " + str3 + " FROM " + str2 + " OFFSET " + i), i2, i3);
            }
            XNNBehavor.seedErr(XNNBehavor.EJAVA_XNN_CONTEXT_FAIL);
            libSqlPath = null;
            return false;
        } catch (Throwable th) {
            RecordService.getInstance().recordException(th);
            return false;
        }
    }
}
