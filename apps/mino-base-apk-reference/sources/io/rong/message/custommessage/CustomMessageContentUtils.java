package io.rong.message.custommessage;

import android.text.TextUtils;
import com.alibaba.sdk.android.oss.signer.SignParameters;
import io.rong.common.rlog.RLog;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes3.dex */
class CustomMessageContentUtils {
    private static final String KEY_SEARCHABLE_WORDS = "searchableWords";
    private static final String TAG = "CustomMessageContentUtils";

    CustomMessageContentUtils() {
    }

    public static void putSearchableWordsToJson(JSONObject jsonObj, List<String> searchableWords) throws JSONException {
        if (jsonObj == null || searchableWords == null || searchableWords.isEmpty()) {
            return;
        }
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < searchableWords.size(); i++) {
            sb.append(searchableWords.get(i));
            if (i != searchableWords.size() - 1) {
                sb.append(SignParameters.NEW_LINE);
            }
        }
        try {
            jsonObj.put(KEY_SEARCHABLE_WORDS, sb.toString());
        } catch (JSONException e) {
            RLog.e(TAG, "JSONException " + e.getMessage());
        }
    }

    public static void putFieldsToJson(JSONObject jsonObj, HashMap<String, Object> fields, List<String> baseKeys) throws JSONException {
        if (jsonObj == null || fields == null || fields.isEmpty()) {
            return;
        }
        JSONObject jSONObjectMapToJsonObject = mapToJsonObject(fields);
        if (jSONObjectMapToJsonObject.length() == 0) {
            return;
        }
        Iterator<String> itKeys = jSONObjectMapToJsonObject.keys();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            if (!baseKeys.contains(next) && !TextUtils.equals(KEY_SEARCHABLE_WORDS, next)) {
                try {
                    jsonObj.put(next, jSONObjectMapToJsonObject.opt(next));
                } catch (JSONException unused) {
                }
            }
        }
    }

    public static List<String> parseSearchableWordsFromJson(JSONObject jsonObj) {
        if (jsonObj.has(KEY_SEARCHABLE_WORDS)) {
            String strReplace = jsonObj.optString(KEY_SEARCHABLE_WORDS).replace("\\n", SignParameters.NEW_LINE);
            if (!TextUtils.isEmpty(strReplace)) {
                String[] strArrSplit = strReplace.split(SignParameters.NEW_LINE);
                if (strArrSplit.length > 0) {
                    return new ArrayList(Arrays.asList(strArrSplit));
                }
            }
        }
        return new ArrayList();
    }

    public static HashMap<String, Object> parseFieldsFromJson(JSONObject jsonObj, List<String> baseKeys) {
        if (jsonObj == null || jsonObj.length() == 0) {
            return new HashMap<>();
        }
        HashMap<String, Object> map = new HashMap<>();
        for (Map.Entry<String, Object> entry : jsonObjectToMap(jsonObj).entrySet()) {
            String key = entry.getKey();
            if (!baseKeys.contains(key) && !TextUtils.equals(KEY_SEARCHABLE_WORDS, key)) {
                map.put(entry.getKey(), entry.getValue());
            }
        }
        return map;
    }

    private static JSONObject mapToJsonObject(Map<String, Object> map) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        if (map == null) {
            return jSONObject;
        }
        try {
            for (Map.Entry<String, Object> entry : map.entrySet()) {
                String key = entry.getKey();
                Object value = entry.getValue();
                if (value instanceof Map) {
                    jSONObject.put(key, mapToJsonObject((Map) value));
                } else if (value instanceof Iterable) {
                    jSONObject.put(key, iterableToJsonArray((Iterable) value));
                } else {
                    jSONObject.put(key, value);
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return jSONObject;
    }

    private static JSONArray iterableToJsonArray(Iterable<?> iterable) {
        JSONArray jSONArray = new JSONArray();
        try {
            for (Object obj : iterable) {
                if (obj instanceof Map) {
                    jSONArray.put(mapToJsonObject((Map) obj));
                } else if (obj instanceof Iterable) {
                    jSONArray.put(iterableToJsonArray((Iterable) obj));
                } else {
                    jSONArray.put(obj);
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return jSONArray;
    }

    private static Map<String, Object> jsonObjectToMap(JSONObject jsonObject) throws JSONException {
        JSONArray jSONArrayNames;
        HashMap map = new HashMap();
        if (jsonObject == null) {
            return map;
        }
        try {
            jSONArrayNames = jsonObject.names();
        } catch (Exception e) {
            e.printStackTrace();
        }
        if (jSONArrayNames == null) {
            return map;
        }
        for (int i = 0; i < jSONArrayNames.length(); i++) {
            String string = jSONArrayNames.getString(i);
            Object obj = jsonObject.get(string);
            if (obj instanceof JSONObject) {
                map.put(string, jsonObjectToMap((JSONObject) obj));
            } else if (obj instanceof JSONArray) {
                map.put(string, jsonArrayToList((JSONArray) obj));
            } else {
                if (!isValueType(obj)) {
                    obj = null;
                }
                map.put(string, obj);
            }
        }
        return map;
    }

    private static List<Object> jsonArrayToList(JSONArray jsonArray) throws JSONException {
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < jsonArray.length(); i++) {
            try {
                Object obj = jsonArray.get(i);
                if (obj instanceof JSONObject) {
                    arrayList.add(jsonObjectToMap((JSONObject) obj));
                } else if (obj instanceof JSONArray) {
                    arrayList.add(jsonArrayToList((JSONArray) obj));
                } else {
                    if (!isValueType(obj)) {
                        obj = null;
                    }
                    arrayList.add(obj);
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        return arrayList;
    }

    private static boolean isValueType(Object o) {
        try {
            if (!(o instanceof JSONObject) && !(o instanceof JSONArray) && !(o instanceof Collection) && !o.getClass().isArray() && !(o instanceof Map) && !(o instanceof Boolean) && !(o instanceof Byte) && !(o instanceof Character) && !(o instanceof Double) && !(o instanceof Float) && !(o instanceof Integer) && !(o instanceof Long) && !(o instanceof Short) && !(o instanceof String)) {
                if (o.getClass().getPackage() == null) {
                    return false;
                }
                if (!o.getClass().getPackage().getName().startsWith("java.")) {
                    return false;
                }
            }
            return true;
        } catch (Exception unused) {
            return false;
        }
    }
}
