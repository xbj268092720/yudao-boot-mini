package io.rong.common.dlog;

import android.content.Context;
import android.os.Looper;
import android.os.Process;
import android.util.Log;
import com.alibaba.sdk.android.oss.signer.SignParameters;
import io.rong.common.rlog.RLog;
import io.rong.rtslog.RtsLogConst;
import java.util.Iterator;
import java.util.Vector;
import org.json.JSONException;
import org.json.JSONObject;

@Deprecated
/* loaded from: classes2.dex */
public class DLog {
    public static final int APP = 1;
    public static final int CON = 16;
    public static final int CRM = 64;
    public static final int CRS = 2048;
    public static final int D = 5;
    public static final int DEB = 1024;
    public static final int DET = 8;
    public static final int E = 2;
    public static final int ENV = 4;
    public static final int EPT = 8192;
    public static final int EXCEPTION_THROWN = -1000;
    public static final int F = 1;
    public static final int I = 4;
    public static final int LOG = 512;
    public static final int MED = 256;
    public static final int MSG = 128;
    public static final int NONE = 0;
    public static final int PTC = 2;
    public static final int RCO = 32;
    public static final int RTC = 4096;
    static final String TAG = "FwLog";
    public static final int V = 6;
    public static final int W = 3;
    private static DLogImp instance;
    private static ILogEventCallback logEventCallback;
    private static ILogListener logListener;
    private static Vector<LogEntry> lruLogCache = new Vector<>();

    public interface ILogEventCallback {
        int onGetProtocolLogStatus();

        void onLogEventFromSubProcess(long timestamp, int level, int type, String tag, String metaJson);

        void onRtLogEventFromSubProcess(long timestamp, int level, int type, String tag, String metaJson);

        void onSetLogMonitorEventFromSubProcess(int value);

        void onSetLogServer(String onlineServer, String offlineServer);

        void onSetTokenEventFromSubProcess(String token);

        void onSetUserIdEventFromSubProcess(String userId);
    }

    public interface ILogListener {
        void onLogEvent(String log);
    }

    public interface ILogUploadCallback {
        void onLogUploaded(int code);
    }

