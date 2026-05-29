package io.agora.utils2.internal;

import android.app.ActivityManager;
import android.app.Application;
import android.content.BroadcastReceiver;
import android.content.ContentResolver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.res.AssetFileDescriptor;
import android.hardware.display.DisplayManager;
import android.media.AudioManager;
import android.net.ConnectivityManager;
import android.net.DhcpInfo;
import android.net.LinkProperties;
import android.net.Network;
import android.net.NetworkInfo;
import android.net.NetworkRequest;
import android.net.Uri;
import android.net.wifi.WifiInfo;
import android.net.wifi.WifiManager;
import android.os.Build;
import android.os.Environment;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.ParcelFileDescriptor;
import android.os.Process;
import android.telephony.CellSignalStrength;
import android.telephony.CellSignalStrengthCdma;
import android.telephony.CellSignalStrengthGsm;
import android.telephony.CellSignalStrengthLte;
import android.telephony.CellSignalStrengthNr;
import android.telephony.CellSignalStrengthWcdma;
import android.telephony.PhoneStateListener;
import android.telephony.SignalStrength;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.util.Log;
import android.view.Display;
import android.view.OrientationEventListener;
import android.view.WindowManager;
import com.alipay.alipaysecuritysdk.common.config.Constant;
import io.agora.base.internal.ContextUtils;
import io.agora.base.internal.ThreadUtils;
import io.agora.rtc2.Constants;
import io.rong.rtslog.RtsLogConst;
import java.io.File;
import java.io.FileDescriptor;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.lang.ref.WeakReference;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.net.Inet4Address;
import java.net.Inet6Address;
import java.net.InetAddress;
import java.net.NetworkInterface;
import java.net.UnknownHostException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes2.dex */
public class CommonUtility {
    private static final int INTERNAL_UPDATE_ROTATION = 200;
    private static final String LENGTH_SEPARATOR_CHARACTER = "agora_length_&&_";
    private static final String OFFSET_SEPARATOR_CHARACTER = "agora_offset_&&_";
    public static final String PREFIX_ASSETS = "/assets/";
    public static final String PREFIX_URI = "content://";
    private static final String TAG = "CommonUtility";
    static final int UNKNOWN_BATTERY_PERCENTAGE = 255;
    private static final String URI_PROTOCOL_HEAD = "/proc/";
    private static boolean ignoreMonitor = false;
    private static Handler mProcessInfoHandler;
    private static volatile CommonUtility sInstance;
    private String lastLocalIp4;
    private String lastLocalIp6;
    private final WeakReference<Context> mContext;
    private String mExtraConnectivityFilterActionForTesting;
    private final Handler mHandler;
    private Listener mListener;
    private final ThreadUtils.ThreadChecker mThreadChecker;
    private ConnectivityManager.NetworkCallback mobileNetworkCallback = null;
    private volatile int mBatteryPercentage = 255;
    private boolean mDisposed = false;
    private volatile boolean mUpdateRotationTrigger = false;
    private volatile int lastOrientation = -1;
    private AgoraPhoneStateListener mPhoneStateListener = null;
    private ConnectionChangeBroadcastReceiver mConnectionBroadcastReceiver = null;
    private PowerChangeReceiver mPowerChangeReceiver = null;
    private ProcessLifecycleOwner mProcessLifecycleOwner = null;
    private OrientationEventListener mOrientationListener = null;
    private DisplayManager.DisplayListener mDisplayListener = null;
    private BroadcastReceiver mOrientationObserver = null;
    private int mLastOrientation = -1;
    private AtomicInteger reference = new AtomicInteger(0);
    private boolean shouldGetIp = true;
    private ArrayList<SystemEventListener> systemEventListeners = new ArrayList<>();
    private final Runnable rotationRunnable = new Runnable() { // from class: io.agora.utils2.internal.CommonUtility.10
        @Override // java.lang.Runnable
        public void run() {
            if (((Context) CommonUtility.this.mContext.get()) == null) {
                return;
            }
            CommonUtility.this.getDisplayRotation();
            CommonUtility.this.mUpdateRotationTrigger = false;
        }
    };

    static class AgoraPhoneStateListener extends PhoneStateListener {
        private final WeakReference<CommonUtility> mCommonUtilityRef;
        private final WeakReference<Handler> mHandlerRef;
        private SignalStrength mSignalStrength;
        private volatile boolean phoneStatusNeedResume = false;

        AgoraPhoneStateListener(CommonUtility commonUtility, Handler handler) {
            this.mCommonUtilityRef = new WeakReference<>(commonUtility);
            this.mHandlerRef = new WeakReference<>(handler);
        }

        private int invokeMethod(String methodName) {
            try {
                SignalStrength signalStrength = this.mSignalStrength;
                if (signalStrength != null) {
                    return ((Integer) signalStrength.getClass().getDeclaredMethod(methodName, new Class[0]).invoke(this.mSignalStrength, new Object[0])).intValue();
                }
            } catch (Exception unused) {
            }
            return 0;
        }

        void fillCellInfoByNetworkType(List<CellSignalStrength> cellInfoList, MediaNetworkInfo cellInfo) {
            int level;
            for (CellSignalStrength cellSignalStrength : cellInfoList) {
                if (cellSignalStrength instanceof CellSignalStrengthLte) {
                    CellSignalStrengthLte cellSignalStrengthLte = (CellSignalStrengthLte) cellSignalStrength;
                    cellInfo.rssi = cellSignalStrengthLte.getDbm();
                    cellInfo.signalLevel = cellSignalStrengthLte.getLevel();
                    cellInfo.snr = cellSignalStrengthLte.getRssnr();
                    return;
                }
                if ((cellSignalStrength instanceof CellSignalStrengthGsm) || (cellSignalStrength instanceof CellSignalStrengthCdma) || (cellSignalStrength instanceof CellSignalStrengthWcdma)) {
                    cellInfo.rssi = cellSignalStrength.getDbm();
                    level = cellSignalStrength.getLevel();
                    cellInfo.signalLevel = level;
                    return;
                } else if (Build.VERSION.SDK_INT >= 29 && (cellSignalStrength instanceof CellSignalStrengthNr)) {
                    CellSignalStrengthNr cellSignalStrengthNr = (CellSignalStrengthNr) cellSignalStrength;
                    cellInfo.rssi = cellSignalStrengthNr.getDbm();
                    level = cellSignalStrengthNr.getLevel();
                    cellInfo.signalLevel = level;
                    return;
                }
            }
        }

        void fillCellInfoHighLevel(MediaNetworkInfo cellInfo) throws NoSuchMethodException, SecurityException {
            SignalStrength signalStrength = this.mSignalStrength;
            if (signalStrength != null) {
                try {
                    Method declaredMethod = signalStrength.getClass().getDeclaredMethod("getCellSignalStrengths", new Class[0]);
                    if (declaredMethod != null) {
                        fillCellInfoByNetworkType((List) declaredMethod.invoke(this.mSignalStrength, new Object[0]), cellInfo);
                    }
                } catch (Exception unused) {
                    Logging.e(CommonUtility.TAG, "fillCellInfoHighLevel getDeclareMethod:getCellSignalStrengths failed! ");
                    fillCellInfoLowLevel(cellInfo);
                }
            }
        }

        public void fillCellInfoIfPossible(Context context, MediaNetworkInfo cellInfo) throws NoSuchMethodException, SecurityException {
            if (Build.VERSION.SDK_INT <= 28) {
                fillCellInfoLowLevel(cellInfo);
            } else {
                fillCellInfoHighLevel(cellInfo);
            }
        }

        void fillCellInfoLowLevel(MediaNetworkInfo cellInfo) {
            cellInfo.rssi = getRssi();
            cellInfo.signalLevel = getLevel();
        }

        public int getAsuLevel() {
            return invokeMethod("getAsuLevel");
        }

        public int getLevel() {
            return invokeMethod("getLevel");
        }

        public int getRssi() {
            return invokeMethod("getDbm");
        }

