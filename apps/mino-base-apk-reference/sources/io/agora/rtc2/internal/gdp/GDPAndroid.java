package io.agora.rtc2.internal.gdp;

import android.app.ActivityManager;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.Intent;
import android.content.IntentFilter;
import android.opengl.GLES20;
import android.os.BatteryManager;
import android.os.Build;
import android.os.Handler;
import android.os.HandlerThread;
import com.nirvana.tools.logger.cache.db.DBHelpTool;
import com.tencent.mm.opensdk.constants.ConstantsAPI;
import io.agora.base.internal.ContextUtils;
import io.agora.base.internal.ThreadUtils;
import io.agora.utils2.internal.CommonUtility;
import io.agora.utils2.internal.Logging;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileFilter;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes2.dex */
public class GDPAndroid {
    private static final FileFilter CPU_FILTER = new FileFilter() { // from class: io.agora.rtc2.internal.gdp.GDPAndroid.2
        @Override // java.io.FileFilter
        public boolean accept(File pathname) {
            String name = pathname.getName();
            if (!name.startsWith("cpu")) {
                return false;
            }
            for (int i = 3; i < name.length(); i++) {
                if (!Character.isDigit(name.charAt(i))) {
                    return false;
                }
            }
            return true;
        }
    };
    private static final List<String> CPU_TEMP_FILE_PATHS = Arrays.asList("/sys/devices/system/cpu/cpu0/cpufreq/cpu_temp", "/sys/devices/system/cpu/cpu0/cpufreq/FakeShmoo_cpu_temp", "/sys/class/thermal/thermal_zone0/temp", "/sys/class/i2c-adapter/i2c-4/4-004c/temperature", "/sys/devices/platform/tegra-i2c.3/i2c-4/4-004c/temperature", "/sys/devices/platform/omap/omap_temp_sensor.0/temperature", "/sys/devices/platform/tegra_tmon/temp1_input", "/sys/kernel/debug/tegra_thermal/temp_tj", "/sys/devices/platform/s5p-tmu/temperature", "/sys/class/thermal/thermal_zone1/temp", "/sys/class/hwmon/hwmon0/device/temp1_input", "/sys/devices/virtual/thermal/thermal_zone1/temp", "/sys/devices/virtual/thermal/thermal_zone0/temp", "/sys/class/thermal/thermal_zone3/temp", "/sys/class/thermal/thermal_zone4/temp", "/sys/class/hwmon/hwmonX/temp1_input", "/sys/devices/platform/s5p-tmu/curr_temp");
    private static final int DEVICEINFO_UNKNOWN = -1;
    private static final int OP_TIMEOUT_MS = 100;
    private static final String TAG = "GDPAndroid";
    private static boolean mockGDPAndroid = false;
    private String mGpuVendor = "unkown";
    private String mGpuRenderer = "unkown";

    static class BackGround implements Runnable {
        static boolean bg = false;
        final CountDownLatch runDone = new CountDownLatch(1);

        BackGround() {
        }

        public boolean checkBackgroundSafe() {
            new Thread(this).start();
            if (!ThreadUtils.awaitUninterruptibly(this.runDone, 100L)) {
                Logging.e(GDPAndroid.TAG, "checkBackgroundSafe timeout");
            }
            return bg;
        }

        @Override // java.lang.Runnable
        public void run() {
            ActivityManager.RunningAppProcessInfo runningAppProcessInfo = new ActivityManager.RunningAppProcessInfo();
            ActivityManager.getMyMemoryState(runningAppProcessInfo);
            bg = (runningAppProcessInfo.importance == 100 || runningAppProcessInfo.importance == 200) ? false : true;
            this.runDone.countDown();
        }
    }

    static class BatteryLevel implements Runnable {
        static int batt;
        final CountDownLatch runDone = new CountDownLatch(1);

        BatteryLevel() {
        }

        public int getBatteryLevelSafe() {
            new Thread(this).start();
            if (!ThreadUtils.awaitUninterruptibly(this.runDone, 100L)) {
                Logging.e(GDPAndroid.TAG, "getBatteryLevelSafe timeout");
            }
            return batt;
        }

