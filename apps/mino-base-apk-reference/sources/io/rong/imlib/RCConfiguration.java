package io.rong.imlib;

import android.content.Context;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import androidx.media3.common.PlaybackException;
import androidx.media3.exoplayer.audio.SilenceSkippingAudioProcessor;
import androidx.media3.extractor.ts.PsExtractor;
import com.dtf.face.ocr.OCRConst;
import io.rong.common.rlog.RLog;
import io.rong.imlib.model.Conversation;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes2.dex */
public class RCConfiguration implements Parcelable {
    private static final int DEFAULT_HEARTBEAT_INTERVAL = 15000;
    private static final int MAX_HEARTBEAT_INTERVAL = 180000;
    private static final int MIN_HEARTBEAT_INTERVAL = 10000;
    private static final String TAG = "RCConfiguration";
    private int disappearInterval;
    private boolean extensionHistory;
    private int heartBeatInterval;
    private String heartbeatAcquireTime;
    private long heartbeatTimer;
    private int imageQuality;
    private int imageSize;
    private AtomicBoolean initialized;
    private int locationThumbHeight;
    private int locationThumbQuality;
    private int locationThumbWidth;
    private int maxOriginalImageSize;
    private String mediaMessageDefaultSavePath;
    private boolean qStorageModeEnable;
    private List<Conversation.ConversationType> realtimeSupportConversationTypes;
    private List<Float> reconnectInterval;
    private int resumeFileTransferSizeEachSlice;
    private boolean secureSharedPreferences;
    private int sightCompressHeight;
    private int sightCompressWidth;
    private int thumbCompressMinSize;
    private int thumbCompressSize;
    private int thumbQuality;
    private boolean typingStatus;
    public static final Float[] rc_reconnect_interval = {Float.valueOf(0.05f), Float.valueOf(0.25f), Float.valueOf(0.5f), Float.valueOf(1.0f), Float.valueOf(2.0f), Float.valueOf(4.0f), Float.valueOf(8.0f), Float.valueOf(16.0f), Float.valueOf(32.0f), Float.valueOf(64.0f)};
    public static final Parcelable.Creator<RCConfiguration> CREATOR = new Parcelable.Creator<RCConfiguration>() { // from class: io.rong.imlib.RCConfiguration.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public RCConfiguration createFromParcel(Parcel source) {
            return new RCConfiguration(source);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public RCConfiguration[] newArray(int size) {
            return new RCConfiguration[size];
        }
    };

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    private RCConfiguration() {
        this.initialized = new AtomicBoolean(false);
    }

    protected void init(Context context) {
        this.imageQuality = getIntValueByName("rc_image_quality", 85, context).intValue();
        this.imageSize = getIntValueByName("rc_image_size", 1080, context).intValue();
        this.maxOriginalImageSize = getIntValueByName("rc_max_original_image_size", 200, context).intValue();
        this.thumbQuality = getIntValueByName("rc_thumb_quality", 30, context).intValue();
        this.thumbCompressSize = getIntValueByName("rc_thumb_compress_size", PsExtractor.VIDEO_STREAM_MASK, context).intValue();
        this.thumbCompressMinSize = getIntValueByName("rc_thumb_compress_min_size", 100, context).intValue();
        this.locationThumbQuality = getIntValueByName("rc_location_thumb_quality", 70, context).intValue();
        this.locationThumbWidth = getIntValueByName("rc_location_thumb_width", 408, context).intValue();
        this.locationThumbHeight = getIntValueByName("rc_location_thumb_height", PsExtractor.VIDEO_STREAM_MASK, context).intValue();
        this.disappearInterval = getIntValueByName("rc_disappear_interval", PlaybackException.ERROR_CODE_DRM_UNSPECIFIED, context).intValue();
        this.resumeFileTransferSizeEachSlice = getIntValueByName("rc_resume_file_transfer_size_each_slice", 20971520, context).intValue();
        this.sightCompressWidth = getIntValueByName("rc_sight_compress_width", 544, context).intValue();
        this.sightCompressHeight = getIntValueByName("rc_sight_compress_height", 960, context).intValue();
        this.typingStatus = getBooleanByName("rc_typing_status", true, context).booleanValue();
        this.extensionHistory = getBooleanByName("rc_extension_history", true, context).booleanValue();
        this.qStorageModeEnable = getBooleanByName("rc_q_storage_mode_enable", true, context).booleanValue();
        this.secureSharedPreferences = getBooleanByName("rc_secure_shared_preferences", false, context).booleanValue();
        this.mediaMessageDefaultSavePath = getStringValueByName("rc_media_message_default_save_path", "/RongCloud/Media/", context);
        try {
            this.heartbeatTimer = Long.parseLong(getStringValueByName("rc_heartbeat_timer", "150000", context));
        } catch (NumberFormatException unused) {
            this.heartbeatTimer = SilenceSkippingAudioProcessor.DEFAULT_MINIMUM_SILENCE_DURATION_US;
        }
        this.heartbeatAcquireTime = getStringValueByName("rc_heartbeat_acquire_time", OCRConst.RECOGNIZED_SUCCESS, context);
        initHeartBeatInterval(context);
        this.realtimeSupportConversationTypes = null;
        this.reconnectInterval = Arrays.asList(rc_reconnect_interval);
        this.initialized.set(true);
    }