        @Override // android.telephony.PhoneStateListener
        public void onCallStateChanged(int state, String incomingNumber) {
            super.onCallStateChanged(state, incomingNumber);
            final CommonUtility commonUtility = this.mCommonUtilityRef.get();
            Handler handler = this.mHandlerRef.get();
            if (commonUtility == null || handler == null) {
                return;
            }
            if (state == 0) {
                if (this.phoneStatusNeedResume) {
                    this.phoneStatusNeedResume = false;
                    Logging.d(CommonUtility.TAG, "system phone call end delay 1000ms");
                    handler.postDelayed(new Runnable() { // from class: io.agora.utils2.internal.CommonUtility.AgoraPhoneStateListener.1
                        @Override // java.lang.Runnable
                        public void run() {
                            commonUtility.onAudioRoutingPhoneChanged(true, 22, 0);
                        }
                    }, 1000L);
                    return;
                }
                return;
            }
            if (state == 1) {
                Logging.d(CommonUtility.TAG, "system phone call ring");
                this.phoneStatusNeedResume = true;
                commonUtility.onAudioRoutingPhoneChanged(false, 22, 1);
            } else if (state == 2) {
                Logging.d(CommonUtility.TAG, "system phone call start");
                this.phoneStatusNeedResume = true;
                commonUtility.onAudioRoutingPhoneChanged(false, 22, 2);
            }
        }

        @Override // android.telephony.PhoneStateListener
        public void onSignalStrengthsChanged(SignalStrength signalStrength) {
            super.onSignalStrengthsChanged(signalStrength);
            this.mSignalStrength = signalStrength;
        }
    }

    public static class AndroidContextInfo {
        public String configDir;
        public String dataDir;
        public String device;
        public String deviceInfo;
        public String manufacturer;
        public String pkgName;
        public String pluginDir;
        public String systemInfo;

        public String getConfigDir() {
            return this.configDir;
        }

        public String getDataDir() {
            return this.dataDir;
        }

        public String getDevice() {
            return this.device;
        }

        public String getDeviceInfo() {
            return this.deviceInfo;
        }

        public String getManufacturer() {
            return this.manufacturer;
        }

        public String getPkgName() {
            return this.pkgName;
        }

        public String getPluginDir() {
            return this.pluginDir;
        }

        public String getSystemInfo() {
            return this.systemInfo;
        }
    }

    interface Listener {
        void onAudioRoutingPhoneChanged(boolean enableAudio, int event, int arg);

        void onDispose();

        void onForegroundChanged(boolean isForeground);

        void onNetworkChange(MediaNetworkInfo networkInfo);
    }

    public static class MediaNetworkInfo {
        String localIp4 = "";
        String gatewayIp4 = "";
        String localIp6 = "";
        String gatewayIp6 = "";
        int networkType = -1;
        int networkSubtype = -1;
        int signalLevel = 0;
        int rssi = 0;
        int snr = -100;
        ArrayList<String> dnsList = null;
        int linkspeed = 0;
        int frequency = 0;
        ArrayList<String> ifconfigs = null;

        public int getAsu() {
            return this.snr;
        }

        public ArrayList<String> getDnsList() {
            return this.dnsList;
        }

        public int getFrequency() {
            return this.frequency;
        }

        public String getGatewayIp4() {
            return this.gatewayIp4;
        }

        public String getGatewayIp6() {
            return this.gatewayIp6;
        }

        public int getLinkspeed() {
            return this.linkspeed;
        }

        public String getLocalIp4() {
            return this.localIp4;
        }

        public String getLocalIp6() {
            return this.localIp6;
        }

        public int getNetworkSubtype() {
            return this.networkSubtype;
        }

        public int getNetworkType() {
            return this.networkType;
        }

        public int getRssi() {
            return this.rssi;
        }

        public int getSignalLevel() {
            return this.signalLevel;
        }

        public ArrayList<String> getVpnIfconfigs() {
            return this.ifconfigs;
        }
    }

    public interface SystemEventListener {
        void onAddressBound(String addr);

        void onAudioRoutingPhoneChanged(boolean enableAudio, int event, int arg);

        void onForegroundChanged(boolean isForeground);

        void onGravityOriChange(int mOrientation);

        void onNetworkChange(MediaNetworkInfo networkInfo);
    }

    private CommonUtility(Context context) {
        Logging.d(TAG, "constructor()");
        this.mContext = new WeakReference<>(context);
        this.mThreadChecker = new ThreadUtils.ThreadChecker();
        HandlerThread handlerThread = new HandlerThread("UtilityThread");
        handlerThread.start();
        Handler handler = new Handler(handlerThread.getLooper());
        this.mHandler = handler;
        handler.post(new Runnable() { // from class: io.agora.utils2.internal.CommonUtility.1
            @Override // java.lang.Runnable
            public void run() {
                CommonUtility.this.startMonitor();
            }
        });
    }

    private CommonUtility(Context context, long handle) {
        Logging.d(TAG, "constructor()");
        this.mContext = new WeakReference<>(context);
        this.mThreadChecker = new ThreadUtils.ThreadChecker();
        HandlerThread handlerThread = new HandlerThread("UtilityThread");
        handlerThread.start();
        Handler handler = new Handler(handlerThread.getLooper());
        this.mHandler = handler;
        handler.post(new Runnable() { // from class: io.agora.utils2.internal.CommonUtility.2
            @Override // java.lang.Runnable
            public void run() {
                CommonUtility.this.startMonitor();
            }
        });
    }

    static boolean checkAccessNetworkState(Context context) {
        return context != null && context.checkPermission("android.permission.ACCESS_NETWORK_STATE", Process.myPid(), Process.myUid()) == 0;
    }

    static boolean checkAccessWifiState(Context context) {
        return context != null && context.checkPermission("android.permission.ACCESS_WIFI_STATE", Process.myPid(), Process.myUid()) == 0;
    }

    private void disableDisplayListener() {
        Context context = this.mContext.get();
        if (context == null) {
            return;
        }
        DisplayManager displayManager = (DisplayManager) context.getSystemService("display");
        if (displayManager != null) {
            displayManager.unregisterDisplayListener(this.mDisplayListener);
            this.mDisplayListener = null;
        }
        Logging.d(TAG, "[disableDisplayListener] done!");
    }

    private void enableDisplayListener(Context context) {
        DisplayManager displayManager;
        if (context == null || this.mDisplayListener != null || (displayManager = (DisplayManager) context.getSystemService("display")) == null) {
            return;
        }
        DisplayManager.DisplayListener displayListener = new DisplayManager.DisplayListener() { // from class: io.agora.utils2.internal.CommonUtility.9
            @Override // android.hardware.display.DisplayManager.DisplayListener
            public void onDisplayAdded(int displayId) {
            }

            @Override // android.hardware.display.DisplayManager.DisplayListener
            public void onDisplayChanged(int displayId) {
                Log.d(CommonUtility.TAG, "VideoCaptureCamera onDisplayChanged");
                CommonUtility.this.updateOrientationManual();
            }

            @Override // android.hardware.display.DisplayManager.DisplayListener
            public void onDisplayRemoved(int displayId) {
            }
        };
        this.mDisplayListener = displayListener;
        displayManager.registerDisplayListener(displayListener, this.mHandler);
        Logging.d(TAG, "[enableDisplayListener] done!");
    }

