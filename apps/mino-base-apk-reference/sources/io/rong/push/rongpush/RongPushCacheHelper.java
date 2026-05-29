package io.rong.push.rongpush;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import io.rong.common.fwlog.FwLog;
import io.rong.imlib.common.DeviceUtils;
import io.rong.imlib.common.SharedPreferencesUtils;
import io.rong.push.common.RLog;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes3.dex */
public class RongPushCacheHelper {
    private static final String ADDRESS_LIST = "addressList";
    public static final String DeviceId = "deviceId";
    private static final long EXPIRED_TIME = 7200000;
    private static final String PUSH_SHARE_PREFERENCE = "RongPush";
    private static final String TAG = "RongPushCacheHelper";
    private static final String TIME = "navigation_time";

    private static class Singleton {
        static RongPushCacheHelper sInstance = new RongPushCacheHelper();

        private Singleton() {
        }
    }

    public static RongPushCacheHelper getInstance() {
        return Singleton.sInstance;
    }

    public boolean isCacheValid(Context context, String appKey) {
        SharedPreferences sharedPreferences = SharedPreferencesUtils.get(context, "RongPush", 0);
        if (sharedPreferences == null) {
            return false;
        }
        return System.currentTimeMillis() - sharedPreferences.getLong(TIME, -1L) < EXPIRED_TIME && !TextUtils.isEmpty(sharedPreferences.getString(ADDRESS_LIST, "")) && getCachedDeviceId(context).equals(DeviceUtils.getDeviceId(context));
    }

    public void cacheRongPushIPs(Context context, ArrayList<String> addressList, long time) {
        SharedPreferences sharedPreferences = SharedPreferencesUtils.get(context, "RongPush", 0);
        if (sharedPreferences == null) {
            return;
        }
        SharedPreferences.Editor editorEdit = sharedPreferences.edit();
        editorEdit.putString(ADDRESS_LIST, new Gson().toJson(addressList));
        editorEdit.putLong(TIME, time);
        editorEdit.commit();
    }

    public ArrayList<String> getCachedAddressList(Context context) {
        SharedPreferences sharedPreferences = SharedPreferencesUtils.get(context, "RongPush", 0);
        ArrayList<String> arrayList = new ArrayList<>();
        if (sharedPreferences == null) {
            return arrayList;
        }
        String string = sharedPreferences.getString(ADDRESS_LIST, "");
        if (TextUtils.isEmpty(string)) {
            return arrayList;
        }
        try {
            return (ArrayList) new Gson().fromJson(string, new TypeToken<List<String>>() { // from class: io.rong.push.rongpush.RongPushCacheHelper.1
            }.getType());
        } catch (Exception e) {
            RLog.e(TAG, "getCachedAddressList: " + e.getMessage());
            FwLog.error(FwLog.LogTag.L_PUSH_NAVI_ADDRESS_CONVERT_E, FwLog.param("ex_message", e.getMessage()).add("json", string));
            return arrayList;
        }
    }

    private String getCachedDeviceId(Context context) {
        SharedPreferences sharedPreferences = SharedPreferencesUtils.get(context, "RongPush", 0);
        return sharedPreferences == null ? "" : sharedPreferences.getString("deviceId", "");
    }
}
