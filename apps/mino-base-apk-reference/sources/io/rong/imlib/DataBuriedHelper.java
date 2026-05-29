package io.rong.imlib;

import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Log;
import android.util.Pair;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.alipay.sdk.m.y.l;
import com.mobile.auth.gatewayauth.Constant;
import com.nirvana.tools.logger.cache.db.DBHelpTool;
import io.rong.common.fwlog.FwLog;
import io.rong.common.rlog.RLog;
import io.rong.imlib.DataBuriedHelper;
import io.rong.imlib.IRongCoreCallback;
import io.rong.imlib.IRongCoreEnum;
import io.rong.imlib.IRongCoreListener;
import io.rong.imlib.common.ExecutorFactory;
import io.rong.imlib.model.GroupInfo;
import io.rong.imlib.model.GroupMessageDeliverUser;
import io.rong.imlib.model.Message;
import io.rong.imlib.model.MessageResult;
import io.rong.imlib.model.NotificationQuietHoursSetting;
import io.rong.imlib.model.PagingQueryOption;
import io.rong.imlib.model.PagingQueryResult;
import io.rong.imlib.model.QuitGroupConfig;
import io.rong.imlib.navigation.SlowTaskConfig;
import io.rong.imlib.params.StreamMessageRequestParams;
import io.rong.rtslog.RtsLogConst;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes2.dex */
class DataBuriedHelper {
    public static final String CANCEL = "cancel";
    private static final String KEY_SESSION = "session";
    public static final String SUCCESS = "success";
    private static final String TAG = "DataBuriedHelper";

    DataBuriedHelper() {
    }

    static <T> IRongCoreCallback.ResultCallback<T> adapter(IRongCoreCallback.ResultCallback<T> callback, String tag, String className, String method, Boolean isDeprecated, Map<String, Object> paramMap, Boolean nNullCallback) {
        if (callback != null || nNullCallback.booleanValue()) {
            return callback instanceof LogResultCallback ? callback : new LogResultCallback(callback, tag, className, method, isDeprecated, paramMap);
        }
        return null;
    }

    static <T, V> IRongCoreCallback.ExResultCallback<T, V> adapter(IRongCoreCallback.ExResultCallback<T, V> callback, String tag, String className, String method, Boolean isDeprecated, Map<String, Object> paramMap, Boolean nNullCallback) {
        if (callback != null || nNullCallback.booleanValue()) {
            return new LogExResultCallback(callback, tag, className, method, isDeprecated, paramMap);
        }
        return null;
    }

    static IRongCoreCallback.GetBlacklistCallback adapter(IRongCoreCallback.GetBlacklistCallback callback, String tag, String className, String method, Boolean isDeprecated, Map<String, Object> paramMap, Boolean nNullCallback) {
        if (callback != null || nNullCallback.booleanValue()) {
            return callback instanceof LogGetBlacklistCallback ? callback : new LogGetBlacklistCallback(callback, tag, className, method, isDeprecated, paramMap);
        }
        return null;
    }

    static IRongCoreCallback.OperationCallback adapter(IRongCoreCallback.OperationCallback callback, String tag, String className, String method, Boolean isDeprecated, Map<String, Object> paramMap, Boolean nNullCallback) {
        if (callback != null || nNullCallback.booleanValue()) {
            return callback instanceof LogOperationCallback ? callback : new LogOperationCallback(callback, tag, className, method, isDeprecated, paramMap);
        }
        return null;
    }

    static IRongCoreCallback.ISendMessageCallback adapter(IRongCoreCallback.ISendMessageCallback callback, String tag, String className, String method, Boolean isDeprecated, Map<String, Object> paramMap, Boolean nNullCallback) {
        if (callback != null || nNullCallback.booleanValue()) {
            return callback instanceof LogSendMessageCallback ? callback : new LogSendMessageCallback(callback, tag, className, method, isDeprecated, paramMap);
        }
        return null;
    }

    static IRongCoreCallback.ISendMediaMessageCallback adapter(IRongCoreCallback.ISendMediaMessageCallback callback, String tag, String className, String method, Boolean isDeprecated, Map<String, Object> paramMap, Boolean nNullCallback) {
        if (callback != null || nNullCallback.booleanValue()) {
            return callback instanceof LogSendMediaMessageCallback ? callback : new LogSendMediaMessageCallback(callback, tag, className, method, isDeprecated, paramMap);
        }
        return null;
    }

    static IRongCoreCallback.DownloadMediaCallback adapter(IRongCoreCallback.DownloadMediaCallback callback, String tag, String className, String method, Boolean isDeprecated, Map<String, Object> paramMap, Boolean nNullCallback) {
        if (callback != null || nNullCallback.booleanValue()) {
            return callback instanceof LogDownloadMediaCallback ? callback : new LogDownloadMediaCallback(callback, tag, className, method, isDeprecated, paramMap);
        }
        return null;
    }

    static <T, K, M> IRongCoreCallback.ResultCallbackEx<T, K, M> adapter(IRongCoreCallback.ResultCallbackEx<T, K, M> callback, String tag, String className, String method, Boolean isDeprecated, Map<String, Object> paramMap, Boolean nNullCallback) {
        if (callback != null || nNullCallback.booleanValue()) {
            return callback instanceof LogResultCallbackEx ? callback : new LogResultCallbackEx(callback, tag, className, method, isDeprecated, paramMap);
        }
        return null;
    }

    static IRongCoreCallback.IDownloadMediaMessageCallback adapter(IRongCoreCallback.IDownloadMediaMessageCallback callback, String tag, String className, String method, Boolean isDeprecated, Map<String, Object> paramMap, Boolean nNullCallback) {
        if (callback != null || nNullCallback.booleanValue()) {
            return callback instanceof LogIDownloadMediaMessageCallback ? callback : new LogIDownloadMediaMessageCallback(callback, tag, className, method, isDeprecated, paramMap);
        }
        return null;
    }

    static IRongCoreCallback.IDownloadMediaFileCallback adapter(IRongCoreCallback.IDownloadMediaFileCallback callback, String tag, String className, String method, Boolean isDeprecated, Map<String, Object> paramMap, Boolean nNullCallback) {
        if (callback != null || nNullCallback.booleanValue()) {
            return callback instanceof LogIDownloadMediaFileCallback ? callback : new LogIDownloadMediaFileCallback(callback, tag, className, method, isDeprecated, paramMap);
        }
        return null;
    }

    static IRongCoreCallback.SendImageMessageWithUploadListenerCallback adapter(IRongCoreCallback.SendImageMessageWithUploadListenerCallback callback, String tag, String className, String method, Boolean isDeprecated, Map<String, Object> paramMap, Boolean nNullCallback) {
        if (callback != null || nNullCallback.booleanValue()) {
            return callback instanceof LogSendImageMessageWithUploadListenerCallback ? callback : new LogSendImageMessageWithUploadListenerCallback(callback, tag, className, method, isDeprecated, paramMap);
        }
        return null;
    }

    static IRongCoreCallback.SendImageMessageCallback adapter(IRongCoreCallback.SendImageMessageCallback callback, String tag, String className, String method, Boolean isDeprecated, Map<String, Object> paramMap, Boolean nNullCallback) {
        if (callback != null || nNullCallback.booleanValue()) {
            return callback instanceof LogSendImageMessageCallback ? callback : new LogSendImageMessageCallback(callback, tag, className, method, isDeprecated, paramMap);
        }
        return null;
    }

    static IRongCoreCallback.IGetBatchRemoteUltraGroupMessageCallback adapter(IRongCoreCallback.IGetBatchRemoteUltraGroupMessageCallback callback, String tag, String className, String method, Boolean isDeprecated, Map<String, Object> paramMap, Boolean nNullCallback) {
        if (callback != null || nNullCallback.booleanValue()) {
            return callback instanceof LogIGetBatchRemoteUltraGroupMessageCallback ? callback : new LogIGetBatchRemoteUltraGroupMessageCallback(callback, tag, className, method, isDeprecated, paramMap);
        }
        return null;
    }

    static IRongCoreCallback.IGetMessageCallbackEx adapter(IRongCoreCallback.IGetMessageCallbackEx callback, String tag, String className, String method, Boolean isDeprecated, Map<String, Object> paramMap, Boolean nNullCallback) {
        if (callback != null || nNullCallback.booleanValue()) {
            return callback instanceof LogIGetMessageCallbackEx ? callback : new LogIGetMessageCallbackEx(callback, tag, className, method, isDeprecated, paramMap);
        }
        return null;
    }

    static IRongCoreCallback.IGetMessagesByUIDsCallback adapter(IRongCoreCallback.IGetMessagesByUIDsCallback callback, String tag, String className, String method, Boolean isDeprecated, Map<String, Object> paramMap, Boolean nNullCallback) {
        if (callback != null || nNullCallback.booleanValue()) {
            return callback instanceof LogIGetMessagesByUIDsCallback ? callback : new LogIGetMessagesByUIDsCallback(callback, tag, className, method, isDeprecated, paramMap);
        }
        return null;
    }

    static IRongCoreCallback.GetNotificationQuietHoursCallbackEx adapter(IRongCoreCallback.GetNotificationQuietHoursCallbackEx callback, String tag, String className, String method, Boolean isDeprecated, Map<String, Object> paramMap, Boolean nNullCallback) {
        if (callback != null || nNullCallback.booleanValue()) {
            return callback instanceof LogGetNotificationQuietHoursCallbackEx ? callback : new LogGetNotificationQuietHoursCallbackEx(callback, tag, className, method, isDeprecated, paramMap);
        }
        return null;
    }

    static IRongCoreListener.IGetGroupMessageDeliverListCallback adapter(IRongCoreListener.IGetGroupMessageDeliverListCallback callback, String tag, String className, String method, Boolean isDeprecated, Map<String, Object> paramMap, Boolean nNullCallback) {
        if (callback != null || nNullCallback.booleanValue()) {
            return callback instanceof LogIGetGroupMessageDeliverListCallback ? callback : new LogIGetGroupMessageDeliverListCallback(callback, tag, className, method, isDeprecated, paramMap);
        }
        return null;
    }

    static IRongCoreCallback.ModifyMessageCallback adapter(IRongCoreCallback.ModifyMessageCallback callback, String tag, String className, String method, Boolean isDeprecated, Map<String, Object> paramMap, Boolean nNullCallback) {
        if (callback != null || nNullCallback.booleanValue()) {
            return callback instanceof LogModifyMessageCallback ? callback : new LogModifyMessageCallback(callback, tag, className, method, isDeprecated, paramMap);
        }
        return null;
    }

    static IRongCoreCallback.RefreshReferenceMessageCallback adapter(IRongCoreCallback.RefreshReferenceMessageCallback callback, String tag, String className, String method, Boolean isDeprecated, Map<String, Object> paramMap, Boolean nNullCallback) {
        if (callback != null || nNullCallback.booleanValue()) {
            return callback instanceof LogRefreshReferenceMessageCallback ? callback : new LogRefreshReferenceMessageCallback(callback, tag, className, method, isDeprecated, paramMap);
        }
        return null;
    }

    static IRongCoreCallback.ISendMediaMessageCallbackWithUploader adapter(IRongCoreCallback.ISendMediaMessageCallbackWithUploader callback, String tag, String className, String method, Boolean isDeprecated, Map<String, Object> paramMap, Boolean nNullCallback) {
        if (callback != null || nNullCallback.booleanValue()) {
            return callback instanceof LogISendMediaMessageCallbackWithUploader ? callback : new LogISendMediaMessageCallbackWithUploader(callback, tag, className, method, isDeprecated, paramMap);
        }
        return null;
    }

    static <T> IRongCoreCallback.SubscribeEventCallback adapter(IRongCoreCallback.SubscribeEventCallback<T> callback, String tag, String className, String method, Boolean isDeprecated, Map<String, Object> paramMap, Boolean nNullCallback) {
        if (callback != null || nNullCallback.booleanValue()) {
            return callback instanceof LogSubscribeEventCallback ? callback : new LogSubscribeEventCallback(callback, tag, className, method, isDeprecated, paramMap);
        }
        return null;
    }

