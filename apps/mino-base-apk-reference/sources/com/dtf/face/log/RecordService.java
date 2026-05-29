package com.dtf.face.log;

import android.content.Context;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.Process;
import android.text.TextUtils;
import android.util.Pair;
import baseverify.d;
import com.alibaba.fastjson.JSONObject;
import com.dtf.face.ToygerConfig;
import com.dtf.face.api.IDTCrashCallback;
import com.dtf.face.config.AndroidClientConfig;
import com.dtf.face.config.AndroidDocConfig;
import com.dtf.face.network.APICallback;
import com.dtf.face.network.BizRequestProxy;
import com.dtf.face.thread.ThreadControl;
import com.dtf.face.utils.ClientConfigUtil;
import com.dtf.face.utils.FileUtil;
import com.dtf.face.utils.MiscUtil;
import com.dtf.face.utils.MobileUtil;
import io.rong.imlib.cloudcontroller.CloudGlobalMacro;
import io.rong.imlib.stats.StatsDataManager;
import java.io.File;
import java.io.FilenameFilter;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;

/* loaded from: classes.dex */
public class RecordService {
    private static final int MAX_RECORD_COUNT = 10;
    private Context ctx;
    private String initUUID;
    private String logFilePath;
    private String netType;
    private String ocrUUID;
    private String osVersion;
    private String phoneLanguage;
    private String phoneType;
    private String screenMetrix;
    private String sessionId;
    private String verifyUUID;
    private String zimId;
    private static RecordService s_instance = new RecordService();
    public static boolean NEED_FILE_LOG = false;
    public static String FILE_LOG_SUBPATH = "/dtf_log/";
    public static String FILE_LOG_SUBPATH_CLOSE = "/dtf_log_close/";
    public static String LOG_UPLOAD_COUNT_PATH = "/dtf_log_count/";
    private String publicParam = "JTdCJTdE";
    private String bisToken = "";
    private boolean isZimEnd = true;
    private Map<String, List<String>> logsMap = new ConcurrentHashMap();
    private String currentLogFileName = "";
    private boolean isInited = false;
    private long logUploadInterval = 0;
    private int logUploadRepeats = 0;
    private final Handler handler = new Handler(Looper.getMainLooper());
    private final Runnable rLogUpload = new Runnable() { // from class: com.dtf.face.log.RecordService.1
        @Override // java.lang.Runnable
        public void run() {
            RecordService.this.flush(false);
            RecordService.access$010(RecordService.this);
            if (RecordService.this.logUploadRepeats > 0) {
                RecordService.this.handler.postDelayed(RecordService.this.rLogUpload, RecordService.this.logUploadInterval);
            } else {
                RecordService.this.handler.removeCallbacks(null);
            }
        }
    };

    public static /* synthetic */ int access$010(RecordService recordService) {
        int i = recordService.logUploadRepeats;
        recordService.logUploadRepeats = i - 1;
        return i;
    }

    public static RecordService getInstance() {
        return s_instance;
    }

    private int getLogUploadTryCount() {
        File[] fileArrListFiles = new File(this.ctx.getCacheDir(), LOG_UPLOAD_COUNT_PATH).listFiles(new FilenameFilter() { // from class: com.dtf.face.log.RecordService.2
            @Override // java.io.FilenameFilter
            public boolean accept(File file, String str) {
                return str.startsWith(StatsDataManager.COUNT);
            }
        });
        if (fileArrListFiles == null) {
            return 0;
        }
        return fileArrListFiles.length;
    }

    public static String getStackTraceString(Throwable th) {
        if (th == null) {
            return "";
        }
        Throwable cause = th;
        for (int i = 0; cause != null && i < 10; i++) {
            cause = cause.getCause();
        }
        StringWriter stringWriter = new StringWriter();
        PrintWriter printWriter = new PrintWriter(stringWriter);
        th.printStackTrace(printWriter);
        printWriter.flush();
        return stringWriter.toString();
    }

