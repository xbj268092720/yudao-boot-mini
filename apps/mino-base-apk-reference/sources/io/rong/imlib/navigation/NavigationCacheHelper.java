package io.rong.imlib.navigation;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import android.util.Base64;
import android.util.Log;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.alipay.sdk.m.u0.b;
import com.google.gson.JsonElement;
import com.google.gson.JsonParser;
import io.rong.common.fwlog.FwLog;
import io.rong.common.rlog.RLog;
import io.rong.imlib.CMPStrategy;
import io.rong.imlib.IRongCoreEnum;
import io.rong.imlib.common.RongLibConst;
import io.rong.imlib.common.SharedPreferencesUtils;
import io.rong.imlib.filetransfer.FtConst;
import io.rong.imlib.filetransfer.upload.FilePlatformInfo;
import io.rong.imlib.model.CmpData;
import io.rong.imlib.model.SubscribeEvent;
import io.rong.rtslog.RtsLogConst;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TimeZone;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class NavigationCacheHelper {
    private static final String ACTIVE = "active";
    private static final String ACTIVE_SERVER = "activeServer";
    private static final String AI_ADDRESS = "aiAddr";
    private static final String AI_BUSINESS_TYPE_SUB = "AIBusinessSub";
    private static final String APP_KEY = "appKey";
    private static final String BACKUP_SERVER = "bs";
    private static final String CACHED_TIME = "cached_time";
    private static final String CLIENT_IP = "clientIp";
    private static final String CLIENT_MSG_READ_CACHE_CNT = "clientMsgReadCacheCnt";
    private static final String CLIENT_MSG_READ_CACHE_TIME = "clientMsgReadCacheTime";
    private static final String CMP_SERVER = "server";
    private static final String CODE = "code";
    private static final String COMPLEX_CONNECTION = "complexConnection";
    private static final String CONN_POLICY = "connPolicy";
    private static final int DEFAULT_GIF_SIZE = 3072;
    private static final String DEFAULT_MEDIA_SERVER_HOST_BAIDU = "gz.bcebos.com";
    private static final int DEFAULT_VIDEO_TIME = 300;
    private static final String ENABLE_CHATROOM_ZIP = "enableChrmZip";
    private static final String EVENT_DRIVEN = "eventDriven";
    private static final String EXCLUDE_LOG_TAG = "excludeLogTag";
    private static final String EXT_KIT_SWITCH = "extkitSwitch";
    private static final String GET_CHATROOM_HISTORY_SERVICE = "chatroomMsg";
    private static final String GET_GROUP_MESSAGE_LIMIT = "grpMsgLimit";
    private static final String GET_REMOTE_SERVICE = "historyMsg";
    private static final String GIF_SIZE = "gifSize";
    private static final String GROUP_READ_RECEIPT_VERSION = "grpRRVer";
    private static final String IP_TYPE = "ipType";
    private static final String JOIN_MULTI_CHATROOM = "joinMChrm";
    private static final String JWT = "jwt";
    private static final String KV_STORAGE = "kvStorage";
    private static final String LAST_SUCCESS_NAVI = "lastSuccessNavi";
    private static final String LOCATION_CONFIG = "location";
    private static final String LOG_SERVER = "logServer";
    private static final String LRU_CACHE_NAVI = "LruCacheNavi";
    private static final String MEDIA_SERVER_CONFIG = "ossConfig";
    private static final String MSG_MODIFY_MINUTE = "msgModifyMinute";
    private static final String NAVIGATION_IP_PREFERENCE = "RongNavigationIp";
    private static final String NAVIGATION_PREFERENCE = "RongNavigation_v2";
    private static final String NTY_CHANGE_TO_OPT_CLIENT = "ntyChangeToOptClient";
    private static final String OPEN_ANTI = "openAnti";
    private static final String OPEN_DNS = "openHttpDNS";
    private static final String OPEN_GZIP = "openGzip";
    private static final String OPEN_MP = "openMp";
    private static final String OPEN_SPEECH = "openSpeech";
    private static final String OPEN_TLS = "openTLS";
    private static final String OPEN_TRANSLATION = "openTranslation";
    private static final String OPEN_ULTRA_GROUP = "ugMsg";
    private static final String OPEN_US = "openUS";
    private static final String RC_NAVI_WHOLE_JSON = "RCNaviWholeJson";
    private static final String REPAIR_MSG = "repairHisMsg";
    private static final String SERVER_ADDR = "serverAddr";
    private static final String SESSEXPIRY = "sessexpiry";
    private static final String SESSION_CFG = "sessionCfg";
    private static final String SESSION_MODE = "sessionMode";
    private static final String SES_DRIVEN = "sesDriven";
    private static final String SIGNAL_DATA_CENTER = "dc";
    private static final String SINGLE_PROCESS = "singleProcess";
    private static final String STREAM_SERVER = "streamServer";
    private static final String SUB_DRIVEN = "subDriven";
    private static final String TAG = "NavigationCacheHelper";
    private static final long TIME_OUT = 7200000;
    private static final String TIMING_UPLOAD_LOG = "log";
    private static final String TIMING_UPLOAD_LOG_CONFIG = "logPolicy";
    private static final String TIMING_UPLOAD_LOG_SWITCH = "logSwitch";
    private static final String TOKEN = "token";
    private static final String TRANSLATE = "translate";
    private static final String TYPE = "type";
    private static final String UG_DRIVEN = "ugDriven";
    private static final int USERID_MAX_LENGTH = 64;
    private static final String USER_ID = "userId";
    private static final String USER_PROFILE = "userProfile";
    private static final String VIDEO_TIMES = "videoTimes";
    private static final String VOIP_CALL_INFO = "voipCallInfo";
    private static final Object lock = new Object();
    private static String sName = "";
    private static boolean userPolicy = false;

    private static void autoFillParams(JSONObject jsonObj, SharedPreferences sp) {
        if (jsonObj == null || jsonObj.length() == 0 || sp == null) {
            return;
        }
        String string = SharedPreferencesUtils.getString(sp, VOIP_CALL_INFO, "");
        SharedPreferences.Editor editorEdit = sp.edit();
        editorEdit.clear();
        editorEdit.putString(VOIP_CALL_INFO, string);
        editorEdit.putString(RC_NAVI_WHOLE_JSON, jsonObj.toString());
        Iterator<String> itKeys = jsonObj.keys();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            putValue(editorEdit, next, jsonObj.opt(next));
        }
        editorEdit.commit();
    }

    private static void putValue(SharedPreferences.Editor edit, String key, Object value) {
        if (value == null || "null".equals(value)) {
            return;
        }
        Boolean bool = SharedPreferencesUtils.toBoolean(value);
        if (bool != null) {
            edit.putBoolean(key, bool.booleanValue());
            return;
        }
        Integer integer = SharedPreferencesUtils.toInteger(value);
        if (integer != null) {
            edit.putInt(key, integer.intValue());
            return;
        }
        Long l = SharedPreferencesUtils.toLong(value);
        if (l != null) {
            edit.putLong(key, l.longValue());
        } else {
            edit.putString(key, SharedPreferencesUtils.toString(value));
        }
    }

    static boolean isCacheValid(Context context, String appKey, String token, String naviUrls) {
        if (getConnectionCmpDataList(context).isEmpty()) {
            return false;
        }
        SharedPreferences sharedPreferences = SharedPreferencesUtils.get(context, sName, 0);
        String string = SharedPreferencesUtils.getString(sharedPreferences, "appKey", null);
        String string2 = SharedPreferencesUtils.getString(sharedPreferences, TOKEN, null);
        String string3 = SharedPreferencesUtils.getString(sharedPreferences, "userId", null);
        String string4 = SharedPreferencesUtils.getString(sharedPreferences, LAST_SUCCESS_NAVI, null);
        long j = SharedPreferencesUtils.getLong(sharedPreferences, CACHED_TIME, 0L);
        long jCurrentTimeMillis = System.currentTimeMillis() - TimeZone.getDefault().getRawOffset();
        boolean z = string != null && string.equals(appKey) && string2 != null && string2.equals(token) && jCurrentTimeMillis - j <= TIME_OUT && !TextUtils.isEmpty(string3) && isNaviUrlsValid(string4, naviUrls);
        FwLog.write(4, 0, FwLog.LogTag.L_GET_NAVI_S.getTag(), "cache_valid|delta_time", Boolean.valueOf(z), Long.valueOf(jCurrentTimeMillis - j));
        return z;
    }

    private static boolean isNaviUrlsValid(String cachedNaviDomain, String naviUrls) {
        if (TextUtils.isEmpty(naviUrls) || TextUtils.isEmpty(cachedNaviDomain)) {
            return false;
        }
        return naviUrls.equals(cachedNaviDomain);
    }

    private static boolean adapterGetValue(Context context, String name) {
        SharedPreferences sharedPreferences = SharedPreferencesUtils.get(context, sName, 0);
        if (sharedPreferences == null) {
            return false;
        }
        try {
            return sharedPreferences.getInt(name, 0) == 1;
        } catch (Exception unused) {
            return SharedPreferencesUtils.getBoolean(sharedPreferences, name, false);
        }
    }

    static boolean isUSOpened(Context context) {
        return adapterGetValue(context, OPEN_US);
    }

    static boolean isMPOpened(Context context) {
        return adapterGetValue(context, OPEN_MP);
    }

    static boolean isCacheTimeout(Context context) {
        long j = SharedPreferencesUtils.getLong(SharedPreferencesUtils.get(context, sName, 0), CACHED_TIME, 0L);
        return j != 0 && (System.currentTimeMillis() - ((long) TimeZone.getDefault().getRawOffset())) - j > TIME_OUT;
    }

    public static long getCachedTime(Context context) {
        return SharedPreferencesUtils.getLong(SharedPreferencesUtils.get(context, sName, 0), CACHED_TIME, 0L);
    }

    public static void clearCache(Context context) {
        SharedPreferences sharedPreferences = SharedPreferencesUtils.get(context, sName, 0);
        if (sharedPreferences != null) {
            sharedPreferences.edit().clear().commit();
        }
    }

    private static List<CmpData> getConnectionCmpList(Context context) {
        SharedPreferences sharedPreferences = SharedPreferencesUtils.get(context, sName, 0);
        String string = SharedPreferencesUtils.getString(sharedPreferences, CMP_SERVER, null);
        String string2 = SharedPreferencesUtils.getString(sharedPreferences, BACKUP_SERVER, "");
        NegotiateConnectionType negotiateConnectionType = NegotiateConnectionType.CONN_RTMP;
        if (getOpenTls(context)) {
            negotiateConnectionType = NegotiateConnectionType.CONN_TLS;
        }
        ArrayList arrayList = new ArrayList();
        if (!TextUtils.isEmpty(string)) {
            arrayList.add(new CmpData(string, negotiateConnectionType.getType(), 0));
        }
        if (!TextUtils.isEmpty(string2)) {
            for (String str : string2.split(RtsLogConst.COMMA)) {
                if (!TextUtils.isEmpty(str)) {
                    arrayList.add(new CmpData(str, negotiateConnectionType.getType(), 0));
                }
            }
        }
        List<CmpData> listFilterCmpList = filterCmpList(arrayList);
        int size = listFilterCmpList.size();
        Iterator<CmpData> it = listFilterCmpList.iterator();
        while (it.hasNext()) {
            it.next().weight = size;
            size--;
        }
        return listFilterCmpList;
    }

    private static List<CmpData> filterCmpList(List<CmpData> cmpList) {
        ArrayList arrayList = new ArrayList();
        if (cmpList != null && !cmpList.isEmpty()) {
            HashSet hashSet = new HashSet();
            for (CmpData cmpData : cmpList) {
                if (!TextUtils.isEmpty(cmpData.addr)) {
                    String str = cmpData.addr + "|" + cmpData.protocol;
                    if (hashSet.contains(str)) {
                        RLog.d(TAG, "cmp V2 serverAddr has duplicated, :" + str);
                    } else {
                        hashSet.add(str);
                        arrayList.add(cmpData);
                    }
                }
            }
        }
        return arrayList;
    }

    static List<CmpData> getServerAddress(Context context) {
        SharedPreferences sharedPreferences = SharedPreferencesUtils.get(context, sName, 0);
        return sharedPreferences == null ? new ArrayList() : parserServerAddress(SharedPreferencesUtils.getString(sharedPreferences, SERVER_ADDR, ""));
    }

    private static List<CmpData> parserServerAddress(String serverAddress) throws JSONException {
        ArrayList arrayList = new ArrayList();
        if (TextUtils.isEmpty(serverAddress)) {
            return arrayList;
        }
        try {
            JSONArray jSONArray = new JSONArray(serverAddress);
            for (int i = 0; i < jSONArray.length(); i++) {
                JSONObject jSONObject = jSONArray.getJSONObject(i);
                arrayList.add(new CmpData(jSONObject.optString("addr"), jSONObject.optInt("protocol", 1), jSONObject.optInt("weight")));
            }
        } catch (JSONException unused) {
        }
        return filterCmpList(arrayList);
    }

    public static List<CmpData> getConnectionCmpDataList(Context context) {
        ArrayList arrayList = new ArrayList();
        for (CmpData cmpData : getServerAddress(context)) {
            if (cmpData != null) {
                arrayList.add(cmpData);
            }
        }
        if (!arrayList.isEmpty()) {
            return arrayList;
        }
        RLog.e(TAG, "getConnectionCmpDataList ServerAddress empty,use server and bs");
        for (CmpData cmpData2 : getConnectionCmpList(context)) {
            if (cmpData2 != null) {
                arrayList.add(cmpData2);
            }
        }
        return arrayList;
    }

    static void clearComplexConnectionEntries(Context context) {
        SharedPreferences sharedPreferences = SharedPreferencesUtils.get(context, sName, 0);
        if (sharedPreferences != null) {
            sharedPreferences.edit().remove(COMPLEX_CONNECTION).commit();
        }
    }

    public static String getToken(Context context) {
        return SharedPreferencesUtils.getString(SharedPreferencesUtils.get(context, sName, 0), TOKEN, "");
    }

    public static String getAppKey(Context context) {
        return SharedPreferencesUtils.getString(SharedPreferencesUtils.get(context, sName, 0), "appKey", "");
    }

    static void updateTime(Context context, long time) {
        SharedPreferences sharedPreferences = SharedPreferencesUtils.get(context, sName, 0);
        if (sharedPreferences != null) {
            SharedPreferences.Editor editorEdit = sharedPreferences.edit();
            editorEdit.putLong(CACHED_TIME, time);
            editorEdit.commit();
        }
    }

    static String getVoIPCallInfo(Context context) {
        String voIPCallInfo;
        synchronized (lock) {
            voIPCallInfo = SharedPreferencesUtils.getVoIPCallInfo(SharedPreferencesUtils.get(context, sName, 0), VOIP_CALL_INFO, null);
        }
        return voIPCallInfo;
    }

    public static void updateVoIPCallInfo(Context context, String rtcProfile) {
        synchronized (lock) {
            SharedPreferences sharedPreferences = SharedPreferencesUtils.get(context, sName, 0);
            if (sharedPreferences == null) {
                return;
            }
            SharedPreferences.Editor editorEdit = sharedPreferences.edit();
            editorEdit.putString(VOIP_CALL_INFO, rtcProfile);
            editorEdit.commit();
        }
    }

    public static boolean isGetRemoteEnabled(Context context) {
        return SharedPreferencesUtils.getBoolean(SharedPreferencesUtils.get(context, sName, 0), GET_REMOTE_SERVICE, false);
    }

    static int getGroupMessageLimit(Context context) {
        return SharedPreferencesUtils.getInt(SharedPreferencesUtils.get(context, sName, 0), GET_GROUP_MESSAGE_LIMIT, 1000);
    }

    static boolean isChatroomHistoryEnabled(Context context) {
        return SharedPreferencesUtils.getBoolean(SharedPreferencesUtils.get(context, sName, 0), GET_CHATROOM_HISTORY_SERVICE, false);
    }

    public static boolean isJoinMChatroomEnabled(Context context) {
        return SharedPreferencesUtils.getBoolean(SharedPreferencesUtils.get(context, sName, 0), JOIN_MULTI_CHATROOM, false);
    }

    public static int getEnableChatroomZipConfig(Context context) {
        return SharedPreferencesUtils.getInt(SharedPreferencesUtils.get(context, sName, 0), ENABLE_CHATROOM_ZIP, 0);
    }

    public static boolean isPhraseEnabled(Context context) {
        return adapterGetValue(context, EXT_KIT_SWITCH);
    }

    public static boolean isDnsEnabled(Context context) {
        return adapterGetValue(context, OPEN_DNS);
    }

    public static boolean unreadCountDroveByServer(Context context) {
        return adapterGetValue(context, SES_DRIVEN);
    }

    static boolean isRepairMsgEnabled(Context context) {
        return adapterGetValue(context, REPAIR_MSG);
    }

    static boolean isUltraGroupEnabled(Context context) {
        return adapterGetValue(context, OPEN_ULTRA_GROUP);
    }

    public static int getSubscribeDriven(Context context) {
        return SharedPreferencesUtils.getInt(SharedPreferencesUtils.get(context, sName, 0), SUB_DRIVEN, 0);
    }

    public static boolean isSubscribeEnabled(Context context) {
        int i = SharedPreferencesUtils.getInt(SharedPreferencesUtils.get(context, sName, 0), SUB_DRIVEN, 0);
        int value = SubDrivenOption.ONLINE.getValue();
        return (i & value) == value;
    }

    public static boolean isSubscribeEnabled(Context context, int subscribeTypeValue) {
        SubDrivenOption subDrivenOptionValueOf = SubDrivenOption.valueOf(SubscribeEvent.SubscribeType.valueOf(subscribeTypeValue));
        return subDrivenOptionValueOf.getValue() != SubDrivenOption.None.getValue() && (SharedPreferencesUtils.getInt(SharedPreferencesUtils.get(context, sName, 0), SUB_DRIVEN, 0) & subDrivenOptionValueOf.getValue()) == subDrivenOptionValueOf.getValue();
    }

    public static boolean isUserProfileEnabled(Context context) {
        return SharedPreferencesUtils.getInt(SharedPreferencesUtils.get(context, sName, 0), USER_PROFILE, 0) == 1;
    }

    public static boolean isEntrustGroupNotify(Context context) {
        return SharedPreferencesUtils.getInt(SharedPreferencesUtils.get(context, sName, 0), NTY_CHANGE_TO_OPT_CLIENT, 1) == 1;
    }

    public static int getEventDriven(Context context) {
        return SharedPreferencesUtils.getInt(SharedPreferencesUtils.get(context, sName, 0), EVENT_DRIVEN, 0);
    }

    public static boolean isLogUploadEnabled(Context context) {
        return adapterGetValue(context, TIMING_UPLOAD_LOG_SWITCH);
    }

    public static LocationConfig getLocationConfig(Context context) {
        String string = SharedPreferencesUtils.getString(SharedPreferencesUtils.get(context, sName, 0), "location", null);
        if (!TextUtils.isEmpty(string)) {
            try {
                LocationConfig locationConfig = new LocationConfig();
                JSONObject jSONObject = new JSONObject(string);
                locationConfig.setConfigure(jSONObject.optBoolean("configure"));
                if (jSONObject.has("conversationTypes")) {
                    JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("conversationTypes");
                    int[] iArr = new int[jSONArrayOptJSONArray.length()];
                    for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                        iArr[i] = jSONArrayOptJSONArray.optInt(i);
                    }
                    locationConfig.setConversationTypes(iArr);
                }
                locationConfig.setMaxParticipant(jSONObject.optInt("maxParticipant"));
                locationConfig.setDistanceFilter(jSONObject.optInt("distanceFilter"));
                locationConfig.setRefreshInterval(jSONObject.optInt("refreshInterval"));
                return locationConfig;
            } catch (JSONException e) {
                RLog.e(TAG, "getLocationConfig ", e);
            }
        }
        return null;
    }

    public static String getUserId(Context context) {
        return SharedPreferencesUtils.getString(SharedPreferencesUtils.get(context, sName, 0), "userId", null);
    }

    public static void saveUserId(Context context, String userId) {
        SharedPreferences sharedPreferences = SharedPreferencesUtils.get(context, sName, 0);
        if (sharedPreferences != null) {
            SharedPreferences.Editor editorEdit = sharedPreferences.edit();
            editorEdit.putString("userId", userId);
            editorEdit.apply();
        }
    }

    public static void clearUserId(Context context) {
        SharedPreferences sharedPreferences = SharedPreferencesUtils.get(context, sName, 0);
        if (sharedPreferences != null) {
            sharedPreferences.edit().remove("userId").commit();
        }
    }

    public static boolean isKvStorageEnabled(Context context) {
        return adapterGetValue(context, KV_STORAGE);
    }

    public static String getExcludeLogTag(Context context) {
        return SharedPreferencesUtils.getString(SharedPreferencesUtils.get(context, sName, 0), EXCLUDE_LOG_TAG, "");
    }

    public static boolean isTranslationEnable(Context context) {
        String str;
        SharedPreferences sharedPreferences = SharedPreferencesUtils.get(context, sName, 0);
        if (sharedPreferences == null) {
            str = "SharedPreferences is not exists.";
        } else {
            str = !sharedPreferences.contains("OPEN_TRANSLATION") ? "No key named OPEN_TRANSLATION in SharedPreferences." : "The value is false for key OPEN_TRANSLATION in SharedPreferences";
        }
        boolean zAdapterGetValue = adapterGetValue(context, OPEN_TRANSLATION);
        String tag = FwLog.LogTag.L_GET_TRANSLATIOIN_ENABLE_S.getTag();
        Object[] objArr = new Object[2];
        objArr[0] = Boolean.valueOf(zAdapterGetValue);
        if (zAdapterGetValue) {
            str = "";
        }
        objArr[1] = str;
        FwLog.write(4, 0, tag, "is_translation_enable|disable_reason", objArr);
        return zAdapterGetValue;
    }

    public static boolean isSpeechEnable(Context context) {
        return adapterGetValue(context, OPEN_SPEECH);
    }

    public static String getAIAddress(Context context) throws JSONException {
        ServerAddressData serverAddressMaxData = getServerAddressMaxData(context, SharedPreferencesUtils.getString(SharedPreferencesUtils.get(context, sName, 0), TRANSLATE, ""));
        if (serverAddressMaxData != null && !TextUtils.isEmpty(serverAddressMaxData.addr)) {
            return serverAddressMaxData.addr;
        }
        return SharedPreferencesUtils.getString(SharedPreferencesUtils.get(context, sName, 0), AI_ADDRESS, "");
    }

    public static String getStreamServer(Context context) throws JSONException {
        SharedPreferences sharedPreferences = SharedPreferencesUtils.get(context, sName, 0);
        ServerAddressData serverAddressMaxData = getServerAddressMaxData(context, SharedPreferencesUtils.getString(sharedPreferences, STREAM_SERVER, ""));
        if (serverAddressMaxData != null && !TextUtils.isEmpty(serverAddressMaxData.addr)) {
            return serverAddressMaxData.addr;
        }
        return SharedPreferencesUtils.getString(sharedPreferences, STREAM_SERVER, "");
    }

    public static String getStatisticsServer(Context context) throws JSONException {
        ServerAddressData serverAddressMaxData = getServerAddressMaxData(context, SharedPreferencesUtils.getString(SharedPreferencesUtils.get(context, sName, 0), ACTIVE, ""));
        if (serverAddressMaxData != null && !TextUtils.isEmpty(serverAddressMaxData.addr)) {
            return serverAddressMaxData.addr;
        }
        return SharedPreferencesUtils.getString(SharedPreferencesUtils.get(context, sName, 0), ACTIVE_SERVER, "");
    }

    static String getRealTimeLogConfig(Context context) throws JSONException {
        ServerAddressData serverAddressMaxData = getServerAddressMaxData(context, SharedPreferencesUtils.getString(SharedPreferencesUtils.get(context, sName, 0), "log", ""));
        if (serverAddressMaxData != null && !TextUtils.isEmpty(serverAddressMaxData.addr)) {
            return SharedPreferencesUtils.getString(SharedPreferencesUtils.get(context, sName, 0), "log", null);
        }
        return SharedPreferencesUtils.getString(SharedPreferencesUtils.get(context, sName, 0), TIMING_UPLOAD_LOG_CONFIG, null);
    }

    static List<ServerAddressData> getRealTimeLogAddressDataList(Context context) throws JSONException {
        List<ServerAddressData> serverAddressList = getServerAddressList(context, SharedPreferencesUtils.getString(SharedPreferencesUtils.get(context, sName, 0), "log", ""));
        if (serverAddressList != null && !serverAddressList.isEmpty()) {
            return serverAddressList;
        }
        String string = SharedPreferencesUtils.getString(SharedPreferencesUtils.get(context, sName, 0), TIMING_UPLOAD_LOG_CONFIG, null);
        ArrayList arrayList = new ArrayList();
        if (string == null) {
            return arrayList;
        }
        try {
            String strOptString = new JSONObject(string).optString("url");
            ServerAddressData serverAddressDataEmptyData = ServerAddressData.emptyData();
            serverAddressDataEmptyData.addr = strOptString;
            arrayList.add(serverAddressDataEmptyData);
        } catch (JSONException unused) {
        }
        return arrayList;
    }

    static SlowTaskConfig getSlowTaskConfig(Context context) {
        return SlowTaskConfig.fromJson(SharedPreferencesUtils.getString(SharedPreferencesUtils.get(context, sName, 0), "slowTaskTracker", ""));
    }

    static List<ServerAddressData> getStatsAddressDataList(Context context) throws JSONException {
        List<ServerAddressData> serverAddressList = getServerAddressList(context, SharedPreferencesUtils.getString(SharedPreferencesUtils.get(context, sName, 0), ACTIVE, ""));
        if (serverAddressList != null && !serverAddressList.isEmpty()) {
            return serverAddressList;
        }
        String string = SharedPreferencesUtils.getString(SharedPreferencesUtils.get(context, sName, 0), ACTIVE_SERVER, null);
        ArrayList arrayList = new ArrayList();
        if (string == null) {
            return arrayList;
        }
        try {
            String strOptString = new JSONObject(string).optString("url");
            ServerAddressData serverAddressDataEmptyData = ServerAddressData.emptyData();
            serverAddressDataEmptyData.addr = strOptString;
            arrayList.add(serverAddressDataEmptyData);
        } catch (JSONException unused) {
        }
        return arrayList;
    }

    public static void clearToken(Context context) {
        SharedPreferencesUtils.get(context, sName, 0).edit().remove(TOKEN).commit();
    }

    static void cacheRequest(Context context, final String appKey, final String token, String naviList) {
        SharedPreferences sharedPreferences = SharedPreferencesUtils.get(context, sName, 0);
        if (sharedPreferences != null) {
            SharedPreferences.Editor editorEdit = sharedPreferences.edit();
            editorEdit.putLong(CACHED_TIME, System.currentTimeMillis() - TimeZone.getDefault().getRawOffset());
            editorEdit.putString("appKey", appKey);
            editorEdit.putString(TOKEN, token);
            editorEdit.putString(LAST_SUCCESS_NAVI, naviList);
            editorEdit.commit();
        }
    }

    static int decode2File(Context context, String data, int httpCode) {
        if (TextUtils.isEmpty(data)) {
            RLog.e(TAG, "[connect] decode2File: navi data is empty.");
            return IRongCoreEnum.CoreErrorCode.RC_NODE_NOT_FOUND.getValue();
        }
        try {
            JSONObject jSONObject = new JSONObject(data);
            if (!jSONObject.has(CODE)) {
                return IRongCoreEnum.CoreErrorCode.RC_NODE_NOT_FOUND.getValue();
            }
            int iOptInt = jSONObject.optInt(CODE);
            if (iOptInt != 200) {
                RLog.e(TAG, "[connect] decode2File: code & httpCode " + iOptInt + "-" + httpCode);
                if ((iOptInt == 401 && httpCode == 403) || (iOptInt == 403 && httpCode == 401)) {
                    return IRongCoreEnum.CoreErrorCode.RC_CONN_USER_OR_PASSWD_ERROR.getValue();
                }
                return IRongCoreEnum.CoreErrorCode.RC_NAVI_RESOURCE_ERROR.getValue();
            }
            String strOptString = jSONObject.optString("userId");
            if (!TextUtils.isEmpty(strOptString) && strOptString.getBytes().length <= 64) {
                String strOptString2 = jSONObject.optString(CMP_SERVER);
                String strOptString3 = jSONObject.optString(BACKUP_SERVER);
                String strOptString4 = jSONObject.optString(SERVER_ADDR);
                if ((TextUtils.isEmpty(strOptString4) || parserServerAddress(strOptString4).isEmpty()) && TextUtils.isEmpty(strOptString2) && TextUtils.isEmpty(strOptString3)) {
                    RLog.e(TAG, "[connect] decode2File: cmp is invalid, " + data);
                    return IRongCoreEnum.CoreErrorCode.RC_NODE_NOT_FOUND.getValue();
                }
                SharedPreferences sharedPreferences = SharedPreferencesUtils.get(context, sName, 0);
                if (sharedPreferences == null) {
                    return IRongCoreEnum.CoreErrorCode.RC_NODE_NOT_FOUND.getValue();
                }
                autoFillParams(jSONObject, sharedPreferences);
                List<ServerAddressData> uploadLogConfigAddressDataList = NavigationClient.getInstance().getUploadLogConfigAddressDataList(context);
                if (!uploadLogConfigAddressDataList.isEmpty()) {
                    ServerAddressData serverAddressData = uploadLogConfigAddressDataList.get(0);
                    SharedPreferences sharedPreferences2 = SharedPreferencesUtils.get(context, RongLibConst.SP_STATISTICS, 0);
                    if (sharedPreferences2 != null) {
                        SharedPreferences.Editor editorEdit = sharedPreferences2.edit();
                        editorEdit.putString(RongLibConst.LOG_CACHE_HOST, serverAddressData.addr);
                        editorEdit.apply();
                    }
                }
                return 0;
            }
            RLog.e(TAG, "[connect] decode2File: no user_id." + data);
            return IRongCoreEnum.CoreErrorCode.RC_NODE_NOT_FOUND.getValue();
        } catch (JSONException unused) {
            return IRongCoreEnum.CoreErrorCode.RC_NODE_NOT_FOUND.getValue();
        }
    }

    static boolean canRequestNavi(int result) {
        return result != IRongCoreEnum.CoreErrorCode.RC_CONN_USER_OR_PASSWD_ERROR.getValue();
    }

    public static int getVideoLimitTime(Context context) {
        return SharedPreferencesUtils.getInt(SharedPreferencesUtils.get(context, sName, 0), VIDEO_TIMES, 300);
    }

    public static boolean isCMPValid(String cmp) {
        return CMPStrategy.getInstance().isCMPValid(cmp);
    }

    public static boolean getPrivateCloudConfig(Context context) {
        return adapterGetValue(context, "type");
    }

    public static boolean isConnPolicyEnable(Context context) {
        boolean z = false;
        SharedPreferences sharedPreferences = SharedPreferencesUtils.get(context, sName, 0);
        if (sharedPreferences != null && SharedPreferencesUtils.getInt(sharedPreferences, CONN_POLICY, 0) == 1) {
            z = true;
        }
        RLog.i(TAG, "isConnPolicyEnable, userPolicy = " + userPolicy + ", naviPolicy = " + z);
        if (z) {
            return true;
        }
        return userPolicy;
    }

    public static void setUserPolicy(boolean enable) {
        RLog.i(TAG, "setUserPolicy, userPolicy = " + enable);
        userPolicy = enable;
    }

    private static String decode(String data, String key1, String key2) {
        int iIndexOf;
        int iIndexOf2;
        if (data == null || (iIndexOf = data.indexOf(key1) + key1.length()) >= (iIndexOf2 = data.indexOf(key2)) || iIndexOf2 == 0) {
            return null;
        }
        return data.substring(iIndexOf, iIndexOf2);
    }

    public static String queryRequestIP(String urlStr) {
        return DNSResolve.getIP(urlStr);
    }

    public static int getGifSizeLimit(Context context) {
        int i;
        SharedPreferences sharedPreferences = SharedPreferencesUtils.get(context, sName, 0);
        return (sharedPreferences != null && (i = SharedPreferencesUtils.getInt(sharedPreferences, GIF_SIZE, DEFAULT_GIF_SIZE)) > 0) ? i : DEFAULT_GIF_SIZE;
    }

    static void updateClientIp(Context context, String ip) {
        SharedPreferences sharedPreferences = SharedPreferencesUtils.get(context, sName, 0);
        if (sharedPreferences == null) {
            return;
        }
        SharedPreferences.Editor editorEdit = sharedPreferences.edit();
        editorEdit.putString("clientIp", ip);
        editorEdit.commit();
    }

    public static String getClientIp(Context context) {
        return SharedPreferencesUtils.getString(SharedPreferencesUtils.get(context, sName, 0), "clientIp", "");
    }

    public static boolean getOpenTls(Context context) {
        return adapterGetValue(context, OPEN_TLS);
    }

    public static boolean getOpenAnti(Context context) {
        return adapterGetValue(context, OPEN_ANTI);
    }

    static List<FilePlatformInfo> getMediaServerCache(Context context) {
        try {
            SharedPreferences sharedPreferences = SharedPreferencesUtils.get(context, sName, 0);
            if (sharedPreferences == null || !sharedPreferences.contains(MEDIA_SERVER_CONFIG)) {
                return null;
            }
            return getMediaServerConfig(sharedPreferences);
        } catch (Exception e) {
            RLog.e(TAG, e.toString());
            RLog.e(TAG, " getMediaServerCache ", e);
            return null;
        }
    }

    private static List<FilePlatformInfo> getMediaServerConfig(SharedPreferences sp) {
        ArrayList arrayList = new ArrayList();
        String string = SharedPreferencesUtils.getString(sp, MEDIA_SERVER_CONFIG, null);
        RLog.d(TAG, "getMediaServerConfig mediaServerConfigJson=" + string);
        if (TextUtils.isEmpty(string)) {
            RLog.i(TAG, "getMediaServerConfig: mediaServerConfigJson is empty.");
            return arrayList;
        }
        try {
            Iterator<JsonElement> it = new JsonParser().parse(string).getAsJsonArray().iterator();
            while (it.hasNext()) {
                JsonElement next = it.next();
                String asString = "";
                FtConst.ServiceType serviceTypeReverse = null;
                String asString2 = null;
                for (String str : next.getAsJsonObject().keySet()) {
                    if (TextUtils.equals(str, FtConst.ServiceType.QI_NIU.getName())) {
                        serviceTypeReverse = FtConst.ServiceType.reverse(str);
                        asString2 = next.getAsJsonObject().get(str).getAsString();
                    } else if (TextUtils.equals(str, FtConst.ServiceType.BAI_DU.getName())) {
                        serviceTypeReverse = FtConst.ServiceType.reverse(str);
                        asString2 = next.getAsJsonObject().get(str).getAsString();
                        if (TextUtils.isEmpty(asString2)) {
                            asString2 = DEFAULT_MEDIA_SERVER_HOST_BAIDU;
                        }
                    } else if (TextUtils.equals(str, FtConst.ServiceType.ALI_OSS.getName())) {
                        serviceTypeReverse = FtConst.ServiceType.reverse(str);
                        asString2 = next.getAsJsonObject().get(str).getAsString();
                    } else if (TextUtils.equals(str, FtConst.ServiceType.AWS_S3.getName())) {
                        serviceTypeReverse = FtConst.ServiceType.reverse(str);
                        asString2 = next.getAsJsonObject().get(str).getAsString();
                    } else if (TextUtils.equals(str, FtConst.ServiceType.STC.getName())) {
                        serviceTypeReverse = FtConst.ServiceType.reverse(str);
                        asString2 = next.getAsJsonObject().get(str).getAsString();
                    } else if (TextUtils.equals(str, FtConst.ServiceType.MINIO.getName())) {
                        serviceTypeReverse = FtConst.ServiceType.reverse(str);
                        asString2 = next.getAsJsonObject().get(str).getAsString();
                    } else if (TextUtils.equals(str, TtmlNode.TAG_P)) {
                        asString = next.getAsJsonObject().get(str).getAsString();
                    }
                }
                if (serviceTypeReverse != null) {
                    arrayList.add(new FilePlatformInfo(asString2, asString, serviceTypeReverse));
                }
            }
            Collections.sort(arrayList);
        } catch (Exception e) {
            FwLog.write(3, 0, "L-check_ossconfig_data-S", b.d, string);
            RLog.e(TAG, e.toString());
            RLog.e(TAG, " getMediaServerConfig ", e);
            arrayList.clear();
        }
        return arrayList;
    }

    public static int getCachedReadReceiptVersion(Context context) {
        return SharedPreferencesUtils.getInt(SharedPreferencesUtils.get(context, sName, 0), GROUP_READ_RECEIPT_VERSION, 0);
    }

    public static int getSessionConfig(Context context) {
        return SharedPreferencesUtils.getInt(SharedPreferencesUtils.get(context, sName, 0), SESSION_CFG, 0);
    }

    public static int getSessionExpiry(Context context) {
        return SharedPreferencesUtils.getInt(SharedPreferencesUtils.get(context, sName, 0), SESSEXPIRY, 0);
    }

    public static String getJWT(Context context) {
        return SharedPreferencesUtils.getString(SharedPreferencesUtils.get(context, sName, 0), JWT, "");
    }

    static String getNavigationPreferenceValue(Context context, String key) {
        Object obj;
        Map<String, ?> all = SharedPreferencesUtils.get(context, sName, 0).getAll();
        return (all == null || all.isEmpty() || (obj = all.get(key)) == null) ? "" : obj.toString();
    }

    static boolean isGzipEnabled(Context context) {
        return SharedPreferencesUtils.getBoolean(SharedPreferencesUtils.get(context, sName, 0), OPEN_GZIP, false);
    }

    static boolean oldNaviExist(Context context) {
        return SharedPreferencesUtils.get(context, NAVIGATION_PREFERENCE, 0).contains(RC_NAVI_WHOLE_JSON);
    }

    static String getRcNaviWholeJson(Context context) {
        return SharedPreferencesUtils.getString(SharedPreferencesUtils.get(context, sName, 0), RC_NAVI_WHOLE_JSON, "");
    }

    static String getOldRcNaviWholeJson(Context context) {
        return SharedPreferencesUtils.getString(SharedPreferencesUtils.get(context, NAVIGATION_PREFERENCE, 0), RC_NAVI_WHOLE_JSON, "");
    }

    public static int getUGDriven(Context context) {
        return SharedPreferencesUtils.getInt(SharedPreferencesUtils.get(context, sName, 0), UG_DRIVEN, 0);
    }

    public static int getSessionMode(Context context) {
        return SharedPreferencesUtils.getInt(SharedPreferencesUtils.get(context, sName, 0), SESSION_MODE, 0);
    }

    public static int getIPType(Context context) {
        return SharedPreferencesUtils.getInt(SharedPreferencesUtils.get(context, sName, 0), IP_TYPE, 0);
    }

    public static int getAIBusinessTypeSub(Context context) {
        return SharedPreferencesUtils.getInt(SharedPreferencesUtils.get(context, sName, 0), AI_BUSINESS_TYPE_SUB, 0);
    }

    public static int getMessageModifiableMinutes(Context context) {
        return SharedPreferencesUtils.getInt(SharedPreferencesUtils.get(context, sName, 0), MSG_MODIFY_MINUTE, 0);
    }

    public static int getClientMsgReadCacheTime(Context context) {
        int i = SharedPreferencesUtils.getInt(SharedPreferencesUtils.get(context, NAVIGATION_PREFERENCE, 0), CLIENT_MSG_READ_CACHE_TIME, 24);
        if (i < 0) {
            return 24;
        }
        return i;
    }

    public static int getClientMsgReadCacheCnt(Context context) {
        int i = SharedPreferencesUtils.getInt(SharedPreferencesUtils.get(context, NAVIGATION_PREFERENCE, 0), CLIENT_MSG_READ_CACHE_CNT, 1000);
        if (i < 0) {
            return 1000;
        }
        return i;
    }

    private static ServerAddressData getServerAddressMaxData(Context context, String jsonString) throws JSONException {
        List<ServerAddressData> serverAddressList = getServerAddressList(context, jsonString);
        if (serverAddressList == null || serverAddressList.size() <= 0) {
            return ServerAddressData.emptyData();
        }
        if (serverAddressList.size() == 1) {
            return serverAddressList.get(0);
        }
        ServerAddressData serverAddressData = serverAddressList.get(0);
        for (int i = 1; i < serverAddressList.size(); i++) {
            ServerAddressData serverAddressData2 = serverAddressList.get(i);
            if (serverAddressData2.weight > serverAddressData.weight) {
                serverAddressData = serverAddressData2;
            }
        }
        return serverAddressData;
    }

    private static List<ServerAddressData> getServerAddressList(Context context, String jsonString) throws JSONException {
        if (context == null || TextUtils.isEmpty(jsonString)) {
            return new ArrayList();
        }
        try {
            JSONObject jSONObject = new JSONObject(jsonString);
            if (jSONObject.has("addrs")) {
                JSONArray jSONArray = jSONObject.getJSONArray("addrs");
                ArrayList arrayList = new ArrayList();
                for (int i = 0; i < jSONArray.length(); i++) {
                    JSONObject jSONObject2 = jSONArray.getJSONObject(i);
                    ServerAddressData serverAddressDataEmptyData = ServerAddressData.emptyData();
                    serverAddressDataEmptyData.addr = jSONObject2.getString("addr");
                    serverAddressDataEmptyData.protocol = jSONObject2.getInt("protocol");
                    serverAddressDataEmptyData.weight = jSONObject2.getInt("weight");
                    arrayList.add(serverAddressDataEmptyData);
                }
                return arrayList;
            }
        } catch (JSONException e) {
            RLog.e(TAG, "JSONException " + e.getMessage());
        }
        return new ArrayList();
    }

    static void copyNavi(String token, Context context) {
        String oldRcNaviWholeJson = getOldRcNaviWholeJson(context);
        try {
            autoFillParams(new JSONObject(oldRcNaviWholeJson), SharedPreferencesUtils.get(context, Base64.encodeToString(token.getBytes(StandardCharsets.UTF_8), 2), 0));
            deleteOldNavi(context);
        } catch (Exception e) {
            Log.e(TAG, "copyNavi error", e);
        }
    }

    private static void deleteOldNavi(Context context) {
        deleteSP(context, NAVIGATION_PREFERENCE);
    }

    public static void updateToken(String token, Context context) {
        SharedPreferences.Editor editorEdit;
        String strEncodeToString = Base64.encodeToString(token.getBytes(StandardCharsets.UTF_8), 2);
        if (!TextUtils.equals(sName, strEncodeToString)) {
            sName = strEncodeToString;
            CMPStrategy.getInstance().onGetCmpEntriesFromNavi();
        }
        SharedPreferences sharedPreferences = SharedPreferencesUtils.get(context, LRU_CACHE_NAVI, 0);
        if (sharedPreferences == null || (editorEdit = sharedPreferences.edit()) == null) {
            return;
        }
        editorEdit.putLong(sName, System.currentTimeMillis()).apply();
        if (sharedPreferences.getAll().size() > 5) {
            HashSet hashSet = new HashSet();
            Iterator<Map.Entry<String, ?>> it = sharedPreferences.getAll().entrySet().iterator();
            Map.Entry<String, ?> entry = null;
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Map.Entry<String, ?> next = it.next();
                if (!isNumber(next.getValue())) {
                    hashSet.add(next.getKey());
                    break;
                } else if (entry == null || Long.parseLong(next.getValue().toString()) < Long.parseLong(entry.getValue().toString())) {
                    entry = next;
                }
            }
            if (entry != null) {
                editorEdit.remove(entry.getKey()).apply();
                deleteSP(context, entry.getKey());
            }
            Iterator it2 = hashSet.iterator();
            while (it2.hasNext()) {
                editorEdit.remove((String) it2.next()).apply();
            }
        }
    }

    private static boolean isNumber(Object value) throws NumberFormatException {
        try {
            Long.parseLong(value.toString());
            return true;
        } catch (Exception unused) {
            return false;
        }
    }

    private static void deleteSP(Context context, String name) {
        SharedPreferencesUtils.get(context, NAVIGATION_PREFERENCE, 0).edit().clear().apply();
        context.deleteSharedPreferences(name);
    }
}