    static <T> IRongCoreCallback.UpdateUserProfileCallback adapter(IRongCoreCallback.UpdateUserProfileCallback callback, String tag, String className, String method, Boolean isDeprecated, Map<String, Object> paramMap, Boolean nNullCallback) {
        if (callback != null || nNullCallback.booleanValue()) {
            return callback instanceof LogUpdateUserProfileCallback ? callback : new LogUpdateUserProfileCallback(callback, tag, className, method, isDeprecated, paramMap);
        }
        return null;
    }

    static IRongCoreCallback.ExamineOperationCallback adapter(IRongCoreCallback.ExamineOperationCallback callback, String tag, String className, String method, Boolean isDeprecated, Map<String, Object> paramMap, Boolean nNullCallback) {
        if (callback != null || nNullCallback.booleanValue()) {
            return callback instanceof LogExamineOperationCallback ? callback : new LogExamineOperationCallback(callback, tag, className, method, isDeprecated, paramMap);
        }
        return null;
    }

    static <T> IRongCoreCallback.OperationCallbackEx<T> adapter(IRongCoreCallback.OperationCallbackEx<T> callback, String tag, String className, String method, Boolean isDeprecated, Map<String, Object> paramMap, Boolean handleNullCallback) {
        if (callback != null || handleNullCallback.booleanValue()) {
            return callback instanceof LogOperationCallbackEx ? callback : new LogOperationCallbackEx(callback, tag, className, method, isDeprecated, paramMap);
        }
        return null;
    }

    static IRongCoreCallback.CreateGroupCallback adapter(IRongCoreCallback.CreateGroupCallback callback, String tag, String className, String method, Boolean isDeprecated, Map<String, Object> paramMap, Boolean handleNullCallback) {
        if (callback != null || handleNullCallback.booleanValue()) {
            return callback instanceof LogCreateGroupCallback ? callback : new LogCreateGroupCallback(callback, tag, className, method, isDeprecated, paramMap);
        }
        return null;
    }

    static IRongCoreCallback.ExamineCreateGroupCallback adapter(IRongCoreCallback.ExamineCreateGroupCallback callback, String tag, String className, String method, Boolean isDeprecated, Map<String, Object> paramMap, Boolean handleNullCallback) {
        if (callback != null || handleNullCallback.booleanValue()) {
            return callback instanceof LogCreateGroupCallback ? callback : new LogExamineCreateGroupCallback(callback, tag, className, method, isDeprecated, paramMap);
        }
        return null;
    }

    static <T> IRongCoreCallback.PageResultCallback<T> adapter(IRongCoreCallback.PageResultCallback<T> callback, String tag, String className, String method, Boolean isDeprecated, Map<String, Object> paramMap, Boolean handleNullCallback) {
        if (callback != null || handleNullCallback.booleanValue()) {
            return callback instanceof LogPageResultCallback ? callback : new LogPageResultCallback(callback, tag, className, method, isDeprecated, paramMap);
        }
        return null;
    }

    static DirectStat obtainDirectStat(String tag, String className, String method, Boolean isDeprecated, Map<String, Object> paramMap) {
        return new DirectStat(tag, className, method, isDeprecated.booleanValue(), paramMap);
    }

    static class DirectStat {
        private final String className;
        private final boolean isDeprecated;
        private final String method;
        private final Map<String, Object> paramMap;
        private final long startTime = SystemClock.elapsedRealtime();
        private final String tag;

        DirectStat(String tag, String className, String method, boolean isDeprecated, Map<String, Object> paramMap) {
            this.tag = tag;
            this.className = className;
            this.method = method;
            this.isDeprecated = isDeprecated;
            this.paramMap = paramMap;
        }

        public void finish() {
            Log.d(DataBuriedHelper.TAG, "DirectStat: method: " + this.method + ", isDeprecated: " + this.isDeprecated + " , costumeTime: " + (SystemClock.elapsedRealtime() - this.startTime));
        }
    }

    static class LogCallBackHelper {
        public static final int CONFIG_UPDATE_INTERVAL = 36000;
        private static final String KEY_ERROR = "error";
        private static final String KEY_RESULT = "result";
        private static long lastConfigUpdateTime;
        private static SlowTaskConfig slowTaskConfig = new SlowTaskConfig();
        private final String className;
        private final Boolean isDeprecated;
        private final boolean isWriteLog;
        private final AtomicBoolean logCalled = new AtomicBoolean(false);
        private final String method;
        private final Map<String, Object> paramMap;
        final long session;
        private final String tag;

        LogCallBackHelper(String tag, String className, String method, Boolean isDeprecated, Map<String, Object> paramMap) {
            this.tag = tag;
            this.className = className;
            this.method = method;
            this.isDeprecated = isDeprecated;
            this.paramMap = paramMap;
            long jCurrentTimeMillis = System.currentTimeMillis();
            this.session = jCurrentTimeMillis;
            boolean z = !TextUtils.isEmpty(tag);
            this.isWriteLog = z;
            if (jCurrentTimeMillis - lastConfigUpdateTime > 36000) {
                lastConfigUpdateTime = jCurrentTimeMillis;
                updateSlowTaskConfig();
            }
            if (z) {
                FwLog.LogInfo logInfoParam = FwLog.param(DataBuriedHelper.KEY_SESSION, Long.valueOf(jCurrentTimeMillis));
                if (paramMap instanceof Map) {
                    for (String str : paramMap.keySet()) {
                        logInfoParam.add(str, adapter(paramMap.get(str)));
                    }
                }
                FwLog.writeLog(4, FwLog.DataBuriedTag.appendT(tag), logInfoParam);
            }
        }

        static void updateSlowTaskConfig() {
            ExecutorFactory.getInstance().getWorkExecutor().execute(new Runnable() { // from class: io.rong.imlib.DataBuriedHelper$LogCallBackHelper$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    DataBuriedHelper.LogCallBackHelper.lambda$updateSlowTaskConfig$0();
                }
            });
        }

        static /* synthetic */ void lambda$updateSlowTaskConfig$0() {
            SlowTaskConfig slowTaskConfig2 = RongCoreClientImpl.getInstanceForInterior().getSlowTaskConfig();
            if (slowTaskConfig2 != null) {
                RLog.w(DataBuriedHelper.TAG, "updateSlowTaskConfig: last:" + slowTaskConfig.toString() + " , new:" + slowTaskConfig2);
                slowTaskConfig = slowTaskConfig2;
            }
        }

        void logError(Object errorCode) {
            if (this.logCalled.compareAndSet(false, true)) {
                if (this.isWriteLog) {
                    FwLog.writeLog(4, FwLog.DataBuriedTag.appendR(this.tag), FwLog.param(DataBuriedHelper.KEY_SESSION, Long.valueOf(this.session)).add(KEY_ERROR, String.valueOf(errorCode)));
                }
                uploadSlowTask();
                return;
            }
            RLog.w(DataBuriedHelper.TAG, "logCalled logError: " + this.className + "." + this.method + " , session: " + this.session + " , logCalled: " + this.logCalled.get());
        }

        void logResult(Object result) {
            if (this.logCalled.compareAndSet(false, true)) {
                if (this.isWriteLog) {
                    FwLog.writeLog(4, FwLog.DataBuriedTag.appendR(this.tag), FwLog.param(DataBuriedHelper.KEY_SESSION, Long.valueOf(this.session)).add("result", formatResult(result)));
                }
                uploadSlowTask();
                return;
            }
            RLog.w(DataBuriedHelper.TAG, "logCalled logResult: " + this.className + "." + this.method + " , session: " + this.session + " , logCalled: " + this.logCalled.get());
        }

        private Object formatResult(Object result) {
            if (!(result instanceof FwLog.LogInfo)) {
                return result;
            }
            Pair<String, Object[]> pairBuild = ((FwLog.LogInfo) result).build();
            String[] strArrSplit = pairBuild.first != null ? ((String) pairBuild.first).split("\\|") : new String[0];
            Object[] objArr = (Object[]) pairBuild.second;
            StringBuilder sb = new StringBuilder("{");
            if (strArrSplit.length == objArr.length && strArrSplit.length > 0) {
                for (int i = 0; i < strArrSplit.length; i++) {
                    if (i > 0) {
                        sb.append(RtsLogConst.COMMA);
                    }
                    StringBuilder sbAppend = sb.append("\"").append(strArrSplit[i]).append("\":\"");
                    Object obj = objArr[i];
                    if (obj == null) {
                        obj = "null";
                    }
                    sbAppend.append(obj).append("\"");
                }
            }
            sb.append(l.d);
            return sb.toString();
        }

        private void uploadSlowTask() {
            long jCurrentTimeMillis = System.currentTimeMillis();
            long j = jCurrentTimeMillis - this.session;
            RLog.w(DataBuriedHelper.TAG, "slowTaskConfig: " + slowTaskConfig.toString() + ", costTime:" + j);
            if (!slowTaskConfig.isEnable() || j <= slowTaskConfig.getThreshold() || j <= slowTaskConfig.getThreshold()) {
                return;
            }
            FwLog.writeLog(3, FwLog.DataBuriedTag.L_SLOW_TASK_S, FwLog.param("enqueue", Long.valueOf(this.session)).add(TtmlNode.START, Long.valueOf(this.session)).add(TtmlNode.END, Long.valueOf(jCurrentTimeMillis)).add("cost", Long.valueOf(j)).add("name", this.className + "." + this.method));
            RLog.w(DataBuriedHelper.TAG, "slowTask: " + this.className + "." + this.method + " , session: " + this.session + " , costTime: " + (jCurrentTimeMillis - this.session));
        }

