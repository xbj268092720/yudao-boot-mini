package io.rong.imlib.statistics;

import android.content.Context;
import android.content.SharedPreferences;
import io.rong.common.rlog.RLog;
import io.rong.imlib.statistics.Statistics;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;

/* loaded from: classes3.dex */
public class StatisticsStore {
    private static final String CONNECTIONS_PREFERENCE = "CONNECTIONS";
    private static final String DELIMITER = ":::";
    private static final String LATEST_UPLOAD = "LATEST";
    private static final String PREFERENCES = "COUNTLY_STORE";
    private static final String TAG = "StatisticsStore";
    private static final int UPLOAD_DURATION = 86400;
    private final SharedPreferences mPreferences;

    StatisticsStore(Context context) {
        if (context == null) {
            throw new IllegalArgumentException("must provide valid context");
        }
        this.mPreferences = context.getSharedPreferences(PREFERENCES, 0);
    }

    boolean uploadIfNeed() {
        int iCurrentTimestamp = Statistics.RCStatisticsHelper.currentTimestamp();
        int i = this.mPreferences.getInt(LATEST_UPLOAD, 0);
        if (Statistics.sharedInstance().isLoggingEnabled()) {
            RLog.w(Statistics.TAG, "uploadIfNeed : last = " + i + ", current = " + iCurrentTimestamp);
        }
        if (i == 0) {
            updateLatestUploadTime();
            return true;
        }
        if (i + UPLOAD_DURATION > iCurrentTimestamp) {
            return false;
        }
        updateLatestUploadTime();
        return true;
    }

    private void updateLatestUploadTime() {
        this.mPreferences.edit().putInt(LATEST_UPLOAD, Statistics.RCStatisticsHelper.currentTimestamp()).commit();
    }

    void addConnection(final String str) {
        if (str == null || str.length() <= 0) {
            return;
        }
        ArrayList arrayList = new ArrayList(Arrays.asList(getConnections()));
        arrayList.add(str);
        this.mPreferences.edit().putString(CONNECTIONS_PREFERENCE, join(arrayList, DELIMITER)).commit();
    }

    private String join(final Collection<String> collection, final String delimiter) {
        StringBuilder sb = new StringBuilder();
        Iterator<String> it = collection.iterator();
        int i = 0;
        while (it.hasNext()) {
            sb.append(it.next());
            i++;
            if (i < collection.size()) {
                sb.append(delimiter);
            }
        }
        return sb.toString();
    }

    String[] getConnections() {
        String string = this.mPreferences.getString(CONNECTIONS_PREFERENCE, "");
        return string.length() == 0 ? new String[0] : string.split(DELIMITER);
    }

    boolean isEmptyConnections() {
        return this.mPreferences.getString(CONNECTIONS_PREFERENCE, "").length() == 0;
    }

    void removeConnection(String str) {
        if (str != null) {
            try {
                if (str.length() > 0) {
                    ArrayList arrayList = new ArrayList(Arrays.asList(getConnections()));
                    if (arrayList.remove(str)) {
                        this.mPreferences.edit().putString(CONNECTIONS_PREFERENCE, join(arrayList, DELIMITER)).commit();
                    }
                }
            } catch (Exception e) {
                RLog.e(TAG, e.getMessage());
            }
        }
    }
}