    private static void fillWifiInfoIfPossible(Context context, MediaNetworkInfo ni) {
        DhcpInfo dhcpInfo;
        int i;
        InetAddress inetAddressIntToInetAddress;
        if (!checkAccessWifiState(context)) {
            Logging.w(TAG, "fail to fillWifiInfo, permission ACCESS_WIFI_STATE not granted");
            return;
        }
        WifiManager wifiManager = (WifiManager) context.getSystemService("wifi");
        WifiInfo connectionInfo = null;
        try {
            dhcpInfo = wifiManager.getDhcpInfo();
        } catch (Exception e) {
            Logging.e(TAG, "exception occured when getDhcpInfo: " + e);
            dhcpInfo = null;
        }
        if (dhcpInfo != null && (inetAddressIntToInetAddress = intToInetAddress(dhcpInfo.gateway)) != null) {
            ni.gatewayIp4 = inetAddressIntToInetAddress.getHostAddress();
        }
        try {
            connectionInfo = wifiManager.getConnectionInfo();
        } catch (Exception e2) {
            Logging.e(TAG, "exception occured when getConnectionInfo: " + e2);
        }
        if (connectionInfo == null) {
            Logging.w(TAG, "fail to fillWifiInfo, wifiInfo null");
            return;
        }
        ni.rssi = connectionInfo.getRssi();
        ni.signalLevel = WifiManager.calculateSignalLevel(ni.rssi, 5);
        ni.linkspeed = connectionInfo.getLinkSpeed();
        int frequency = connectionInfo.getFrequency();
        ni.frequency = frequency;
        if (frequency >= 5000) {
            i = 101;
        } else if (frequency < 2400) {
            return;
        } else {
            i = 100;
        }
        ni.networkSubtype = i;
    }

    public static int getAndroidVersion() {
        return Build.VERSION.SDK_INT;
    }

    private static String getAppPrivateStorageDir(Context context) {
        File externalFilesDir;
        return (!"mounted".equals(Environment.getExternalStorageState()) || (externalFilesDir = context.getExternalFilesDir(null)) == null) ? context.getFilesDir().getAbsolutePath() : externalFilesDir.getAbsolutePath();
    }