        private Object adapter(Object obj) {
            if (obj == null) {
                return null;
            }
            if (obj instanceof Enum[]) {
                Enum[] enumArr = (Enum[]) obj;
                StringBuilder sb = new StringBuilder("[");
                if (enumArr.length > 0) {
                    int length = enumArr.length;
                    for (int i = 0; i < length; i++) {
                        Enum r4 = enumArr[i];
                        sb.append(r4 != null ? Integer.valueOf(r4.ordinal()) : "null").append(RtsLogConst.COMMA);
                    }
                    sb.deleteCharAt(sb.length() - 1);
                }
                sb.append("]");
                return sb.toString();
            }
            if (obj instanceof PagingQueryOption) {
                PagingQueryOption pagingQueryOption = (PagingQueryOption) obj;
                return "[t=" + pagingQueryOption.getPageToken() + ",c=" + pagingQueryOption.getCount() + ",o=" + pagingQueryOption.isOrder() + "]";
            }
            if (obj instanceof GroupInfo) {
                GroupInfo groupInfo = (GroupInfo) obj;
                return "[id=" + groupInfo.getGroupId() + ",name=" + groupInfo.getGroupName() + "]";
            }
            if (obj instanceof QuitGroupConfig) {
                QuitGroupConfig quitGroupConfig = (QuitGroupConfig) obj;
                return "[m=" + (!quitGroupConfig.isRemoveMuteStatus() ? 1 : 0) + ",w=" + (!quitGroupConfig.isRemoveWhiteList() ? 1 : 0) + ",f=" + (!quitGroupConfig.isRemoveFollow() ? 1 : 0) + "]";
            }
            if (!(obj instanceof NotificationQuietHoursSetting)) {
                return obj instanceof StreamMessageRequestParams ? "[messageUid=" + ((StreamMessageRequestParams) obj).getMessageUid() + "]" : obj;
            }
            NotificationQuietHoursSetting notificationQuietHoursSetting = (NotificationQuietHoursSetting) obj;
            return "[startTime=" + notificationQuietHoursSetting.getStartTime() + ",minutes=" + notificationQuietHoursSetting.getSpanMinutes() + ",timeZone=" + notificationQuietHoursSetting.getTimeZone() + ",level=" + notificationQuietHoursSetting.getLevel() + "]";
        }
    }

    static class LogUpdateUserProfileCallback<T> implements IRongCoreCallback.UpdateUserProfileCallback {
        private final IRongCoreCallback.UpdateUserProfileCallback callback;
        private final LogCallBackHelper logCallBackHelper;

        LogUpdateUserProfileCallback(IRongCoreCallback.UpdateUserProfileCallback callback, String tag, String className, String method, Boolean isDeprecated, Map<String, Object> paramMap) {
            this.callback = callback;
            this.logCallBackHelper = new LogCallBackHelper(tag, className, method, isDeprecated, paramMap);
        }

        @Override // io.rong.imlib.IRongCoreCallback.OperationCallbackEx
        public void onSuccess() {
            IRongCoreCallback.UpdateUserProfileCallback updateUserProfileCallback = this.callback;
            if (updateUserProfileCallback != null) {
                updateUserProfileCallback.onSuccess();
            }
        }

        @Override // io.rong.imlib.IRongCoreCallback.UpdateUserProfileCallback
        public void onError(int errorCode, String errorKey) {
            IRongCoreCallback.UpdateUserProfileCallback updateUserProfileCallback = this.callback;
            if (updateUserProfileCallback != null) {
                updateUserProfileCallback.onError(errorCode, errorKey);
            }
        }

        @Override // io.rong.imlib.IRongCoreCallback.UpdateUserProfileCallback, io.rong.imlib.IRongCoreCallback.OperationCallbackEx
        public void onError(IRongCoreEnum.CoreErrorCode errorCode, String errorKey) {
            IRongCoreCallback.UpdateUserProfileCallback updateUserProfileCallback = this.callback;
            if (updateUserProfileCallback != null) {
                updateUserProfileCallback.onError(errorCode, errorKey);
            }
        }

        @Override // io.rong.imlib.IRongCoreCallback.OperationCallbackEx
        public void onCallback() {
            this.logCallBackHelper.logResult(DataBuriedHelper.SUCCESS);
            IRongCoreCallback.UpdateUserProfileCallback updateUserProfileCallback = this.callback;
            if (updateUserProfileCallback != null) {
                updateUserProfileCallback.onCallback();
            }
        }

        @Override // io.rong.imlib.IRongCoreCallback.OperationCallbackEx
        public void onFail(int errorCode, String errorKey) {
            this.logCallBackHelper.logError(Integer.valueOf(errorCode));
            IRongCoreCallback.UpdateUserProfileCallback updateUserProfileCallback = this.callback;
            if (updateUserProfileCallback != null) {
                updateUserProfileCallback.onFail(errorCode, (int) errorKey);
            }
        }

        @Override // io.rong.imlib.IRongCoreCallback.OperationCallbackEx
        public void onFail(IRongCoreEnum.CoreErrorCode errorCode, String errorKey) {
            this.logCallBackHelper.logError(errorCode);
            IRongCoreCallback.UpdateUserProfileCallback updateUserProfileCallback = this.callback;
            if (updateUserProfileCallback != null) {
                updateUserProfileCallback.onFail(errorCode, (IRongCoreEnum.CoreErrorCode) errorKey);
            }
        }
    }

    static class LogExamineOperationCallback implements IRongCoreCallback.ExamineOperationCallback {
        private final IRongCoreCallback.ExamineOperationCallback callback;
        private final LogCallBackHelper logCallBackHelper;

        LogExamineOperationCallback(IRongCoreCallback.ExamineOperationCallback callback, String tag, String className, String method, Boolean isDeprecated, Map<String, Object> paramMap) {
            this.callback = callback;
            this.logCallBackHelper = new LogCallBackHelper(tag, className, method, isDeprecated, paramMap);
        }

        @Override // io.rong.imlib.IRongCoreCallback.ExamineOperationCallback
        public void onSuccess() {
            IRongCoreCallback.ExamineOperationCallback examineOperationCallback = this.callback;
            if (examineOperationCallback != null) {
                examineOperationCallback.onSuccess();
            }
        }

        @Override // io.rong.imlib.IRongCoreCallback.ExamineOperationCallback
        public void onError(IRongCoreEnum.CoreErrorCode errorCode, List<String> errorKey) {
            IRongCoreCallback.ExamineOperationCallback examineOperationCallback = this.callback;
            if (examineOperationCallback != null) {
                examineOperationCallback.onError(errorCode, errorKey);
            }
        }

        @Override // io.rong.imlib.IRongCoreCallback.ExamineOperationCallback
        public void onCallback() {
            this.logCallBackHelper.logResult(DataBuriedHelper.SUCCESS);
            IRongCoreCallback.ExamineOperationCallback examineOperationCallback = this.callback;
            if (examineOperationCallback != null) {
                examineOperationCallback.onCallback();
            }
        }

        @Override // io.rong.imlib.IRongCoreCallback.ExamineOperationCallback
        public void onFail(int errorCode, List<String> errorKey) {
            this.logCallBackHelper.logError(Integer.valueOf(errorCode));
            IRongCoreCallback.ExamineOperationCallback examineOperationCallback = this.callback;
            if (examineOperationCallback != null) {
                examineOperationCallback.onFail(errorCode, errorKey);
            }
        }
    }

    static class LogSendMediaMessageCallback implements IRongCoreCallback.ISendMediaMessageCallback {
        private final IRongCoreCallback.ISendMediaMessageCallback callback;
        private final LogCallBackHelper logCallBackHelper;

        LogSendMediaMessageCallback(IRongCoreCallback.ISendMediaMessageCallback callback, String tag, String className, String method, Boolean isDeprecated, Map<String, Object> paramMap) {
            this.callback = callback;
            this.logCallBackHelper = new LogCallBackHelper(tag, className, method, isDeprecated, paramMap);
        }

        @Override // io.rong.imlib.IRongCoreCallback.ISendMessageCallback
        public void onAttached(Message message) {
            IRongCoreCallback.ISendMediaMessageCallback iSendMediaMessageCallback = this.callback;
            if (iSendMediaMessageCallback != null) {
                iSendMediaMessageCallback.onAttached(message);
            }
        }

        @Override // io.rong.imlib.IRongCoreCallback.ISendMessageCallback
        public void onSuccess(Message message) {
            this.logCallBackHelper.logResult(true);
            IRongCoreCallback.ISendMediaMessageCallback iSendMediaMessageCallback = this.callback;
            if (iSendMediaMessageCallback != null) {
                iSendMediaMessageCallback.onSuccess(message);
            }
        }

        @Override // io.rong.imlib.IRongCoreCallback.ISendMessageCallback
        public void onError(Message message, IRongCoreEnum.CoreErrorCode coreErrorCode) {
            this.logCallBackHelper.logError(coreErrorCode);
            IRongCoreCallback.ISendMediaMessageCallback iSendMediaMessageCallback = this.callback;
            if (iSendMediaMessageCallback != null) {
                iSendMediaMessageCallback.onError(message, coreErrorCode);
            }
        }

        @Override // io.rong.imlib.IRongCoreCallback.ISendMediaMessageCallback
        public void onProgress(Message message, int progress) {
            IRongCoreCallback.ISendMediaMessageCallback iSendMediaMessageCallback = this.callback;
            if (iSendMediaMessageCallback != null) {
                iSendMediaMessageCallback.onProgress(message, progress);
            }
        }

        @Override // io.rong.imlib.IRongCoreCallback.ISendMediaMessageCallback
        public void onCanceled(Message message) {
            this.logCallBackHelper.logResult(DataBuriedHelper.CANCEL);
            IRongCoreCallback.ISendMediaMessageCallback iSendMediaMessageCallback = this.callback;
            if (iSendMediaMessageCallback != null) {
                iSendMediaMessageCallback.onCanceled(message);
            }
        }
    }

    static class LogISendMediaMessageCallbackWithUploader implements IRongCoreCallback.ISendMediaMessageCallbackWithUploader {
        private final IRongCoreCallback.ISendMediaMessageCallbackWithUploader callback;
        private final LogCallBackHelper logCallBackHelper;

        LogISendMediaMessageCallbackWithUploader(IRongCoreCallback.ISendMediaMessageCallbackWithUploader callback, String tag, String className, String method, Boolean isDeprecated, Map<String, Object> paramMap) {
            this.callback = callback;
            this.logCallBackHelper = new LogCallBackHelper(tag, className, method, isDeprecated, paramMap);
        }

        @Override // io.rong.imlib.IRongCoreCallback.ISendMediaMessageCallbackWithUploader
        public void onAttached(Message message, IRongCoreCallback.MediaMessageUploader uploader) {
            IRongCoreCallback.ISendMediaMessageCallbackWithUploader iSendMediaMessageCallbackWithUploader = this.callback;
            if (iSendMediaMessageCallbackWithUploader != null) {
                iSendMediaMessageCallbackWithUploader.onAttached(message, uploader);
            }
        }

        @Override // io.rong.imlib.IRongCoreCallback.ISendMediaMessageCallbackWithUploader
        public void onProgress(Message message, int progress) {
            IRongCoreCallback.ISendMediaMessageCallbackWithUploader iSendMediaMessageCallbackWithUploader = this.callback;
            if (iSendMediaMessageCallbackWithUploader != null) {
                iSendMediaMessageCallbackWithUploader.onProgress(message, progress);
            }
        }

        @Override // io.rong.imlib.IRongCoreCallback.ISendMediaMessageCallbackWithUploader
        public void onSuccess(Message message) {
            this.logCallBackHelper.logResult(DataBuriedHelper.SUCCESS);
            IRongCoreCallback.ISendMediaMessageCallbackWithUploader iSendMediaMessageCallbackWithUploader = this.callback;
            if (iSendMediaMessageCallbackWithUploader != null) {
                iSendMediaMessageCallbackWithUploader.onSuccess(message);
            }
        }

        @Override // io.rong.imlib.IRongCoreCallback.ISendMediaMessageCallbackWithUploader
        public void onError(Message message, IRongCoreEnum.CoreErrorCode coreErrorCode) {
            this.logCallBackHelper.logError(coreErrorCode);
            IRongCoreCallback.ISendMediaMessageCallbackWithUploader iSendMediaMessageCallbackWithUploader = this.callback;
            if (iSendMediaMessageCallbackWithUploader != null) {
                iSendMediaMessageCallbackWithUploader.onError(message, coreErrorCode);
            }
        }

        @Override // io.rong.imlib.IRongCoreCallback.ISendMediaMessageCallbackWithUploader
        public void onCanceled(Message message) {
            this.logCallBackHelper.logResult(DataBuriedHelper.CANCEL);
            IRongCoreCallback.ISendMediaMessageCallbackWithUploader iSendMediaMessageCallbackWithUploader = this.callback;
            if (iSendMediaMessageCallbackWithUploader != null) {
                iSendMediaMessageCallbackWithUploader.onCanceled(message);
            }
        }
    }

    static class LogIDownloadMediaMessageCallback implements IRongCoreCallback.IDownloadMediaMessageCallback {
        private final IRongCoreCallback.IDownloadMediaMessageCallback callback;
        private final LogCallBackHelper logCallBackHelper;

        LogIDownloadMediaMessageCallback(IRongCoreCallback.IDownloadMediaMessageCallback callback, String tag, String className, String method, Boolean isDeprecated, Map<String, Object> paramMap) {
            this.callback = callback;
            this.logCallBackHelper = new LogCallBackHelper(tag, className, method, isDeprecated, paramMap);
        }

        @Override // io.rong.imlib.IRongCoreCallback.IDownloadMediaMessageCallback
        public void onSuccess(Message message) {
            this.logCallBackHelper.logResult(DataBuriedHelper.SUCCESS);
            IRongCoreCallback.IDownloadMediaMessageCallback iDownloadMediaMessageCallback = this.callback;
            if (iDownloadMediaMessageCallback != null) {
                iDownloadMediaMessageCallback.onSuccess(message);
            }
        }

        @Override // io.rong.imlib.IRongCoreCallback.IDownloadMediaMessageCallback
        public void onProgress(Message message, int progress) {
            IRongCoreCallback.IDownloadMediaMessageCallback iDownloadMediaMessageCallback = this.callback;
            if (iDownloadMediaMessageCallback != null) {
                iDownloadMediaMessageCallback.onProgress(message, progress);
            }
        }

        @Override // io.rong.imlib.IRongCoreCallback.IDownloadMediaMessageCallback
        public void onError(Message message, IRongCoreEnum.CoreErrorCode code) {
            this.logCallBackHelper.logError(code);
            IRongCoreCallback.IDownloadMediaMessageCallback iDownloadMediaMessageCallback = this.callback;
            if (iDownloadMediaMessageCallback != null) {
                iDownloadMediaMessageCallback.onError(message, code);
            }
        }

        @Override // io.rong.imlib.IRongCoreCallback.IDownloadMediaMessageCallback
        public void onCanceled(Message message) {
            this.logCallBackHelper.logResult(DataBuriedHelper.CANCEL);
            IRongCoreCallback.IDownloadMediaMessageCallback iDownloadMediaMessageCallback = this.callback;
            if (iDownloadMediaMessageCallback != null) {
                iDownloadMediaMessageCallback.onCanceled(message);
            }
        }
    }

    static class LogIDownloadMediaFileCallback implements IRongCoreCallback.IDownloadMediaFileCallback {
        private final IRongCoreCallback.IDownloadMediaFileCallback callback;
        private final LogCallBackHelper logCallBackHelper;

        LogIDownloadMediaFileCallback(IRongCoreCallback.IDownloadMediaFileCallback callback, String tag, String className, String method, Boolean isDeprecated, Map<String, Object> paramMap) {
            this.callback = callback;
            this.logCallBackHelper = new LogCallBackHelper(tag, className, method, isDeprecated, paramMap);
        }

        @Override // io.rong.imlib.IRongCoreCallback.IDownloadMediaFileCallback
        public void onFileNameChanged(String newFileName) {
            IRongCoreCallback.IDownloadMediaFileCallback iDownloadMediaFileCallback = this.callback;
            if (iDownloadMediaFileCallback != null) {
                iDownloadMediaFileCallback.onFileNameChanged(newFileName);
            }
        }

        @Override // io.rong.imlib.IRongCoreCallback.IDownloadMediaFileCallback
        public void onFileNameChanged(String uid, String newFileName) {
            IRongCoreCallback.IDownloadMediaFileCallback iDownloadMediaFileCallback = this.callback;
            if (iDownloadMediaFileCallback != null) {
                iDownloadMediaFileCallback.onFileNameChanged(uid, newFileName);
            }
        }

        @Override // io.rong.imlib.IRongCoreCallback.IDownloadMediaFileCallback
        public void onProgress(int progress) {
            IRongCoreCallback.IDownloadMediaFileCallback iDownloadMediaFileCallback = this.callback;
            if (iDownloadMediaFileCallback != null) {
                iDownloadMediaFileCallback.onProgress(progress);
            }
        }

        @Override // io.rong.imlib.IRongCoreCallback.IDownloadMediaFileCallback
        public void onProgress(String uid, int progress) {
            IRongCoreCallback.IDownloadMediaFileCallback iDownloadMediaFileCallback = this.callback;
            if (iDownloadMediaFileCallback != null) {
                iDownloadMediaFileCallback.onProgress(uid, progress);
            }
        }

        @Override // io.rong.imlib.IRongCoreCallback.IDownloadMediaFileCallback
        public void onCanceled(String uid) {
            this.logCallBackHelper.logResult(DataBuriedHelper.CANCEL);
            IRongCoreCallback.IDownloadMediaFileCallback iDownloadMediaFileCallback = this.callback;
            if (iDownloadMediaFileCallback != null) {
                iDownloadMediaFileCallback.onCanceled(uid);
            }
        }

        @Override // io.rong.imlib.IRongCoreCallback.IDownloadMediaFileCallback
        public void onCanceled() {
            IRongCoreCallback.IDownloadMediaFileCallback iDownloadMediaFileCallback = this.callback;
            if (iDownloadMediaFileCallback != null) {
                iDownloadMediaFileCallback.onCanceled();
            }
        }

        @Override // io.rong.imlib.IRongCoreCallback.IDownloadMediaFileCallback
        public void onSuccess(String uid, String localPath) {
            this.logCallBackHelper.logResult(DataBuriedHelper.SUCCESS);
            IRongCoreCallback.IDownloadMediaFileCallback iDownloadMediaFileCallback = this.callback;
            if (iDownloadMediaFileCallback != null) {
                iDownloadMediaFileCallback.onSuccess(uid, localPath);
            }
        }

        @Override // io.rong.imlib.IRongCoreCallback.IDownloadMediaFileCallback
        public void onSuccess() {
            IRongCoreCallback.IDownloadMediaFileCallback iDownloadMediaFileCallback = this.callback;
            if (iDownloadMediaFileCallback != null) {
                iDownloadMediaFileCallback.onSuccess();
            }
        }

        @Override // io.rong.imlib.IRongCoreCallback.IDownloadMediaFileCallback
        public void onError(String uid, IRongCoreEnum.CoreErrorCode code) {
            this.logCallBackHelper.logError(code);
            IRongCoreCallback.IDownloadMediaFileCallback iDownloadMediaFileCallback = this.callback;
            if (iDownloadMediaFileCallback != null) {
                iDownloadMediaFileCallback.onError(uid, code);
            }
        }

        @Override // io.rong.imlib.IRongCoreCallback.IDownloadMediaFileCallback
        public void onError(IRongCoreEnum.CoreErrorCode code) {
            IRongCoreCallback.IDownloadMediaFileCallback iDownloadMediaFileCallback = this.callback;
            if (iDownloadMediaFileCallback != null) {
                iDownloadMediaFileCallback.onError(code);
            }
        }
    }

    static class LogGetBlacklistCallback extends IRongCoreCallback.GetBlacklistCallback {
        private final IRongCoreCallback.GetBlacklistCallback callback;
        private final LogCallBackHelper logCallBackHelper;

        LogGetBlacklistCallback(IRongCoreCallback.GetBlacklistCallback callback, String tag, String className, String method, Boolean isDeprecated, Map<String, Object> paramMap) {
            this.callback = callback;
            this.logCallBackHelper = new LogCallBackHelper(tag, className, method, isDeprecated, paramMap);
        }

        @Override // io.rong.imlib.IRongCoreCallback.ResultCallback
        public void onSuccess(String[] t) {
            IRongCoreCallback.GetBlacklistCallback getBlacklistCallback = this.callback;
            if (getBlacklistCallback != null) {
                getBlacklistCallback.onSuccess(t);
            }
        }

        @Override // io.rong.imlib.IRongCoreCallback.ResultCallback
        public void onError(IRongCoreEnum.CoreErrorCode e) {
            IRongCoreCallback.GetBlacklistCallback getBlacklistCallback = this.callback;
            if (getBlacklistCallback != null) {
                getBlacklistCallback.onError(e);
            }
        }

        @Override // io.rong.imlib.IRongCoreCallback.ResultCallback
        public void onFail(int errorCode) {
            this.logCallBackHelper.logError(Integer.valueOf(errorCode));
            IRongCoreCallback.GetBlacklistCallback getBlacklistCallback = this.callback;
            if (getBlacklistCallback != null) {
                getBlacklistCallback.onFail(errorCode);
            }
        }

        @Override // io.rong.imlib.IRongCoreCallback.ResultCallback
        public void onFail(IRongCoreEnum.CoreErrorCode coreErrorCode) {
            this.logCallBackHelper.logError(Integer.valueOf(coreErrorCode.getValue()));
            IRongCoreCallback.GetBlacklistCallback getBlacklistCallback = this.callback;
            if (getBlacklistCallback != null) {
                getBlacklistCallback.onFail(coreErrorCode);
            }
        }

        @Override // io.rong.imlib.IRongCoreCallback.ResultCallback
        public void onCallback(String[] t) {
            this.logCallBackHelper.logResult(getResultString(t));
            IRongCoreCallback.GetBlacklistCallback getBlacklistCallback = this.callback;
            if (getBlacklistCallback != null) {
                getBlacklistCallback.onCallback(t);
            }
        }

        private String getResultString(String[] t) {
            return t == null ? "null" : Arrays.toString(t);
        }
    }

    static class LogResultCallback<T> extends IRongCoreCallback.ResultCallback<T> {
        private final IRongCoreCallback.ResultCallback<T> callback;
        private final LogCallBackHelper logCallBackHelper;

        LogResultCallback(IRongCoreCallback.ResultCallback<T> callback, String tag, String className, String method, Boolean isDeprecated, Map<String, Object> paramMap) {
            this.callback = callback;
            this.logCallBackHelper = new LogCallBackHelper(tag, className, method, isDeprecated, paramMap);
        }

        @Override // io.rong.imlib.IRongCoreCallback.ResultCallback
        public void onSuccess(T t) {
            IRongCoreCallback.ResultCallback<T> resultCallback = this.callback;
            if (resultCallback != null) {
                resultCallback.onSuccess(t);
            }
        }

        @Override // io.rong.imlib.IRongCoreCallback.ResultCallback
        public void onError(IRongCoreEnum.CoreErrorCode e) {
            IRongCoreCallback.ResultCallback<T> resultCallback = this.callback;
            if (resultCallback != null) {
                resultCallback.onError(e);
            }
        }

        @Override // io.rong.imlib.IRongCoreCallback.ResultCallback
        public void onFail(int errorCode) {
            this.logCallBackHelper.logError(Integer.valueOf(errorCode));
            IRongCoreCallback.ResultCallback<T> resultCallback = this.callback;
            if (resultCallback != null) {
                resultCallback.onFail(errorCode);
            }
        }

        @Override // io.rong.imlib.IRongCoreCallback.ResultCallback
        public void onFail(IRongCoreEnum.CoreErrorCode coreErrorCode) {
            this.logCallBackHelper.logError(Integer.valueOf(coreErrorCode.getValue()));
            IRongCoreCallback.ResultCallback<T> resultCallback = this.callback;
            if (resultCallback != null) {
                resultCallback.onFail(coreErrorCode);
            }
        }

        @Override // io.rong.imlib.IRongCoreCallback.ResultCallback
        public void onCallback(T t) {
            this.logCallBackHelper.logResult(getResultString(t));
            IRongCoreCallback.ResultCallback<T> resultCallback = this.callback;
            if (resultCallback != null) {
                resultCallback.onCallback(t);
            }
        }

        private String getResultString(T t) {
            if (t == null) {
                return "null";
            }
            if (t instanceof List) {
                List list = (List) t;
                if (list.isEmpty()) {
                    return "0";
                }
                if (list.get(0) instanceof Message) {
                    return ChannelClientImpl.createLogMsgFromMessageList(list);
                }
                return String.valueOf(list.size());
            }
            return t.toString();
        }
    }

    static class LogExResultCallback<T, V> extends IRongCoreCallback.ExResultCallback<T, V> {
        private final IRongCoreCallback.ExResultCallback<T, V> callback;
        private final LogCallBackHelper logCallBackHelper;

        LogExResultCallback(IRongCoreCallback.ExResultCallback<T, V> callback, String tag, String className, String method, Boolean isDeprecated, Map<String, Object> paramMap) {
            this.callback = callback;
            this.logCallBackHelper = new LogCallBackHelper(tag, className, method, isDeprecated, paramMap);
        }

        @Override // io.rong.imlib.IRongCoreCallback.ExResultCallback
        public void onSuccess(T t, V v) {
            IRongCoreCallback.ExResultCallback<T, V> exResultCallback = this.callback;
            if (exResultCallback != null) {
                exResultCallback.onSuccess(t, v);
            }
        }

        @Override // io.rong.imlib.IRongCoreCallback.ExResultCallback
        public void onError(IRongCoreEnum.CoreErrorCode e) {
            IRongCoreCallback.ExResultCallback<T, V> exResultCallback = this.callback;
            if (exResultCallback != null) {
                exResultCallback.onError(e);
            }
        }

        @Override // io.rong.imlib.IRongCoreCallback.ExResultCallback
        public void onFail(int errorCode) {
            this.logCallBackHelper.logError(Integer.valueOf(errorCode));
            IRongCoreCallback.ExResultCallback<T, V> exResultCallback = this.callback;
            if (exResultCallback != null) {
                exResultCallback.onFail(errorCode);
            }
        }

        @Override // io.rong.imlib.IRongCoreCallback.ExResultCallback
        public void onFail(IRongCoreEnum.CoreErrorCode coreErrorCode) {
            this.logCallBackHelper.logError(Integer.valueOf(coreErrorCode.getValue()));
            IRongCoreCallback.ExResultCallback<T, V> exResultCallback = this.callback;
            if (exResultCallback != null) {
                exResultCallback.onFail(coreErrorCode);
            }
        }

        @Override // io.rong.imlib.IRongCoreCallback.ExResultCallback
        public void onCallback(T t, V v) {
            this.logCallBackHelper.logResult(getResultString(t));
            IRongCoreCallback.ExResultCallback<T, V> exResultCallback = this.callback;
            if (exResultCallback != null) {
                exResultCallback.onCallback(t, v);
            }
        }

        private String getResultString(T t) {
            if (t == null) {
                return "null";
            }
            if (t instanceof List) {
                List list = (List) t;
                if (list.isEmpty()) {
                    return "0";
                }
                if (list.get(0) instanceof Message) {
                    return ChannelClientImpl.createLogMsgFromMessageList(list);
                }
                return String.valueOf(list.size());
            }
            return t.toString();
        }
    }

    static class LogOperationCallback extends IRongCoreCallback.OperationCallback {
        private final IRongCoreCallback.OperationCallback callback;
        private final LogCallBackHelper logCallBackHelper;

        LogOperationCallback(IRongCoreCallback.OperationCallback callback, String tag, String className, String method, Boolean isDeprecated, Map<String, Object> paramMap) {
            this.callback = callback;
            this.logCallBackHelper = new LogCallBackHelper(tag, className, method, isDeprecated, paramMap);
        }

        @Override // io.rong.imlib.IRongCoreCallback.Callback
        public void onSuccess() {
            IRongCoreCallback.OperationCallback operationCallback = this.callback;
            if (operationCallback != null) {
                operationCallback.onSuccess();
            }
        }

        @Override // io.rong.imlib.IRongCoreCallback.Callback
        public void onError(IRongCoreEnum.CoreErrorCode e) {
            IRongCoreCallback.OperationCallback operationCallback = this.callback;
            if (operationCallback != null) {
                operationCallback.onError(e);
            }
        }

        @Override // io.rong.imlib.IRongCoreCallback.Callback
        public void onFail(int errorCode) {
            this.logCallBackHelper.logError(Integer.valueOf(errorCode));
            IRongCoreCallback.OperationCallback operationCallback = this.callback;
            if (operationCallback != null) {
                operationCallback.onFail(errorCode);
            }
        }

        @Override // io.rong.imlib.IRongCoreCallback.Callback
        public void onFail(IRongCoreEnum.CoreErrorCode coreErrorCode) {
            this.logCallBackHelper.logError(Integer.valueOf(coreErrorCode.getValue()));
            IRongCoreCallback.OperationCallback operationCallback = this.callback;
            if (operationCallback != null) {
                operationCallback.onFail(coreErrorCode);
            }
        }

        @Override // io.rong.imlib.IRongCoreCallback.Callback
        public void onCallback() {
            this.logCallBackHelper.logResult(true);
            IRongCoreCallback.OperationCallback operationCallback = this.callback;
            if (operationCallback != null) {
                operationCallback.onCallback();
            }
        }
    }

    static class LogSendMessageCallback implements IRongCoreCallback.ISendMessageCallback {
        private final IRongCoreCallback.ISendMessageCallback callback;
        private final LogCallBackHelper logCallBackHelper;

        LogSendMessageCallback(IRongCoreCallback.ISendMessageCallback callback, String tag, String className, String method, Boolean isDeprecated, Map<String, Object> paramMap) {
            this.callback = callback;
            this.logCallBackHelper = new LogCallBackHelper(tag, className, method, isDeprecated, paramMap);
        }

        @Override // io.rong.imlib.IRongCoreCallback.ISendMessageCallback
        public void onAttached(Message message) {
            IRongCoreCallback.ISendMessageCallback iSendMessageCallback = this.callback;
            if (iSendMessageCallback != null) {
                iSendMessageCallback.onAttached(message);
            }
        }

        @Override // io.rong.imlib.IRongCoreCallback.ISendMessageCallback
        public void onSuccess(Message message) {
            this.logCallBackHelper.logResult(true);
            IRongCoreCallback.ISendMessageCallback iSendMessageCallback = this.callback;
            if (iSendMessageCallback != null) {
                iSendMessageCallback.onSuccess(message);
            }
        }

        @Override // io.rong.imlib.IRongCoreCallback.ISendMessageCallback
        public void onError(Message message, IRongCoreEnum.CoreErrorCode coreErrorCode) {
            this.logCallBackHelper.logError(coreErrorCode);
            IRongCoreCallback.ISendMessageCallback iSendMessageCallback = this.callback;
            if (iSendMessageCallback != null) {
                iSendMessageCallback.onError(message, coreErrorCode);
            }
        }
    }

    static class LogSendImageMessageWithUploadListenerCallback extends IRongCoreCallback.SendImageMessageWithUploadListenerCallback {
        private final IRongCoreCallback.SendImageMessageWithUploadListenerCallback callback;
        private final LogCallBackHelper logCallBackHelper;

        LogSendImageMessageWithUploadListenerCallback(IRongCoreCallback.SendImageMessageWithUploadListenerCallback callback, String tag, String className, String method, Boolean isDeprecated, Map<String, Object> paramMap) {
            this.callback = callback;
            this.logCallBackHelper = new LogCallBackHelper(tag, className, method, isDeprecated, paramMap);
        }

        @Override // io.rong.imlib.IRongCoreCallback.SendImageMessageWithUploadListenerCallback
        public void onAttached(Message message, IRongCoreListener.UploadImageStatusListener watcher) {
            IRongCoreCallback.SendImageMessageWithUploadListenerCallback sendImageMessageWithUploadListenerCallback = this.callback;
            if (sendImageMessageWithUploadListenerCallback != null) {
                sendImageMessageWithUploadListenerCallback.onAttached(message, watcher);
            }
        }

        @Override // io.rong.imlib.IRongCoreCallback.SendImageMessageWithUploadListenerCallback
        public void onSuccess(Message message) {
            this.logCallBackHelper.logResult(DataBuriedHelper.SUCCESS);
            IRongCoreCallback.SendImageMessageWithUploadListenerCallback sendImageMessageWithUploadListenerCallback = this.callback;
            if (sendImageMessageWithUploadListenerCallback != null) {
                sendImageMessageWithUploadListenerCallback.onSuccess(message);
            }
        }

        @Override // io.rong.imlib.IRongCoreCallback.SendImageMessageWithUploadListenerCallback
        public void onProgress(Message message, int progress) {
            IRongCoreCallback.SendImageMessageWithUploadListenerCallback sendImageMessageWithUploadListenerCallback = this.callback;
            if (sendImageMessageWithUploadListenerCallback != null) {
                sendImageMessageWithUploadListenerCallback.onProgress(message, progress);
            }
        }

        @Override // io.rong.imlib.IRongCoreCallback.SendImageMessageWithUploadListenerCallback
        void onAttachedCallback(final Message message, final IRongCoreListener.UploadImageStatusListener watcher) {
            IRongCoreCallback.SendImageMessageWithUploadListenerCallback sendImageMessageWithUploadListenerCallback = this.callback;
            if (sendImageMessageWithUploadListenerCallback != null) {
                sendImageMessageWithUploadListenerCallback.onAttachedCallback(message, watcher);
            }
        }

        @Override // io.rong.imlib.IRongCoreCallback.SendImageMessageWithUploadListenerCallback
        void onFail(final Message message, final IRongCoreEnum.CoreErrorCode code) {
            this.logCallBackHelper.logError(code);
            IRongCoreCallback.SendImageMessageWithUploadListenerCallback sendImageMessageWithUploadListenerCallback = this.callback;
            if (sendImageMessageWithUploadListenerCallback != null) {
                sendImageMessageWithUploadListenerCallback.onFail(message, code);
            }
        }

        @Override // io.rong.imlib.IRongCoreCallback.SendImageMessageWithUploadListenerCallback
        public void onError(Message message, IRongCoreEnum.CoreErrorCode coreErrorCode) {
            this.logCallBackHelper.logError(coreErrorCode);
            IRongCoreCallback.SendImageMessageWithUploadListenerCallback sendImageMessageWithUploadListenerCallback = this.callback;
            if (sendImageMessageWithUploadListenerCallback != null) {
                sendImageMessageWithUploadListenerCallback.onError(message, coreErrorCode);
            }
        }
    }

    static class LogSendImageMessageCallback extends IRongCoreCallback.SendImageMessageCallback {
        private final IRongCoreCallback.SendImageMessageCallback callback;
        private final LogCallBackHelper logCallBackHelper;

        LogSendImageMessageCallback(IRongCoreCallback.SendImageMessageCallback callback, String tag, String className, String method, Boolean isDeprecated, Map<String, Object> paramMap) {
            this.callback = callback;
            this.logCallBackHelper = new LogCallBackHelper(tag, className, method, isDeprecated, paramMap);
        }

        @Override // io.rong.imlib.IRongCoreCallback.SendImageMessageCallback
        public void onAttached(Message message) {
            IRongCoreCallback.SendImageMessageCallback sendImageMessageCallback = this.callback;
            if (sendImageMessageCallback != null) {
                sendImageMessageCallback.onAttached(message);
            }
        }

        @Override // io.rong.imlib.IRongCoreCallback.SendImageMessageCallback
        public void onProgress(Message message, int progress) {
            IRongCoreCallback.SendImageMessageCallback sendImageMessageCallback = this.callback;
            if (sendImageMessageCallback != null) {
                sendImageMessageCallback.onProgress(message, progress);
            }
        }

        @Override // io.rong.imlib.IRongCoreCallback.SendImageMessageCallback
        void onProgressCallback(final Message message, final int progress) {
            IRongCoreCallback.SendImageMessageCallback sendImageMessageCallback = this.callback;
            if (sendImageMessageCallback != null) {
                sendImageMessageCallback.onProgressCallback(message, progress);
            }
        }

        @Override // io.rong.imlib.IRongCoreCallback.SendImageMessageCallback
        void onAttachedCallback(final Message message) {
            IRongCoreCallback.SendImageMessageCallback sendImageMessageCallback = this.callback;
            if (sendImageMessageCallback != null) {
                sendImageMessageCallback.onAttachedCallback(message);
            }
        }

        @Override // io.rong.imlib.IRongCoreCallback.ResultCallback
        public void onCallback(Integer integer) {
            this.logCallBackHelper.logResult(DataBuriedHelper.SUCCESS);
            IRongCoreCallback.SendImageMessageCallback sendImageMessageCallback = this.callback;
            if (sendImageMessageCallback != null) {
                sendImageMessageCallback.onCallback(integer);
            }
        }

        @Override // io.rong.imlib.IRongCoreCallback.SendImageMessageCallback
        public void onSuccess(Message message) {
            this.logCallBackHelper.logResult(DataBuriedHelper.SUCCESS);
            IRongCoreCallback.SendImageMessageCallback sendImageMessageCallback = this.callback;
            if (sendImageMessageCallback != null) {
                sendImageMessageCallback.onSuccess(message);
            }
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // io.rong.imlib.IRongCoreCallback.SendImageMessageCallback, io.rong.imlib.IRongCoreCallback.ResultCallback
        public void onSuccess(Integer integer) {
            this.logCallBackHelper.logResult(DataBuriedHelper.SUCCESS);
            IRongCoreCallback.SendImageMessageCallback sendImageMessageCallback = this.callback;
            if (sendImageMessageCallback != null) {
                sendImageMessageCallback.onSuccess(integer);
            }
        }

        @Override // io.rong.imlib.IRongCoreCallback.SendImageMessageCallback
        void onFail(final Message message, final IRongCoreEnum.CoreErrorCode code) {
            this.logCallBackHelper.logError(code);
            IRongCoreCallback.SendImageMessageCallback sendImageMessageCallback = this.callback;
            if (sendImageMessageCallback != null) {
                sendImageMessageCallback.onFail(message, code);
            }
        }

        @Override // io.rong.imlib.IRongCoreCallback.SendImageMessageCallback
        public void onError(Message message, IRongCoreEnum.CoreErrorCode coreErrorCode) {
            this.logCallBackHelper.logError(coreErrorCode);
            IRongCoreCallback.SendImageMessageCallback sendImageMessageCallback = this.callback;
            if (sendImageMessageCallback != null) {
                sendImageMessageCallback.onError(message, coreErrorCode);
            }
        }

        @Override // io.rong.imlib.IRongCoreCallback.SendImageMessageCallback, io.rong.imlib.IRongCoreCallback.SendMessageCallback
        public void onError(Integer messageId, IRongCoreEnum.CoreErrorCode coreErrorCode) {
            this.logCallBackHelper.logError(coreErrorCode);
            IRongCoreCallback.SendImageMessageCallback sendImageMessageCallback = this.callback;
            if (sendImageMessageCallback != null) {
                sendImageMessageCallback.onError(messageId, coreErrorCode);
            }
        }
    }

    static class LogDownloadMediaCallback extends IRongCoreCallback.DownloadMediaCallback {
        private final IRongCoreCallback.DownloadMediaCallback callback;
        private final LogCallBackHelper logCallBackHelper;

        LogDownloadMediaCallback(IRongCoreCallback.DownloadMediaCallback callback, String tag, String className, String method, Boolean isDeprecated, Map<String, Object> paramMap) {
            this.callback = callback;
            this.logCallBackHelper = new LogCallBackHelper(tag, className, method, isDeprecated, paramMap);
        }

        @Override // io.rong.imlib.IRongCoreCallback.ResultCallback
        public void onSuccess(String t) {
            IRongCoreCallback.DownloadMediaCallback downloadMediaCallback = this.callback;
            if (downloadMediaCallback != null) {
                downloadMediaCallback.onSuccess(t);
            }
        }

        @Override // io.rong.imlib.IRongCoreCallback.ResultCallback
        public void onError(IRongCoreEnum.CoreErrorCode e) {
            IRongCoreCallback.DownloadMediaCallback downloadMediaCallback = this.callback;
            if (downloadMediaCallback != null) {
                downloadMediaCallback.onError(e);
            }
        }

        @Override // io.rong.imlib.IRongCoreCallback.ResultCallback
        public void onFail(int errorCode) {
            this.logCallBackHelper.logError(Integer.valueOf(errorCode));
            IRongCoreCallback.DownloadMediaCallback downloadMediaCallback = this.callback;
            if (downloadMediaCallback != null) {
                downloadMediaCallback.onFail(errorCode);
            }
        }

        @Override // io.rong.imlib.IRongCoreCallback.ResultCallback
        public void onFail(IRongCoreEnum.CoreErrorCode coreErrorCode) {
            this.logCallBackHelper.logError(Integer.valueOf(coreErrorCode.getValue()));
            IRongCoreCallback.DownloadMediaCallback downloadMediaCallback = this.callback;
            if (downloadMediaCallback != null) {
                downloadMediaCallback.onFail(coreErrorCode);
            }
        }

        @Override // io.rong.imlib.IRongCoreCallback.ResultCallback
        public void onCallback(String t) {
            this.logCallBackHelper.logResult(t);
            IRongCoreCallback.DownloadMediaCallback downloadMediaCallback = this.callback;
            if (downloadMediaCallback != null) {
                downloadMediaCallback.onCallback(t);
            }
        }

        @Override // io.rong.imlib.IRongCoreCallback.DownloadMediaCallback
        public void onProgress(int progress) {
            IRongCoreCallback.DownloadMediaCallback downloadMediaCallback = this.callback;
            if (downloadMediaCallback != null) {
                downloadMediaCallback.onProgress(progress);
            }
        }
    }

    static class LogIGetBatchRemoteUltraGroupMessageCallback implements IRongCoreCallback.IGetBatchRemoteUltraGroupMessageCallback {
        private final IRongCoreCallback.IGetBatchRemoteUltraGroupMessageCallback callback;
        private final LogCallBackHelper logCallBackHelper;

        LogIGetBatchRemoteUltraGroupMessageCallback(IRongCoreCallback.IGetBatchRemoteUltraGroupMessageCallback callback, String tag, String className, String method, Boolean isDeprecated, Map<String, Object> paramMap) {
            this.callback = callback;
            this.logCallBackHelper = new LogCallBackHelper(tag, className, method, isDeprecated, paramMap);
        }

        @Override // io.rong.imlib.IRongCoreCallback.IGetBatchRemoteUltraGroupMessageCallback
        public void callback(List<Message> matchedMsgList, List<Message> notMatchedMsgList) {
            this.logCallBackHelper.logResult(FwLog.param(DataBuriedHelper.KEY_SESSION, Long.valueOf(this.logCallBackHelper.session)).add("matched", Integer.valueOf(matchedMsgList == null ? 0 : matchedMsgList.size())).add("nomatched", Integer.valueOf(notMatchedMsgList != null ? notMatchedMsgList.size() : 0)).add("list", matchedMsgList == null ? "" : ChannelClientImpl.createLogMsgFromMessageList(matchedMsgList)));
            IRongCoreCallback.IGetBatchRemoteUltraGroupMessageCallback iGetBatchRemoteUltraGroupMessageCallback = this.callback;
            if (iGetBatchRemoteUltraGroupMessageCallback != null) {
                iGetBatchRemoteUltraGroupMessageCallback.callback(matchedMsgList, notMatchedMsgList);
            }
        }

        @Override // io.rong.imlib.IRongCoreCallback.IGetBatchRemoteUltraGroupMessageCallback
        public void onSuccess(List<Message> matchedMsgList, List<Message> notMatchedMsgList) {
            IRongCoreCallback.IGetBatchRemoteUltraGroupMessageCallback iGetBatchRemoteUltraGroupMessageCallback = this.callback;
            if (iGetBatchRemoteUltraGroupMessageCallback != null) {
                iGetBatchRemoteUltraGroupMessageCallback.onSuccess(matchedMsgList, notMatchedMsgList);
            }
        }

        @Override // io.rong.imlib.IRongCoreCallback.IGetBatchRemoteUltraGroupMessageCallback
        public void onFail(IRongCoreEnum.CoreErrorCode errorCode) {
            this.logCallBackHelper.logError(errorCode);
            IRongCoreCallback.IGetBatchRemoteUltraGroupMessageCallback iGetBatchRemoteUltraGroupMessageCallback = this.callback;
            if (iGetBatchRemoteUltraGroupMessageCallback != null) {
                iGetBatchRemoteUltraGroupMessageCallback.onFail(errorCode);
            }
        }

        @Override // io.rong.imlib.IRongCoreCallback.IGetBatchRemoteUltraGroupMessageCallback
        public void onError(IRongCoreEnum.CoreErrorCode errorCode) {
            IRongCoreCallback.IGetBatchRemoteUltraGroupMessageCallback iGetBatchRemoteUltraGroupMessageCallback = this.callback;
            if (iGetBatchRemoteUltraGroupMessageCallback != null) {
                iGetBatchRemoteUltraGroupMessageCallback.onError(errorCode);
            }
        }
    }

    static class LogIGetMessageCallbackEx implements IRongCoreCallback.IGetMessageCallbackEx {
        private final IRongCoreCallback.IGetMessageCallbackEx callback;
        private final LogCallBackHelper logCallBackHelper;

        LogIGetMessageCallbackEx(IRongCoreCallback.IGetMessageCallbackEx callback, String tag, String className, String method, Boolean isDeprecated, Map<String, Object> paramMap) {
            this.callback = callback;
            this.logCallBackHelper = new LogCallBackHelper(tag, className, method, isDeprecated, paramMap);
        }

        @Override // io.rong.imlib.IRongCoreCallback.IGetMessageCallbackEx
        public void onComplete(final List<Message> messageList, final long syncTimestamp, final boolean hasMoreMsg, final IRongCoreEnum.CoreErrorCode errorCode) {
            this.logCallBackHelper.logResult(FwLog.param(DataBuriedHelper.KEY_SESSION, Long.valueOf(this.logCallBackHelper.session)).add("callbackTimestamp", Long.valueOf(syncTimestamp)).add("isRemaining", Boolean.valueOf(hasMoreMsg)).add("msgList", Integer.valueOf(messageList == null ? 0 : messageList.size())));
            if (this.callback != null) {
                ExecutorFactory.runOnMainThreadSafety(new Runnable() { // from class: io.rong.imlib.DataBuriedHelper$LogIGetMessageCallbackEx$$ExternalSyntheticLambda0
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f$0.m304xd5591952(messageList, syncTimestamp, hasMoreMsg, errorCode);
                    }
                });
            }
        }

        /* renamed from: lambda$onComplete$0$io-rong-imlib-DataBuriedHelper$LogIGetMessageCallbackEx, reason: not valid java name */
        /* synthetic */ void m304xd5591952(List list, long j, boolean z, IRongCoreEnum.CoreErrorCode coreErrorCode) {
            this.callback.onComplete(list, j, z, coreErrorCode);
        }

        @Override // io.rong.imlib.IRongCoreCallback.IGetMessageCallbackEx
        public void onFail(final IRongCoreEnum.CoreErrorCode errorCode) {
            this.logCallBackHelper.logError(errorCode);
            if (this.callback != null) {
                ExecutorFactory.runOnMainThreadSafety(new Runnable() { // from class: io.rong.imlib.DataBuriedHelper$LogIGetMessageCallbackEx$$ExternalSyntheticLambda1
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f$0.m305xf2458df8(errorCode);
                    }
                });
            }
        }

        /* renamed from: lambda$onFail$1$io-rong-imlib-DataBuriedHelper$LogIGetMessageCallbackEx, reason: not valid java name */
        /* synthetic */ void m305xf2458df8(IRongCoreEnum.CoreErrorCode coreErrorCode) {
            this.callback.onFail(coreErrorCode);
        }
    }

    static class LogIGetMessagesByUIDsCallback implements IRongCoreCallback.IGetMessagesByUIDsCallback {
        private final IRongCoreCallback.IGetMessagesByUIDsCallback callback;
        private final LogCallBackHelper logCallBackHelper;

        LogIGetMessagesByUIDsCallback(IRongCoreCallback.IGetMessagesByUIDsCallback callback, String tag, String className, String method, Boolean isDeprecated, Map<String, Object> paramMap) {
            this.callback = callback;
            this.logCallBackHelper = new LogCallBackHelper(tag, className, method, isDeprecated, paramMap);
        }

        @Override // io.rong.imlib.IRongCoreCallback.IGetMessagesByUIDsCallback
        public void callback(List<Message> messageList, List<String> mismatchList) {
            logResult(messageList, mismatchList);
            IRongCoreCallback.IGetMessagesByUIDsCallback iGetMessagesByUIDsCallback = this.callback;
            if (iGetMessagesByUIDsCallback != null) {
                iGetMessagesByUIDsCallback.callback(messageList, mismatchList);
            }
        }

        @Override // io.rong.imlib.IRongCoreCallback.IGetMessagesByUIDsCallback
        public void onSuccess(List<Message> messageList, List<String> mismatchList) {
            logResult(messageList, mismatchList);
            IRongCoreCallback.IGetMessagesByUIDsCallback iGetMessagesByUIDsCallback = this.callback;
            if (iGetMessagesByUIDsCallback != null) {
                iGetMessagesByUIDsCallback.onSuccess(messageList, mismatchList);
            }
        }

        private void logResult(List<Message> messageList, List<String> mismatchList) {
            this.logCallBackHelper.logResult(FwLog.param(DataBuriedHelper.KEY_SESSION, Long.valueOf(this.logCallBackHelper.session)).add("match", Integer.valueOf(messageList == null ? 0 : messageList.size())).add("noMatch", Integer.valueOf(mismatchList != null ? mismatchList.size() : 0)));
        }

        @Override // io.rong.imlib.IRongCoreCallback.IGetMessagesByUIDsCallback
        public void onFail(IRongCoreEnum.CoreErrorCode errorCode) {
            this.logCallBackHelper.logError(errorCode);
            IRongCoreCallback.IGetMessagesByUIDsCallback iGetMessagesByUIDsCallback = this.callback;
            if (iGetMessagesByUIDsCallback != null) {
                iGetMessagesByUIDsCallback.onFail(errorCode);
            }
        }

        @Override // io.rong.imlib.IRongCoreCallback.IGetMessagesByUIDsCallback
        public void onError(IRongCoreEnum.CoreErrorCode errorCode) {
            this.logCallBackHelper.logError(errorCode);
            IRongCoreCallback.IGetMessagesByUIDsCallback iGetMessagesByUIDsCallback = this.callback;
            if (iGetMessagesByUIDsCallback != null) {
                iGetMessagesByUIDsCallback.onError(errorCode);
            }
        }
    }

    static class LogResultCallbackEx<T, K, M> extends IRongCoreCallback.ResultCallbackEx<T, K, M> {
        private final IRongCoreCallback.ResultCallbackEx<T, K, M> callback;
        private final LogCallBackHelper logCallBackHelper;

        LogResultCallbackEx(IRongCoreCallback.ResultCallbackEx<T, K, M> callback, String tag, String className, String method, Boolean isDeprecated, Map<String, Object> paramMap) {
            this.callback = callback;
            this.logCallBackHelper = new LogCallBackHelper(tag, className, method, isDeprecated, paramMap);
        }

        @Override // io.rong.imlib.IRongCoreCallback.ResultCallbackEx
        public void onSuccess(T t, K k, M m) {
            IRongCoreCallback.ResultCallbackEx<T, K, M> resultCallbackEx = this.callback;
            if (resultCallbackEx != null) {
                resultCallbackEx.onSuccess(t, k, m);
            }
        }

        @Override // io.rong.imlib.IRongCoreCallback.ResultCallbackEx
        public void onError(IRongCoreEnum.CoreErrorCode e) {
            IRongCoreCallback.ResultCallbackEx<T, K, M> resultCallbackEx = this.callback;
            if (resultCallbackEx != null) {
                resultCallbackEx.onError(e);
            }
        }

        @Override // io.rong.imlib.IRongCoreCallback.ResultCallbackEx
        public void onFail(IRongCoreEnum.CoreErrorCode e) {
            this.logCallBackHelper.logError(e);
            IRongCoreCallback.ResultCallbackEx<T, K, M> resultCallbackEx = this.callback;
            if (resultCallbackEx != null) {
                resultCallbackEx.onFail(e);
            }
        }

        @Override // io.rong.imlib.IRongCoreCallback.ResultCallbackEx
        public void onFail(int errorCode) {
            this.logCallBackHelper.logError(Integer.valueOf(errorCode));
            IRongCoreCallback.ResultCallbackEx<T, K, M> resultCallbackEx = this.callback;
            if (resultCallbackEx != null) {
                resultCallbackEx.onFail(errorCode);
            }
        }

        @Override // io.rong.imlib.IRongCoreCallback.ResultCallbackEx
        public void onCallback(T t, K k, M m) {
            this.logCallBackHelper.logResult(FwLog.param(DataBuriedHelper.KEY_SESSION, Long.valueOf(this.logCallBackHelper.session)).add("param1", t).add("param2", k).add("param3", m));
            IRongCoreCallback.ResultCallbackEx<T, K, M> resultCallbackEx = this.callback;
            if (resultCallbackEx != null) {
                resultCallbackEx.onCallback(t, k, m);
            }
        }
    }

    static class LogGetNotificationQuietHoursCallbackEx extends IRongCoreCallback.GetNotificationQuietHoursCallbackEx {
        private final IRongCoreCallback.GetNotificationQuietHoursCallbackEx callback;
        private final LogCallBackHelper logCallBackHelper;

        LogGetNotificationQuietHoursCallbackEx(IRongCoreCallback.GetNotificationQuietHoursCallbackEx callback, String tag, String className, String method, Boolean isDeprecated, Map<String, Object> paramMap) {
            this.callback = callback;
            this.logCallBackHelper = new LogCallBackHelper(tag, className, method, isDeprecated, paramMap);
        }

        @Override // io.rong.imlib.IRongCoreCallback.ResultCallback
        public void onCallback(String s) {
            this.logCallBackHelper.logResult(s);
            IRongCoreCallback.GetNotificationQuietHoursCallbackEx getNotificationQuietHoursCallbackEx = this.callback;
            if (getNotificationQuietHoursCallbackEx != null) {
                getNotificationQuietHoursCallbackEx.onCallback(s);
            }
        }

        @Override // io.rong.imlib.IRongCoreCallback.GetNotificationQuietHoursCallbackEx
        void onCallback(String startTime, int spanMinutes, IRongCoreEnum.PushNotificationQuietHoursLevel level) {
            logResult(startTime, spanMinutes, level);
            IRongCoreCallback.GetNotificationQuietHoursCallbackEx getNotificationQuietHoursCallbackEx = this.callback;
            if (getNotificationQuietHoursCallbackEx != null) {
                getNotificationQuietHoursCallbackEx.onCallback(startTime, spanMinutes, level);
            }
        }

        @Override // io.rong.imlib.IRongCoreCallback.GetNotificationQuietHoursCallbackEx
        public void onSuccess(String startTime, int spanMinutes, IRongCoreEnum.PushNotificationQuietHoursLevel level) {
            logResult(startTime, spanMinutes, level);
            IRongCoreCallback.GetNotificationQuietHoursCallbackEx getNotificationQuietHoursCallbackEx = this.callback;
            if (getNotificationQuietHoursCallbackEx != null) {
                getNotificationQuietHoursCallbackEx.onSuccess(startTime, spanMinutes, level);
            }
        }

        private void logResult(String startTime, int spanMinutes, IRongCoreEnum.PushNotificationQuietHoursLevel level) {
            this.logCallBackHelper.logResult(FwLog.param(DataBuriedHelper.KEY_SESSION, Long.valueOf(this.logCallBackHelper.session)).add(Constant.START_TIME, startTime).add("spanMinutes", Integer.valueOf(spanMinutes)).add(DBHelpTool.RecordEntry.COLUMN_NAME_LEVEL, level));
        }

        @Override // io.rong.imlib.IRongCoreCallback.ResultCallback
        public void onFail(IRongCoreEnum.CoreErrorCode coreErrorCode) {
            this.logCallBackHelper.logError(coreErrorCode);
            IRongCoreCallback.GetNotificationQuietHoursCallbackEx getNotificationQuietHoursCallbackEx = this.callback;
            if (getNotificationQuietHoursCallbackEx != null) {
                getNotificationQuietHoursCallbackEx.onFail(coreErrorCode);
            }
        }

        @Override // io.rong.imlib.IRongCoreCallback.GetNotificationQuietHoursCallbackEx, io.rong.imlib.IRongCoreCallback.ResultCallback
        public void onError(IRongCoreEnum.CoreErrorCode coreErrorCode) {
            this.logCallBackHelper.logError(coreErrorCode);
            IRongCoreCallback.GetNotificationQuietHoursCallbackEx getNotificationQuietHoursCallbackEx = this.callback;
            if (getNotificationQuietHoursCallbackEx != null) {
                getNotificationQuietHoursCallbackEx.onError(coreErrorCode);
            }
        }
    }

    static class LogSubscribeEventCallback<T> implements IRongCoreCallback.SubscribeEventCallback<T> {
        private final IRongCoreCallback.SubscribeEventCallback<T> callback;
        private final LogCallBackHelper logCallBackHelper;

        LogSubscribeEventCallback(IRongCoreCallback.SubscribeEventCallback<T> callback, String tag, String className, String method, Boolean isDeprecated, Map<String, Object> paramMap) {
            this.callback = callback;
            this.logCallBackHelper = new LogCallBackHelper(tag, className, method, isDeprecated, paramMap);
        }

        @Override // io.rong.imlib.IRongCoreCallback.OperationCallbackEx
        public void onCallback() {
            this.logCallBackHelper.logResult(DataBuriedHelper.SUCCESS);
            IRongCoreCallback.SubscribeEventCallback<T> subscribeEventCallback = this.callback;
            if (subscribeEventCallback != null) {
                subscribeEventCallback.onCallback();
            }
        }

        @Override // io.rong.imlib.IRongCoreCallback.OperationCallbackEx
        public void onSuccess() {
            IRongCoreCallback.SubscribeEventCallback<T> subscribeEventCallback = this.callback;
            if (subscribeEventCallback != null) {
                subscribeEventCallback.onSuccess();
            }
        }

        @Override // io.rong.imlib.IRongCoreCallback.OperationCallbackEx
        public void onFail(int errorCode, T t) {
            this.logCallBackHelper.logError(Integer.valueOf(errorCode));
            IRongCoreCallback.SubscribeEventCallback<T> subscribeEventCallback = this.callback;
            if (subscribeEventCallback != null) {
                subscribeEventCallback.onFail(errorCode, (int) t);
            }
        }

        @Override // io.rong.imlib.IRongCoreCallback.OperationCallbackEx
        public void onFail(IRongCoreEnum.CoreErrorCode errorCode, T t) {
            this.logCallBackHelper.logError(errorCode);
            IRongCoreCallback.SubscribeEventCallback<T> subscribeEventCallback = this.callback;
            if (subscribeEventCallback != null) {
                subscribeEventCallback.onFail(errorCode, (IRongCoreEnum.CoreErrorCode) t);
            }
        }

        @Override // io.rong.imlib.IRongCoreCallback.SubscribeEventCallback
        public void onError(int errorCode, T t) {
            IRongCoreCallback.SubscribeEventCallback<T> subscribeEventCallback = this.callback;
            if (subscribeEventCallback != null) {
                subscribeEventCallback.onError(errorCode, (int) t);
            }
        }

        @Override // io.rong.imlib.IRongCoreCallback.SubscribeEventCallback, io.rong.imlib.IRongCoreCallback.OperationCallbackEx
        public void onError(IRongCoreEnum.CoreErrorCode errorCode, T t) {
            IRongCoreCallback.SubscribeEventCallback<T> subscribeEventCallback = this.callback;
            if (subscribeEventCallback != null) {
                subscribeEventCallback.onError(errorCode, (IRongCoreEnum.CoreErrorCode) t);
            }
        }
    }

    static class LogIGetGroupMessageDeliverListCallback implements IRongCoreListener.IGetGroupMessageDeliverListCallback {
        private final IRongCoreListener.IGetGroupMessageDeliverListCallback callback;
        private final LogCallBackHelper logCallBackHelper;

        public LogIGetGroupMessageDeliverListCallback(IRongCoreListener.IGetGroupMessageDeliverListCallback callback, String tag, String className, String method, Boolean isDeprecated, Map<String, Object> paramMap) {
            this.callback = callback;
            this.logCallBackHelper = new LogCallBackHelper(tag, className, method, isDeprecated, paramMap);
        }

        @Override // io.rong.imlib.IRongCoreListener.IGetGroupMessageDeliverListCallback
        public void onSuccess(int totalCount, List<GroupMessageDeliverUser> users) {
            this.logCallBackHelper.logResult(FwLog.param(DataBuriedHelper.KEY_SESSION, Long.valueOf(this.logCallBackHelper.session)).add("totalCount", Integer.valueOf(totalCount)).add("users", Integer.valueOf(users == null ? 0 : users.size())));
            IRongCoreListener.IGetGroupMessageDeliverListCallback iGetGroupMessageDeliverListCallback = this.callback;
            if (iGetGroupMessageDeliverListCallback != null) {
                iGetGroupMessageDeliverListCallback.onSuccess(totalCount, users);
            }
        }

        @Override // io.rong.imlib.IRongCoreListener.IGetGroupMessageDeliverListCallback
        public void onError(IRongCoreEnum.CoreErrorCode coreErrorCode) {
            this.logCallBackHelper.logError(coreErrorCode);
            IRongCoreListener.IGetGroupMessageDeliverListCallback iGetGroupMessageDeliverListCallback = this.callback;
            if (iGetGroupMessageDeliverListCallback != null) {
                iGetGroupMessageDeliverListCallback.onError(coreErrorCode);
            }
        }
    }

    static class LogCreateGroupCallback implements IRongCoreCallback.CreateGroupCallback {
        private final IRongCoreCallback.CreateGroupCallback callback;
        private final LogCallBackHelper logCallBackHelper;

        public LogCreateGroupCallback(IRongCoreCallback.CreateGroupCallback callback, String tag, String className, String method, Boolean isDeprecated, Map<String, Object> paramMap) {
            this.callback = callback;
            this.logCallBackHelper = new LogCallBackHelper(tag, className, method, isDeprecated, paramMap);
        }

        @Override // io.rong.imlib.IRongCoreCallback.CreateGroupCallback
        public void onSuccess(IRongCoreEnum.CoreErrorCode processCode) {
            IRongCoreCallback.CreateGroupCallback createGroupCallback = this.callback;
            if (createGroupCallback != null) {
                createGroupCallback.onSuccess(processCode);
            }
        }

        @Override // io.rong.imlib.IRongCoreCallback.CreateGroupCallback
        public void onError(IRongCoreEnum.CoreErrorCode errorCode, String errorData) {
            IRongCoreCallback.CreateGroupCallback createGroupCallback = this.callback;
            if (createGroupCallback != null) {
                createGroupCallback.onError(errorCode, errorData);
            }
        }

        @Override // io.rong.imlib.IRongCoreCallback.CreateGroupCallback
        public void onCallback(int code) {
            this.logCallBackHelper.logResult(DataBuriedHelper.SUCCESS);
            IRongCoreCallback.CreateGroupCallback createGroupCallback = this.callback;
            if (createGroupCallback != null) {
                createGroupCallback.onCallback(code);
            }
        }

        @Override // io.rong.imlib.IRongCoreCallback.CreateGroupCallback
        public void onFail(int errorCode, String errorData) {
            this.logCallBackHelper.logError(Integer.valueOf(errorCode));
            IRongCoreCallback.CreateGroupCallback createGroupCallback = this.callback;
            if (createGroupCallback != null) {
                createGroupCallback.onFail(errorCode, errorData);
            }
        }

        @Override // io.rong.imlib.IRongCoreCallback.CreateGroupCallback
        public void onFail(IRongCoreEnum.CoreErrorCode code, String errorData) {
            this.logCallBackHelper.logError(Integer.valueOf(code.getValue()));
            IRongCoreCallback.CreateGroupCallback createGroupCallback = this.callback;
            if (createGroupCallback != null) {
                createGroupCallback.onFail(code, errorData);
            }
        }
    }

    static class LogExamineCreateGroupCallback implements IRongCoreCallback.ExamineCreateGroupCallback {
        private final IRongCoreCallback.ExamineCreateGroupCallback callback;
        private final LogCallBackHelper logCallBackHelper;

        public LogExamineCreateGroupCallback(IRongCoreCallback.ExamineCreateGroupCallback callback, String tag, String className, String method, Boolean isDeprecated, Map<String, Object> paramMap) {
            this.callback = callback;
            this.logCallBackHelper = new LogCallBackHelper(tag, className, method, isDeprecated, paramMap);
        }

        @Override // io.rong.imlib.IRongCoreCallback.ExamineCreateGroupCallback
        public void onSuccess(IRongCoreEnum.CoreErrorCode processCode) {
            IRongCoreCallback.ExamineCreateGroupCallback examineCreateGroupCallback = this.callback;
            if (examineCreateGroupCallback != null) {
                examineCreateGroupCallback.onSuccess(processCode);
            }
        }

        @Override // io.rong.imlib.IRongCoreCallback.ExamineCreateGroupCallback
        public void onError(IRongCoreEnum.CoreErrorCode errorCode, List<String> errorData) {
            IRongCoreCallback.ExamineCreateGroupCallback examineCreateGroupCallback = this.callback;
            if (examineCreateGroupCallback != null) {
                examineCreateGroupCallback.onError(errorCode, errorData);
            }
        }

        @Override // io.rong.imlib.IRongCoreCallback.ExamineCreateGroupCallback
        public void onCallback(int code) {
            this.logCallBackHelper.logResult(DataBuriedHelper.SUCCESS);
            IRongCoreCallback.ExamineCreateGroupCallback examineCreateGroupCallback = this.callback;
            if (examineCreateGroupCallback != null) {
                examineCreateGroupCallback.onCallback(code);
            }
        }

        @Override // io.rong.imlib.IRongCoreCallback.ExamineCreateGroupCallback
        public void onFail(int errorCode, List<String> errorData) {
            this.logCallBackHelper.logError(Integer.valueOf(errorCode));
            IRongCoreCallback.ExamineCreateGroupCallback examineCreateGroupCallback = this.callback;
            if (examineCreateGroupCallback != null) {
                examineCreateGroupCallback.onFail(errorCode, errorData);
            }
        }
    }

    static class LogOperationCallbackEx<T> implements IRongCoreCallback.OperationCallbackEx<T> {
        private final IRongCoreCallback.OperationCallbackEx<T> callback;
        private final LogCallBackHelper logCallBackHelper;

        public LogOperationCallbackEx(IRongCoreCallback.OperationCallbackEx<T> callback, String tag, String className, String method, Boolean isDeprecated, Map<String, Object> paramMap) {
            this.callback = callback;
            this.logCallBackHelper = new LogCallBackHelper(tag, className, method, isDeprecated, paramMap);
        }

        @Override // io.rong.imlib.IRongCoreCallback.OperationCallbackEx
        public void onSuccess() {
            IRongCoreCallback.OperationCallbackEx<T> operationCallbackEx = this.callback;
            if (operationCallbackEx != null) {
                operationCallbackEx.onSuccess();
            }
        }

        @Override // io.rong.imlib.IRongCoreCallback.OperationCallbackEx
        public void onError(IRongCoreEnum.CoreErrorCode errorCode, T errorData) {
            IRongCoreCallback.OperationCallbackEx<T> operationCallbackEx = this.callback;
            if (operationCallbackEx != null) {
                operationCallbackEx.onError(errorCode, errorData);
            }
        }

        @Override // io.rong.imlib.IRongCoreCallback.OperationCallbackEx
        public void onCallback() {
            this.logCallBackHelper.logResult(DataBuriedHelper.SUCCESS);
            IRongCoreCallback.OperationCallbackEx<T> operationCallbackEx = this.callback;
            if (operationCallbackEx != null) {
                operationCallbackEx.onCallback();
            }
        }

        @Override // io.rong.imlib.IRongCoreCallback.OperationCallbackEx
        public void onFail(int errorCode, T errorData) {
            this.logCallBackHelper.logError(Integer.valueOf(errorCode));
            IRongCoreCallback.OperationCallbackEx<T> operationCallbackEx = this.callback;
            if (operationCallbackEx != null) {
                operationCallbackEx.onFail(errorCode, (int) errorData);
            }
        }

        @Override // io.rong.imlib.IRongCoreCallback.OperationCallbackEx
        public void onFail(IRongCoreEnum.CoreErrorCode code, T errorData) {
            this.logCallBackHelper.logError(Integer.valueOf(code.getValue()));
            IRongCoreCallback.OperationCallbackEx<T> operationCallbackEx = this.callback;
            if (operationCallbackEx != null) {
                operationCallbackEx.onFail(code, (IRongCoreEnum.CoreErrorCode) errorData);
            }
        }
    }

    static class LogPageResultCallback<T> implements IRongCoreCallback.PageResultCallback<T> {
        private final IRongCoreCallback.PageResultCallback<T> callback;
        private final LogCallBackHelper logCallBackHelper;

        public LogPageResultCallback(IRongCoreCallback.PageResultCallback<T> callback, String tag, String className, String method, Boolean isDeprecated, Map<String, Object> paramMap) {
            this.callback = callback;
            this.logCallBackHelper = new LogCallBackHelper(tag, className, method, isDeprecated, paramMap);
        }

        @Override // io.rong.imlib.IRongCoreCallback.PageResultCallback
        public void onSuccess(PagingQueryResult<T> result) {
            IRongCoreCallback.PageResultCallback<T> pageResultCallback = this.callback;
            if (pageResultCallback != null) {
                pageResultCallback.onSuccess(result);
            }
        }

        @Override // io.rong.imlib.IRongCoreCallback.PageResultCallback
        public void onError(IRongCoreEnum.CoreErrorCode errorCode) {
            IRongCoreCallback.PageResultCallback<T> pageResultCallback = this.callback;
            if (pageResultCallback != null) {
                pageResultCallback.onError(errorCode);
            }
        }

        @Override // io.rong.imlib.IRongCoreCallback.PageResultCallback
        public void onCallback(PagingQueryResult<T> t) {
            this.logCallBackHelper.logResult(DataBuriedHelper.SUCCESS);
            IRongCoreCallback.PageResultCallback<T> pageResultCallback = this.callback;
            if (pageResultCallback != null) {
                pageResultCallback.onCallback(t);
            }
        }

        @Override // io.rong.imlib.IRongCoreCallback.PageResultCallback
        public void onFail(int code) {
            this.logCallBackHelper.logError(Integer.valueOf(code));
            IRongCoreCallback.PageResultCallback<T> pageResultCallback = this.callback;
            if (pageResultCallback != null) {
                pageResultCallback.onFail(code);
            }
        }

        @Override // io.rong.imlib.IRongCoreCallback.PageResultCallback
        public void onFail(IRongCoreEnum.CoreErrorCode code) {
            this.logCallBackHelper.logError(Integer.valueOf(code.getValue()));
            IRongCoreCallback.PageResultCallback<T> pageResultCallback = this.callback;
            if (pageResultCallback != null) {
                pageResultCallback.onFail(code);
            }
        }
    }

    static class LogModifyMessageCallback implements IRongCoreCallback.ModifyMessageCallback {
        private final IRongCoreCallback.ModifyMessageCallback callback;
        private final LogCallBackHelper logCallBackHelper;

        LogModifyMessageCallback(IRongCoreCallback.ModifyMessageCallback callback, String tag, String className, String method, Boolean isDeprecated, Map<String, Object> paramMap) {
            this.callback = callback;
            this.logCallBackHelper = new LogCallBackHelper(tag, className, method, isDeprecated, paramMap);
        }

        @Override // io.rong.imlib.IRongCoreCallback.ModifyMessageCallback
        public void onComplete(IRongCoreEnum.CoreErrorCode errorCode, Message message) {
            this.logCallBackHelper.logResult(DataBuriedHelper.SUCCESS);
            IRongCoreCallback.ModifyMessageCallback modifyMessageCallback = this.callback;
            if (modifyMessageCallback != null) {
                modifyMessageCallback.onComplete(errorCode, message);
            }
        }
    }

    static class LogRefreshReferenceMessageCallback implements IRongCoreCallback.RefreshReferenceMessageCallback {
        private final IRongCoreCallback.RefreshReferenceMessageCallback callback;
        private final LogCallBackHelper logCallBackHelper;

        LogRefreshReferenceMessageCallback(IRongCoreCallback.RefreshReferenceMessageCallback callback, String tag, String className, String method, Boolean isDeprecated, Map<String, Object> paramMap) {
            this.callback = callback;
            this.logCallBackHelper = new LogCallBackHelper(tag, className, method, isDeprecated, paramMap);
        }

        @Override // io.rong.imlib.IRongCoreCallback.RefreshReferenceMessageCallback
        public void onLocalMessageBlock(List<MessageResult> msgList) {
            this.logCallBackHelper.logResult(DataBuriedHelper.SUCCESS);
            IRongCoreCallback.RefreshReferenceMessageCallback refreshReferenceMessageCallback = this.callback;
            if (refreshReferenceMessageCallback != null) {
                refreshReferenceMessageCallback.onLocalMessageBlock(msgList);
            }
        }

        @Override // io.rong.imlib.IRongCoreCallback.RefreshReferenceMessageCallback
        public void onRemoteMessageBlock(List<MessageResult> msgList) {
            this.logCallBackHelper.logResult(DataBuriedHelper.SUCCESS);
            IRongCoreCallback.RefreshReferenceMessageCallback refreshReferenceMessageCallback = this.callback;
            if (refreshReferenceMessageCallback != null) {
                refreshReferenceMessageCallback.onRemoteMessageBlock(msgList);
            }
        }

        @Override // io.rong.imlib.IRongCoreCallback.RefreshReferenceMessageCallback
        public void onError(IRongCoreEnum.CoreErrorCode errorCode) {
            this.logCallBackHelper.logError(Integer.valueOf(errorCode.getValue()));
            IRongCoreCallback.RefreshReferenceMessageCallback refreshReferenceMessageCallback = this.callback;
            if (refreshReferenceMessageCallback != null) {
                refreshReferenceMessageCallback.onError(errorCode);
            }
        }
    }
}
