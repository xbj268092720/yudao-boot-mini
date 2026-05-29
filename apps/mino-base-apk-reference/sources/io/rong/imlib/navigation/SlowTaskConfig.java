package io.rong.imlib.navigation;

import android.os.Parcel;
import android.os.Parcelable;
import io.rong.common.rlog.RLog;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class SlowTaskConfig implements Parcelable {
    public static final Parcelable.Creator<SlowTaskConfig> CREATOR = new Parcelable.Creator<SlowTaskConfig>() { // from class: io.rong.imlib.navigation.SlowTaskConfig.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public SlowTaskConfig createFromParcel(Parcel in) {
            return new SlowTaskConfig(in);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public SlowTaskConfig[] newArray(int size) {
            return new SlowTaskConfig[size];
        }
    };
    private static final int DEFAULT_ENABLED = 0;
    private static final int DEFAULT_THRESHOLD = 5000;
    private static final String KEY_ENABLED = "enabled";
    static final String KEY_SLOW_TASK_TRACKER = "slowTaskTracker";
    private static final String KEY_THRESHOLD = "threshold";
    private static final int MIN_THRESHOLD = 200;
    private static final String TAG = "SlowTaskConfig";
    private int enabled;
    private int threshold;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean isEnable() {
        return this.enabled == 1;
    }

    public int getThreshold() {
        return this.threshold;
    }

    void setEnabled(int enabled) {
        this.enabled = enabled;
    }

    void setThreshold(int threshold) {
        this.threshold = threshold;
    }

    public SlowTaskConfig() {
        this.enabled = 0;
        this.threshold = 5000;
    }

    protected SlowTaskConfig(Parcel in) {
        this.enabled = 0;
        this.threshold = 5000;
        this.enabled = in.readInt();
        this.threshold = in.readInt();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeInt(this.enabled);
        dest.writeInt(this.threshold);
    }

    static SlowTaskConfig fromJson(String json) throws JSONException {
        SlowTaskConfig slowTaskConfig = new SlowTaskConfig();
        if (json == null) {
            RLog.e(TAG, "fromJson: json is null");
            return slowTaskConfig;
        }
        try {
            JSONObject jSONObject = new JSONObject(json);
            if (jSONObject.has(KEY_ENABLED)) {
                slowTaskConfig.setEnabled(jSONObject.getInt(KEY_ENABLED));
            } else {
                slowTaskConfig.setEnabled(0);
            }
            if (jSONObject.has(KEY_THRESHOLD)) {
                int i = jSONObject.getInt(KEY_THRESHOLD);
                if (i < 200) {
                    RLog.w(TAG, "Threshold is too small, set to " + i + "ms");
                    i = 200;
                }
                slowTaskConfig.setThreshold(i);
            } else {
                slowTaskConfig.setThreshold(5000);
            }
        } catch (JSONException e) {
            RLog.e(TAG, "fromJson: " + e.getMessage());
        }
        return slowTaskConfig;
    }

    public String toString() {
        return "SlowTaskConfig{enabled=" + this.enabled + ", threshold=" + this.threshold + '}';
    }
}