        @Override // java.lang.Runnable
        public void run() {
            batt = GDPAndroid.getBatteryLevel();
            this.runDone.countDown();
        }
    }

    static class CPUMaxFreqKHz implements Runnable {
        static int freq = -1;
        final CountDownLatch runDone = new CountDownLatch(1);

        CPUMaxFreqKHz() {
        }

        public int getCPUMaxFreqKHzSafe() {
            new Thread(this).start();
            if (!ThreadUtils.awaitUninterruptibly(this.runDone, 100L)) {
                Logging.e(GDPAndroid.TAG, "getCPUMaxFreqKHzSafe timeout");
            }
            return freq;
        }

        @Override // java.lang.Runnable
        public void run() {
            freq = GDPAndroid.getCPUMaxFreqKHz();
            this.runDone.countDown();
        }
    }

    static class CPUTemperature implements Runnable {
        static double currentTemp;
        final CountDownLatch runDone = new CountDownLatch(1);

        CPUTemperature() {
        }

        public int getCpuTemperatureSafe() {
            new Thread(this).start();
            if (!ThreadUtils.awaitUninterruptibly(this.runDone, 100L)) {
                Logging.e(GDPAndroid.TAG, "getCpuTemperatureSafe timeout");
            }
            return (int) (currentTemp * 1000.0d);
        }

        @Override // java.lang.Runnable
        public void run() throws Throwable {
            StringBuilder sb;
            for (int i = 0; i < GDPAndroid.CPU_TEMP_FILE_PATHS.size(); i++) {
                String str = (String) GDPAndroid.CPU_TEMP_FILE_PATHS.get(i);
                double oneLine = GDPAndroid.readOneLine(new File(str));
                if (GDPAndroid.isTemperatureValid(oneLine) || GDPAndroid.mockGDPAndroid) {
                    currentTemp = oneLine;
                    sb = new StringBuilder("getCpuTemperature valid path:");
                    Logging.d(GDPAndroid.TAG, sb.append(str).toString());
                    break;
                } else {
                    double d = oneLine / 1000.0d;
                    if (GDPAndroid.isTemperatureValid(d)) {
                        currentTemp = d;
                        sb = new StringBuilder("getCpuTemperature valid path:");
                        Logging.d(GDPAndroid.TAG, sb.append(str).toString());
                        break;
                    }
                }
            }
            this.runDone.countDown();
        }
    }

    static class NumberOfCpuCores implements Runnable {
        static int cores = -1;
        final CountDownLatch runDone = new CountDownLatch(1);

        NumberOfCpuCores() {
        }

        public int getNumberOfCpuCoresSafe() {
            new Thread(this).start();
            if (!ThreadUtils.awaitUninterruptibly(this.runDone, 100L)) {
                Logging.e(GDPAndroid.TAG, "getNumberOfCpuCoresSafe timeout");
            }
            return cores;
        }

        @Override // java.lang.Runnable
        public void run() {
            cores = GDPAndroid.getNumberOfCPUCores();
            this.runDone.countDown();
        }
    }

    static class TotalMemory implements Runnable {
        static int mem;
        final CountDownLatch runDone = new CountDownLatch(1);

        TotalMemory() {
        }

        public int getTotalMemorySafe() {
            new Thread(this).start();
            if (!ThreadUtils.awaitUninterruptibly(this.runDone, 100L)) {
                Logging.e(GDPAndroid.TAG, "getTotalMemorySafe timeout");
            }
            return mem;
        }

        @Override // java.lang.Runnable
        public void run() {
            mem = (int) (GDPAndroid.getTotalMemory(ContextUtils.getApplicationContext()) / ConstantsAPI.AppSupportContentFlag.MMAPP_SUPPORT_XLS);
            this.runDone.countDown();
        }
    }

    public GDPAndroid() {
        if (!isEGL14SupportedHere() || CommonUtility.isSimulator()) {
            return;
        }
        gatherGlInfo();
    }

