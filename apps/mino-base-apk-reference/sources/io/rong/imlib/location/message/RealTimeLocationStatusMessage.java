package io.rong.imlib.location.message;

import android.os.Parcel;
import android.os.Parcelable;
import io.rong.common.rlog.RLog;
import io.rong.imlib.MessageTag;
import io.rong.imlib.location.RealTimeLocationType;
import io.rong.imlib.location.message.LocationHelper;
import io.rong.imlib.model.MessageContent;
import org.json.JSONException;
import org.json.JSONObject;

@MessageTag(flag = 16, value = "RC:RL")
/* loaded from: classes.dex */
public class RealTimeLocationStatusMessage extends MessageContent {
    public static final Parcelable.Creator<RealTimeLocationStatusMessage> CREATOR = new Parcelable.Creator<RealTimeLocationStatusMessage>() { // from class: io.rong.imlib.location.message.RealTimeLocationStatusMessage.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public RealTimeLocationStatusMessage createFromParcel(Parcel source) {
            return new RealTimeLocationStatusMessage(source);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public RealTimeLocationStatusMessage[] newArray(int size) {
            return new RealTimeLocationStatusMessage[size];
        }
    };
    private double latitude;
    private double longitude;
    private int realTimeLocationType;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public RealTimeLocationStatusMessage() {
        this.latitude = 0.0d;
        this.longitude = 0.0d;
        this.realTimeLocationType = 0;
    }

    @Deprecated
    public static RealTimeLocationStatusMessage obtain(double latitude, double longitude) {
        RealTimeLocationStatusMessage realTimeLocationStatusMessage = new RealTimeLocationStatusMessage();
        realTimeLocationStatusMessage.latitude = latitude;
        realTimeLocationStatusMessage.longitude = longitude;
        return realTimeLocationStatusMessage;
    }

    public static RealTimeLocationStatusMessage obtain(double latitude, double longitude, RealTimeLocationType type) {
        RealTimeLocationStatusMessage realTimeLocationStatusMessage = new RealTimeLocationStatusMessage();
        realTimeLocationStatusMessage.latitude = latitude;
        realTimeLocationStatusMessage.longitude = longitude;
        if (type == null) {
            realTimeLocationStatusMessage.realTimeLocationType = 0;
        } else {
            realTimeLocationStatusMessage.realTimeLocationType = type.getValue();
        }
        return realTimeLocationStatusMessage;
    }

    @Override // io.rong.imlib.model.MessageContent
    public byte[] encode() throws JSONException {
        JSONObject baseJsonObject = super.getBaseJsonObject();
        try {
            double d = this.latitude;
            double d2 = this.longitude;
            int value = this.realTimeLocationType;
            if (value == RealTimeLocationType.GCJ02.getValue()) {
                LocationHelper.Coordinate coordinateGcj02ToWgs84 = LocationHelper.gcj02ToWgs84(d, d2);
                double lat = coordinateGcj02ToWgs84.getLat();
                double lon = coordinateGcj02ToWgs84.getLon();
                value = RealTimeLocationType.WGS84.getValue();
                d = lat;
                d2 = lon;
            }
            baseJsonObject.put("latitude", d);
            baseJsonObject.put("longitude", d2);
            baseJsonObject.put("type", value);
        } catch (JSONException e) {
            RLog.e("JSONException", e.getMessage());
        }
        return baseJsonObject.toString().getBytes();
    }

    public RealTimeLocationStatusMessage(byte[] data) {
        this.latitude = 0.0d;
        this.longitude = 0.0d;
        this.realTimeLocationType = 0;
        try {
            JSONObject jSONObject = new JSONObject(new String(data));
            super.parseBaseJsonObject(jSONObject);
            if (jSONObject.has("latitude")) {
                this.latitude = jSONObject.optDouble("latitude");
            }
            if (jSONObject.has("longitude")) {
                this.longitude = jSONObject.optDouble("longitude");
            }
            int iOptInt = jSONObject.has("type") ? jSONObject.optInt("type") : 0;
            if (iOptInt == RealTimeLocationType.WGS84.getValue()) {
                LocationHelper.Coordinate coordinateWgs84ToGcj02 = LocationHelper.wgs84ToGcj02(this.latitude, this.longitude);
                this.latitude = coordinateWgs84ToGcj02.getLat();
                this.longitude = coordinateWgs84ToGcj02.getLon();
                this.realTimeLocationType = RealTimeLocationType.GCJ02.getValue();
                return;
            }
            this.realTimeLocationType = iOptInt;
        } catch (JSONException e) {
            RLog.e("JSONException", e.getMessage());
        }
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        super.writeToBaseInfoParcel(dest);
        dest.writeDouble(this.latitude);
        dest.writeDouble(this.longitude);
        dest.writeInt(this.realTimeLocationType);
    }

    private RealTimeLocationStatusMessage(Parcel in) {
        this.latitude = 0.0d;
        this.longitude = 0.0d;
        this.realTimeLocationType = 0;
        super.readFromBaseInfoParcel(in);
        this.latitude = in.readDouble();
        this.longitude = in.readDouble();
        this.realTimeLocationType = in.readInt();
    }

    public double getLatitude() {
        return this.latitude;
    }

    public double getLongitude() {
        return this.longitude;
    }

    public RealTimeLocationType getRealTimeLocationType() {
        return RealTimeLocationType.valueOf(this.realTimeLocationType);
    }
}
