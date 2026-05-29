package xnn;

import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import com.alibaba.fastjson.JSONObject;
import com.alipay.alipaysecuritysdk.common.encode.Base64Encode;
import dalvik.system.BaseDexClassLoader;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public class XNNUtil {
    private static String TAG = "XNNUtil";
    private static String cpuModel;

    public static boolean bundleCheckThenDownload(Context context, String str, String str2) {
        return false;
    }

    public static byte[] convertUnicodeToAscii(String str) {
        try {
            int length = str.length();
            byte[] bytes = str.getBytes(Base64Encode.US_ASCII);
            byte[] bArr = new byte[length + 1];
            for (int i = 0; i < length; i++) {
                bArr[i] = bytes[i];
            }
            bArr[length] = 0;
            return bArr;
        } catch (Throwable unused) {
            return null;
        }
    }

    public static String findNativeLibraryPath(Context context, String str) {
        if (context == null || TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            String strFindLibrary = ((BaseDexClassLoader) XNNWrapper.class.getClassLoader()).findLibrary(str);
            if (!TextUtils.isEmpty(strFindLibrary)) {
                new File(strFindLibrary).exists();
                return strFindLibrary;
            }
        } catch (Throwable unused) {
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0055 A[Catch: all -> 0x0076, TryCatch #0 {all -> 0x0076, blocks: (B:20:0x0040, B:22:0x004b, B:24:0x004f, B:26:0x0055, B:38:0x0074, B:30:0x005e, B:31:0x0061, B:33:0x0069, B:35:0x006d), top: B:43:0x0016 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static String getCpuModel() {
        FileReader fileReader;
        String str;
        String str2;
        String str3 = cpuModel;
        if (str3 != null) {
            return str3;
        }
        cpuModel = "";
        if (!getSeedCpuInfoSwitch()) {
            return cpuModel;
        }
        try {
            try {
                fileReader = new FileReader("/proc/cpuinfo");
                try {
                    BufferedReader bufferedReader = new BufferedReader(fileReader);
                    while (true) {
                        try {
                            String line = bufferedReader.readLine();
                            if (line == null) {
                                break;
                            }
                            if (line.contains("Hardware") && line.contains(":")) {
                                cpuModel = line.split(":")[1];
                            }
                        } catch (Throwable unused) {
                            fileReader = bufferedReader;
                            if (fileReader != null) {
                                fileReader.close();
                            }
                            if (TextUtils.isEmpty(cpuModel) || ((str = cpuModel) != null && str.length() > 200)) {
                            }
                            return cpuModel;
                        }
                    }
                    bufferedReader.close();
                } catch (Throwable unused2) {
                }
            } catch (Throwable unused3) {
            }
        } catch (Throwable unused4) {
            fileReader = null;
        }
        if (TextUtils.isEmpty(cpuModel) || ((str2 = cpuModel) != null && str2.length() > 200)) {
            cpuModel = Build.HARDWARE;
        }
        return cpuModel;
    }

    public static boolean getSeedCpuInfoSwitch() {
        try {
            JSONObject xContextSwitch = getXContextSwitch("XNN_COMMON");
            if (xContextSwitch == null || !xContextSwitch.containsKey("seedcpu")) {
                return false;
            }
            return xContextSwitch.getIntValue("seedcpu") > 0;
        } catch (Throwable unused) {
            return false;
        }
    }

    public static JSONObject getSwitchJson(String str) {
        return null;
    }

    public static String getSwitchString(String str) {
        return null;
    }

    public static JSONObject getXContextSwitch(String str) {
        return getSwitchJson(str);
    }

    public static boolean getXContextSwitch() {
        try {
            JSONObject xContextSwitch = getXContextSwitch("XNN_COMMON");
            if (xContextSwitch != null && xContextSwitch.containsKey("dlopen")) {
                if (xContextSwitch.getIntValue("dlopen") <= 0) {
                    return false;
                }
            }
            return true;
        } catch (Throwable unused) {
            return false;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0058, code lost:
    
        r0 = java.lang.Boolean.TRUE;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean isWhiteDevice(ArrayList<String> arrayList, String str) {
        Boolean bool = Boolean.FALSE;
        int i = 0;
        if (arrayList == null || arrayList.size() <= 0 || TextUtils.isEmpty(str)) {
            return false;
        }
        String str2 = "device:" + str;
        String lowerCase = str.toLowerCase();
        while (true) {
            try {
                if (i >= arrayList.size()) {
                    break;
                }
                String str3 = "whiteList " + i + ":" + arrayList.get(i);
                if (lowerCase.contains(arrayList.get(i))) {
                    break;
                }
                i++;
            } catch (Throwable unused) {
            }
        }
        return bool.booleanValue();
    }

    public static void seedInfo(String str, String str2) {
    }

    public static ArrayList<String> splitStringToLists(String str, String str2) {
        String[] strArrSplit;
        ArrayList<String> arrayList = new ArrayList<>();
        try {
            if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2) && (strArrSplit = str.split(str2)) != null && strArrSplit.length > 0) {
                for (int i = 0; i < strArrSplit.length; i++) {
                    if (!TextUtils.isEmpty(strArrSplit[i])) {
                        arrayList.add(strArrSplit[i]);
                    }
                }
                return arrayList;
            }
        } catch (Throwable unused) {
        }
        return null;
    }
}