    private static int extractValue(byte[] buffer, int index) {
        byte b;
        while (index < buffer.length && (b = buffer[index]) != 10) {
            if (Character.isDigit(b)) {
                int i = index + 1;
                while (i < buffer.length && Character.isDigit(buffer[i])) {
                    i++;
                }
                return Integer.parseInt(new String(buffer, 0, index, i - index));
            }
            index++;
        }
        return -1;
    }

    private void gatherGlInfo() {
        try {
            HandlerThread handlerThread = new HandlerThread("Get_GL_info_thread");
            handlerThread.start();
            ThreadUtils.invokeAtFrontUninterruptibly(new Handler(handlerThread.getLooper()), new Runnable() { // from class: io.agora.rtc2.internal.gdp.GDPAndroid.1
                @Override // java.lang.Runnable
                public void run() {
                    EglCore eglCore = new EglCore(null, 2);
                    OffscreenSurface offscreenSurface = new OffscreenSurface(eglCore, 1, 1);
                    offscreenSurface.makeCurrent();
                    GDPAndroid.this.mGpuVendor = GLES20.glGetString(7936);
                    GDPAndroid.this.mGpuRenderer = GLES20.glGetString(7937);
                    offscreenSurface.release();
                    eglCore.release();
                }
            });
            handlerThread.quit();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int getBatteryLevel() {
        if (ContextUtils.getApplicationContext() == null) {
            return 0;
        }
        if (mockGDPAndroid) {
            Intent intentRegisterReceiver = new ContextWrapper(ContextUtils.getApplicationContext()).registerReceiver(null, new IntentFilter("android.intent.action.BATTERY_CHANGED"));
            if (intentRegisterReceiver != null) {
                return (intentRegisterReceiver.getIntExtra(DBHelpTool.RecordEntry.COLUMN_NAME_LEVEL, -1) * 100) / intentRegisterReceiver.getIntExtra("scale", -1);
            }
            return 0;
        }
        BatteryManager batteryManager = (BatteryManager) ContextUtils.getApplicationContext().getSystemService("batterymanager");
        if (batteryManager != null) {
            return batteryManager.getIntProperty(4);
        }
        return 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int getCPUMaxFreqKHz() {
        int unknowCPUMax = -1;
        int maxFreq = -1;
        for (int i = 0; i < getNumberOfCPUCores(); i++) {
            try {
                maxFreq = getMaxFreq(i, maxFreq);
            } catch (IOException unused) {
            }
        }
        unknowCPUMax = (maxFreq == -1 || mockGDPAndroid) ? getUnknowCPUMax(maxFreq) : maxFreq;
        Logging.d(TAG, "max freq:" + unknowCPUMax);
        return unknowCPUMax;
    }

    private static int getCoresFromCPUFileList() {
        return new File("/sys/devices/system/cpu/").listFiles(CPU_FILTER).length;
    }

    private static int getCoresFromFileInfo(String fileLocation) throws Throwable {
        FileInputStream fileInputStream;
        Throwable th;
        BufferedReader bufferedReader;
        FileInputStream fileInputStream2 = null;
        try {
            fileInputStream = new FileInputStream(fileLocation);
            try {
                bufferedReader = new BufferedReader(new InputStreamReader(fileInputStream));
                try {
                    int coresFromFileString = getCoresFromFileString(bufferedReader.readLine());
                    try {
                        fileInputStream.close();
                        bufferedReader.close();
                    } catch (IOException e) {
                        e.printStackTrace();
                    }
                    return coresFromFileString;
                } catch (IOException unused) {
                    fileInputStream2 = fileInputStream;
                    if (fileInputStream2 != null) {
                        try {
                            fileInputStream2.close();
                        } catch (IOException e2) {
                            e2.printStackTrace();
                            return -1;
                        }
                    }
                    if (bufferedReader == null) {
                        return -1;
                    }
                    bufferedReader.close();
                    return -1;
                } catch (Throwable th2) {
                    th = th2;
                    if (fileInputStream != null) {
                        try {
                            fileInputStream.close();
                        } catch (IOException e3) {
                            e3.printStackTrace();
                            throw th;
                        }
                    }
                    if (bufferedReader != null) {
                        bufferedReader.close();
                    }
                    throw th;
                }
            } catch (IOException unused2) {
                bufferedReader = null;
            } catch (Throwable th3) {
                th = th3;
                bufferedReader = null;
            }
        } catch (IOException unused3) {
            bufferedReader = null;
        } catch (Throwable th4) {
            fileInputStream = null;
            th = th4;
            bufferedReader = null;
        }
    }

    private static int getCoresFromFileString(String str) {
        if (str == null || !str.matches("0-[\\d]+$")) {
            return -1;
        }
        return Integer.valueOf(str.substring(2)).intValue() + 1;
    }

    private static int getMaxFreq(int i, int maxFreq) throws IOException {
        File file = new File("/sys/devices/system/cpu/cpu" + i + "/cpufreq/cpuinfo_max_freq");
        if (file.exists() && file.canRead()) {
            byte[] bArr = new byte[128];
            try {
                FileInputStream fileInputStream = new FileInputStream(file);
                try {
                    int i2 = fileInputStream.read(bArr);
                    int i3 = 0;
                    while (Character.isDigit(bArr[i3]) && i3 < i2) {
                        i3++;
                    }
                    int i4 = Integer.parseInt(new String(bArr, 0, i3));
                    if (i4 > maxFreq) {
                        maxFreq = i4;
                    }
                    fileInputStream.close();
                } catch (Throwable th) {
                    fileInputStream.close();
                    throw th;
                }
            } catch (FileNotFoundException | NumberFormatException | SecurityException unused) {
            }
        }
        return maxFreq;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int getNumberOfCPUCores() {
        AtomicInteger atomicInteger = new AtomicInteger();
        try {
            atomicInteger.set(getCoresFromFileInfo("/sys/devices/system/cpu/possible"));
            if (atomicInteger.get() == -1 || mockGDPAndroid) {
                atomicInteger.set(getCoresFromFileInfo("/sys/devices/system/cpu/present"));
            }
            if (atomicInteger.get() == -1 || mockGDPAndroid) {
                atomicInteger.set(getCoresFromCPUFileList());
            }
        } catch (NullPointerException | SecurityException unused) {
            atomicInteger.set(-1);
        }
        Logging.d(TAG, "cores:" + atomicInteger);
        return atomicInteger.get();
    }

    public static String getSocName() throws NoSuchMethodException, ClassNotFoundException, SecurityException {
        try {
            Class<?> cls = Class.forName("android.os.SystemProperties");
            Method method = cls.getMethod("get", String.class);
            return ((String) method.invoke(cls, "ro.soc.manufacturer")) + " " + ((String) method.invoke(cls, "ro.soc.model"));
        } catch (ClassNotFoundException e) {
            e.printStackTrace();
            return "";
        } catch (IllegalAccessException e2) {
            e2.printStackTrace();
            return "";
        } catch (NoSuchMethodException e3) {
            e3.printStackTrace();
            return "";
        } catch (InvocationTargetException e4) {
            e4.printStackTrace();
            return "";
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static long getTotalMemory(Context c) {
        if (c == null) {
            return 0L;
        }
        ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
        ActivityManager activityManager = (ActivityManager) c.getSystemService("activity");
        if (activityManager != null) {
            activityManager.getMemoryInfo(memoryInfo);
        }
        Logging.d(TAG, "total mem:" + memoryInfo.totalMem);
        return memoryInfo.totalMem;
    }

    public static int getUnknowCPUMax(int maxFreq) throws IOException {
        try {
            FileInputStream fileInputStream = new FileInputStream("/proc/cpuinfo");
            int fileForValue = parseFileForValue("cpu MHz", fileInputStream);
            try {
                fileInputStream.close();
            } catch (IOException e) {
                e.printStackTrace();
            }
            int i = fileForValue * 1000;
            if (i > maxFreq) {
                return i;
            }
            return -1;
        } catch (IOException | SecurityException unused) {
            return -1;
        }
    }

    private boolean isEGL14SupportedHere() {
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean isTemperatureValid(double temp) {
        return temp >= -30.0d && temp <= 250.0d;
    }

    private static int match(int i, String textToMatch, int length, byte[] buffer) {
        for (int i2 = i; i2 < length; i2++) {
            int i3 = i2 - i;
            if (buffer[i2] != textToMatch.charAt(i3)) {
                return -1;
            }
            if (i3 == textToMatch.length() - 1) {
                return extractValue(buffer, i2);
            }
        }
        return -1;
    }

    private static int parseFileForValue(String textToMatch, FileInputStream stream) throws IOException {
        byte[] bArr = new byte[1024];
        try {
            int i = stream.read(bArr);
            int i2 = 0;
            while (i2 < i) {
                byte b = bArr[i2];
                if (b == 10 || i2 == 0) {
                    if (b == 10) {
                        i2++;
                    }
                    int iMatch = match(i2, textToMatch, i, bArr);
                    if (iMatch > 0) {
                        return iMatch;
                    }
                }
                i2++;
            }
            return -1;
        } catch (IOException e) {
            e.printStackTrace();
            return -1;
        } catch (NumberFormatException e2) {
            e2.printStackTrace();
            return -1;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0083 A[Catch: IOException -> 0x0036, TRY_ENTER, TryCatch #5 {IOException -> 0x0036, blocks: (B:12:0x002b, B:51:0x0083, B:53:0x0088, B:55:0x008d, B:62:0x009b, B:64:0x00a0, B:66:0x00a5, B:40:0x006b, B:42:0x0070, B:44:0x0075), top: B:82:0x0014 }] */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0088 A[Catch: IOException -> 0x0036, TryCatch #5 {IOException -> 0x0036, blocks: (B:12:0x002b, B:51:0x0083, B:53:0x0088, B:55:0x008d, B:62:0x009b, B:64:0x00a0, B:66:0x00a5, B:40:0x006b, B:42:0x0070, B:44:0x0075), top: B:82:0x0014 }] */
    /* JADX WARN: Removed duplicated region for block: B:55:0x008d A[Catch: IOException -> 0x0036, TRY_LEAVE, TryCatch #5 {IOException -> 0x0036, blocks: (B:12:0x002b, B:51:0x0083, B:53:0x0088, B:55:0x008d, B:62:0x009b, B:64:0x00a0, B:66:0x00a5, B:40:0x006b, B:42:0x0070, B:44:0x0075), top: B:82:0x0014 }] */
    /* JADX WARN: Removed duplicated region for block: B:62:0x009b A[Catch: IOException -> 0x0036, TRY_ENTER, TryCatch #5 {IOException -> 0x0036, blocks: (B:12:0x002b, B:51:0x0083, B:53:0x0088, B:55:0x008d, B:62:0x009b, B:64:0x00a0, B:66:0x00a5, B:40:0x006b, B:42:0x0070, B:44:0x0075), top: B:82:0x0014 }] */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00a0 A[Catch: IOException -> 0x0036, TryCatch #5 {IOException -> 0x0036, blocks: (B:12:0x002b, B:51:0x0083, B:53:0x0088, B:55:0x008d, B:62:0x009b, B:64:0x00a0, B:66:0x00a5, B:40:0x006b, B:42:0x0070, B:44:0x0075), top: B:82:0x0014 }] */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00a5 A[Catch: IOException -> 0x0036, TRY_LEAVE, TryCatch #5 {IOException -> 0x0036, blocks: (B:12:0x002b, B:51:0x0083, B:53:0x0088, B:55:0x008d, B:62:0x009b, B:64:0x00a0, B:66:0x00a5, B:40:0x006b, B:42:0x0070, B:44:0x0075), top: B:82:0x0014 }] */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00b4 A[Catch: IOException -> 0x00b0, TryCatch #10 {IOException -> 0x00b0, blocks: (B:70:0x00ac, B:74:0x00b4, B:76:0x00b9), top: B:86:0x00ac }] */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00b9 A[Catch: IOException -> 0x00b0, TRY_LEAVE, TryCatch #10 {IOException -> 0x00b0, blocks: (B:70:0x00ac, B:74:0x00b4, B:76:0x00b9), top: B:86:0x00ac }] */
    /* JADX WARN: Removed duplicated region for block: B:86:0x00ac A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r6v0, types: [java.io.File] */
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r6v10 */
    /* JADX WARN: Type inference failed for: r6v12 */
    /* JADX WARN: Type inference failed for: r6v14 */
    /* JADX WARN: Type inference failed for: r6v16, types: [java.io.InputStreamReader] */
    /* JADX WARN: Type inference failed for: r6v17, types: [java.io.InputStreamReader] */
    /* JADX WARN: Type inference failed for: r6v18 */
    /* JADX WARN: Type inference failed for: r6v2, types: [java.io.InputStreamReader] */
    /* JADX WARN: Type inference failed for: r6v20 */
    /* JADX WARN: Type inference failed for: r6v23 */
    /* JADX WARN: Type inference failed for: r6v24, types: [java.io.InputStreamReader, java.io.Reader] */
    /* JADX WARN: Type inference failed for: r6v8, types: [java.io.IOException] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static double readOneLine(File e) throws Throwable {
        BufferedReader bufferedReader;
        FileInputStream fileInputStream;
        InputStreamReader inputStreamReader;
        IOException e2;
        FileNotFoundException e3;
        double d = -100000.0d;
        if (!e.exists() || !e.canRead()) {
            return -100000.0d;
        }
        FileInputStream fileInputStream2 = null;
        try {
            try {
                try {
                    fileInputStream = new FileInputStream((File) e);
                } catch (IOException e4) {
                    e = e4;
                    e.printStackTrace();
                }
            } catch (FileNotFoundException e5) {
                e = e5;
                fileInputStream = null;
                bufferedReader = null;
            } catch (IOException e6) {
                e = e6;
                fileInputStream = null;
                bufferedReader = null;
            } catch (SecurityException unused) {
                inputStreamReader = null;
                bufferedReader = null;
            } catch (Throwable th) {
                th = th;
                fileInputStream = null;
                bufferedReader = null;
            }
        } catch (Throwable th2) {
            th = th2;
        }
        try {
            e = new InputStreamReader(fileInputStream);
            try {
                bufferedReader = new BufferedReader(e);
                try {
                    d = Double.parseDouble(bufferedReader.readLine());
                    fileInputStream.close();
                    e.close();
                    bufferedReader.close();
                } catch (FileNotFoundException e7) {
                    e3 = e7;
                    e3.printStackTrace();
                    if (fileInputStream != null) {
                        fileInputStream.close();
                    }
                    if (e != 0) {
                        e.close();
                    }
                    if (bufferedReader != null) {
                        bufferedReader.close();
                    }
                    return d;
                } catch (IOException e8) {
                    e2 = e8;
                    e2.printStackTrace();
                    if (fileInputStream != null) {
                        fileInputStream.close();
                    }
                    if (e != 0) {
                        e.close();
                    }
                    if (bufferedReader != null) {
                        bufferedReader.close();
                    }
                    return d;
                } catch (SecurityException unused2) {
                    fileInputStream2 = fileInputStream;
                    inputStreamReader = e;
                    if (fileInputStream2 != null) {
                        fileInputStream2.close();
                    }
                    if (inputStreamReader != null) {
                        inputStreamReader.close();
                    }
                    if (bufferedReader != null) {
                        bufferedReader.close();
                    }
                    return d;
                }
            } catch (FileNotFoundException e9) {
                bufferedReader = null;
                e3 = e9;
            } catch (IOException e10) {
                bufferedReader = null;
                e2 = e10;
            } catch (SecurityException unused3) {
                bufferedReader = null;
            } catch (Throwable th3) {
                bufferedReader = null;
                th = th3;
                if (fileInputStream != null) {
                    try {
                        fileInputStream.close();
                    } catch (IOException e11) {
                        e11.printStackTrace();
                        throw th;
                    }
                }
                if (e != 0) {
                    e.close();
                }
                if (bufferedReader != null) {
                    bufferedReader.close();
                }
                throw th;
            }
        } catch (FileNotFoundException e12) {
            e = e12;
            bufferedReader = null;
            e3 = e;
            e = bufferedReader;
            e3.printStackTrace();
            if (fileInputStream != null) {
            }
            if (e != 0) {
            }
            if (bufferedReader != null) {
            }
            return d;
        } catch (IOException e13) {
            e = e13;
            bufferedReader = null;
            e2 = e;
            e = bufferedReader;
            e2.printStackTrace();
            if (fileInputStream != null) {
            }
            if (e != 0) {
            }
            if (bufferedReader != null) {
            }
            return d;
        } catch (SecurityException unused4) {
            e = 0;
            bufferedReader = null;
        } catch (Throwable th4) {
            th = th4;
            bufferedReader = null;
            th = th;
            e = bufferedReader;
            if (fileInputStream != null) {
            }
            if (e != 0) {
            }
            if (bufferedReader != null) {
            }
            throw th;
        }
        return d;
    }

    public static void setMockGDPAndroid(boolean mock) {
        mockGDPAndroid = mock;
    }

    public boolean checkBackground() {
        return new BackGround().checkBackgroundSafe();
    }

    public int getBattery() {
        return new BatteryLevel().getBatteryLevelSafe();
    }

    public int getCpuClock() {
        return new CPUMaxFreqKHz().getCPUMaxFreqKHzSafe();
    }

    public int getCpuCores() {
        return new NumberOfCpuCores().getNumberOfCpuCoresSafe();
    }

    public int getCpuTemperature() {
        return new CPUTemperature().getCpuTemperatureSafe();
    }

    /* JADX WARN: Not initialized variable reg: 4, insn: 0x0091: MOVE (r3 I:??[OBJECT, ARRAY]) = (r4 I:??[OBJECT, ARRAY]), block:B:37:0x0091 */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0094 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public String getCpuVendor() throws Throwable {
        FileReader fileReader;
        IOException e;
        FileNotFoundException e2;
        FileReader fileReader2;
        String line;
        String str = "";
        FileReader fileReader3 = null;
        try {
            try {
                try {
                    fileReader = new FileReader("/proc/cpuinfo");
                    try {
                        BufferedReader bufferedReader = new BufferedReader(fileReader);
                        do {
                            line = bufferedReader.readLine();
                            if (line != null) {
                                if (line.contains("Hardware")) {
                                    break;
                                }
                            } else {
                                break;
                            }
                        } while (!line.contains("hardware"));
                        str = line.split(":\\s+", 2)[1];
                        fileReader.close();
                        fileReader.close();
                    } catch (FileNotFoundException e3) {
                        e2 = e3;
                        Logging.e(TAG, "getCpuName failed, no /proc/cpuinfo found in system", e2);
                        if (fileReader != null) {
                            fileReader.close();
                        }
                        return (getSocName() + " " + str + " " + Build.HARDWARE).trim().toLowerCase();
                    } catch (IOException e4) {
                        e = e4;
                        Logging.e(TAG, "getCpuName failed,", e);
                        if (fileReader != null) {
                            fileReader.close();
                        }
                        return (getSocName() + " " + str + " " + Build.HARDWARE).trim().toLowerCase();
                    }
                } catch (Throwable th) {
                    th = th;
                    fileReader3 = fileReader2;
                    if (fileReader3 != null) {
                        try {
                            fileReader3.close();
                        } catch (IOException e5) {
                            Logging.e(TAG, "failed to close proc file", e5);
                        }
                    }
                    throw th;
                }
            } catch (FileNotFoundException e6) {
                fileReader = null;
                e2 = e6;
            } catch (IOException e7) {
                fileReader = null;
                e = e7;
            } catch (Throwable th2) {
                th = th2;
                if (fileReader3 != null) {
                }
                throw th;
            }
        } catch (IOException e8) {
            Logging.e(TAG, "failed to close proc file", e8);
        }
        return (getSocName() + " " + str + " " + Build.HARDWARE).trim().toLowerCase();
    }

    public String getGpuRenderer() {
        return this.mGpuRenderer;
    }

    public String getGpuVendor() {
        return this.mGpuVendor;
    }

    public int getOsVersion() {
        return Build.VERSION.SDK_INT;
    }

    public int getRam() {
        return new TotalMemory().getTotalMemorySafe();
    }
}
