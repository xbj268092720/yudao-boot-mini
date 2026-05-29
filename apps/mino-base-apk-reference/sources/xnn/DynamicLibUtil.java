package xnn;

import android.content.Context;
import android.text.TextUtils;
import com.dtf.face.log.RecordService;

/* loaded from: classes3.dex */
public class DynamicLibUtil {
    private static String TAG = "xNNDynamicLibUtil";
    public static Context context;
    private static Boolean hasDownloadedBundle;
    private static Boolean hasDownloadedHiAIBundle;
    private static String xnn_glPath;
    private static String xnn_hiaiPath;

    static {
        Boolean bool = Boolean.FALSE;
        hasDownloadedBundle = bool;
        hasDownloadedHiAIBundle = bool;
    }

    public static String getDynamicLibHiAIPath(String str) {
        String str2;
        String string;
        if (!TextUtils.isEmpty(xnn_hiaiPath)) {
            try {
                System.loadLibrary("hiai");
                System.loadLibrary("hiai_ir");
                System.loadLibrary("hiai_ir_build");
            } catch (Throwable th) {
                RecordService.getInstance().recordException(th);
            }
            return xnn_hiaiPath;
        }
        if (str == null) {
            return xnn_hiaiPath;
        }
        try {
            synchronized (DynamicLibUtil.class) {
                xnn_hiaiPath = XNNUtil.findNativeLibraryPath(context, str);
                XNNUtil.findNativeLibraryPath(context, "hiai");
                XNNUtil.findNativeLibraryPath(context, "hiai_ir");
                XNNUtil.findNativeLibraryPath(context, "hiai_ir_build");
                if (TextUtils.isEmpty(xnn_hiaiPath) && !hasDownloadedHiAIBundle.booleanValue()) {
                    if (XNNUtil.bundleCheckThenDownload(context, "com.alipay.android.phone.mobilecommon", "xnnext-build")) {
                        str2 = "libxnn_hiaiExist";
                        string = Boolean.toString(false);
                    } else {
                        str2 = "libxnn_hiaiExist";
                        string = Boolean.toString(true);
                    }
                    XNNUtil.seedInfo(str2, string);
                    hasDownloadedHiAIBundle = Boolean.TRUE;
                }
                System.loadLibrary("hiai");
                System.loadLibrary("hiai_ir");
                System.loadLibrary("hiai_ir_build");
            }
        } catch (Throwable th2) {
            RecordService.getInstance().recordException(th2);
        }
        return xnn_hiaiPath;
    }

    public static String getDynamicLibPath(String str) {
        String str2;
        String string;
        if (TextUtils.isEmpty(xnn_glPath) && str != null) {
            try {
                synchronized (DynamicLibUtil.class) {
                    String strFindNativeLibraryPath = XNNUtil.findNativeLibraryPath(context, str);
                    xnn_glPath = strFindNativeLibraryPath;
                    if (TextUtils.isEmpty(strFindNativeLibraryPath) && !hasDownloadedBundle.booleanValue()) {
                        if (XNNUtil.bundleCheckThenDownload(context, "com.alipay.android.phone.mobilecommon", "xnnext-build")) {
                            str2 = "libxnn_glExist";
                            string = Boolean.toString(false);
                        } else {
                            str2 = "libxnn_glExist";
                            string = Boolean.toString(true);
                        }
                        XNNUtil.seedInfo(str2, string);
                        hasDownloadedBundle = Boolean.TRUE;
                    }
                }
            } catch (Throwable unused) {
            }
            return xnn_glPath;
        }
        return xnn_glPath;
    }
}
