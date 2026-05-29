package io.rong.imlib.cs.message;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import androidx.media3.exoplayer.upstream.CmcdConfiguration;
import com.dtf.toyger.base.face.ToygerFaceService;
import io.rong.common.ParcelUtils;
import io.rong.common.rlog.RLog;
import io.rong.imlib.MessageTag;
import io.rong.imlib.model.MessageContent;
import java.nio.charset.StandardCharsets;
import org.json.JSONException;
import org.json.JSONObject;

@MessageTag(flag = 0, value = "RC:CsCha")
/* loaded from: classes2.dex */
public class CSChangeModeMessage extends MessageContent {
    public static final Parcelable.Creator<CSChangeModeMessage> CREATOR = new Parcelable.Creator<CSChangeModeMessage>() { // from class: io.rong.imlib.cs.message.CSChangeModeMessage.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public CSChangeModeMessage createFromParcel(Parcel source) {
            return new CSChangeModeMessage(source);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public CSChangeModeMessage[] newArray(int size) {
            return new CSChangeModeMessage[size];
        }
    };
    private static final String TAG = "CSChangeModeMessage";
    private String groupid;
    private String pid;
    private String sid;
    private String uid;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public CSChangeModeMessage() {
    }

    public static CSChangeModeMessage obtain(String sid, String uid, String pid, String groupid) {
        CSChangeModeMessage cSChangeModeMessage = new CSChangeModeMessage();
        cSChangeModeMessage.sid = sid;
        cSChangeModeMessage.uid = uid;
        cSChangeModeMessage.pid = pid;
        cSChangeModeMessage.groupid = groupid;
        return cSChangeModeMessage;
    }

    @Override // io.rong.imlib.model.MessageContent
    public byte[] encode() throws JSONException {
        JSONObject baseJsonObject = super.getBaseJsonObject();
        try {
            baseJsonObject.put(ToygerFaceService.KEY_TOYGER_UID, this.uid);
            baseJsonObject.put(CmcdConfiguration.KEY_SESSION_ID, this.sid);
            baseJsonObject.put("pid", this.pid);
            if (!TextUtils.isEmpty(this.groupid)) {
                baseJsonObject.put("groupid", this.groupid);
            }
        } catch (JSONException e) {
            RLog.e(TAG, "JSONException " + e.getMessage());
        }
        return baseJsonObject.toString().getBytes(StandardCharsets.UTF_8);
    }

    public CSChangeModeMessage(byte[] data) {
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        super.writeToBaseInfoParcel(dest);
        ParcelUtils.writeToParcel(dest, this.sid);
        ParcelUtils.writeToParcel(dest, this.uid);
        ParcelUtils.writeToParcel(dest, this.pid);
        ParcelUtils.writeToParcel(dest, this.groupid);
    }

    public CSChangeModeMessage(Parcel in) {
        super.readFromBaseInfoParcel(in);
        this.sid = ParcelUtils.readFromParcel(in);
        this.uid = ParcelUtils.readFromParcel(in);
        this.pid = ParcelUtils.readFromParcel(in);
        this.groupid = ParcelUtils.readFromParcel(in);
    }
}