    public enum LogTag {
        A_INIT_O("A-init-O"),
        L_INIT_O("L-init-O"),
        A_APP_VER_S("A-app_ver-S"),
        A_SET_SERVER_O("A-set_server-O"),
        A_SET_STATISTIC_SERVER_O("A-set_statistic_server-O"),
        BIND_SERVICE_S("L-bind_service-S"),
        A_CONNECT_T("A-connect-T"),
        A_CONNECT_R("A-connect-R"),
        A_CONNECT_S("A-connect-S"),
        A_DISCONNECT_O("A-disconnect-O"),
        L_CONNECT_T("L-connect-T"),
        L_CONNECT_R("L-connect-R"),
        L_CONNECT_S("L-connect-S"),
        L_APP_STATE_S("L-app_state-S"),
        A_DELETE_MESSAGES_S("A-delete_messages-S"),
        L_DELETE_MESSAGES_S("L-delete_messages-S"),
        L_DECODE_MSG_E("L-decode_msg-E"),
        L_REGTYPE_E("L-regtype-E"),
        A_RECONNECT_T("A-reconnect-T"),
        A_RECONNECT_R("A-reconnect-R"),
        A_RECONNECT_S("A-reconnect-S"),
        L_RECONNECT_T("L-reconnect-T"),
        L_RECONNECT_R("L-reconnect-R"),
        L_RECONNECT_S("L-reconnect-S"),
        L_GET_NAVI_T("L-get_navi-T"),
        L_GET_NAVI_R("L-get_navi-R"),
        L_GET_NAVI_S("L-get_navi-S"),
        L_ENV_S("L-Env-S"),
        L_DECODE_NAVI_S("L-decode_navi-S"),
        P_CONNECT_T("P-connect-T"),
        P_CONNECT_R("P-connect-R"),
        P_CONNECT_S("P-connect-S"),
        P_CONNECT_ENTRY_S("P-connect_entry-S"),
        P_SEND_MSG_S("P-send_msg-S"),
        P_DELETE_MSG_S("P-delete_msg-S"),
        P_PARSE_ERROR_S("P-parse_error-S"),
        P_RTCON_E("P-rtcon-E"),
        P_RTMSG_E("P-rtmsg-E"),
        P_RTTCP_E("P-rttcp-E"),
        P_CODE_C("P-code-C"),
        P_REASON_C("P-reason-C"),
        P_MORE_C("P-more-C"),
        L_NETWORK_CHANGED_S("L-network_changed-S"),
        L_PING_S("L-ping-S"),
        A_JOIN_CHATROOM_T("A-join_chatroom-T"),
        A_JOIN_CHATROOM_R("A-join_chatroom-R"),
        L_JOIN_CHATROOM_T("L-join_chatroom-T"),
        L_JOIN_CHATROOM_R("L-join_chatroom-R"),
        A_QUIT_CHATROOM_T("A-quit_chatroom-T"),
        A_QUIT_CHATROOM_R("A-quit_chatroom-R"),
        L_QUIT_CHATROOM_T("L-quit_chatroom-T"),
        L_QUIT_CHATROOM_R("L-quit_chatroom-R"),
        A_REJOIN_CHATROOM_T("A-rejoin_chatroom-T"),
        A_REJOIN_CHATROOM_R("A-rejoin_chatroom-R"),
        L_REJOIN_CHATROOM_T("L-rejoin_chatroom-T"),
        L_REJOIN_CHATROOM_R("L-rejoin_chatroom-R"),
        L_MEDIA_S("L-media-S"),
        L_CRASH_MAIN_TRB_F("L-crash_main_trb-F"),
        L_CRASH_MAIN_EPT_F("L-crash_main_ept-F"),
        L_CRASH_MAIN_EPT_E("L-crash_main_ept-E"),
        L_CRASH_IPC_TRB_F("L-crash_ipc_trb-F"),
        L_CRASH_IPC_EPT_F("L-crash_ipc_ept-F"),
        L_CRASH_IPC_RTM_F("L-crash_ipc_rtm-F"),
        L_CRASH_IPC_RMT_E("L-crash_ipc_rmt-E"),
        G_CRASH_E("G-crash-E"),
        G_GET_UPLOAD_CACHE_E("G-get_upload_cache-E"),
        G_UPLOAD_LOG_S("G-upload_log-S"),
        G_UPLOAD_LOG_E("G-upload_log-E"),
        G_UPLOAD_LOG_F("G-upload_log-F"),
        G_DROP_LOG_E("G-drop_log-E"),
        L_DOH_R("L-DoH-R"),
        L_DOH_T("L-DoH-T");

        private String tag;

        LogTag(String tag) {
            this.tag = tag;
        }

        public String getTag() {
            return this.tag;
        }
    }

    protected DLog() {
    }

    public static void init(Context context, String appKey, String sdkVer) {
        instance = new DLogImp(context, appKey, sdkVer);
        synchronized (DLog.class) {
            LogEntity.getInstance().setLogListener(logListener);
        }
    }

    public static void setCallbackInSubProcess(Context context, ILogEventCallback callback) {
        logEventCallback = callback;
    }

    public static void setLogMonitor(int value) {
        if (instance != null) {
            RLog.d(TAG, "setLogMonitor = " + value);
            if (value == 1) {
                value = 1610611711;
            } else if (value == 2) {
                value = 1879048191;
            }
            LogEntity.getInstance().setMonitorLevel(value >> 28);
            LogEntity.getInstance().setMonitorType(value & 268435455);
            return;
        }
        ILogEventCallback iLogEventCallback = logEventCallback;
        if (iLogEventCallback != null) {
            iLogEventCallback.onSetLogMonitorEventFromSubProcess(value);
        }
    }

