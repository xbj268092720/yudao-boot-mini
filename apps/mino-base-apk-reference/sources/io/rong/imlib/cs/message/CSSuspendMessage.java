package io.rong.imlib.cs.message;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.media3.exoplayer.upstream.CmcdConfiguration;
import com.dtf.toyger.base.face.ToygerFaceService;
import io.rong.common.ParcelUtils;
import io.rong.common.rlog.RLog;
import io.rong.imlib.MessageTag;
import io.rong.imlib.model.MessageContent;
import java.nio.charset.StandardCharsets;
import org.json.JSONException;
import org.json.JSONObject;

@MessageTag(flag = 0, value = "RC:CsSp")
/* loaded from: classes2.dex */
public class CSSuspendMessage extends MessageContent {
    public static final Parcelable.Creator<CSSuspendMessage> CREATOR = new Parcelable.Creator<CSSuspendMessage>() { // from class: io.rong.imlib.cs.message.CSSuspendMessage.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public CSSuspendMessage createFromParcel(Parcel source) {
            return new CSSuspendMessage(source);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public CSSuspendMessage[] newArray(int size) {
            return new CSSuspendMessage[size];
        }
    };
    private static final String TAG = "CSSuspendMessage";
    private String pid;
    private String sid;
    private String uid;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public CSSuspendMessage() {
    }

    public static CSSuspendMessage obtain(String sid, String uid, String pid) {
        CSSuspendMessage cSSuspendMessage = new CSSuspendMessage();
        cSSuspendMessage.sid = sid;
        cSSuspendMessage.uid = uid;
        cSSuspendMessage.pid = pid;
        return cSSuspendMessage;
    }

    @Override // io.rong.imlib.model.MessageContent
    public byte[] encode() throws JSONException {
        JSONObject baseJsonObject = super.getBaseJsonObject();
        try {
            baseJsonObject.put(ToygerFaceService.KEY_TOYGER_UID, this.uid);
            baseJsonObject.put(CmcdConfiguration.KEY_SESSION_ID, this.sid);
            baseJsonObject.put("pid", this.pid);
        } catch (JSONException e) {
            RLog.e(TAG, "JSONException " + e.getMessage());
        }
        return baseJsonObject.toString().getBytes(StandardCharsets.UTF_8);
    }

    public CSSuspendMessage(byte[] data) {
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        super.writeToBaseInfoParcel(dest);
        ParcelUtils.writeToParcel(dest, this.sid);
        ParcelUtils.writeToParcel(dest, this.uid);
        ParcelUtils.writeToParcel(dest, this.pid);
    }

    public CSSuspendMessage(Parcel in) {
        super.readFromBaseInfoParcel(in);
        this.sid = ParcelUtils.readFromParcel(in);
        this.uid = ParcelUtils.readFromParcel(in);
        this.pid = ParcelUtils.readFromParcel(in);
    }
}