    private void initHeartBeatInterval(Context context) {
        int iIntValue;
        try {
            iIntValue = getIntValueByName("rc_heartbeat_interval", DEFAULT_HEARTBEAT_INTERVAL, context).intValue();
        } catch (Exception e) {
            RLog.e(TAG, "initHeartBeatInterval", e);
            iIntValue = DEFAULT_HEARTBEAT_INTERVAL;
        }
        int i = this.heartBeatInterval;
        if (i >= 10000 && i <= MAX_HEARTBEAT_INTERVAL) {
            this.heartBeatInterval = iIntValue;
        } else {
            this.heartBeatInterval = DEFAULT_HEARTBEAT_INTERVAL;
        }
    }

    private Integer getIntValueByName(String resName, int defaultValue, Context context) {
        try {
            int identifier = context.getResources().getIdentifier(resName, "integer", context.getPackageName());
            if (identifier > 0) {
                return Integer.valueOf(context.getResources().getInteger(identifier));
            }
        } catch (Exception e) {
            RLog.e(TAG, "getIntValueByName", e);
        }
        return Integer.valueOf(defaultValue);
    }

    private Boolean getBooleanByName(String resName, boolean defaultValue, Context context) {
        try {
            int identifier = context.getResources().getIdentifier(resName, "bool", context.getPackageName());
            if (identifier > 0) {
                return Boolean.valueOf(context.getResources().getBoolean(identifier));
            }
        } catch (Exception e) {
            RLog.e(TAG, "getBooleanByName", e);
        }
        return Boolean.valueOf(defaultValue);
    }

    private String getStringValueByName(String resName, String defaultValue, Context context) {
        try {
            int identifier = context.getResources().getIdentifier(resName, "string", context.getPackageName());
            if (identifier > 0) {
                return context.getResources().getString(identifier);
            }
        } catch (Exception e) {
            RLog.e(TAG, "getStringValueByName", e);
        }
        return defaultValue;
    }

    public int getImageQuality() {
        return this.imageQuality;
    }

    public void setImageQuality(int imageQuality) {
        this.imageQuality = imageQuality;
    }

    public int getImageSize() {
        return this.imageSize;
    }

    public void setImageSize(int imageSize) {
        this.imageSize = imageSize;
    }

    public int getMaxOriginalImageSize() {
        return this.maxOriginalImageSize;
    }

    public void setMaxOriginalImageSize(int maxOriginalImageSize) {
        this.maxOriginalImageSize = maxOriginalImageSize;
    }

    public int getThumbQuality() {
        return this.thumbQuality;
    }

    public void setThumbQuality(int thumbQuality) {
        this.thumbQuality = thumbQuality;
    }

    public int getThumbCompressSize() {
        return this.thumbCompressSize;
    }

    public void setThumbCompressSize(int thumbCompressSize) {
        this.thumbCompressSize = thumbCompressSize;
    }