    public static void setToken(String token) {
        if (token == null) {
            return;
        }
        if (instance != null) {
            LogEntity.getInstance().setToken(token);
            return;
        }
        ILogEventCallback iLogEventCallback = logEventCallback;
        if (iLogEventCallback != null) {
            iLogEventCallback.onSetTokenEventFromSubProcess(token);
        }
    }

    public static void setUserId(String userId) {
        if (userId == null) {
            return;
        }
        if (instance != null) {
            LogEntity.getInstance().setUserId(userId);
            return;
        }
        ILogEventCallback iLogEventCallback = logEventCallback;
        if (iLogEventCallback != null) {
            iLogEventCallback.onSetUserIdEventFromSubProcess(userId);
        }
    }

    public static void setConsoleLogLevel(int level) {
        if (instance != null) {
            LogEntity.getInstance().setConsoleLogLevel(level);
            return;
        }
        throw new RuntimeException("Cannot be set in sub process.");
    }

    public static synchronized void setLogListener(ILogListener listener) {
        if (instance != null) {
            LogEntity.getInstance().setLogListener(listener);
        } else {
            logListener = listener;
        }
    }

    public static void onProtocolLog(String log, boolean isHighLevel) throws JSONException {
        String[] strArrSplit = log.split(";;;");
        if (strArrSplit.length > 0) {
            String str = strArrSplit[0];
            if (str.equals(LogTag.P_CODE_C.getTag()) && strArrSplit.length == 3) {
                write(isHighLevel ? 4 : 5, 2, str, "action|code", strArrSplit[1], strArrSplit[2]);
                return;
            }
            if (str.equals(LogTag.P_REASON_C.getTag()) && strArrSplit.length == 3) {
                write(isHighLevel ? 4 : 5, 2, str, "action|reason", strArrSplit[1], strArrSplit[2]);
                return;
            } else if (str.equals(LogTag.P_MORE_C.getTag()) && strArrSplit.length == 4) {
                write(isHighLevel ? 4 : 5, 2, str, "action|code|reason", strArrSplit[1], strArrSplit[2], strArrSplit[3]);
                return;
            } else {
                write(1, 2, LogTag.P_PARSE_ERROR_S.getTag(), "content", log);
                return;
            }
        }
        write(1, 2, LogTag.P_PARSE_ERROR_S.getTag(), "content", log);
    }

    public static int getProtocolLogStatus() {
        if (instance != null) {
            if (LogEntity.getInstance().getLogMode() != 0 || LogEntity.getInstance().getMonitorLevel() == 6) {
                return 2;
            }
            if (LogEntity.getInstance().getMonitorLevel() >= 1 && LogEntity.getInstance().getMonitorLevel() <= 5) {
                return 1;
            }
        } else {
            ILogEventCallback iLogEventCallback = logEventCallback;
            if (iLogEventCallback != null) {
                return iLogEventCallback.onGetProtocolLogStatus();
            }
        }
        return 0;
    }

    public static void upload(ILogUploadCallback callback) {
        DLogImp dLogImp = instance;
        if (dLogImp != null) {
            dLogImp.uploadLog(callback);
        } else {
            RLog.e(TAG, "call upload() failed. instance == null");
        }
    }

    public static void write(int level, int type, String tag, String keys, Object... values) throws JSONException {
        write(System.currentTimeMillis(), level, type, tag, formatMetaJson(false, Process.myPid(), Thread.currentThread().getId(), Looper.getMainLooper().getThread().getId(), keys, values));
    }

    public static void write(long timestamp, int level, int type, String tag, String metaJson) {
        if (level == 1) {
            RLog.f(tag, metaJson);
            return;
        }
        if (level == 2) {
            RLog.e(tag, metaJson);
            return;
        }
        if (level == 3) {
            RLog.w(tag, metaJson);
            return;
        }
        if (level == 4) {
            RLog.i(tag, metaJson);
            return;
        }
        if (level == 5) {
            RLog.d(tag, metaJson);
        } else if (level == 6) {
            RLog.v(tag, metaJson);
        } else {
            RLog.i(tag, metaJson);
        }
    }

