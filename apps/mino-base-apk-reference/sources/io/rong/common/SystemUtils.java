package io.rong.common;

import android.app.ActivityManager;
import android.app.Application;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Build;
import android.os.Process;
import android.text.TextUtils;
import com.alipay.sdk.m.y.l;
import com.google.gson.Gson;
import io.rong.imlib.IRongCoreCallback;
import io.rong.imlib.IRongCoreEnum;
import io.rong.imlib.common.RongLibConst;
import io.rong.imlib.model.CmpData;
import io.rong.imlib.model.Conversation;
import io.rong.rtslog.RtsLogConst;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.regex.Pattern;

/* loaded from: classes2.dex */
public class SystemUtils {
    private static int APP_KEY_LENGTH_LIMIT = 20;
    private static final int CHANNEL_ID_MAX_LENGTH = 20;
    private static final String TAG = "io.rong.common.SystemUtils";
    private static final int TARGET_ID_MAX_LENGTH = 64;
    private static Context applicationContext;
    private static String currentProcessName;

    public static String getCurrentProcessName(Context context) {
        if (context == null) {
            return currentProcessName;
        }
        if (!TextUtils.isEmpty(currentProcessName)) {
            return currentProcessName;
        }
        String currentProcessNameByApplication = getCurrentProcessNameByApplication();
        currentProcessName = currentProcessNameByApplication;
        if (!TextUtils.isEmpty(currentProcessNameByApplication)) {
            return currentProcessName;
        }
        String currentProcessNameByActivityThread = getCurrentProcessNameByActivityThread();
        currentProcessName = currentProcessNameByActivityThread;
        if (!TextUtils.isEmpty(currentProcessNameByActivityThread)) {
            return currentProcessName;
        }
        String currentProcessNameByActivityManager = getCurrentProcessNameByActivityManager(context);
        currentProcessName = currentProcessNameByActivityManager;
        return currentProcessNameByActivityManager;
    }

    public static boolean isMainProcess(Context context) {
        if (context == null) {
            return false;
        }
        String currentProcessName2 = getCurrentProcessName(context);
        return currentProcessName2 != null && currentProcessName2.equals(context.getPackageName());
    }

    public static void setApplicationContext(Context context) {
        if (context != null) {
            applicationContext = context.getApplicationContext();
        }
    }

    public static Context getApplicationContext() {
        return applicationContext;
    }

    private static String getCurrentProcessNameByApplication() {
        if (Build.VERSION.SDK_INT >= 28) {
            return Application.getProcessName();
        }
        return null;
    }

    private static String getCurrentProcessNameByActivityThread() {
        try {
            Method declaredMethod = Class.forName("android.app.ActivityThread", false, Application.class.getClassLoader()).getDeclaredMethod("currentProcessName", new Class[0]);
            declaredMethod.setAccessible(true);
            Object objInvoke = declaredMethod.invoke(null, new Object[0]);
            if (objInvoke instanceof String) {
                return (String) objInvoke;
            }
            return null;
        } catch (Throwable th) {
            io.rong.common.rlog.RLog.e(TAG, th.toString());
            return null;
        }
    }

    private static String getCurrentProcessNameByActivityManager(Context context) {
        List<ActivityManager.RunningAppProcessInfo> runningAppProcesses;
        if (context == null) {
            return null;
        }
        int iMyPid = Process.myPid();
        ActivityManager activityManager = (ActivityManager) context.getSystemService("activity");
        if (activityManager != null && (runningAppProcesses = activityManager.getRunningAppProcesses()) != null) {
            for (ActivityManager.RunningAppProcessInfo runningAppProcessInfo : runningAppProcesses) {
                if (runningAppProcessInfo.pid == iMyPid) {
                    return runningAppProcessInfo.processName;
                }
            }
        }
        return null;
    }

    public static Intent registerReceiverCompat(Context context, BroadcastReceiver receiver, IntentFilter filter) {
        try {
            return context.registerReceiver(receiver, filter, context.getApplicationInfo().packageName + RongLibConst.RONG_ACCESS_RECEIVER, null, 4);
        } catch (Exception e) {
            io.rong.common.rlog.RLog.e(TAG, "registerReceiver Exception", e);
            return null;
        }
    }

    public static boolean isValidAppKey(String appKey) {
        if (!TextUtils.isEmpty(appKey)) {
            return Pattern.compile("^[a-z0-9A-Z]+$").matcher(appKey).find() && appKey.length() <= APP_KEY_LENGTH_LIMIT;
        }
        io.rong.common.rlog.RLog.e(TAG, "appKey is empty!");
        return false;
    }

    public static String listToString(List<String> list) {
        if (list == null || list.size() == 0) {
            return null;
        }
        StringBuilder sb = new StringBuilder();
        Iterator it = new ArrayList(list).iterator();
        while (it.hasNext()) {
            sb.append((String) it.next());
            sb.append(RtsLogConst.COMMA);
        }
        String string = sb.toString();
        if (string.length() == 0) {
            return null;
        }
        return string.substring(0, string.length() - 1);
    }

