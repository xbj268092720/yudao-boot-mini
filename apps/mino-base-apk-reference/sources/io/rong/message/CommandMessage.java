package io.rong.message;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import io.rong.common.ParcelUtils;
import io.rong.common.rlog.RLog;
import io.rong.imlib.MessageTag;
import java.nio.charset.StandardCharsets;
import org.json.JSONException;
import org.json.JSONObject;

@MessageTag(flag = 0, value = "RC:CmdMsg")
/* loaded from: classes3.dex */
public class CommandMessage extends NotificationMessage {
    public static final Parcelable.Creator<CommandMessage> CREATOR = new Parcelable.Creator<CommandMessage>() { // from class: io.rong.message.CommandMessage.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public CommandMessage createFromParcel(Parcel source) {
            return new CommandMessage(source);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public CommandMessage[] newArray(int size) {
            return new CommandMessage[size];
        }
    };
    private static final String TAG = "CommandMessage";
    private String data;
    private String name;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    private CommandMessage() {
    }

    public static CommandMessage obtain(String name, String data) {
        CommandMessage commandMessage = new CommandMessage();
        commandMessage.name = name;
        commandMessage.data = data;
        return commandMessage;
    }

    @Override // io.rong.imlib.model.MessageContent
    public byte[] encode() throws JSONException {
        JSONObject baseJsonObject = super.getBaseJsonObject();
        try {
            baseJsonObject.put("name", this.name);
            if (!TextUtils.isEmpty(this.data)) {
                baseJsonObject.put("data", this.data);
            }
        } catch (JSONException e) {
            RLog.e(TAG, "JSONException " + e.getMessage());
        }
        return baseJsonObject.toString().getBytes(StandardCharsets.UTF_8);
    }

    public CommandMessage(byte[] data) {
        if (data == null) {
            RLog.e(TAG, "data is null ");
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(new String(data, StandardCharsets.UTF_8));
            super.parseBaseJsonObject(jSONObject);
            setName(jSONObject.optString("name"));
            setData(jSONObject.optString("data"));
        } catch (JSONException e) {
            RLog.e(TAG, "JSONException " + e.getMessage());
        }
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        super.writeToBaseInfoParcel(dest);
        ParcelUtils.writeToParcel(dest, this.name);
        ParcelUtils.writeToParcel(dest, this.data);
    }

    public CommandMessage(Parcel in) {
        super.readFromBaseInfoParcel(in);
        this.name = ParcelUtils.readFromParcel(in);
        this.data = ParcelUtils.readFromParcel(in);
    }

    public String getName() {
        return this.name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getData() {
        return this.data;
    }

    public void setData(String data) {
        this.data = data;
    }
}
