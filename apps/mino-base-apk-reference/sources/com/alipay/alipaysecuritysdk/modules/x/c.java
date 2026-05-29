package com.alipay.alipaysecuritysdk.modules.x;

import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.media.AudioManager;
import android.os.Environment;
import android.os.StatFs;
import android.os.SystemClock;
import android.provider.Settings;
import android.telephony.TelephonyManager;
import android.util.DisplayMetrics;
import androidx.core.app.NotificationCompat;
import com.nirvana.tools.logger.cache.db.DBHelpTool;
import com.ypx.imagepicker.bean.ImageSet;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileFilter;
import java.io.FileInputStream;
import java.io.FileReader;
import java.io.InputStreamReader;
import java.io.LineNumberReader;
import java.util.regex.Pattern;
import org.json.JSONObject;

/* compiled from: DeviceInfoCollector.java */
/* loaded from: classes.dex */
public class c {
    public static long b;
    public static c a = new c();
    public static final Object c = new Object();

    /* compiled from: DeviceInfoCollector.java */
    public class a implements FileFilter {
        @Override // java.io.FileFilter
        public boolean accept(File file) {
            return Pattern.matches("cpu[0-9]+", file.getName());
        }
    }

    public static String a(Context context) {
        int i = 0;
        try {
            i = Settings.System.getInt(context.getContentResolver(), "airplane_mode_on", 0);
        } catch (Throwable th) {
            z.a.e("SEC_SDK-tool", th);
        }
        return i == 1 ? "1" : "0";
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x002d, code lost:
    
        r0 = r6.substring(r6.indexOf(":") + 1, r6.length()).trim();
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static String b() {
        InputStreamReader inputStreamReader;
        FileInputStream fileInputStream;
        String strTrim = ImageSet.ID_ALL_MEDIA;
        LineNumberReader lineNumberReader = null;
        try {
            try {
                FileInputStream fileInputStream2 = new FileInputStream(new File("/proc/cpuinfo"));
                try {
                    inputStreamReader = new InputStreamReader(fileInputStream2);
                    try {
                        LineNumberReader lineNumberReader2 = new LineNumberReader(inputStreamReader);
                        int i = 1;
                        while (true) {
                            if (i < 100) {
                                try {
                                    String line = lineNumberReader2.readLine();
                                    if (line != null) {
                                        if (line.contains("Hardware")) {
                                            break;
                                        }
                                        i++;
                                    }
                                } catch (Throwable th) {
                                    th = th;
                                    lineNumberReader = lineNumberReader2;
                                    fileInputStream = fileInputStream2;
                                    try {
                                        z.a.e("SEC_SDK-tool", th);
                                        if (lineNumberReader != null) {
                                            try {
                                                lineNumberReader.close();
                                            } catch (Throwable unused) {
                                            }
                                        }
                                        if (inputStreamReader != null) {
                                            try {
                                                inputStreamReader.close();
                                            } catch (Throwable unused2) {
                                            }
                                        }
                                        if (fileInputStream != null) {
                                            fileInputStream.close();
                                        }
                                        return strTrim;
                                    } finally {
                                    }
                                }
                            }
                        }
                        try {
                            lineNumberReader2.close();
                        } catch (Throwable unused3) {
                        }
                        try {
                            inputStreamReader.close();
                        } catch (Throwable unused4) {
                        }
                        fileInputStream2.close();
                        break;
                    } catch (Throwable th2) {
                        fileInputStream = fileInputStream2;
                        th = th2;
                    }
                } catch (Throwable th3) {
                    fileInputStream = fileInputStream2;
                    th = th3;
                    inputStreamReader = null;
                }
            } catch (Throwable unused5) {
            }
        } catch (Throwable th4) {
            th = th4;
            inputStreamReader = null;
            fileInputStream = null;
        }
        return strTrim;
    }

    public static String c(Context context) {
        h.c(context, "android.permission.ACCESS_WIFI_STATE");
        return "";
    }

    public static String d(Context context) {
        TelephonyManager telephonyManager;
        try {
            telephonyManager = (TelephonyManager) context.getSystemService("phone");
        } catch (Throwable th) {
            z.a.e("SEC_SDK-tool", th);
        }
        String simOperatorName = telephonyManager != null ? telephonyManager.getSimOperatorName() : null;
        return h.b(simOperatorName);
    }

    public static String e(Context context) {
        try {
            return "" + context.getResources().getDisplayMetrics().heightPixels;
        } catch (Throwable th) {
            z.a.e("SEC_SDK-tool", th);
            return "";
        }
    }

    public static String f() {
        return h.b("");
    }

    public static String g() {
        return h.b("");
    }

    public static String h(Context context) {
        JSONObject jSONObject = new JSONObject();
        try {
            AudioManager audioManager = (AudioManager) context.getSystemService("audio");
            if (audioManager != null) {
                int i = audioManager.getRingerMode() == 0 ? 1 : 0;
                int streamVolume = audioManager.getStreamVolume(0);
                int streamVolume2 = audioManager.getStreamVolume(1);
                int streamVolume3 = audioManager.getStreamVolume(2);
                int streamVolume4 = audioManager.getStreamVolume(3);
                int streamVolume5 = audioManager.getStreamVolume(4);
                jSONObject.put("ringermode", "" + i);
                jSONObject.put(NotificationCompat.CATEGORY_CALL, "" + streamVolume);
                jSONObject.put("system", "" + streamVolume2);
                jSONObject.put("ring", "" + streamVolume3);
                jSONObject.put("music", "" + streamVolume4);
                jSONObject.put(NotificationCompat.CATEGORY_ALARM, "" + streamVolume5);
            }
        } catch (Throwable th) {
            z.a.e("SEC_SDK-tool", th);
        }
        return jSONObject.toString();
    }

    public static String i() {
        BufferedReader bufferedReader;
        FileReader fileReader;
        FileReader fileReader2;
        BufferedReader bufferedReader2;
        FileReader fileReader3 = null;
        try {
            try {
                fileReader = new FileReader("/proc/meminfo");
                try {
                    bufferedReader2 = new BufferedReader(fileReader, 8192);
                } catch (Throwable th) {
                    th = th;
                    fileReader2 = fileReader;
                    bufferedReader = null;
                }
            } catch (Throwable th2) {
                th = th2;
                bufferedReader = null;
            }
        } catch (Throwable unused) {
        }
        try {
            j = bufferedReader2.readLine() != null ? Integer.parseInt(r3.split("\\s+")[1]) : 0L;
            try {
                fileReader.close();
            } catch (Throwable unused2) {
            }
            bufferedReader2.close();
        } catch (Throwable th3) {
            fileReader2 = fileReader;
            bufferedReader = bufferedReader2;
            th = th3;
            fileReader3 = fileReader2;
            try {
                z.a.e("SEC_SDK-tool", th);
                if (fileReader3 != null) {
                    try {
                        fileReader3.close();
                    } catch (Throwable unused3) {
                    }
                }
                if (bufferedReader != null) {
                    bufferedReader.close();
                }
                return "" + j;
            } finally {
            }
        }
        return "" + j;
    }

    public static String j() {
        long blockSize;
        try {
        } catch (Throwable th) {
            z.a.e("SEC_SDK-tool", th);
        }
        if ("mounted".equals(Environment.getExternalStorageState())) {
            StatFs statFs = new StatFs(Environment.getExternalStorageDirectory().getPath());
            blockSize = statFs.getBlockSize() * statFs.getBlockCount();
        } else {
            blockSize = 0;
        }
        return "" + blockSize;
    }

    public static long k() {
        try {
            if (b == 0) {
                b = System.currentTimeMillis() - SystemClock.elapsedRealtime();
            }
        } catch (Throwable unused) {
        }
        return b;
    }

    public static String l() {
        try {
            return SystemClock.elapsedRealtime() + "";
        } catch (Throwable th) {
            z.a.e("SEC_SDK-tool", th);
            return "";
        }
    }

    public static String m() {
        long blockCount;
        try {
            StatFs statFs = new StatFs(Environment.getDataDirectory().getPath());
            blockCount = statFs.getBlockCount() * statFs.getBlockSize();
        } catch (Throwable th) {
            z.a.e("SEC_SDK-tool", th);
            blockCount = 0;
        }
        return "" + blockCount;
    }

    public static String c() {
        try {
            return String.valueOf(new File("/sys/devices/system/cpu/").listFiles(new a()).length);
        } catch (Throwable th) {
            z.a.e("SEC_SDK-tool", th);
            return "1";
        }
    }

    public static String f(Context context) {
        try {
            DisplayMetrics displayMetrics = context.getResources().getDisplayMetrics();
            return Integer.toString(displayMetrics.widthPixels) + "*" + Integer.toString(displayMetrics.heightPixels);
        } catch (Throwable th) {
            z.a.e("SEC_SDK-tool", th);
            return "";
        }
    }

    public static String g(Context context) {
        try {
            return "" + context.getResources().getDisplayMetrics().widthPixels;
        } catch (Throwable th) {
            z.a.e("SEC_SDK-tool", th);
            return "";
        }
    }

    public static String a() {
        long blockSize;
        File externalStorageDirectory;
        try {
        } catch (Throwable th) {
            z.a.e("SEC_SDK-tool", th);
        }
        if (!"mounted".equals(Environment.getExternalStorageState()) || (externalStorageDirectory = Environment.getExternalStorageDirectory()) == null) {
            blockSize = 0;
        } else {
            StatFs statFs = new StatFs(externalStorageDirectory.getPath());
            blockSize = statFs.getBlockSize() * statFs.getAvailableBlocks();
        }
        return "" + blockSize;
    }

    public static String e() {
        BufferedReader bufferedReader;
        FileReader fileReader;
        String[] strArrSplit;
        FileReader fileReader2 = null;
        try {
            fileReader = new FileReader("/proc/cpuinfo");
            try {
                bufferedReader = new BufferedReader(fileReader);
                try {
                    strArrSplit = bufferedReader.readLine().split(":\\s+", 2);
                } catch (Throwable th) {
                    th = th;
                    fileReader2 = fileReader;
                    try {
                        z.a.e("SEC_SDK-tool", th);
                        if (fileReader2 != null) {
                            try {
                                fileReader2.close();
                            } catch (Throwable unused) {
                            }
                        }
                        if (bufferedReader == null) {
                            return "";
                        }
                        try {
                            bufferedReader.close();
                            return "";
                        } catch (Throwable unused2) {
                            return "";
                        }
                    } finally {
                    }
                }
            } catch (Throwable th2) {
                bufferedReader = null;
                fileReader2 = fileReader;
                th = th2;
            }
        } catch (Throwable th3) {
            th = th3;
            bufferedReader = null;
        }
        if (strArrSplit.length > 1) {
            String str = strArrSplit[1];
            try {
                fileReader.close();
            } catch (Throwable unused3) {
            }
            try {
                bufferedReader.close();
            } catch (Throwable unused4) {
            }
            return str;
        }
        try {
            fileReader.close();
        } catch (Throwable unused5) {
        }
        bufferedReader.close();
        return "";
    }

    /* JADX WARN: Code restructure failed: missing block: B:39:0x007a, code lost:
    
        r0 = r3[1].trim();
     */
    /* JADX WARN: Removed duplicated region for block: B:27:0x004c A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x004d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static String d() {
        Throwable th;
        BufferedReader bufferedReader;
        FileReader fileReader;
        String strTrim;
        Throwable th2;
        BufferedReader bufferedReader2;
        String line;
        String strTrim2 = "";
        FileReader fileReader2 = null;
        try {
            fileReader = new FileReader("/sys/devices/system/cpu/cpu0/cpufreq/cpuinfo_max_freq");
            try {
                bufferedReader = new BufferedReader(fileReader, 8192);
                try {
                    line = bufferedReader.readLine();
                } catch (Throwable th3) {
                    th = th3;
                    try {
                        z.a.e("SEC_SDK-tool", th);
                        if (bufferedReader != null) {
                            try {
                                bufferedReader.close();
                            } catch (Throwable unused) {
                            }
                        }
                        if (fileReader != null) {
                            try {
                                fileReader.close();
                            } catch (Throwable unused2) {
                            }
                        }
                        strTrim = "";
                        if (!h.d(strTrim)) {
                        }
                    } finally {
                    }
                }
            } catch (Throwable th4) {
                th = th4;
                bufferedReader = null;
            }
        } catch (Throwable th5) {
            th = th5;
            bufferedReader = null;
            fileReader = null;
        }
        if (!h.d(line)) {
            strTrim = line.trim();
            try {
                bufferedReader.close();
            } catch (Throwable unused3) {
            }
            try {
                fileReader.close();
            } catch (Throwable unused4) {
            }
            if (!h.d(strTrim)) {
                return strTrim;
            }
            try {
                try {
                    FileReader fileReader3 = new FileReader("/proc/cpuinfo");
                    try {
                        bufferedReader2 = new BufferedReader(fileReader3, 8192);
                        while (true) {
                            try {
                                String line2 = bufferedReader2.readLine();
                                if (line2 != null) {
                                    if (!h.d(line2)) {
                                        String[] strArrSplit = line2.split(":");
                                        if (strArrSplit.length > 1 && strArrSplit[0].contains("BogoMIPS")) {
                                            break;
                                        }
                                    }
                                }
                            } catch (Throwable th6) {
                                th2 = th6;
                                fileReader2 = fileReader3;
                                try {
                                    z.a.e("SEC_SDK-tool", th2);
                                    if (fileReader2 != null) {
                                        try {
                                            fileReader2.close();
                                        } catch (Throwable unused5) {
                                        }
                                    }
                                    if (bufferedReader2 != null) {
                                        bufferedReader2.close();
                                    }
                                    return strTrim2;
                                } finally {
                                }
                            }
                        }
                        try {
                            fileReader3.close();
                        } catch (Throwable unused6) {
                        }
                        bufferedReader2.close();
                        break;
                    } catch (Throwable th7) {
                        th2 = th7;
                        bufferedReader2 = null;
                    }
                } catch (Throwable unused7) {
                }
            } catch (Throwable th8) {
                th2 = th8;
                bufferedReader2 = null;
            }
            return strTrim2;
        }
        try {
            bufferedReader.close();
        } catch (Throwable unused8) {
        }
        fileReader.close();
        strTrim = "";
        if (!h.d(strTrim)) {
        }
    }

    public static String a(String str, String str2) {
        try {
            return (String) Class.forName("android.os.SystemProperties").getMethod("get", String.class, String.class).invoke(null, str, str2);
        } catch (Exception e) {
            z.a.e("SEC_SDK-tool", e);
            return str2;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0044 A[Catch: all -> 0x005d, TRY_LEAVE, TryCatch #5 {all -> 0x005d, blocks: (B:18:0x003a, B:20:0x0044), top: B:41:0x003a }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static String h() {
        Throwable th;
        BufferedReader bufferedReader;
        String strSubstring = "";
        StringBuilder sb = new StringBuilder();
        try {
            try {
                FileInputStream fileInputStream = new FileInputStream("/proc/version");
                try {
                    bufferedReader = new BufferedReader(new InputStreamReader(fileInputStream), 8192);
                    while (true) {
                        try {
                            String line = bufferedReader.readLine();
                            if (line == null) {
                                break;
                            }
                            sb.append(line);
                        } catch (Throwable th2) {
                            th = th2;
                            try {
                                z.a.e("SEC_SDK-tool", th);
                                bufferedReader.close();
                                fileInputStream.close();
                                if (h.e(sb.toString())) {
                                }
                                return h.b(strSubstring);
                            } catch (Throwable th3) {
                                try {
                                    bufferedReader.close();
                                    fileInputStream.close();
                                } catch (Throwable unused) {
                                }
                                throw th3;
                            }
                        }
                    }
                    bufferedReader.close();
                } catch (Throwable th4) {
                    th = th4;
                    bufferedReader = null;
                }
                fileInputStream.close();
            } catch (Throwable unused2) {
                return "";
            }
        } catch (Throwable unused3) {
        }
        try {
            if (h.e(sb.toString())) {
                String strSubstring2 = sb.substring(sb.indexOf("version ") + 8);
                strSubstring = strSubstring2.substring(0, strSubstring2.indexOf(" "));
            }
        } catch (Throwable th5) {
            z.a.e("SEC_SDK-tool", th5);
        }
        return h.b(strSubstring);
    }

    public static boolean i(Context context) {
        try {
            boolean z = Settings.Secure.getInt(context.getContentResolver(), "mock_location", 0) != 0;
            if (z) {
                return false;
            }
            return z;
        } catch (Throwable unused) {
            return false;
        }
    }

    public static String b(Context context) {
        try {
            Intent intentRegisterReceiver = context.registerReceiver(null, new IntentFilter("android.intent.action.BATTERY_CHANGED"));
            if (intentRegisterReceiver == null) {
                return "";
            }
            int intExtra = intentRegisterReceiver.getIntExtra(DBHelpTool.RecordEntry.COLUMN_NAME_LEVEL, -1);
            int intExtra2 = intentRegisterReceiver.getIntExtra("status", -1);
            return (intExtra2 == 2 || intExtra2 == 5 ? "1" : "0") + ":" + intExtra;
        } catch (Throwable th) {
            z.a.e("SEC_SDK-tool", th);
            return "";
        }
    }
}