    public static String getAssetsFilePath(Context context, String str) throws Throwable {
        String str2;
        AssetFileDescriptor assetFileDescriptorOpenFd;
        int fd;
        AssetFileDescriptor assetFileDescriptor = null;
        String str3 = null;
        assetFileDescriptor = null;
        if (context == null || TextUtils.isEmpty(str)) {
            Logging.e(TAG, "getAssetsFilePath failed for init error");
            return null;
        }
        try {
            try {
                assetFileDescriptorOpenFd = context.getAssets().openFd(str.substring(str.indexOf("/assets/") + 8));
            } catch (Exception e) {
                e = e;
                str2 = null;
            }
        } catch (Throwable th) {
            th = th;
        }
        try {
            fd = ParcelFileDescriptor.dup(assetFileDescriptorOpenFd.getFileDescriptor()).getFd();
        } catch (Exception e2) {
            e = e2;
            String str4 = str3;
            assetFileDescriptor = assetFileDescriptorOpenFd;
            str2 = str4;
            e.printStackTrace();
            if (assetFileDescriptor != null) {
                try {
                    assetFileDescriptor.close();
                } catch (IOException e3) {
                    e3.printStackTrace();
                }
            }
            str3 = str2;
            Logging.d(TAG, "getAssetsFilePath is: " + str3);
            return str3;
        } catch (Throwable th2) {
            th = th2;
            assetFileDescriptor = assetFileDescriptorOpenFd;
            if (assetFileDescriptor != null) {
                try {
                    assetFileDescriptor.close();
                } catch (IOException e4) {
                    e4.printStackTrace();
                }
            }
            throw th;
        }
        if (fd < 0) {
            if (assetFileDescriptorOpenFd != null) {
                try {
                    assetFileDescriptorOpenFd.close();
                } catch (IOException e5) {
                    e5.printStackTrace();
                }
            }
            return null;
        }
        str3 = "/assets/" + fd + OFFSET_SEPARATOR_CHARACTER + assetFileDescriptorOpenFd.getStartOffset() + LENGTH_SEPARATOR_CHARACTER + assetFileDescriptorOpenFd.getDeclaredLength();
        Logging.d(TAG, "getAssetsFilePath for init offset:" + assetFileDescriptorOpenFd.getStartOffset() + RtsLogConst.COMMA + assetFileDescriptorOpenFd.getDeclaredLength());
        if (assetFileDescriptorOpenFd != null) {
            try {
                assetFileDescriptorOpenFd.close();
            } catch (IOException e6) {
                e6.printStackTrace();
            }
        }
        Logging.d(TAG, "getAssetsFilePath is: " + str3);
        return str3;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0040 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0041  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0075 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static String getContentFilePath(Context context, Uri uri) throws Throwable {
        AssetFileDescriptor assetFileDescriptorOpenAssetFileDescriptor;
        int fd;
        AssetFileDescriptor assetFileDescriptor = null;
        if (context == null || uri == null) {
            Logging.e(TAG, "getContentFilePath failed for init error");
            return null;
        }
        ContentResolver contentResolver = context.getContentResolver();
        try {
            try {
                assetFileDescriptorOpenAssetFileDescriptor = contentResolver.openAssetFileDescriptor(uri, "r");
                try {
                    fd = ParcelFileDescriptor.dup(assetFileDescriptorOpenAssetFileDescriptor.getFileDescriptor()).getFd();
                    contentResolver = assetFileDescriptorOpenAssetFileDescriptor;
                    if (assetFileDescriptorOpenAssetFileDescriptor != null) {
                        try {
                            assetFileDescriptorOpenAssetFileDescriptor.close();
                            contentResolver = assetFileDescriptorOpenAssetFileDescriptor;
                        } catch (IOException e) {
                            e.printStackTrace();
                            contentResolver = e;
                        }
                    }
                } catch (Exception e2) {
                    e = e2;
                    e.printStackTrace();
                    ContentResolver contentResolver2 = assetFileDescriptorOpenAssetFileDescriptor;
                    if (assetFileDescriptorOpenAssetFileDescriptor != null) {
                        try {
                            assetFileDescriptorOpenAssetFileDescriptor.close();
                            contentResolver2 = assetFileDescriptorOpenAssetFileDescriptor;
                        } catch (IOException e3) {
                            e3.printStackTrace();
                            contentResolver2 = e3;
                        }
                    }
                    fd = -1;
                    contentResolver = contentResolver2;
                    if (fd >= 0) {
                    }
                }
            } catch (Throwable th) {
                th = th;
                assetFileDescriptor = contentResolver;
                if (assetFileDescriptor != null) {
                    try {
                        assetFileDescriptor.close();
                    } catch (IOException e4) {
                        e4.printStackTrace();
                    }
                }
                throw th;
            }
        } catch (Exception e5) {
            e = e5;
            assetFileDescriptorOpenAssetFileDescriptor = null;
        } catch (Throwable th2) {
            th = th2;
            if (assetFileDescriptor != null) {
            }
            throw th;
        }
        if (fd >= 0) {
            return null;
        }
        String str = URI_PROTOCOL_HEAD + Process.myPid() + "/fd/" + fd;
        Logging.d(TAG, "getContentFilePath is: " + str);
        return str;
    }

    public static AndroidContextInfo getContextInfo(Context context) {
        if (context == null) {
            Logging.w(TAG, "fail to getContextInfo, context null");
            return null;
        }
        AndroidContextInfo androidContextInfo = new AndroidContextInfo();
        androidContextInfo.device = DeviceUtils.getDeviceId();
        androidContextInfo.configDir = getAppPrivateStorageDir(context);
        androidContextInfo.dataDir = context.getCacheDir().getAbsolutePath();
        androidContextInfo.pluginDir = context.getApplicationInfo().nativeLibraryDir;
        androidContextInfo.deviceInfo = DeviceUtils.getDeviceInfo();
        androidContextInfo.systemInfo = DeviceUtils.getSystemInfo();
        androidContextInfo.manufacturer = DeviceUtils.getManufacturer();
        androidContextInfo.pkgName = context.getPackageName();
        return androidContextInfo;
    }

    public static int getCpuTemperature() {
        return DeviceUtils.getCpuTemperature();
    }

    public static int[] getDisplayMetrics() {
        Display defaultDisplay;
        Context applicationContext = ContextUtils.getApplicationContext();
        if (applicationContext == null) {
            return new int[]{0, 0};
        }
        WindowManager windowManager = (WindowManager) applicationContext.getSystemService("window");
        DisplayMetrics displayMetrics = new DisplayMetrics();
        if (windowManager != null && (defaultDisplay = windowManager.getDefaultDisplay()) != null) {
            defaultDisplay.getRealMetrics(displayMetrics);
            Logging.d(TAG, "getDisplayMetrics widthPixel: " + displayMetrics.heightPixels + " , heightPixel: " + displayMetrics.widthPixels);
            return new int[]{displayMetrics.widthPixels, displayMetrics.heightPixels};
        }
        return new int[]{0, 0};
    }

    public static float[] getDisplayXYDpi() {
        Display defaultDisplay;
        Context applicationContext = ContextUtils.getApplicationContext();
        if (applicationContext == null) {
            return new float[]{0.0f, 0.0f};
        }
        WindowManager windowManager = (WindowManager) applicationContext.getSystemService("window");
        DisplayMetrics displayMetrics = new DisplayMetrics();
        if (windowManager != null && (defaultDisplay = windowManager.getDefaultDisplay()) != null) {
            defaultDisplay.getRealMetrics(displayMetrics);
            Logging.d(TAG, "getDisplayXYDpi xdpi: " + displayMetrics.xdpi + " , ydpi: " + displayMetrics.ydpi);
            return new float[]{displayMetrics.xdpi, displayMetrics.ydpi};
        }
        return new float[]{0.0f, 0.0f};
    }

    public static CommonUtility getInstance(Context context) {
        if (sInstance == null) {
            synchronized (CommonUtility.class) {
                if (sInstance == null) {
                    sInstance = new CommonUtility(context);
                }
            }
        }
        sInstance.reference.getAndIncrement();
        return sInstance;
    }

    private static String getIpAddressByType(InetAddress addr, boolean is_ipv4, StringBuilder first_local_ip) {
        if (is_ipv4 && (addr instanceof Inet4Address)) {
            String publicIpAddress = getPublicIpAddress(addr);
            if (!TextUtils.isEmpty(publicIpAddress) && first_local_ip.length() == 0) {
                first_local_ip.append(publicIpAddress);
            }
            return publicIpAddress;
        }
        if (is_ipv4 || !(addr instanceof Inet6Address)) {
            return null;
        }
        String publicIpAddress2 = getPublicIpAddress(addr);
        if (!TextUtils.isEmpty(publicIpAddress2) && first_local_ip.length() == 0) {
            first_local_ip.append(publicIpAddress2);
        }
        return publicIpAddress2;
    }

    public static String getLocalHost(boolean is_ipv4) {
        try {
            ArrayList<NetworkInterface> list = Collections.list(NetworkInterface.getNetworkInterfaces());
            StringBuilder sb = new StringBuilder();
            for (NetworkInterface networkInterface : list) {
                if (!networkInterface.getName().startsWith("usb")) {
                    Iterator it = Collections.list(networkInterface.getInetAddresses()).iterator();
                    while (it.hasNext()) {
                        String ipAddressByType = getIpAddressByType((InetAddress) it.next(), is_ipv4, sb);
                        if (!TextUtils.isEmpty(ipAddressByType)) {
                            return ipAddressByType;
                        }
                    }
                }
            }
            if (sb.length() > 0) {
                return sb.toString();
            }
            return null;
        } catch (Exception e) {
            Logging.w(TAG, "fail to getLocalHost", e);
            return null;
        }
    }

    public static String[] getLocalHostList() {
        try {
            ArrayList<NetworkInterface> list = Collections.list(NetworkInterface.getNetworkInterfaces());
            ArrayList arrayList = new ArrayList();
            for (NetworkInterface networkInterface : list) {
                String name = networkInterface.getName();
                if (!name.startsWith("usb")) {
                    Iterator it = Collections.list(networkInterface.getInetAddresses()).iterator();
                    while (it.hasNext()) {
                        String strInetAddressToIpAddress = inetAddressToIpAddress((InetAddress) it.next());
                        if (!TextUtils.isEmpty(strInetAddressToIpAddress)) {
                            arrayList.add(strInetAddressToIpAddress + "+" + name);
                        }
                    }
                }
            }
            if (arrayList.isEmpty()) {
                return null;
            }
            String[] strArr = new String[arrayList.size()];
            Iterator it2 = arrayList.iterator();
            int i = 0;
            while (it2.hasNext()) {
                strArr[i] = (String) it2.next();
                i++;
            }
            return strArr;
        } catch (Exception e) {
            Logging.w(TAG, "fail to getLocalHostList", e);
            return null;
        }
    }

    private MediaNetworkInfo getNetworkInfo(Context context) throws NoSuchMethodException, SecurityException {
        StringBuilder sb;
        MediaNetworkInfo mediaNetworkInfo = new MediaNetworkInfo();
        if (!checkAccessNetworkState(context)) {
            Logging.w(TAG, "fail to getNetworkInfo, permission ACCESS_NETWORK_STATE not granted");
            return mediaNetworkInfo;
        }
        if (this.shouldGetIp) {
            this.lastLocalIp4 = getLocalHost(true);
            this.lastLocalIp6 = getLocalHost(false);
            this.shouldGetIp = false;
        }
        if (!TextUtils.isEmpty(this.lastLocalIp4)) {
            mediaNetworkInfo.localIp4 = this.lastLocalIp4;
        }
        if (!TextUtils.isEmpty(this.lastLocalIp6)) {
            mediaNetworkInfo.localIp6 = this.lastLocalIp6;
        }
        NetworkInfo networkInfo = Connectivity.getNetworkInfo(context);
        mediaNetworkInfo.networkType = Connectivity.getNetworkType(networkInfo);
        if (networkInfo != null) {
            mediaNetworkInfo.networkSubtype = networkInfo.getSubtype();
        }
        mediaNetworkInfo.dnsList = Connectivity.getDnsList();
        if (mediaNetworkInfo.networkType != 2) {
            AgoraPhoneStateListener agoraPhoneStateListener = this.mPhoneStateListener;
            if (agoraPhoneStateListener != null) {
                agoraPhoneStateListener.fillCellInfoIfPossible(context, mediaNetworkInfo);
                sb = new StringBuilder("networkType from Phone State Listener， rssi = ");
            }
            mediaNetworkInfo.ifconfigs = getVpnIfconfigs();
            return mediaNetworkInfo;
        }
        fillWifiInfoIfPossible(context, mediaNetworkInfo);
        sb = new StringBuilder("networkType from WIFI, rssi = ");
        Logging.d(TAG, sb.append(mediaNetworkInfo.rssi).append(" level = ").append(mediaNetworkInfo.signalLevel).toString());
        mediaNetworkInfo.ifconfigs = getVpnIfconfigs();
        return mediaNetworkInfo;
    }

    private static String getPublicIpAddress(InetAddress address) {
        if (address.isLoopbackAddress() || address.isLinkLocalAddress() || address.isAnyLocalAddress()) {
            return null;
        }
        return address.getHostAddress();
    }

    private int getRotationByDM() {
        Display display;
        DisplayManager displayManager = ContextUtils.getApplicationContext() != null ? (DisplayManager) ContextUtils.getApplicationContext().getSystemService("display") : null;
        if (displayManager == null || (display = displayManager.getDisplay(0)) == null) {
            return -1;
        }
        return display.getRotation();
    }

    private int getRotationByWM() {
        Display defaultDisplay;
        WindowManager windowManager = ContextUtils.getApplicationContext() != null ? (WindowManager) ContextUtils.getApplicationContext().getSystemService("window") : null;
        if (windowManager == null || (defaultDisplay = windowManager.getDefaultDisplay()) == null) {
            return 0;
        }
        return defaultDisplay.getRotation();
    }

    private static String getSystemProperty(String name) throws Exception {
        Class<?> cls = Class.forName("android.os.SystemProperties");
        return (String) cls.getMethod("get", String.class).invoke(cls, name);
    }

    public static Object getSystemService(Context context, String serviceName) {
        return context.getSystemService(serviceName);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String inetAddressToIpAddress(InetAddress address) {
        if (address.isLoopbackAddress()) {
            return null;
        }
        if (address instanceof Inet4Address) {
            return ((Inet4Address) address).getHostAddress();
        }
        boolean z = address instanceof Inet6Address;
        return null;
    }

    private static InetAddress intToInetAddress(int hostAddress) {
        try {
            return InetAddress.getByAddress(new byte[]{(byte) (hostAddress & 255), (byte) ((hostAddress >> 8) & 255), (byte) ((hostAddress >> 16) & 255), (byte) ((hostAddress >> 24) & 255)});
        } catch (UnknownHostException unused) {
            return null;
        }
    }

    public static boolean isAppInForeground() {
        final ActivityManager.RunningAppProcessInfo runningAppProcessInfo = new ActivityManager.RunningAppProcessInfo();
        final CountDownLatch countDownLatch = new CountDownLatch(1);
        Runnable runnable = new Runnable() { // from class: io.agora.utils2.internal.CommonUtility.8
            @Override // java.lang.Runnable
            public void run() {
                try {
                    ActivityManager.getMyMemoryState(runningAppProcessInfo);
                } catch (Exception e) {
                    Logging.e(CommonUtility.TAG, "get App InForeground state failed.", e);
                }
                countDownLatch.countDown();
            }
        };
        if (mProcessInfoHandler == null) {
            HandlerThread handlerThread = new HandlerThread("processInfo");
            handlerThread.start();
            mProcessInfoHandler = new Handler(handlerThread.getLooper());
        }
        mProcessInfoHandler.post(runnable);
        if (ThreadUtils.awaitUninterruptibly(countDownLatch, 100L)) {
            return runningAppProcessInfo.importance == 100 || runningAppProcessInfo.importance == 200;
        }
        Logging.e(TAG, "get App InForeground state timeout.");
        mProcessInfoHandler.removeCallbacksAndMessages(null);
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x003c  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0066  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean isSimulator() {
        String str;
        boolean zContains;
        int i;
        try {
            str = Build.MANUFACTURER;
            try {
                zContains = str.toLowerCase().contains("netease");
                try {
                    Logging.d(TAG, "manufacturer = " + str);
                    i = zContains;
                } catch (Exception unused) {
                    Logging.e(TAG, "get manufacturer info fail.");
                    i = zContains;
                    int i2 = i;
                    if (isSimulatorProperty()) {
                    }
                    if (Build.VERSION.SDK_INT > 28) {
                    }
                    return false;
                }
            } catch (Exception unused2) {
                zContains = false;
                Logging.e(TAG, "get manufacturer info fail.");
                i = zContains;
                int i22 = i;
                if (isSimulatorProperty()) {
                }
                if (Build.VERSION.SDK_INT > 28) {
                }
                return false;
            }
        } catch (Exception unused3) {
            str = "";
        }
        int i222 = i;
        if (isSimulatorProperty()) {
            i222 = i + 1;
        }
        if (Build.VERSION.SDK_INT > 28) {
            if ((!"nokia".equalsIgnoreCase(str) || (!"Nokia_N1".equalsIgnoreCase(Build.DEVICE) && !"N1".equalsIgnoreCase(Build.MODEL))) && i222 > 0 && !str.toLowerCase().contains("welldo")) {
                return true;
            }
        } else if (("".toLowerCase().equals("unknown") || i222 > 0) && !str.toLowerCase().contains("welldo")) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(13:0|2|63|3|(10:79|5|(0)(1:10)|75|11|(3:73|13|(2:15|(1:17)))(0)|20|(4:(1:27)|69|28|(3:65|30|(5:32|(1:34)|71|37|(3:67|39|(5:41|(1:43)|77|46|(3:48|(1:50)|52)(0))(0))(0))(0))(0))(1:53)|54|(1:81)(2:57|58))|7|75|11|(0)(0)|20|(0)(0)|54|(0)(0)) */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x004a, code lost:
    
        r8 = "";
     */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0047  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00a9  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00ba A[Catch: Exception -> 0x00c3, TRY_LEAVE, TryCatch #7 {Exception -> 0x00c3, blocks: (B:46:0x00b2, B:48:0x00ba), top: B:77:0x00b2 }] */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00cb  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x011e  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x009b A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:73:0x002f A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:81:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static boolean isSimulatorProperty() {
        String systemProperty;
        int i;
        String property;
        String str;
        String systemProperty2;
        String systemProperty3;
        String systemProperty4 = "";
        String str2 = Build.MANUFACTURER;
        try {
            systemProperty = getSystemProperty("ro.hardware");
        } catch (Exception unused) {
            systemProperty = "";
        }
        if (systemProperty != null) {
            try {
            } catch (Exception unused2) {
                Logging.e(TAG, "get property hardware fail.");
                i = 0;
                property = System.getProperty("os.arch");
                if (property != null) {
                }
                if (Build.VERSION.SDK_INT <= 28) {
                }
                Logging.d(TAG, "suspectCount = " + i + ", hardware = " + systemProperty + ", arch = " + property + ", baseBandVersion = , buildFlavor = " + systemProperty4 + ", productBoard = " + systemProperty2 + ", boardPlatform = " + str + ", manufacturer = " + str2);
                if (i <= 0) {
                }
            }
            if (!systemProperty.toLowerCase().equals("intel")) {
                i = 0;
            }
            property = System.getProperty("os.arch");
            if (property != null) {
                try {
                    if (property.toLowerCase().equals("i686")) {
                        if (!str2.toLowerCase().contains("asus")) {
                            i++;
                        }
                    }
                } catch (Exception unused3) {
                    Logging.e(TAG, "get property arch fail.");
                    if (Build.VERSION.SDK_INT <= 28) {
                    }
                    Logging.d(TAG, "suspectCount = " + i + ", hardware = " + systemProperty + ", arch = " + property + ", baseBandVersion = , buildFlavor = " + systemProperty4 + ", productBoard = " + systemProperty2 + ", boardPlatform = " + str + ", manufacturer = " + str2);
                    if (i <= 0) {
                    }
                }
            }
            if (Build.VERSION.SDK_INT <= 28) {
                if (systemProperty == null || systemProperty.toLowerCase().contains("ttvm") || systemProperty.toLowerCase().contains("nox")) {
                    i++;
                }
                try {
                    systemProperty3 = getSystemProperty("ro.build.flavor");
                } catch (Exception unused4) {
                    systemProperty3 = "";
                }
                if (systemProperty3 != null) {
                    try {
                    } catch (Exception unused5) {
                        Logging.e(TAG, "get property buildFlavor fail.");
                        try {
                            systemProperty2 = getSystemProperty("ro.product.board");
                            if (systemProperty2 == null) {
                            }
                        } catch (Exception unused6) {
                            systemProperty2 = "";
                        }
                        Logging.d(TAG, "suspectCount = " + i + ", hardware = " + systemProperty + ", arch = " + property + ", baseBandVersion = , buildFlavor = " + systemProperty4 + ", productBoard = " + systemProperty2 + ", boardPlatform = " + str + ", manufacturer = " + str2);
                        if (i <= 0) {
                        }
                    }
                    if (!systemProperty3.contains("vbox")) {
                        if (systemProperty3.contains("sdk_gphone")) {
                            i++;
                        }
                        systemProperty2 = getSystemProperty("ro.product.board");
                        if (systemProperty2 == null) {
                            try {
                            } catch (Exception unused7) {
                                Logging.e(TAG, "get property productBoard fail.");
                                try {
                                    systemProperty4 = getSystemProperty("ro.board.platform");
                                    if (systemProperty4 == null) {
                                    }
                                } catch (Exception unused8) {
                                    Logging.e(TAG, "get property boardPlatform fail.");
                                }
                                Logging.d(TAG, "suspectCount = " + i + ", hardware = " + systemProperty + ", arch = " + property + ", baseBandVersion = , buildFlavor = " + systemProperty4 + ", productBoard = " + systemProperty2 + ", boardPlatform = " + str + ", manufacturer = " + str2);
                                if (i <= 0) {
                                }
                            }
                            if (!systemProperty2.contains(Constant.SDK_OS)) {
                                if (systemProperty2.contains("goldfish")) {
                                    i++;
                                }
                                systemProperty4 = getSystemProperty("ro.board.platform");
                                if (systemProperty4 == null) {
                                    if (systemProperty4.contains(Constant.SDK_OS)) {
                                        i++;
                                    }
                                    str = systemProperty4;
                                    systemProperty4 = systemProperty3;
                                }
                            }
                        }
                    }
                }
            } else {
                str = "";
                systemProperty2 = str;
            }
            Logging.d(TAG, "suspectCount = " + i + ", hardware = " + systemProperty + ", arch = " + property + ", baseBandVersion = , buildFlavor = " + systemProperty4 + ", productBoard = " + systemProperty2 + ", boardPlatform = " + str + ", manufacturer = " + str2);
            return i <= 0;
        }
        i = 1;
        property = System.getProperty("os.arch");
        if (property != null) {
        }
        if (Build.VERSION.SDK_INT <= 28) {
        }
        Logging.d(TAG, "suspectCount = " + i + ", hardware = " + systemProperty + ", arch = " + property + ", baseBandVersion = , buildFlavor = " + systemProperty4 + ", productBoard = " + systemProperty2 + ", boardPlatform = " + str + ", manufacturer = " + str2);
        if (i <= 0) {
        }
    }

    public static int isSpeakerphoneEnabled(Context context) {
        if (context != null) {
            return ((AudioManager) context.getSystemService("audio")).isSpeakerphoneOn() ? 1 : 0;
        }
        Logging.w(TAG, "fail to isSpeakerphoneEnabled, context null");
        return -1;
    }

    private void monitorOrientationChange(Context context, boolean enable) {
        if (enable) {
            enableDisplayListener(context);
            regiseterBroadcaster(context);
        } else {
            disableDisplayListener();
            unregisterBroadcaster(context);
        }
    }

    private void regiseterBroadcaster(Context context) {
        if (context != null && this.mOrientationObserver == null) {
            this.mOrientationObserver = new BroadcastReceiver() { // from class: io.agora.utils2.internal.CommonUtility.11
                @Override // android.content.BroadcastReceiver
                public void onReceive(Context context2, Intent intent) {
                    if (intent.getAction().equals("android.intent.action.CONFIGURATION_CHANGED")) {
                        Log.d(CommonUtility.TAG, "VideoCaptureCamera OrientationObserver");
                        CommonUtility.this.updateOrientationManual();
                    }
                }
            };
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("android.intent.action.CONFIGURATION_CHANGED");
            context.registerReceiver(this.mOrientationObserver, intentFilter);
            Logging.d(TAG, "[regiseterBroadcaster] done!");
        }
    }

    public static int safeLoadLibrary(String path) {
        if (TextUtils.isEmpty(path)) {
            return -2;
        }
        int i = -1;
        try {
            System.loadLibrary(path);
            i = 0;
        } catch (NullPointerException | SecurityException | Exception | UnsatisfiedLinkError unused) {
        }
        if (i != 0) {
            Log.i(TAG, "failed to load library: " + path);
        }
        return i;
    }

    public static void setIgnoreMonitor(boolean ignore) {
        ignoreMonitor = ignore;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void stopMonitor() {
        Logging.d(TAG, "stopMonitor()");
        Context context = this.mContext.get();
        if (context == null) {
            return;
        }
        try {
            if (this.mPhoneStateListener != null) {
                ((TelephonyManager) context.getSystemService("phone")).listen(this.mPhoneStateListener, 0);
                this.mPhoneStateListener = null;
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        try {
            if (this.mobileNetworkCallback != null) {
                ((ConnectivityManager) context.getSystemService("connectivity")).unregisterNetworkCallback(this.mobileNetworkCallback);
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
        try {
            ConnectionChangeBroadcastReceiver connectionChangeBroadcastReceiver = this.mConnectionBroadcastReceiver;
            if (connectionChangeBroadcastReceiver != null) {
                context.unregisterReceiver(connectionChangeBroadcastReceiver);
                this.mConnectionBroadcastReceiver = null;
            }
        } catch (Exception e3) {
            e3.printStackTrace();
        }
        try {
            PowerChangeReceiver powerChangeReceiver = this.mPowerChangeReceiver;
            if (powerChangeReceiver != null) {
                context.unregisterReceiver(powerChangeReceiver);
                this.mPowerChangeReceiver = null;
            }
        } catch (Exception e4) {
            e4.printStackTrace();
        }
        try {
            if (this.mProcessLifecycleOwner != null) {
                ((Application) context.getApplicationContext()).unregisterActivityLifecycleCallbacks(this.mProcessLifecycleOwner);
                this.mProcessLifecycleOwner = null;
            }
        } catch (Exception e5) {
            Logging.e(TAG, "unregister ProcessLifecycleOwner failed ", e5);
        }
        try {
            monitorOrientationChange(context, false);
        } catch (Exception e6) {
            Logging.e(TAG, "Unable to monitorOrientationChange, ", e6);
        }
        closeGravityMonitor();
    }

    private void unregisterBroadcaster(Context context) {
        BroadcastReceiver broadcastReceiver;
        if (context == null || (broadcastReceiver = this.mOrientationObserver) == null) {
            return;
        }
        context.unregisterReceiver(broadcastReceiver);
        Logging.d(TAG, "[unregisterBroadcaster] done!");
    }

    public int VPNBehindAddress() {
        Context context = this.mContext.get();
        if (context == null) {
            return 1;
        }
        return Connectivity.VPNBehindAddress(context);
    }

    public void bindSocket2Network(final int socketfd, String address) {
        final ConnectivityManager connectivityManager = (ConnectivityManager) this.mContext.get().getSystemService("connectivity");
        NetworkRequest networkRequestBuild = new NetworkRequest.Builder().addTransportType(0).build();
        final String string = address.toString();
        ConnectivityManager.NetworkCallback networkCallback = this.mobileNetworkCallback;
        if (networkCallback != null) {
            connectivityManager.unregisterNetworkCallback(networkCallback);
        }
        ConnectivityManager.NetworkCallback networkCallback2 = new ConnectivityManager.NetworkCallback() { // from class: io.agora.utils2.internal.CommonUtility.6
            @Override // android.net.ConnectivityManager.NetworkCallback
            public void onAvailable(Network network) throws IllegalAccessException, NoSuchFieldException, IOException, IllegalArgumentException {
                LinkProperties linkProperties = connectivityManager.getLinkProperties(network);
                if (linkProperties == null || linkProperties.getLinkAddresses().isEmpty()) {
                    Logging.e(CommonUtility.TAG, "onAvailable: prop is null or empty!");
                    return;
                }
                String strInetAddressToIpAddress = CommonUtility.inetAddressToIpAddress(linkProperties.getLinkAddresses().get(0).getAddress());
                if (strInetAddressToIpAddress == null || !strInetAddressToIpAddress.equals(string)) {
                    return;
                }
                Logging.d(CommonUtility.TAG, "start bindSocket2Network");
                Logging.d(CommonUtility.TAG, "addressInner" + string);
                FileDescriptor fileDescriptor = new FileDescriptor();
                try {
                    Field declaredField = FileDescriptor.class.getDeclaredField("descriptor");
                    declaredField.setAccessible(true);
                    declaredField.setInt(fileDescriptor, socketfd);
                    network.bindSocket(fileDescriptor);
                    this.notifyAddressBound(string);
                    Logging.d(CommonUtility.TAG, "bindSocket2Network success: network" + network + "+socketfd" + socketfd);
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        };
        this.mobileNetworkCallback = networkCallback2;
        try {
            connectivityManager.requestNetwork(networkRequestBuild, networkCallback2);
        } catch (Exception e) {
            this.mobileNetworkCallback = null;
            Logging.e(TAG, "requestNetwork failed " + e.toString());
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0012 A[PHI: r1
  0x0012: PHI (r1v2 int) = (r1v0 int), (r1v3 int), (r1v4 int) binds: [B:10:0x0010, B:24:0x0030, B:17:0x0021] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0015  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0024  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public int checkOrientation(int orientation) {
        if (orientation == -1) {
            return -1;
        }
        if (orientation > 340 || orientation < 20) {
            int i = this.mLastOrientation;
            int i2 = Constants.VIDEO_ORIENTATION_270;
            if (i != 270) {
                this.mLastOrientation = i2;
            } else if (orientation <= 70 || orientation >= 110) {
                if (orientation > 160 && orientation < 200) {
                    i2 = 90;
                    if (this.mLastOrientation != 90) {
                    }
                }
                if (orientation > 250 && orientation < 290 && this.mLastOrientation != 0) {
                    this.mLastOrientation = 0;
                }
            } else {
                i2 = 180;
                if (this.mLastOrientation != 180) {
                }
            }
        }
        synchronized (this) {
            Iterator<SystemEventListener> it = this.systemEventListeners.iterator();
            while (it.hasNext()) {
                it.next().onGravityOriChange(this.mLastOrientation);
            }
        }
        return this.mLastOrientation;
    }

    public int closeGravityMonitor() {
        OrientationEventListener orientationEventListener;
        if (this.mContext.get() == null) {
            return -1;
        }
        try {
            orientationEventListener = this.mOrientationListener;
        } catch (Exception e) {
            Logging.e(TAG, "Unable to close OrientationEventListener, ", e);
        }
        if (orientationEventListener == null) {
            Logging.e(TAG, "[closeGravityMonitor] mOrientationListener is null!");
            return -1;
        }
        orientationEventListener.disable();
        this.mOrientationListener = null;
        Logging.d(TAG, "[closeGravityMonitor] done!");
        return 0;
    }

    public void dispose() throws InterruptedException {
        if (sInstance == null || sInstance.reference.decrementAndGet() > 0) {
            return;
        }
        this.mThreadChecker.checkIsOnValidThread();
        if (this.mDisposed) {
            return;
        }
        this.mDisposed = true;
        Logging.d(TAG, "dispose()");
        this.mHandler.post(new Runnable() { // from class: io.agora.utils2.internal.CommonUtility.3
            @Override // java.lang.Runnable
            public void run() {
                CommonUtility.this.stopMonitor();
            }
        });
        Handler handler = mProcessInfoHandler;
        if (handler != null) {
            handler.post(new Runnable() { // from class: io.agora.utils2.internal.CommonUtility.4
                @Override // java.lang.Runnable
                public void run() {
                    CommonUtility.mProcessInfoHandler.getLooper().quit();
                    Handler unused = CommonUtility.mProcessInfoHandler = null;
                }
            });
        }
        final CountDownLatch countDownLatch = new CountDownLatch(1);
        this.mHandler.post(new Runnable() { // from class: io.agora.utils2.internal.CommonUtility.5
            @Override // java.lang.Runnable
            public void run() {
                countDownLatch.countDown();
                CommonUtility.this.mHandler.getLooper().quit();
            }
        });
        try {
            countDownLatch.await();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        Listener listener = this.mListener;
        if (listener != null) {
            listener.onDispose();
        }
        synchronized (this) {
            this.systemEventListeners.clear();
        }
        synchronized (CommonUtility.class) {
            sInstance = null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00d0 A[Catch: IOException -> 0x00cc, TRY_LEAVE, TryCatch #5 {IOException -> 0x00cc, blocks: (B:66:0x00c8, B:70:0x00d0), top: B:80:0x00c8 }] */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00c8 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r0v11, types: [java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r0v13 */
    /* JADX WARN: Type inference failed for: r0v14 */
    /* JADX WARN: Type inference failed for: r0v4, types: [boolean] */
    /* JADX WARN: Type inference failed for: r0v7 */
    /* JADX WARN: Type inference failed for: r7v1 */
    /* JADX WARN: Type inference failed for: r7v14 */
    /* JADX WARN: Type inference failed for: r7v21 */
    /* JADX WARN: Type inference failed for: r7v5, types: [java.io.FileOutputStream] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public String getAssetsCacheFile(Context context, String str, String str2) throws Throwable {
        ?? r7;
        FileOutputStream fileOutputStream;
        InputStream inputStream;
        FileOutputStream fileOutputStream2;
        InputStream inputStream2;
        Logging.d(TAG, "getAssetsCacheFile filePath: " + str);
        ?? StartsWith = str.startsWith(PREFIX_URI);
        File file = new File(context.getCacheDir(), str2);
        InputStream inputStream3 = null;
        try {
            if (file.exists()) {
                file.delete();
            }
            try {
                try {
                    StartsWith = StartsWith != 0 ? new FileInputStream(context.getContentResolver().openFileDescriptor(Uri.parse(str), "r").getFileDescriptor()) : context.getAssets().open(str);
                } catch (Throwable th) {
                    th = th;
                }
            } catch (IOException e) {
                e = e;
                fileOutputStream2 = null;
                inputStream2 = null;
            } catch (SecurityException e2) {
                e = e2;
                fileOutputStream = null;
                inputStream = null;
            } catch (Throwable th2) {
                th = th2;
                r7 = 0;
            }
            try {
                FileOutputStream fileOutputStream3 = new FileOutputStream(file);
                try {
                    byte[] bArr = new byte[1024];
                    while (true) {
                        int i = StartsWith.read(bArr);
                        if (i <= 0) {
                            break;
                        }
                        fileOutputStream3.write(bArr, 0, i);
                    }
                    if (StartsWith != 0) {
                        try {
                            StartsWith.close();
                        } catch (IOException e3) {
                            e3.printStackTrace();
                        }
                    }
                    fileOutputStream3.close();
                    return file.getAbsolutePath();
                } catch (IOException e4) {
                    fileOutputStream2 = fileOutputStream3;
                    e = e4;
                    inputStream2 = StartsWith;
                    e.printStackTrace();
                    if (inputStream2 != null) {
                        try {
                            inputStream2.close();
                        } catch (IOException e5) {
                            e5.printStackTrace();
                            return null;
                        }
                    }
                    if (fileOutputStream2 != null) {
                        fileOutputStream2.close();
                    }
                    return null;
                } catch (SecurityException e6) {
                    fileOutputStream = fileOutputStream3;
                    e = e6;
                    inputStream = StartsWith;
                    e.printStackTrace();
                    if (inputStream != null) {
                        try {
                            inputStream.close();
                        } catch (IOException e7) {
                            e7.printStackTrace();
                            return null;
                        }
                    }
                    if (fileOutputStream != null) {
                        fileOutputStream.close();
                    }
                    return null;
                } catch (Throwable th3) {
                    inputStream3 = StartsWith;
                    r7 = fileOutputStream3;
                    th = th3;
                    if (inputStream3 != null) {
                        try {
                            inputStream3.close();
                        } catch (IOException e8) {
                            e8.printStackTrace();
                            throw th;
                        }
                    }
                    if (r7 != 0) {
                        r7.close();
                    }
                    throw th;
                }
            } catch (IOException e9) {
                e = e9;
                fileOutputStream2 = null;
                inputStream2 = StartsWith;
            } catch (SecurityException e10) {
                e = e10;
                fileOutputStream = null;
                inputStream = StartsWith;
            } catch (Throwable th4) {
                th = th4;
                str = null;
                inputStream3 = StartsWith;
                r7 = str;
                if (inputStream3 != null) {
                }
                if (r7 != 0) {
                }
                throw th;
            }
        } catch (SecurityException e11) {
            e11.printStackTrace();
            return null;
        }
    }

    public int getBatteryLifePercent() {
        if (this.mContext.get() != null) {
            return this.mBatteryPercentage;
        }
        return 255;
    }

    public int getDisplayRotation() {
        if (!this.mUpdateRotationTrigger && this.lastOrientation != -1) {
            return this.lastOrientation;
        }
        int rotationByDM = getRotationByDM();
        if (rotationByDM < 0) {
            rotationByDM = getRotationByWM();
        }
        this.lastOrientation = rotationByDM;
        Log.d(TAG, "VideoCaptureCamera getDisplayRotation: " + rotationByDM);
        return rotationByDM;
    }

    Handler getHandler() {
        return this.mHandler;
    }

    public MediaNetworkInfo getNetworkInfo() {
        Context context = this.mContext.get();
        if (context != null) {
            return getNetworkInfo(context);
        }
        return null;
    }

    public int getNetworkType() {
        Context context = this.mContext.get();
        if (context == null) {
            return -1;
        }
        if (checkAccessNetworkState(context)) {
            return Connectivity.getNetworkType(context);
        }
        Logging.w(TAG, "fail to getNetworkType, permission ACCESS_NETWORK_STATE not granted");
        return -1;
    }

    ProcessLifecycleOwner getProcessLifecycleOwner() {
        return this.mProcessLifecycleOwner;
    }

    public String getRealFilePath(Context context, String url) {
        if (context == null || TextUtils.isEmpty(url)) {
            Logging.e(TAG, "getRealFilePath failed for init error");
            return "";
        }
        String assetsFilePath = url.startsWith("/assets/") ? getAssetsFilePath(context, url) : url.startsWith(PREFIX_URI) ? getContentFilePath(context, Uri.parse(url)) : null;
        return assetsFilePath != null ? assetsFilePath : "";
    }

    public ArrayList<String> getVpnIfconfigs() {
        ArrayList<String> arrayList = new ArrayList<>();
        try {
            Iterator it = Collections.list(NetworkInterface.getNetworkInterfaces()).iterator();
            while (it.hasNext()) {
                String name = ((NetworkInterface) it.next()).getName();
                if (name.contains("tun") || name.contains("ppp") || name.contains("ipsec") || name.contains("tap")) {
                    arrayList.add(name);
                }
            }
        } catch (Exception e) {
            Logging.e(TAG, "Fail to get network interfaces array list. ", e);
        }
        return arrayList;
    }

    public void notifyAddressBound(String addr) {
        synchronized (this) {
            Iterator<SystemEventListener> it = this.systemEventListeners.iterator();
            while (it.hasNext()) {
                it.next().onAddressBound(addr);
            }
        }
    }

    void onAudioRoutingPhoneChanged(final boolean enableAudio, final int event, final int arg) {
        if (this.mDisposed) {
            return;
        }
        Logging.d(TAG, "onAudioRoutingPhoneChanged() enableAudio:" + enableAudio + ", event:" + event + ", arg: " + arg);
        synchronized (this) {
            Iterator<SystemEventListener> it = this.systemEventListeners.iterator();
            while (it.hasNext()) {
                SystemEventListener next = it.next();
                Log.d(TAG, "onAudioRoutingPhoneChanged: " + next.getClass().getName());
                next.onAudioRoutingPhoneChanged(enableAudio, event, arg);
            }
        }
        Listener listener = this.mListener;
        if (listener != null) {
            listener.onAudioRoutingPhoneChanged(enableAudio, event, arg);
        }
    }

    void onForegroundChanged(boolean foreground) {
        Log.d(TAG, "onForegroundChanged() " + foreground);
        if (this.mDisposed) {
            return;
        }
        Listener listener = this.mListener;
        if (listener != null) {
            listener.onForegroundChanged(foreground);
        }
        synchronized (this) {
            Iterator<SystemEventListener> it = this.systemEventListeners.iterator();
            while (it.hasNext()) {
                it.next().onForegroundChanged(foreground);
            }
        }
    }

    void onNetworkChange() {
        if (this.mDisposed) {
            return;
        }
        this.shouldGetIp = true;
        Logging.d(TAG, "onNetworkChange()");
        MediaNetworkInfo networkInfo = getNetworkInfo(this.mContext.get());
        synchronized (this) {
            Iterator<SystemEventListener> it = this.systemEventListeners.iterator();
            while (it.hasNext()) {
                SystemEventListener next = it.next();
                Log.d(TAG, "onNetworkChange: " + next.getClass().getName());
                next.onNetworkChange(networkInfo);
            }
        }
        Listener listener = this.mListener;
        if (listener != null) {
            listener.onNetworkChange(networkInfo);
        }
    }

    void onPowerChange(int batteryPercentage) {
        Logging.d(TAG, "onPowerChange() " + batteryPercentage);
        this.mBatteryPercentage = batteryPercentage;
    }

    public void registerSystemEventListener(SystemEventListener eventListener) {
        Log.d(TAG, "registerSystemEventListener: " + eventListener.getClass().getName());
        if (eventListener == null) {
            return;
        }
        synchronized (this) {
            if (this.systemEventListeners.contains(eventListener)) {
                return;
            }
            this.systemEventListeners.add(eventListener);
        }
    }

    void setExtraConnectionActionForTesting(String action) {
        this.mExtraConnectivityFilterActionForTesting = action;
    }

    void setListener(Listener listener) {
        this.mListener = listener;
    }

    public int setupGravityMonitor() {
        Context context = this.mContext.get();
        if (context == null) {
            return -1;
        }
        try {
            if (this.mOrientationListener == null) {
                this.mOrientationListener = new OrientationEventListener(context, 2) { // from class: io.agora.utils2.internal.CommonUtility.7
                    @Override // android.view.OrientationEventListener
                    public void onOrientationChanged(int orientation) {
                        if (orientation == -1) {
                            return;
                        }
                        CommonUtility.this.checkOrientation(orientation);
                    }
                };
            }
            this.mOrientationListener.enable();
            Logging.d(TAG, "[setupGravityMonitor] done!");
        } catch (Exception e) {
            Logging.e(TAG, "Unable to create OrientationEventListener, ", e);
        }
        return -1;
    }

    void startMonitor() {
        Logging.d(TAG, "startMonitor()");
        if (ignoreMonitor) {
            Logging.e(TAG, "ignoreMonitor in simulator, just for ut");
            return;
        }
        Context context = this.mContext.get();
        if (context == null) {
            return;
        }
        try {
            this.mPhoneStateListener = new AgoraPhoneStateListener(this, this.mHandler);
            ((TelephonyManager) context.getSystemService("phone")).listen(this.mPhoneStateListener, 288);
        } catch (Exception e) {
            Logging.e(TAG, "Unable to create PhoneStateListener, ", e);
        }
        try {
            ConnectionChangeBroadcastReceiver connectionChangeBroadcastReceiver = new ConnectionChangeBroadcastReceiver(this);
            this.mConnectionBroadcastReceiver = connectionChangeBroadcastReceiver;
            context.registerReceiver(connectionChangeBroadcastReceiver, new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE"));
            if (!TextUtils.isEmpty(this.mExtraConnectivityFilterActionForTesting)) {
                context.registerReceiver(this.mConnectionBroadcastReceiver, new IntentFilter(this.mExtraConnectivityFilterActionForTesting));
            }
        } catch (Exception e2) {
            Logging.e(TAG, "Unable to create ConnectionChangeBroadcastReceiver, ", e2);
        }
        try {
            this.mPowerChangeReceiver = new PowerChangeReceiver(this);
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("android.intent.action.BATTERY_CHANGED");
            context.registerReceiver(this.mPowerChangeReceiver, intentFilter);
        } catch (Exception e3) {
            Logging.e(TAG, "Unable to create PowerChangeReceiver, ", e3);
        }
        try {
            this.mProcessLifecycleOwner = new ProcessLifecycleOwner(isAppInForeground(), this);
            ((Application) context.getApplicationContext()).registerActivityLifecycleCallbacks(this.mProcessLifecycleOwner);
        } catch (Exception e4) {
            Logging.e(TAG, "Unable to registerActivityLifecycleCallbacks, ", e4);
        }
        try {
            monitorOrientationChange(context, true);
        } catch (Exception e5) {
            Logging.e(TAG, "Unable to monitorOrientationChange, ", e5);
        }
    }

    public void unregisterSystemEventListener(SystemEventListener eventListener) {
        if (eventListener == null) {
            return;
        }
        synchronized (this) {
            if (this.systemEventListeners.contains(eventListener)) {
                this.systemEventListeners.remove(eventListener);
            }
        }
    }

    public void updateOrientationManual() {
        if (this.mHandler == null || this.mDisposed) {
            return;
        }
        this.mUpdateRotationTrigger = true;
        this.mHandler.postDelayed(this.rotationRunnable, 200L);
    }
}
