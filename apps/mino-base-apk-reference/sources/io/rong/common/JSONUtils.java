package io.rong.common;

import android.text.TextUtils;
import io.rong.imlib.model.EditedMessageDraft;
import io.rong.imlib.model.MessageExpansion;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes2.dex */
public class JSONUtils {
    private static final String EDITED_MESSAGE_DRAFT_DRAFT_KEY = "content";
    private static final String EDITED_MESSAGE_DRAFT_KEY = "edited_message_draft";
    private static final String EDITED_MESSAGE_DRAFT_MSG_UID_KEY = "msg_uid";
    private static final String TAG = "JSONUtils";

    public static HashMap<String, MessageExpansion> jsonToExpansionEx(String originJson) {
        HashMap<String, MessageExpansion> map = new HashMap<>();
        if (TextUtils.isEmpty(originJson)) {
            return map;
        }
        try {
            JSONObject jSONObject = new JSONObject(originJson);
            Iterator<String> itKeys = jSONObject.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                JSONObject jSONObject2 = new JSONObject(jSONObject.get(next).toString());
                map.put(next, new MessageExpansion(jSONObject2.optString("v"), jSONObject2.optLong("ts")));
            }
        } catch (JSONException e) {
            RLog.e(TAG, "jsonToExpansionEx " + e.toString());
        }
        return map;
    }

    public static HashMap<String, String> expansionExToMap(Map<String, MessageExpansion> map) {
        HashMap<String, String> map2 = new HashMap<>();
        if (map == null || map.size() == 0) {
            return null;
        }
        for (Map.Entry<String, MessageExpansion> entry : map.entrySet()) {
            map2.put(entry.getKey().toString(), entry.getValue().getValue());
        }
        return map2;
    }

    public static String mapTsCombineJson(Map<String, String> map, long ts) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        if (map == null || map.size() == 0) {
            return "";
        }
        for (Map.Entry<String, String> entry : map.entrySet()) {
            JSONObject jSONObject2 = new JSONObject();
            try {
                jSONObject2.put("v", entry.getValue());
                jSONObject2.put("ts", ts);
                jSONObject.put(entry.getKey().toString(), jSONObject2);
            } catch (JSONException unused) {
                RLog.e(TAG, "mapTsCombineJson " + entry.toString());
            }
        }
        return jSONObject.toString();
    }

    public static String exMapToJson(HashMap<String, MessageExpansion> hashMap) throws JSONException {
        if (hashMap == null || hashMap.isEmpty()) {
            return "";
        }
        JSONObject jSONObject = new JSONObject();
        for (Map.Entry<String, MessageExpansion> entry : hashMap.entrySet()) {
            try {
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("v", entry.getValue().getValue());
                jSONObject2.put("ts", entry.getValue().getTs());
                jSONObject.put(entry.getKey().toString(), jSONObject2);
            } catch (JSONException e) {
                RLog.e(TAG, "exMapToJson " + e.toString());
                return "";
            }
        }
        return jSONObject.toString();
    }

    public static List<Object> removeKeysInExpansionEx(List<String> arrayList, HashMap<String, MessageExpansion> hashMap) {
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        if (arrayList == null || arrayList.size() == 0) {
            if (hashMap != null) {
                arrayList3.addAll(hashMap.keySet());
                hashMap.clear();
            }
            arrayList2.add(hashMap);
            arrayList2.add(arrayList3);
            return arrayList2;
        }
        for (String str : arrayList) {
            if (hashMap == null) {
                break;
            }
            if (hashMap.containsKey(str)) {
                arrayList3.add(str);
            }
            hashMap.remove(str);
        }
        arrayList2.add(hashMap);
        arrayList2.add(arrayList3);
        return arrayList2;
    }

    public static List<Object> removeKeysTSInExpansionEx(long time, List<String> arrayList, HashMap<String, MessageExpansion> hashMap) {
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        if (arrayList == null || arrayList.size() == 0) {
            if (hashMap != null) {
                for (Map.Entry<String, MessageExpansion> entry : hashMap.entrySet()) {
                    MessageExpansion value = entry.getValue();
                    if (value != null && time > value.getTs()) {
                        arrayList3.add(entry.getKey());
                    }
                }
                Iterator it = arrayList3.iterator();
                while (it.hasNext()) {
                    hashMap.remove((String) it.next());
                }
            }
            arrayList2.add(hashMap);
            arrayList2.add(arrayList3);
            return arrayList2;
        }
        for (String str : arrayList) {
            if (hashMap == null) {
                break;
            }
            MessageExpansion messageExpansion = hashMap.get(str);
            if (messageExpansion != null && time > messageExpansion.getTs()) {
                hashMap.remove(str);
                arrayList3.add(str);
            }
        }
        arrayList2.add(hashMap);
        arrayList2.add(arrayList3);
        return arrayList2;
    }

    public static HashMap<String, String> expansionExJSONToMap(String jsonString) {
        HashMap<String, String> map = new HashMap<>();
        if (TextUtils.isEmpty(jsonString)) {
            return map;
        }
        try {
            JSONObject jSONObject = new JSONObject(jsonString);
            Iterator<String> itKeys = jSONObject.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                map.put(next, new JSONObject(jSONObject.get(next).toString()).optString("v").toString());
            }
            return map;
        } catch (JSONException e) {
            RLog.e(TAG, "expansionExJSONToMap " + e.toString());
            return map;
        }
    }

    public static String hashMapToJson(Map<String, String> map) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        if (map == null || map.size() == 0) {
            return "";
        }
        for (Map.Entry<String, String> entry : map.entrySet()) {
            try {
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("v", entry.getValue());
                jSONObject.put(entry.getKey(), jSONObject2);
            } catch (JSONException e) {
                e.printStackTrace();
            }
        }
        return jSONObject.toString();
    }

    public static List<String> mergeJson(String expansionJsonSet, String expansionExisted) throws JSONException {
        ArrayList arrayList = new ArrayList();
        try {
            if (TextUtils.isEmpty(expansionJsonSet)) {
                arrayList.add(expansionExisted);
                arrayList.add("");
                return arrayList;
            }
            if (TextUtils.isEmpty(expansionExisted)) {
                arrayList.add(expansionJsonSet);
                arrayList.add(expansionJsonSet);
                return arrayList;
            }
            JSONObject jSONObject = new JSONObject(expansionJsonSet);
            JSONObject jSONObject2 = new JSONObject(expansionExisted);
            JSONObject jSONObject3 = new JSONObject();
            Iterator<String> itKeys = jSONObject.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                Object obj = jSONObject.get(next);
                if (jSONObject2.has(next)) {
                    if (new JSONObject(obj.toString()).optLong("ts") > new JSONObject(jSONObject2.get(next).toString()).optLong("ts")) {
                        jSONObject2.put(next, obj);
                        jSONObject3.put(next, obj);
                    }
                } else {
                    jSONObject2.put(next, obj);
                    jSONObject3.put(next, obj);
                }
            }
            arrayList.add(jSONObject2.toString());
            arrayList.add(jSONObject3.toString());
            return arrayList;
        } catch (JSONException e) {
            RLog.e(TAG, "mergeJson " + e.toString());
            return null;
        }
    }

    public static EditedMessageDraft metadataToJson(String metadataJson) {
        EditedMessageDraft editedMessageDraft = new EditedMessageDraft();
        if (TextUtils.isEmpty(metadataJson)) {
            return editedMessageDraft;
        }
        try {
            JSONObject jSONObject = new JSONObject(new JSONObject(metadataJson).getString(EDITED_MESSAGE_DRAFT_KEY));
            editedMessageDraft.setContent(jSONObject.getString("content"));
            editedMessageDraft.setMessageUId(jSONObject.getString(EDITED_MESSAGE_DRAFT_MSG_UID_KEY));
        } catch (JSONException e) {
            RLog.e(TAG, "metadataToJson " + e.toString());
        }
        return editedMessageDraft;
    }

    public static HashMap<String, String> metadataJSONToMap(String jsonString) {
        HashMap<String, String> map = new HashMap<>();
        if (TextUtils.isEmpty(jsonString)) {
            return map;
        }
        try {
            JSONObject jSONObject = new JSONObject(jsonString);
            Iterator<String> itKeys = jSONObject.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                map.put(next, jSONObject.get(next).toString());
            }
            return map;
        } catch (JSONException e) {
            RLog.e(TAG, "metadataJSONToMap " + e.toString());
            return map;
        }
    }
}
