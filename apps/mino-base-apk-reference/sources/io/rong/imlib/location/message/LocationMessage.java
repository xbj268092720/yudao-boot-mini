package io.rong.imlib.location.message;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import io.rong.common.ParcelUtils;
import io.rong.common.rlog.RLog;
import io.rong.imlib.MessageTag;
import io.rong.imlib.location.RealTimeLocationType;
import io.rong.imlib.location.message.LocationHelper;
import io.rong.imlib.model.MessageContent;
import org.json.JSONException;
import org.json.JSONObject;

@MessageTag(flag = 3, messageHandler = LocationMessageHandler.class, value = "RC:LBSMsg")
/* loaded from: classes.dex */
public class LocationMessage extends MessageContent {
    public static final Parcelable.Creator<LocationMessage> CREATOR = new Parcelable.Creator<LocationMessage>() { // from class: io.rong.imlib.location.message.LocationMessage.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public LocationMessage createFromParcel(Parcel source) {
            return new LocationMessage(source);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public LocationMessage[] newArray(int size) {
            return new LocationMessage[size];
        }
    };
    private static final String TAG = "LocationMessage";
    private String mBase64;
    private Uri mImgUri;
    private double mLat;
    private double mLng;
    private String mPoi;
    private int realTimeLocationType;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public LocationMessage(double lat, double lng, String poi, Uri imgUri) {
        this(lat, lng, poi, imgUri, RealTimeLocationType.GCJ02);
    }

    private LocationMessage(double lat, double lng, String poi, Uri imgUri, RealTimeLocationType type) {
        this.realTimeLocationType = 0;
        this.mLat = lat;
        this.mLng = lng;
        this.mPoi = poi;
        this.mImgUri = imgUri;
        this.realTimeLocationType = type.getValue();
    }

    @Deprecated
    public static LocationMessage obtain(double lat, double lng, String poi, Uri imgUri) {
        return obtain(lat, lng, poi, imgUri, RealTimeLocationType.GCJ02);
    }

    public static LocationMessage obtain(double lat, double lng, String poi, Uri imgUri, RealTimeLocationType type) {
        return new LocationMessage(lat, lng, poi, imgUri, type);
    }

    @Override // io.rong.imlib.model.MessageContent
    public byte[] encode() throws JSONException {
        JSONObject baseJsonObject = super.getBaseJsonObject();
        try {
            double d = this.mLat;
            double d2 = this.mLng;
            int value = this.realTimeLocationType;
            if (value == RealTimeLocationType.GCJ02.getValue()) {
                LocationHelper.Coordinate coordinateGcj02ToWgs84 = LocationHelper.gcj02ToWgs84(this.mLat, this.mLng);
                double lat = coordinateGcj02ToWgs84.getLat();
                double lon = coordinateGcj02ToWgs84.getLon();
                value = RealTimeLocationType.WGS84.getValue();
                d = lat;
                d2 = lon;
            }
            if (!TextUtils.isEmpty(this.mBase64)) {
                baseJsonObject.put("content", this.mBase64);
            } else {
                Uri uri = this.mImgUri;
                if (uri != null) {
                    baseJsonObject.put("content", uri);
                }
            }
            baseJsonObject.put("latitude", d);
            baseJsonObject.put("longitude", d2);
            if (!TextUtils.isEmpty(this.mPoi)) {
                baseJsonObject.put("poi", this.mPoi);
            }
            baseJsonObject.put("type", value);
        } catch (JSONException e) {
            RLog.e("JSONException", e.getMessage());
        }
        return baseJsonObject.toString().getBytes();
    }

    public LocationMessage(byte[] data) {
        this.realTimeLocationType = 0;
        try {
            JSONObject jSONObject = new JSONObject(new String(data));
            super.parseBaseJsonObject(jSONObject);
            setLat(jSONObject.getDouble("latitude"));
            setLng(jSONObject.getDouble("longitude"));
            if (jSONObject.has("content")) {
                setBase64(jSONObject.optString("content"));
            }
            setPoi(jSONObject.optString("poi"));
            int iOptInt = jSONObject.has("type") ? jSONObject.optInt("type") : 0;
            if (iOptInt == RealTimeLocationType.WGS84.getValue()) {
                LocationHelper.Coordinate coordinateWgs84ToGcj02 = LocationHelper.wgs84ToGcj02(this.mLat, this.mLng);
                this.mLat = coordinateWgs84ToGcj02.getLat();
                this.mLng = coordinateWgs84ToGcj02.getLon();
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
        ParcelUtils.writeToParcel(dest, Double.valueOf(this.mLat));
        ParcelUtils.writeToParcel(dest, Double.valueOf(this.mLng));
        ParcelUtils.writeToParcel(dest, this.mPoi);
        ParcelUtils.writeToParcel(dest, this.mImgUri);
        ParcelUtils.writeToParcel(dest, getBase64());
        ParcelUtils.writeToParcel(dest, Integer.valueOf(this.realTimeLocationType));
    }

    public LocationMessage(Parcel in) {
        this.realTimeLocationType = 0;
        super.readFromBaseInfoParcel(in);
        this.mLat = ParcelUtils.readDoubleFromParcel(in).doubleValue();
        this.mLng = ParcelUtils.readDoubleFromParcel(in).doubleValue();
        this.mPoi = ParcelUtils.readFromParcel(in);
        this.mImgUri = (Uri) ParcelUtils.readFromParcel(in, Uri.class);
        setBase64(ParcelUtils.readFromParcel(in));
        this.realTimeLocationType = ParcelUtils.readIntFromParcel(in).intValue();
    }

    public double getLat() {
        return this.mLat;
    }

    @Deprecated
    public void setLat(double lat) {
        this.mLat = lat;
    }

    public double getLng() {
        return this.mLng;
    }

    @Deprecated
    public void setLng(double lng) {
        this.mLng = lng;
    }

    public String getPoi() {
        return this.mPoi;
    }

    public void setPoi(String poi) {
        this.mPoi = poi;
    }

    public String getBase64() {
        return this.mBase64;
    }

    public void setBase64(String base64) {
        this.mBase64 = base64;
    }

    public Uri getImgUri() {
        return this.mImgUri;
    }

    public void setImgUri(Uri imgUri) {
        this.mImgUri = imgUri;
    }

    public int getRealTimeLocationType() {
        return this.realTimeLocationType;
    }
}
