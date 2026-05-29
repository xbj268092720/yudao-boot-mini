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

@MessageTag(flag = 0, value = "RC:CsEva")
/* loaded from: classes2.dex */
public class CSEvaluateMessage extends MessageContent {
    public static final Parcelable.Creator<CSEvaluateMessage> CREATOR = new Parcelable.Creator<CSEvaluateMessage>() { // from class: io.rong.imlib.cs.message.CSEvaluateMessage.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public CSEvaluateMessage createFromParcel(Parcel source) {
            return new CSEvaluateMessage(source);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public CSEvaluateMessage[] newArray(int size) {
            return new CSEvaluateMessage[size];
        }
    };
    private static final String TAG = "CSEvaluateMessage";
    private String extra;
    private String pid;
    private String sid;
    private int source;
    private int status;
    private String suggest;
    private String tablets;
    private int type;
    private String uid;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    private CSEvaluateMessage() {
        this.status = -1;
    }

    @Override // io.rong.imlib.model.MessageContent
    public byte[] encode() throws JSONException {
        JSONObject baseJsonObject = super.getBaseJsonObject();
        try {
            baseJsonObject.put(ToygerFaceService.KEY_TOYGER_UID, this.uid);
            baseJsonObject.put(CmcdConfiguration.KEY_SESSION_ID, this.sid);
            baseJsonObject.put("pid", this.pid);
            baseJsonObject.put("source", this.source);
            baseJsonObject.put("suggest", this.suggest);
            baseJsonObject.put("isresolve", this.status);
            baseJsonObject.put("type", this.type);
            baseJsonObject.put("tag", this.tablets);
        } catch (JSONException e) {
            RLog.e(TAG, "JSONException " + e.getMessage());
        }
        return baseJsonObject.toString().getBytes(StandardCharsets.UTF_8);
    }

    public CSEvaluateMessage(byte[] data) {
        this.status = -1;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        super.writeToBaseInfoParcel(dest);
        ParcelUtils.writeToParcel(dest, this.sid);
        ParcelUtils.writeToParcel(dest, this.uid);
        ParcelUtils.writeToParcel(dest, this.pid);
        ParcelUtils.writeToParcel(dest, Integer.valueOf(this.source));
        ParcelUtils.writeToParcel(dest, this.suggest);
        ParcelUtils.writeToParcel(dest, Integer.valueOf(this.status));
        ParcelUtils.writeToParcel(dest, Integer.valueOf(this.type));
        ParcelUtils.writeToParcel(dest, this.tablets);
        ParcelUtils.writeToParcel(dest, this.extra);
    }

    public CSEvaluateMessage(Parcel in) {
        this.status = -1;
        super.readFromBaseInfoParcel(in);
        this.sid = ParcelUtils.readFromParcel(in);
        this.uid = ParcelUtils.readFromParcel(in);
        this.pid = ParcelUtils.readFromParcel(in);
        this.source = ParcelUtils.readIntFromParcel(in).intValue();
        this.suggest = ParcelUtils.readFromParcel(in);
        this.status = ParcelUtils.readIntFromParcel(in).intValue();
        this.type = ParcelUtils.readIntFromParcel(in).intValue();
        this.tablets = ParcelUtils.readFromParcel(in);
        this.extra = ParcelUtils.readFromParcel(in);
    }

    public static class Builder {
        private String extra;
        private String pid;
        private String sid;
        private int solveStatus = -1;
        private int source;
        private String suggest;
        private String tablets;
        private int type;
        private String uid;

        public CSEvaluateMessage build() {
            CSEvaluateMessage cSEvaluateMessage = new CSEvaluateMessage();
            cSEvaluateMessage.sid = this.sid;
            cSEvaluateMessage.pid = this.pid;
            cSEvaluateMessage.uid = this.uid;
            cSEvaluateMessage.source = this.source;
            cSEvaluateMessage.suggest = this.suggest;
            cSEvaluateMessage.status = this.solveStatus;
            cSEvaluateMessage.type = this.type;
            cSEvaluateMessage.tablets = this.tablets;
            cSEvaluateMessage.extra = this.extra;
            return cSEvaluateMessage;
        }

        public Builder sid(String sid) {
            this.sid = sid;
            return this;
        }

        public Builder uid(String uid) {
            this.uid = uid;
            return this;
        }

        public Builder pid(String pid) {
            this.pid = pid;
            return this;
        }

        public Builder source(int source) {
            this.source = source;
            return this;
        }

        public Builder suggest(String suggest) {
            this.suggest = suggest;
            return this;
        }

        public Builder setSolveStatus(int status) {
            this.solveStatus = status;
            return this;
        }

        public Builder type(int type) {
            this.type = type;
            return this;
        }

        public Builder tablets(String tablets) {
            this.tablets = tablets;
            return this;
        }

        public Builder extra(String extra) {
            this.extra = extra;
            return this;
        }
    }
}
