package io.rong.message;

import android.os.Parcel;
import android.os.Parcelable;
import com.mobile.auth.gatewayauth.Constant;
import io.rong.common.ParcelUtils;
import io.rong.common.rlog.RLog;
import io.rong.imlib.MessageTag;
import io.rong.imlib.filetransfer.sse.SSEManager;
import io.rong.imlib.model.MessageContent;
import org.json.JSONException;
import org.json.JSONObject;

@MessageTag(flag = 0, value = "RC:LogCmdMsg")
/* loaded from: classes3.dex */
public class LogCmdMessage extends MessageContent {
    public static final Parcelable.Creator<LogCmdMessage> CREATOR = new Parcelable.Creator<LogCmdMessage>() { // from class: io.rong.message.LogCmdMessage.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public LogCmdMessage createFromParcel(Parcel source) {
            return new LogCmdMessage(source);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public LogCmdMessage[] newArray(int size) {
            return new LogCmdMessage[size];
        }
    };
    private static final String TAG = "LogCmdMessage";
    private boolean cloudControl;
    private long endTime;
    private String logId;
    private String packageName;
    private String platform;
    private long startTime;
    private String uri;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // io.rong.imlib.model.MessageContent
    public byte[] encode() throws JSONException {
        JSONObject baseJsonObject = super.getBaseJsonObject();
        try {
            String uri = getUri();
            if (uri != null) {
                baseJsonObject.put("uri", uri);
            }
            String logId = getLogId();
            if (logId != null) {
                baseJsonObject.put("logId", logId);
            }
            String platform = getPlatform();
            if (platform != null) {
                baseJsonObject.put(SSEManager.PLATFORM, platform);
            }
            String packageName = getPackageName();
            if (packageName != null) {
                baseJsonObject.put("packageName", packageName);
            }
            baseJsonObject.put(Constant.START_TIME, getStartTime());
            baseJsonObject.put("endTime", this.endTime);
            baseJsonObject.put("cloud", this.cloudControl);
        } catch (JSONException e) {
            RLog.e("JSONException", e.getMessage());
        }
        return baseJsonObject.toString().getBytes();
    }

    public LogCmdMessage(byte[] data) {
        if (data == null) {
            RLog.e(TAG, "data is null ");
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(new String(data));
            super.parseBaseJsonObject(jSONObject);
            this.uri = jSONObject.optString("uri");
            this.logId = jSONObject.optString("logId");
            this.platform = jSONObject.optString(SSEManager.PLATFORM);
            this.packageName = jSONObject.optString("packageName");
            this.startTime = jSONObject.optLong(Constant.START_TIME);
            this.endTime = jSONObject.optLong("endTime");
            this.cloudControl = jSONObject.optBoolean("cloud");
        } catch (JSONException e) {
            RLog.e("JSONException", e.getMessage());
        }
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToBaseInfoParcel(parcel);
        ParcelUtils.writeToParcel(parcel, getUri());
        ParcelUtils.writeToParcel(parcel, getLogId());
        ParcelUtils.writeToParcel(parcel, getPlatform());
        ParcelUtils.writeToParcel(parcel, getPackageName());
        ParcelUtils.writeToParcel(parcel, Long.valueOf(getStartTime()));
        ParcelUtils.writeToParcel(parcel, Long.valueOf(getEndTime()));
        ParcelUtils.writeToParcel(parcel, Integer.valueOf(getCloudControl() ? 1 : 0));
    }

    public LogCmdMessage(Parcel in) {
        super.readFromBaseInfoParcel(in);
        this.uri = ParcelUtils.readFromParcel(in);
        this.logId = ParcelUtils.readFromParcel(in);
        this.platform = ParcelUtils.readFromParcel(in);
        this.packageName = ParcelUtils.readFromParcel(in);
        this.startTime = ParcelUtils.readLongFromParcel(in).longValue();
        this.endTime = ParcelUtils.readLongFromParcel(in).longValue();
        this.cloudControl = ParcelUtils.readIntFromParcel(in).intValue() == 1;
    }

    public String getUri() {
        return this.uri;
    }

    public String getLogId() {
        return this.logId;
    }

    public String getPlatform() {
        return this.platform;
    }

    public String getPackageName() {
        return this.packageName;
    }

    public long getStartTime() {
        return this.startTime;
    }

    public long getEndTime() {
        return this.endTime;
    }

    public boolean getCloudControl() {
        return this.cloudControl;
    }

    public void setCloudControl(boolean cloudControl) {
        this.cloudControl = cloudControl;
    }
}