    public int getThumbCompressMinSize() {
        return this.thumbCompressMinSize;
    }

    public void setThumbCompressMinSize(int thumbCompressMinSize) {
        this.thumbCompressMinSize = thumbCompressMinSize;
    }

    public int getLocationThumbQuality() {
        return this.locationThumbQuality;
    }

    public void setLocationThumbQuality(int locationThumbQuality) {
        this.locationThumbQuality = locationThumbQuality;
    }

    public int getLocationThumbWidth() {
        return this.locationThumbWidth;
    }

    public void setLocationThumbWidth(int locationThumbWidth) {
        this.locationThumbWidth = locationThumbWidth;
    }

    public int getLocationThumbHeight() {
        return this.locationThumbHeight;
    }

    public void setLocationThumbHeight(int locationThumbHeight) {
        this.locationThumbHeight = locationThumbHeight;
    }

    public int getDisappearInterval() {
        return this.disappearInterval;
    }

    public void setDisappearInterval(int disappearInterval) {
        this.disappearInterval = disappearInterval;
    }

    public int getResumeFileTransferSizeEachSlice() {
        return this.resumeFileTransferSizeEachSlice;
    }

    public void setResumeFileTransferSizeEachSlice(int resumeFileTransferSizeEachSlice) {
        this.resumeFileTransferSizeEachSlice = resumeFileTransferSizeEachSlice;
    }

    public int getSightCompressWidth() {
        return this.sightCompressWidth;
    }

    public void setSightCompressWidth(int sightCompressWidth) {
        this.sightCompressWidth = sightCompressWidth;
    }

    public int getSightCompressHeight() {
        return this.sightCompressHeight;
    }

    public void setSightCompressHeight(int sightCompressHeight) {
        this.sightCompressHeight = sightCompressHeight;
    }

    public boolean isTypingStatus() {
        return this.typingStatus;
    }

    public void setTypingStatus(boolean typingStatus) {
        this.typingStatus = typingStatus;
    }

    public boolean isExtensionHistory() {
        return this.extensionHistory;
    }

    public void setExtensionHistory(boolean extensionHistory) {
        this.extensionHistory = extensionHistory;
    }

    public boolean isqStorageModeEnable() {
        return this.qStorageModeEnable;
    }

    public void setqStorageModeEnable(boolean qStorageModeEnable) {
        this.qStorageModeEnable = qStorageModeEnable;
    }

    public boolean isSecureSharedPreferences() {
        return this.secureSharedPreferences;
    }

    public void setSecureSharedPreferences(boolean secureSharedPreferences) {
        this.secureSharedPreferences = secureSharedPreferences;
    }

    public String getMediaMessageDefaultSavePath() {
        return this.mediaMessageDefaultSavePath;
    }

    public void setMediaMessageDefaultSavePath(String mediaMessageDefaultSavePath) {
        this.mediaMessageDefaultSavePath = mediaMessageDefaultSavePath;
    }

    public long getHeartbeatTimer() {
        return this.heartbeatTimer;
    }

    public void setHeartbeatTimer(long heartbeatTimer) {
        this.heartbeatTimer = heartbeatTimer;
    }

    public String getHeartbeatAcquireTime() {
        return this.heartbeatAcquireTime;
    }

    public void setHeartbeatAcquireTime(String heartbeatAcquireTime) {
        this.heartbeatAcquireTime = heartbeatAcquireTime;
    }

    public int getHeartBeatInterval() {
        return this.heartBeatInterval;
    }

    public void setHeartBeatInterval(int heartBeatInterval) {
        this.heartBeatInterval = heartBeatInterval;
    }

    public List<Float> getReconnectInterval() {
        return this.reconnectInterval;
    }

    public void setReconnectInterval(List<Float> reconnectInterval) {
        this.reconnectInterval = reconnectInterval;
    }

    private int getIntValue(int id, int defValue, Context context) {
        try {
            return context.getResources().getInteger(id);
        } catch (Exception e) {
            RLog.e(TAG, "getIntValue", e);
            return defValue;
        }
    }

