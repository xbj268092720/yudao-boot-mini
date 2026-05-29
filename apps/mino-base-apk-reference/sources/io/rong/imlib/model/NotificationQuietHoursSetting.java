package io.rong.imlib.model;

import android.os.Parcel;
import android.os.Parcelable;
import io.rong.imlib.IRongCoreEnum;

/* loaded from: classes3.dex */
public class NotificationQuietHoursSetting implements Parcelable {
    public static final Parcelable.Creator<NotificationQuietHoursSetting> CREATOR = new Parcelable.Creator<NotificationQuietHoursSetting>() { // from class: io.rong.imlib.model.NotificationQuietHoursSetting.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public NotificationQuietHoursSetting createFromParcel(Parcel in) {
            return new NotificationQuietHoursSetting(in);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public NotificationQuietHoursSetting[] newArray(int size) {
            return new NotificationQuietHoursSetting[size];
        }
    };
    private IRongCoreEnum.PushNotificationQuietHoursLevel level;
    private int spanMinutes;
    private String startTime;
    private String timeZone;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public NotificationQuietHoursSetting() {
    }

    public NotificationQuietHoursSetting(String startTime, int spanMinutes, String timeZone, IRongCoreEnum.PushNotificationQuietHoursLevel level) {
        this.startTime = startTime;
        this.spanMinutes = spanMinutes;
        this.timeZone = timeZone;
        this.level = level;
    }

    protected NotificationQuietHoursSetting(Parcel in) {
        this.startTime = in.readString();
        this.spanMinutes = in.readInt();
        this.timeZone = in.readString();
        this.level = IRongCoreEnum.PushNotificationQuietHoursLevel.setValue(in.readInt());
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        int value;
        dest.writeString(this.startTime);
        dest.writeInt(this.spanMinutes);
        dest.writeString(this.timeZone);
        IRongCoreEnum.PushNotificationQuietHoursLevel pushNotificationQuietHoursLevel = this.level;
        if (pushNotificationQuietHoursLevel == null) {
            value = IRongCoreEnum.PushNotificationQuietHoursLevel.NONE.getValue();
        } else {
            value = pushNotificationQuietHoursLevel.getValue();
        }
        dest.writeInt(value);
    }

    public String getStartTime() {
        return this.startTime;
    }

    public void setStartTime(String startTime) {
        this.startTime = startTime;
    }

    public int getSpanMinutes() {
        return this.spanMinutes;
    }

    public void setSpanMinutes(int spanMinutes) {
        this.spanMinutes = spanMinutes;
    }

    public String getTimeZone() {
        return this.timeZone;
    }

    public void setTimeZone(String timeZone) {
        this.timeZone = timeZone;
    }

    public IRongCoreEnum.PushNotificationQuietHoursLevel getLevel() {
        return this.level;
    }

    public void setLevel(IRongCoreEnum.PushNotificationQuietHoursLevel level) {
        this.level = level;
    }

    public String toString() {
        return "NotificationQuietHoursSetting{startTime='" + this.startTime + "', spanMinutes=" + this.spanMinutes + ", timeZone='" + this.timeZone + "', level=" + this.level + '}';
    }
}