    private void initPublicParam(String str) {
        if (str != null) {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("packageName", (Object) str);
            jSONObject.put("processId", (Object) String.valueOf(Process.myPid()));
            this.publicParam = MiscUtil.base64Encode(jSONObject.toJSONString());
        } else {
            this.publicParam = "JTdCJTdE";
        }
        this.phoneType = Build.FINGERPRINT;
        this.osVersion = String.valueOf(Build.VERSION.SDK_INT);
        this.screenMetrix = MobileUtil.getDisplayMetrix(this.ctx);
        this.phoneLanguage = MobileUtil.getMobileLan();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void limitLogFileSize() {
        if (TextUtils.isEmpty(this.logFilePath)) {
            return;
        }
        File file = new File(this.logFilePath);
        if (file.exists()) {
            ArrayList arrayList = new ArrayList();
            int length = 0;
            for (String str : file.list()) {
                length = (int) (length + new File(this.logFilePath, str).length());
                arrayList.add(str);
            }
            if (length >= 1048576) {
                Collections.sort(arrayList);
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    File file2 = new File(this.logFilePath, (String) it.next());
                    if (file2.exists()) {
                        int length2 = (int) (length - file2.length());
                        FileUtil.deleteFile(file2);
                        length = length2;
                    }
                    if (length < 524288) {
                        return;
                    }
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void logUploadCountIncrement() {
        File file = new File(this.ctx.getCacheDir(), LOG_UPLOAD_COUNT_PATH);
        if (!file.exists()) {
            file.mkdir();
        }
        new File(file.getAbsolutePath() + "/count_" + System.currentTimeMillis()).mkdir();
    }

    private void recordEventEx(int i, String str, String str2, String... strArr) {
        String str3;
        String str4;
        if (i < ClientConfigUtil.getLogUploadLevel()) {
            return;
        }
        EventRecord eventRecord = new EventRecord();
        eventRecord.setLogLevel(String.valueOf(i));
        eventRecord.setActionName(str2);
        eventRecord.setSessionId(this.sessionId);
        eventRecord.setPhoneType(this.phoneType);
        eventRecord.setOsVersion(this.osVersion);
        eventRecord.setNetType(this.netType);
        eventRecord.setLanguage(this.phoneLanguage);
        eventRecord.setScreenMetrix(this.screenMetrix);
        if (str == null) {
            str = this.zimId;
        }
        if (TextUtils.isEmpty(str)) {
            str = this.sessionId;
        }
        eventRecord.setExtParam1(str);
        eventRecord.setExtParma2("0");
        eventRecord.setExtParam3("0");
        HashMap map = new HashMap();
        if (strArr != null && strArr.length % 2 == 0) {
            JSONObject jSONObject = new JSONObject();
            for (int i2 = 0; i2 < strArr.length - 1; i2 += 2) {
                jSONObject.put(strArr[i2], (Object) strArr[i2 + 1]);
            }
            String str5 = this.initUUID;
            if (str5 != null) {
                jSONObject.put("initTraceID", (Object) str5);
            }
            String str6 = this.ocrUUID;
            if (str6 != null) {
                jSONObject.put("ocrTraceID", (Object) str6);
            }
            String str7 = this.verifyUUID;
            if (str7 != null) {
                jSONObject.put("verifyTraceID", (Object) str7);
            }
            map.put("extParam", MiscUtil.base64Encode(jSONObject.toJSONString()));
        }
        map.put("logType", "BI_C_V1");
        map.put("publicParam", this.publicParam);
        map.put("zimId", str);
        map.put("uiVersion", "992");
        map.put(CloudGlobalMacro.CategoryUploadLogKey, "true");
        map.put("productName", "faceverfy");
        map.put("logPlanId", "DTF_FACE_LOGPLAN_V1");
        map.put("logModelVersion", "V1.0");
        map.put("zid", "NONE");
        if (TextUtils.isEmpty(this.bisToken)) {
            AndroidClientConfig androidClientConfig = ToygerConfig.getInstance().getAndroidClientConfig();
            AndroidDocConfig androidDocConfig = ToygerConfig.getInstance().getAndroidDocConfig();
            if (androidClientConfig != null && (str4 = androidClientConfig.token) != null) {
                this.bisToken = str4;
            }
            if (TextUtils.isEmpty(this.bisToken) && androidDocConfig != null && (str3 = androidDocConfig.token) != null) {
                this.bisToken = str3;
            }
        }
        map.put("bistoken", this.bisToken);
        map.put("bioType", "facedetect");
        map.put("keepUploadPage", "1");
        map.put("sceneId", "DtfID+Dtf+certify+face");
        StringBuilder sb = new StringBuilder();
        for (Map.Entry entry : map.entrySet()) {
            String str8 = (String) entry.getKey();
            String str9 = (String) entry.getValue();
            sb.append(str8);
            sb.append("=");
            sb.append(str9);
            sb.append("^");
        }
        String string = sb.toString();
        if (string.endsWith("^")) {
            string = string.substring(0, string.length() - 1);
        }
        eventRecord.setExtParam4(string);
        saveLog(eventRecord.toString());
        tryUpload(this.logsMap.get(this.currentLogFileName), this.currentLogFileName, this.isZimEnd, false, null);
    }

    private void saveLog(final String str) {
        if (this.logsMap.containsKey(this.currentLogFileName)) {
            List<String> list = this.logsMap.get(this.currentLogFileName);
            if (list != null) {
                list.add(str);
            }
        } else {
            CopyOnWriteArrayList copyOnWriteArrayList = new CopyOnWriteArrayList();
            copyOnWriteArrayList.add(str);
            this.logsMap.put(this.currentLogFileName, copyOnWriteArrayList);
        }
        if (NEED_FILE_LOG) {
            final File file = new File(this.logFilePath, this.currentLogFileName);
            synchronized (RecordService.class) {
                ThreadControl.runOnSingleThread(new Runnable() { // from class: com.dtf.face.log.RecordService.9
                    @Override // java.lang.Runnable
                    public void run() {
                        FileUtil.writeLine(file, str);
                    }
                });
            }
        }
    }

    private void tryUpload(List<String> list, String str, boolean z, boolean z2, final IDTCrashCallback iDTCrashCallback) {
        if (list != null) {
            if ((list.size() >= 10 || z) && list.size() > 0) {
                Map<String, Object> mapA = d.a(list, str, new APICallback<String>() { // from class: com.dtf.face.log.RecordService.7
                    @Override // com.dtf.face.network.APICallback
                    public void onError(String str2, String str3, String str4) {
                        IDTCrashCallback iDTCrashCallback2 = iDTCrashCallback;
                        if (iDTCrashCallback2 != null) {
                            iDTCrashCallback2.onError();
                        }
                    }

                    @Override // com.dtf.face.network.APICallback
                    public void onSuccess(String str2) {
                        FileUtil.deleteFile(RecordService.this.logFilePath + File.separator + str2);
                        IDTCrashCallback iDTCrashCallback2 = iDTCrashCallback;
                        if (iDTCrashCallback2 != null) {
                            iDTCrashCallback2.onSuccess();
                        }
                    }
                });
                BizRequestProxy.getInstance().zimUploadLog(mapA, (APICallback) ((HashMap) mapA).get("callback"));
                if (!z2) {
                    this.currentLogFileName = Long.toString(System.currentTimeMillis());
                }
                this.logsMap.remove(str);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void uploadFileLogs(String str) {
        List<String> listFileToList = FileUtil.fileToList(new File(this.logFilePath, str));
        int i = 0;
        while (i < listFileToList.size()) {
            int i2 = i + 10;
            tryUpload(i2 < listFileToList.size() ? listFileToList.subList(i, i2) : listFileToList.subList(i, listFileToList.size()), str, true, true, null);
            i = i2;
        }
    }

    public void flush(boolean z) {
        synchronized (RecordService.class) {
            if (z) {
                resetUUID();
                this.handler.removeCallbacks(this.rLogUpload);
                this.logUploadRepeats = 0;
                tryUpload(this.logsMap.get(this.currentLogFileName), this.currentLogFileName, true, false, null);
            } else {
                tryUpload(this.logsMap.get(this.currentLogFileName), this.currentLogFileName, true, false, null);
            }
        }
    }

    public String getSessionId() {
        if (TextUtils.isEmpty(this.sessionId)) {
            this.sessionId = UUID.randomUUID().toString().replace("-", "");
        }
        return this.sessionId;
    }

    public void init(Context context, String str) {
        this.ctx = context;
        this.zimId = str;
        this.sessionId = getSessionId();
        this.netType = MobileUtil.getNetworkType(context) + "|" + MobileUtil.getOperatorName(context);
        if (str != null) {
            this.isZimEnd = false;
        }
        resetUUID();
    }

    public void initLogEnv() {
        final File file = new File(this.ctx.getCacheDir(), FILE_LOG_SUBPATH_CLOSE);
        final File file2 = new File(this.ctx.getCacheDir(), FILE_LOG_SUBPATH);
        if (NEED_FILE_LOG) {
            if (!file2.exists() || file.exists()) {
                ThreadControl.runOnSingleThread(new Runnable() { // from class: com.dtf.face.log.RecordService.4
                    @Override // java.lang.Runnable
                    public void run() {
                        FileUtil.deleteDir(file);
                        FileUtil.mkDir(file2);
                    }
                });
            }
            final File file3 = new File(this.ctx.getCacheDir(), LOG_UPLOAD_COUNT_PATH);
            if (file3.exists() && file3.isDirectory()) {
                ThreadControl.runOnSingleThread(new Runnable() { // from class: com.dtf.face.log.RecordService.5
                    @Override // java.lang.Runnable
                    public void run() {
                        FileUtil.deleteDirChildren(file3.getAbsolutePath());
                    }
                });
            }
        } else if (!file.exists() || file2.exists()) {
            ThreadControl.runOnSingleThread(new Runnable() { // from class: com.dtf.face.log.RecordService.6
                @Override // java.lang.Runnable
                public void run() {
                    FileUtil.deleteDir(file2);
                    FileUtil.mkDir(file);
                }
            });
        }
        Pair<Integer, Long> logUploadTimerConfig = ClientConfigUtil.getLogUploadTimerConfig();
        this.logUploadRepeats = ((Integer) logUploadTimerConfig.first).intValue();
        long jLongValue = ((Long) logUploadTimerConfig.second).longValue() * 1000;
        this.logUploadInterval = jLongValue;
        if (this.logUploadRepeats <= 0 || jLongValue <= 0) {
            return;
        }
        this.handler.postDelayed(this.rLogUpload, jLongValue);
    }

    public void initNeedFileLog() {
        ThreadControl.runOnSingleThread(new Runnable() { // from class: com.dtf.face.log.RecordService.3
            @Override // java.lang.Runnable
            public void run() {
                RecordService.NEED_FILE_LOG = new File(RecordService.this.ctx.getCacheDir(), RecordService.FILE_LOG_SUBPATH).exists();
                File file = new File(RecordService.this.ctx.getCacheDir(), RecordService.FILE_LOG_SUBPATH);
                RecordService.this.logFilePath = file.getAbsolutePath();
                if (RecordService.NEED_FILE_LOG) {
                    if (file.exists()) {
                        RecordService.this.limitLogFileSize();
                    } else {
                        file.mkdir();
                    }
                }
            }
        });
    }

    public void initSDK(Context context, String str) {
        this.ctx = context;
        initPublicParam(str);
        initNeedFileLog();
        this.currentLogFileName = Long.toString(System.currentTimeMillis());
        init(context, null);
        this.isInited = true;
    }

    public void recordDTEvent(String str, String... strArr) {
        recordEvent(4, str, strArr);
    }

    public void recordEvent(int i, String str, String... strArr) {
        synchronized (RecordService.class) {
            recordEventEx(i, null, str, strArr);
        }
    }

    public void recordEventCustomZimId(String str) {
        recordEventEx(4, str, "customZimId", new String[0]);
    }

    public void recordException(Throwable th) {
        RecordService recordService = getInstance();
        String[] strArr = new String[4];
        strArr[0] = "exception";
        strArr[1] = getStackTraceString(th);
        strArr[2] = RecordConst.LOG_ERR_MSG;
        strArr[3] = (th == null || TextUtils.isEmpty(th.getMessage())) ? "Null" : th.getMessage();
        recordService.recordEvent(4, "FaceVerify", strArr);
    }

    public void reportCrash(IDTCrashCallback iDTCrashCallback) {
        synchronized (RecordService.class) {
            tryUpload(this.logsMap.get(this.currentLogFileName), this.currentLogFileName, true, false, iDTCrashCallback);
        }
    }

    public void reportLogs() {
        if (getLogUploadTryCount() < 3) {
            uploadHistoryFileLog();
        }
        if (this.zimId == null) {
            tryUpload(this.logsMap.get(this.currentLogFileName), this.currentLogFileName, !NEED_FILE_LOG, false, null);
        }
    }

    public void resetLogFilePath() {
        if (ToygerConfig.getInstance().isAntDigital()) {
            FILE_LOG_SUBPATH = "/dtf_log/";
            FILE_LOG_SUBPATH_CLOSE = "/dtf_log_close/";
            LOG_UPLOAD_COUNT_PATH = "/dtf_log_count/";
        } else {
            FILE_LOG_SUBPATH = "/aliyun_log/";
            FILE_LOG_SUBPATH_CLOSE = "/aliyun_log_close/";
            LOG_UPLOAD_COUNT_PATH = "/aliyun_log_count/";
        }
    }

    public void resetUUID() {
        this.initUUID = null;
        this.verifyUUID = null;
        this.ocrUUID = null;
    }

    public void setInitUUID(String str) {
        this.initUUID = str;
    }

    public void setOcrUUID(String str) {
        if (this.ocrUUID == null) {
            this.ocrUUID = str;
        } else {
            this.ocrUUID += "#";
            this.ocrUUID += str;
        }
    }

    public void setVerifyUUID(String str) {
        this.verifyUUID = str;
    }

    public void uploadHistoryFileLog() {
        ThreadControl.runOnSingleThread(new Runnable() { // from class: com.dtf.face.log.RecordService.8
            @Override // java.lang.Runnable
            public void run() {
                RecordService.this.logUploadCountIncrement();
                String[] list = new File(RecordService.this.logFilePath).list();
                if (list != null) {
                    for (String str : list) {
                        if (str.compareTo(RecordService.this.currentLogFileName) < 0 && !RecordService.this.logsMap.containsKey(str)) {
                            RecordService.this.uploadFileLogs(str);
                        }
                    }
                }
            }
        });
    }

    public void zimEnd() {
        flush(true);
        this.isZimEnd = true;
    }
}