    private boolean getBooleanValue(int id, boolean defValue, Context context) {
        try {
            return context.getResources().getBoolean(id);
        } catch (Exception e) {
            RLog.e(TAG, "getBooleanValue", e);
            return defValue;
        }
    }

    private String getStringValue(int id, String defValue, Context context) {
        try {
            return context.getResources().getString(id);
        } catch (Exception e) {
            RLog.e(TAG, "getBooleanValue", e);
            return defValue;
        }
    }

    protected boolean isInitialized() {
        return this.initialized.get();
    }

    protected void syncDataForIPC(RCConfiguration configuration) {
        if (configuration == null) {
            return;
        }
        this.imageQuality = configuration.imageQuality;
        this.imageSize = configuration.imageSize;
        this.maxOriginalImageSize = configuration.maxOriginalImageSize;
        this.thumbQuality = configuration.thumbQuality;
        this.thumbCompressSize = configuration.thumbCompressSize;
        this.thumbCompressMinSize = configuration.thumbCompressMinSize;
        this.locationThumbQuality = configuration.locationThumbQuality;
        this.locationThumbWidth = configuration.locationThumbWidth;
        this.locationThumbHeight = configuration.locationThumbHeight;
        this.disappearInterval = configuration.disappearInterval;
        this.resumeFileTransferSizeEachSlice = configuration.resumeFileTransferSizeEachSlice;
        this.sightCompressWidth = configuration.sightCompressWidth;
        this.sightCompressHeight = configuration.sightCompressHeight;
        this.typingStatus = configuration.typingStatus;
        this.extensionHistory = configuration.extensionHistory;
        this.qStorageModeEnable = configuration.qStorageModeEnable;
        this.secureSharedPreferences = configuration.secureSharedPreferences;
        this.mediaMessageDefaultSavePath = configuration.mediaMessageDefaultSavePath;
        this.heartbeatTimer = configuration.heartbeatTimer;
        this.heartbeatAcquireTime = configuration.heartbeatAcquireTime;
        this.heartBeatInterval = configuration.heartBeatInterval;
        this.realtimeSupportConversationTypes = configuration.realtimeSupportConversationTypes;
        this.reconnectInterval = configuration.reconnectInterval;
    }

    public static RCConfiguration getInstance() {
        return SingletonHolder.sInstance;
    }

    private static class SingletonHolder {
        static RCConfiguration sInstance = new RCConfiguration();

        private SingletonHolder() {
        }
    }

