package io.rong.rtlog.upload;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import io.rong.rtslog.RtsLogConst;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* loaded from: classes3.dex */
class RtLogCache {
    private volatile boolean isMapToSp;
    private SharedPreferences preferences;
    private LinkedHashMap<String, FullUploadLogCache> fullUploadLogCacheMap = new LinkedHashMap<>();
    private LinkedHashMap<String, MsgUidUploadLogCache> msgUidUploadLogCacheMap = new LinkedHashMap<>();

    RtLogCache(Context context, String appKey) {
        this.preferences = context.getSharedPreferences("rt_log_cache_" + appKey, 0);
    }

    String loadTimingUploadConfigCache() {
        return this.preferences.getString("log_config", RtsLogConst.CONFIG_DEFAULT_TIMING_UPLOAD_CONFIG);
    }

    void saveTimingUploadConfig(String configJson) {
        SharedPreferences.Editor editorEdit = this.preferences.edit();
        editorEdit.putString("log_config", configJson);
        editorEdit.apply();
    }

    List<UploadLogCache> loadFullUploadLogCacheList() {
        if (!this.isMapToSp) {
            this.isMapToSp = true;
            Set<String> stringSet = this.preferences.getStringSet("full_log_cache", null);
            Set<String> stringSet2 = this.preferences.getStringSet("msg_uid_log_cache", null);
            if (stringSet == null && stringSet2 == null) {
                return new ArrayList();
            }
            putLogCacheMap(this.msgUidUploadLogCacheMap, stringSet2, MsgUidUploadLogCache.class);
            putLogCacheMap(this.fullUploadLogCacheMap, stringSet, FullUploadLogCache.class);
        }
        ArrayList arrayList = new ArrayList();
        if (!this.fullUploadLogCacheMap.isEmpty()) {
            arrayList.addAll(this.fullUploadLogCacheMap.values());
        }
        if (!this.msgUidUploadLogCacheMap.isEmpty()) {
            arrayList.addAll(this.msgUidUploadLogCacheMap.values());
        }
        return arrayList;
    }

    private void putLogCacheMap(Map map, Set<String> cacheCsvSet, Class<? extends UploadLogCache> clz) {
        UploadLogCache fromCSV;
        if (cacheCsvSet == null || cacheCsvSet.isEmpty()) {
            return;
        }
        for (String str : cacheCsvSet) {
            if (clz == FullUploadLogCache.class) {
                fromCSV = FullUploadLogCache.parseFromCSV(str);
            } else {
                fromCSV = clz == MsgUidUploadLogCache.class ? MsgUidUploadLogCache.parseFromCSV(str) : null;
            }
            if (fromCSV != null && !TextUtils.isEmpty(fromCSV.getLogId())) {
                map.put(fromCSV.getLogId(), fromCSV);
            }
        }
    }

    synchronized void addFullUploadTaskCache(String version, String deviceId, String appKey, String uri, String userId, String logId, long startTime, long endTime, boolean isCloudControl) {
        addCacheMap(this.fullUploadLogCacheMap, "full_log_cache", new FullUploadLogCache(version, deviceId, appKey, uri, userId, logId, startTime, endTime, isCloudControl));
    }

    synchronized void addMsgUidUploadTaskCache(String version, String deviceId, String appKey, String uri, String userId, String logId, String logFile, boolean isCloudControl) {
        addCacheMap(this.msgUidUploadLogCacheMap, "msg_uid_log_cache", new MsgUidUploadLogCache(version, deviceId, appKey, uri, userId, logId, logFile, isCloudControl));
    }

    private void addCacheMap(Map map, String key, UploadLogCache cache) {
        map.remove(cache.getLogId());
        map.put(cache.getLogId(), cache);
        SharedPreferences.Editor editorEdit = this.preferences.edit();
        editorEdit.putStringSet(key, convertFullUploadTaskCacheToCsvSet(map));
        editorEdit.apply();
    }

    synchronized void removeFullUploadTaskCache(String logId) {
        removeCache(logId, this.fullUploadLogCacheMap, "full_log_cache");
    }

    synchronized void removeMsgUidUploadTaskCache(String logId) {
        removeCache(logId, this.msgUidUploadLogCacheMap, "msg_uid_log_cache");
    }

    private void removeCache(String logId, Map map, String key) {
        map.remove(logId);
        SharedPreferences.Editor editorEdit = this.preferences.edit();
        editorEdit.putStringSet(key, convertFullUploadTaskCacheToCsvSet(map));
        editorEdit.apply();
    }

    private Set<String> convertFullUploadTaskCacheToCsvSet(Map<String, ? extends UploadLogCache> map) {
        HashSet hashSet = new HashSet();
        Iterator<? extends UploadLogCache> it = map.values().iterator();
        while (it.hasNext()) {
            hashSet.add(it.next().toCSV());
        }
        return hashSet;
    }
}