    public static String listCmpDataToString(List<CmpData> list) {
        if (list == null || list.size() == 0) {
            return null;
        }
        StringBuilder sb = new StringBuilder();
        for (CmpData cmpData : new ArrayList(list)) {
            if (cmpData != null) {
                sb.append(cmpData.addr).append(l.b).append(cmpData.protocol).append(l.b).append(cmpData.weight).append(l.b).append(cmpData.race ? "1" : "0").append(RtsLogConst.COMMA);
            }
        }
        String string = sb.toString();
        if (string.length() == 0) {
            return null;
        }
        return string.substring(0, string.length() - 1);
    }

    public static String mapToString(Map map) {
        if (map == null) {
            return "{}";
        }
        Gson gson = new Gson();
        StringBuilder sb = new StringBuilder();
        for (Object obj : map.keySet()) {
            Object obj2 = map.get(obj);
            sb.append(obj).append(":");
            if (obj2 == null) {
                sb.append("");
            } else if (obj2 instanceof String) {
                sb.append(obj2);
            } else {
                sb.append(gson.toJson(obj));
            }
            sb.append(l.b);
        }
        return sb.toString();
    }

    public static boolean isParameterValid(Conversation.ConversationType conversationType, String targetId, String channelId) {
        if (TextUtils.isEmpty(targetId) || conversationType == null) {
            io.rong.common.rlog.RLog.e(TAG, "the parameter of targetId or ConversationType is error!");
            return false;
        }
        if (targetId.length() > 64) {
            io.rong.common.rlog.RLog.e(TAG, "targetId exceed 64 !");
            return false;
        }
        if (channelId == null || channelId.length() <= 20) {
            return true;
        }
        io.rong.common.rlog.RLog.e(TAG, "channelId exceed 20 !");
        return false;
    }

    public static boolean isConversationTypeValid(Conversation.ConversationType conversationType) {
        if (conversationType != null) {
            return true;
        }
        io.rong.common.rlog.RLog.e(TAG, "the parameter of targetId or ConversationType is error!");
        return false;
    }

    public static boolean isTargetIdValid(String targetId) {
        if (TextUtils.isEmpty(targetId)) {
            io.rong.common.rlog.RLog.e(TAG, "the parameter of targetId or ConversationType is error!");
            return false;
        }
        if (targetId.length() <= 64) {
            return true;
        }
        io.rong.common.rlog.RLog.e(TAG, "targetId exceed 64 !");
        return false;
    }

    public static boolean isChannelIdValid(String channelId) {
        if (channelId == null || channelId.length() <= 20) {
            return true;
        }
        io.rong.common.rlog.RLog.e(TAG, "channelId exceed 20 !");
        return false;
    }

    public static boolean nonSupportSuperGroup(Conversation.ConversationType conversationType) {
        return Conversation.ConversationType.ULTRA_GROUP.equals(conversationType);
    }

    public static boolean judgeUIDInvalid(String messageUId, IRongCoreCallback.OperationCallback callback) {
        if (!TextUtils.isEmpty(messageUId)) {
            return false;
        }
        io.rong.common.rlog.RLog.e(TAG, "messageUId is empty!");
        if (callback == null) {
            return true;
        }
        callback.onError(IRongCoreEnum.CoreErrorCode.RC_INVALID_PARAMETER_MESSAGE_UID);
        return true;
    }

    public static boolean judgeListInvalid(List<String> keyArray, IRongCoreCallback.OperationCallback callback) {
        if (keyArray instanceof ArrayList) {
            return false;
        }
        if (callback == null) {
            return true;
        }
        callback.onError(IRongCoreEnum.CoreErrorCode.RC_INVALID_PARAMETER_ULTRA_GROUP_MESSAGE_EXPANSION_KEY_ARRAY);
        io.rong.common.rlog.RLog.e(TAG, "keyArray should be ArrayList!");
        return true;
    }

    public static boolean judgeMapInvalid(Map<String, String> expansion, IRongCoreCallback.OperationCallback callback) {
        if (expansion instanceof HashMap) {
            return false;
        }
        if (callback == null) {
            return true;
        }
        callback.onError(IRongCoreEnum.CoreErrorCode.RC_INVALID_PARAMETER_MESSAGE_EXPANSION);
        io.rong.common.rlog.RLog.e(TAG, "expansion should be HashMap!");
        return true;
    }

    public static <T extends Enum<T>> int[] enumArrayToOrdinalArray(T[] enumArray) {
        if (enumArray == null || enumArray.length == 0) {
            return new int[0];
        }
        int[] iArr = new int[enumArray.length];
        for (int i = 0; i < enumArray.length; i++) {
            T t = enumArray[i];
            iArr[i] = t != null ? t.ordinal() : 0;
        }
        return iArr;
    }

    public static <T> List<T> deduplicate(List<T> list, Deduplicate<T> deduplicate) {
        if (list == null || list.isEmpty()) {
            return new ArrayList();
        }
        if (deduplicate == null) {
            deduplicate = new Deduplicate<T>() { // from class: io.rong.common.SystemUtils.1
            };
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (T t : list) {
            linkedHashMap.put(deduplicate.key(t), t);
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = linkedHashMap.entrySet().iterator();
        while (it.hasNext()) {
            arrayList.add(((Map.Entry) it.next()).getValue());
        }
        return arrayList;
    }

    public static <T> List<T> deduplicate(List<T> list) {
        return deduplicate(list, null);
    }
}