    public String toString() {
        return "RCConfiguration{imageQuality=" + this.imageQuality + ", imageSize=" + this.imageSize + ", maxOriginalImageSize=" + this.maxOriginalImageSize + ", thumbQuality=" + this.thumbQuality + ", thumbCompressSize=" + this.thumbCompressSize + ", thumbCompressMinSize=" + this.thumbCompressMinSize + ", locationThumbQuality=" + this.locationThumbQuality + ", locationThumbWidth=" + this.locationThumbWidth + ", locationThumbHeight=" + this.locationThumbHeight + ", disappearInterval=" + this.disappearInterval + ", resumeFileTransferSizeEachSlice=" + this.resumeFileTransferSizeEachSlice + ", sightCompressWidth=" + this.sightCompressWidth + ", sightCompressHeight=" + this.sightCompressHeight + ", typingStatus=" + this.typingStatus + ", extensionHistory=" + this.extensionHistory + ", qStorageModeEnable=" + this.qStorageModeEnable + ", secureSharedPreferences=" + this.secureSharedPreferences + ", mediaMessageDefaultSavePath='" + this.mediaMessageDefaultSavePath + "', heartbeatTimer=" + this.heartbeatTimer + ", heartbeatAcquireTime='" + this.heartbeatAcquireTime + "', heartBeatInterval='" + this.heartBeatInterval + "', realtimeSupportConversationTypes=" + this.realtimeSupportConversationTypes + ", reconnectInterval=" + this.reconnectInterval + '}';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.imageQuality);
        parcel.writeInt(this.imageSize);
        parcel.writeInt(this.maxOriginalImageSize);
        parcel.writeInt(this.thumbQuality);
        parcel.writeInt(this.thumbCompressSize);
        parcel.writeInt(this.thumbCompressMinSize);
        parcel.writeInt(this.locationThumbQuality);
        parcel.writeInt(this.locationThumbWidth);
        parcel.writeInt(this.locationThumbHeight);
        parcel.writeInt(this.disappearInterval);
        parcel.writeInt(this.resumeFileTransferSizeEachSlice);
        parcel.writeInt(this.sightCompressWidth);
        parcel.writeInt(this.sightCompressHeight);
        parcel.writeByte(this.typingStatus ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.extensionHistory ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.qStorageModeEnable ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.secureSharedPreferences ? (byte) 1 : (byte) 0);
        parcel.writeString(this.mediaMessageDefaultSavePath);
        parcel.writeLong(this.heartbeatTimer);
        parcel.writeString(this.heartbeatAcquireTime);
        parcel.writeInt(this.heartBeatInterval);
        parcel.writeList(this.realtimeSupportConversationTypes);
        parcel.writeList(this.reconnectInterval);
    }

    public void readFromParcel(Parcel source) {
        this.imageQuality = source.readInt();
        this.imageSize = source.readInt();
        this.maxOriginalImageSize = source.readInt();
        this.thumbQuality = source.readInt();
        this.thumbCompressSize = source.readInt();
        this.thumbCompressMinSize = source.readInt();
        this.locationThumbQuality = source.readInt();
        this.locationThumbWidth = source.readInt();
        this.locationThumbHeight = source.readInt();
        this.disappearInterval = source.readInt();
        this.resumeFileTransferSizeEachSlice = source.readInt();
        this.sightCompressWidth = source.readInt();
        this.sightCompressHeight = source.readInt();
        this.typingStatus = source.readByte() != 0;
        this.extensionHistory = source.readByte() != 0;
        this.qStorageModeEnable = source.readByte() != 0;
        this.secureSharedPreferences = source.readByte() != 0;
        this.mediaMessageDefaultSavePath = source.readString();
        this.heartbeatTimer = source.readLong();
        this.heartbeatAcquireTime = source.readString();
        this.heartBeatInterval = source.readInt();
        ArrayList arrayList = new ArrayList();
        this.realtimeSupportConversationTypes = arrayList;
        source.readList(arrayList, Conversation.ConversationType.class.getClassLoader());
        ArrayList arrayList2 = new ArrayList();
        this.reconnectInterval = arrayList2;
        source.readList(arrayList2, Float.class.getClassLoader());
    }

    protected RCConfiguration(Parcel in) {
        this.initialized = new AtomicBoolean(false);
        this.imageQuality = in.readInt();
        this.imageSize = in.readInt();
        this.maxOriginalImageSize = in.readInt();
        this.thumbQuality = in.readInt();
        this.thumbCompressSize = in.readInt();
        this.thumbCompressMinSize = in.readInt();
        this.locationThumbQuality = in.readInt();
        this.locationThumbWidth = in.readInt();
        this.locationThumbHeight = in.readInt();
        this.disappearInterval = in.readInt();
        this.resumeFileTransferSizeEachSlice = in.readInt();
        this.sightCompressWidth = in.readInt();
        this.sightCompressHeight = in.readInt();
        this.typingStatus = in.readByte() != 0;
        this.extensionHistory = in.readByte() != 0;
        this.qStorageModeEnable = in.readByte() != 0;
        this.secureSharedPreferences = in.readByte() != 0;
        this.mediaMessageDefaultSavePath = in.readString();
        this.heartbeatTimer = in.readLong();
        this.heartbeatAcquireTime = in.readString();
        this.heartBeatInterval = in.readInt();
        ArrayList arrayList = new ArrayList();
        this.realtimeSupportConversationTypes = arrayList;
        in.readList(arrayList, Conversation.ConversationType.class.getClassLoader());
        ArrayList arrayList2 = new ArrayList();
        this.reconnectInterval = arrayList2;
        in.readList(arrayList2, Float.class.getClassLoader());
    }

    public String toJsonString() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.putOpt("imageQuality", Integer.valueOf(this.imageQuality));
            jSONObject.putOpt("imageSize", Integer.valueOf(this.imageSize));
            jSONObject.putOpt("maxOriginalImageSize", Integer.valueOf(this.maxOriginalImageSize));
            jSONObject.putOpt("thumbQuality", Integer.valueOf(this.thumbQuality));
            jSONObject.putOpt("thumbCompressSize", Integer.valueOf(this.thumbCompressSize));
            jSONObject.putOpt("thumbCompressMinSize", Integer.valueOf(this.thumbCompressMinSize));
            jSONObject.putOpt("locationThumbQuality", Integer.valueOf(this.locationThumbQuality));
            jSONObject.putOpt("locationThumbWidth", Integer.valueOf(this.locationThumbWidth));
            jSONObject.putOpt("locationThumbHeight", Integer.valueOf(this.locationThumbHeight));
            jSONObject.putOpt("disappearInterval", Integer.valueOf(this.disappearInterval));
            jSONObject.putOpt("resumeFileTransferSizeEachSlice", Integer.valueOf(this.resumeFileTransferSizeEachSlice));
            jSONObject.putOpt("sightCompressWidth", Integer.valueOf(this.sightCompressWidth));
            jSONObject.putOpt("sightCompressHeight", Integer.valueOf(this.sightCompressHeight));
            int i = 1;
            jSONObject.putOpt("typingStatus", Integer.valueOf(this.typingStatus ? 1 : 0));
            jSONObject.putOpt("extensionHistory", Integer.valueOf(this.extensionHistory ? 1 : 0));
            jSONObject.putOpt("qStorageModeEnable", Integer.valueOf(this.qStorageModeEnable ? 1 : 0));
            if (!this.secureSharedPreferences) {
                i = 0;
            }
            jSONObject.putOpt("secureSharedPreferences", Integer.valueOf(i));
            jSONObject.putOpt("mediaMessageDefaultSavePath", this.mediaMessageDefaultSavePath);
            jSONObject.putOpt("heartbeatTimer", Long.valueOf(this.heartbeatTimer));
            jSONObject.putOpt("heartbeatAcquireTime", this.heartbeatAcquireTime);
            jSONObject.putOpt("heartBeatInterval", Integer.valueOf(this.heartBeatInterval));
            List<Conversation.ConversationType> list = this.realtimeSupportConversationTypes;
            if (list != null && !list.isEmpty()) {
                JSONArray jSONArray = new JSONArray();
                Iterator<Conversation.ConversationType> it = this.realtimeSupportConversationTypes.iterator();
                while (it.hasNext()) {
                    jSONArray.put(it.next().getValue());
                }
                jSONObject.putOpt("realtimeSupportConversationTypes", jSONArray);
            } else {
                RLog.e(TAG, "JSONException realtimeSupportConversationTypes empty");
            }
            List<Float> list2 = this.reconnectInterval;
            if (list2 != null && !list2.isEmpty()) {
                JSONArray jSONArray2 = new JSONArray();
                Iterator<Float> it2 = this.reconnectInterval.iterator();
                while (it2.hasNext()) {
                    jSONArray2.put(it2.next());
                }
                jSONObject.putOpt("reconnectInterval", jSONArray2);
            } else {
                RLog.e(TAG, "JSONException reconnectInterval empty");
            }
        } catch (JSONException e) {
            RLog.e(TAG, "toJsonString JSONException " + e.getMessage());
        }
        RLog.d(TAG, "toJsonString: " + jSONObject.toString());
        return jSONObject.toString();
    }

    public void fromJsonString(String jsonString) {
        JSONArray jSONArrayOptJSONArray;
        JSONArray jSONArrayOptJSONArray2;
        if (TextUtils.isEmpty(jsonString)) {
            RLog.e(TAG, "fromJsonString jsonString isEmpty");
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(jsonString);
            this.imageQuality = getJsonIntValue(jSONObject, "imageQuality", 85);
            this.imageSize = getJsonIntValue(jSONObject, "imageSize", 1080);
            this.maxOriginalImageSize = getJsonIntValue(jSONObject, "maxOriginalImageSize", 200);
            this.thumbQuality = getJsonIntValue(jSONObject, "thumbQuality", 30);
            this.thumbCompressSize = getJsonIntValue(jSONObject, "thumbCompressSize", PsExtractor.VIDEO_STREAM_MASK);
            this.thumbCompressMinSize = getJsonIntValue(jSONObject, "thumbCompressMinSize", 100);
            this.locationThumbQuality = getJsonIntValue(jSONObject, "locationThumbQuality", 70);
            this.locationThumbWidth = getJsonIntValue(jSONObject, "locationThumbWidth", 408);
            this.locationThumbHeight = getJsonIntValue(jSONObject, "locationThumbHeight", PsExtractor.VIDEO_STREAM_MASK);
            this.disappearInterval = getJsonIntValue(jSONObject, "disappearInterval", PlaybackException.ERROR_CODE_DRM_UNSPECIFIED);
            this.resumeFileTransferSizeEachSlice = getJsonIntValue(jSONObject, "resumeFileTransferSizeEachSlice", 20971520);
            this.sightCompressWidth = getJsonIntValue(jSONObject, "sightCompressWidth", 544);
            this.sightCompressHeight = getJsonIntValue(jSONObject, "sightCompressHeight", 960);
            boolean z = true;
            this.typingStatus = getJsonIntValue(jSONObject, "typingStatus", 1) == 1;
            this.extensionHistory = getJsonIntValue(jSONObject, "extensionHistory", 1) == 1;
            this.qStorageModeEnable = getJsonIntValue(jSONObject, "qStorageModeEnable", 1) == 1;
            if (getJsonIntValue(jSONObject, "secureSharedPreferences", 1) != 1) {
                z = false;
            }
            this.secureSharedPreferences = z;
            this.mediaMessageDefaultSavePath = jSONObject.has("mediaMessageDefaultSavePath") ? jSONObject.optString("mediaMessageDefaultSavePath") : "/RongCloud/Media/";
            this.heartbeatTimer = jSONObject.has("heartbeatTimer") ? jSONObject.optLong("heartbeatTimer") : SilenceSkippingAudioProcessor.DEFAULT_MINIMUM_SILENCE_DURATION_US;
            this.heartbeatAcquireTime = jSONObject.has("heartbeatAcquireTime") ? jSONObject.optString("heartbeatAcquireTime") : OCRConst.RECOGNIZED_SUCCESS;
            this.heartBeatInterval = jSONObject.optInt("heartBeatInterval", DEFAULT_HEARTBEAT_INTERVAL);
            this.realtimeSupportConversationTypes = new ArrayList();
            if (jSONObject.has("realtimeSupportConversationTypes") && (jSONArrayOptJSONArray2 = jSONObject.optJSONArray("realtimeSupportConversationTypes")) != null) {
                for (int i = 0; i < jSONArrayOptJSONArray2.length(); i++) {
                    this.realtimeSupportConversationTypes.add(Conversation.ConversationType.setValue(jSONArrayOptJSONArray2.getInt(i)));
                }
            }
            this.reconnectInterval = new ArrayList();
            if (jSONObject.has("reconnectInterval") && (jSONArrayOptJSONArray = jSONObject.optJSONArray("reconnectInterval")) != null) {
                for (int i2 = 0; i2 < jSONArrayOptJSONArray.length(); i2++) {
                    try {
                        this.reconnectInterval.add(Float.valueOf(Float.parseFloat(jSONArrayOptJSONArray.getString(i2))));
                    } catch (NumberFormatException unused) {
                    }
                }
            }
        } catch (JSONException e) {
            RLog.e(TAG, "fromJsonString JSONException " + e.getMessage());
        }
        RLog.d(TAG, "fromJsonString json: " + toString());
    }

    private int getJsonIntValue(JSONObject jsonObj, String key, int defValue) {
        return jsonObj.has(key) ? jsonObj.optInt(key, defValue) : defValue;
    }
}