    private static void writeIPCLogFromCache() {
        if (lruLogCache.isEmpty()) {
            return;
        }
        Iterator<LogEntry> it = lruLogCache.iterator();
        while (it.hasNext()) {
            LogEntry next = it.next();
            logEventCallback.onLogEventFromSubProcess(next.getTimestamp(), next.getLevel(), next.getType(), next.getTag(), next.getMetaJson());
        }
        lruLogCache.clear();
    }

    private static void writeLogFromCache() {
        if (lruLogCache.isEmpty()) {
            return;
        }
        Iterator<LogEntry> it = lruLogCache.iterator();
        while (it.hasNext()) {
            LogEntry next = it.next();
            instance.writeLog(next.getTimestamp(), next.getLevel(), next.getType(), next.getTag(), next.getMetaJson());
        }
        lruLogCache.clear();
    }

    private static void cacheLog(long timestamp, int level, int type, String tag, String metaJson) {
        LogEntry logEntry = new LogEntry();
        logEntry.setTimestamp(timestamp);
        logEntry.setLevel(level);
        logEntry.setType(type);
        logEntry.setTag(tag);
        logEntry.setMetaJson(metaJson);
        lruLogCache.add(logEntry);
    }

    public static String stackToString(Throwable error) {
        return Log.getStackTraceString(error).replaceAll(SignParameters.NEW_LINE, "\\\\n");
    }

    protected static String formatMetaJson(boolean isRtLog, int pid, long tid, long mainTid, String keys, Object... values) throws JSONException {
        String str;
        String string;
        int i = 0;
        String[] strArrSplit = keys != null ? keys.split("\\|") : new String[0];
        if (strArrSplit.length != values.length) {
            StringBuilder sb = new StringBuilder();
            int length = values.length;
            while (i < length) {
                Object obj = values[i];
                sb.append(obj != null ? obj.toString() : "null");
                sb.append("|");
                i++;
            }
            if (values.length <= 0) {
                return "";
            }
            sb.deleteCharAt(sb.length() - 1);
            return "{\"ptid\":\"" + pid + "-" + tid + (tid != mainTid ? "" : "*") + "\",\"" + keys + "\":\"" + ((Object) sb) + "\"}";
        }
        try {
            JSONObject jSONObject = new JSONObject();
            while (i < strArrSplit.length) {
                String str2 = strArrSplit[i];
                Object obj2 = values[i];
                if (obj2 == null) {
                    obj2 = "null";
                }
                jSONObject.put(str2, obj2);
                i++;
            }
            String strReplace = jSONObject.toString().replace("\\/", "/");
            if (isRtLog) {
                string = "{" + strReplace.substring(1);
            } else {
                StringBuilder sbAppend = new StringBuilder().append("{\"ptid\":\"").append(pid).append("-").append(tid);
                if (tid != mainTid) {
                    str = "";
                }
                string = sbAppend.append(str).append("\"").append(strArrSplit.length > 0 ? RtsLogConst.COMMA : "").append(strReplace.substring(1)).toString();
            }
            return string;
        } catch (JSONException e) {
            e.printStackTrace();
            return "";
        }
    }

    static class LogEntry {
        int level;
        String metaJson;
        String tag;
        long timestamp;
        int type;

        LogEntry() {
        }

        public long getTimestamp() {
            return this.timestamp;
        }

        public void setTimestamp(long timestamp) {
            this.timestamp = timestamp;
        }

        public int getLevel() {
            return this.level;
        }

        public void setLevel(int level) {
            this.level = level;
        }

        public int getType() {
            return this.type;
        }

        public void setType(int type) {
            this.type = type;
        }

        public String getTag() {
            return this.tag;
        }

        public void setTag(String tag) {
            this.tag = tag;
        }

        public String getMetaJson() {
            return this.metaJson;
        }

        public void setMetaJson(String metaJson) {
            this.metaJson = metaJson;
        }
    }
}
