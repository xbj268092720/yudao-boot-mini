package com.alipay.alipaysecuritysdk.mpaas.config;

import com.alipay.alipaysecuritysdk.api.service.ConfigService;
import com.alipay.alipaysecuritysdk.api.service.SyncService;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* loaded from: classes.dex */
public class ConfigServiceImpl implements ConfigService {
    private static Map<String, String> configMap = new HashMap();
    private static Map<String, String> oldConfigMap = null;
    private static Map<String, List<SyncService.SyncListener>> listeners = new HashMap();

    @Override // com.alipay.alipaysecuritysdk.api.service.ConfigService
    public void addConfigChangeListener(String str, SyncService.SyncListener syncListener) {
        if (listeners == null) {
            listeners = new HashMap();
        }
        List<SyncService.SyncListener> arrayList = listeners.get(str);
        if (arrayList == null) {
            arrayList = new ArrayList<>();
        }
        arrayList.add(syncListener);
        listeners.put(str, arrayList);
    }

    @Override // com.alipay.alipaysecuritysdk.api.service.ConfigService
    public String getConfig(String str) {
        return configMap.get(str);
    }

    @Override // com.alipay.alipaysecuritysdk.api.service.ConfigService
    public void refreshConfig(Map<String, String> map, String str) {
        if (map == null || !str.equals("rpc")) {
            return;
        }
        oldConfigMap = configMap;
        configMap = map;
        if (map == null) {
            configMap = new HashMap();
        }
        if (oldConfigMap == null) {
            oldConfigMap = new HashMap();
        }
        Map<String, List<SyncService.SyncListener>> map2 = listeners;
        if (map2 != null && !map2.keySet().isEmpty()) {
            for (String str2 : listeners.keySet()) {
                List<SyncService.SyncListener> list = listeners.get(str2);
                if (list != null && !list.isEmpty() && !configMap.get(str2).equals(oldConfigMap.get(str2))) {
                    Iterator<SyncService.SyncListener> it = list.iterator();
                    while (it.hasNext()) {
                        it.next().handle(str2, configMap.get(str2));
                    }
                }
            }
        }
        oldConfigMap = null;
    }
}
