package com.ypx.imagepicker.widget.cropimage;

import android.graphics.RectF;
import android.os.Parcel;
import android.os.Parcelable;
import android.widget.ImageView;
import java.io.Serializable;

/* loaded from: classes2.dex */
public class Info implements Parcelable, Serializable {
    public static final Parcelable.Creator<Info> CREATOR = new Parcelable.Creator<Info>() { // from class: com.ypx.imagepicker.widget.cropimage.Info.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public Info createFromParcel(Parcel parcel) {
            return new Info(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public Info[] newArray(int i) {
            return new Info[i];
        }
    };
    public float mCropX;
    public float mCropY;
    public float mDegrees;
    public RectF mImgRect;
    public float mScale;
    public String mScaleType;
    public RectF mWidgetRect;
    public float transitX;
    public float transitY;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public ImageView.ScaleType getScaleType() {
        return ImageView.ScaleType.valueOf(this.mScaleType);
    }

    public Info(RectF rectF, RectF rectF2, float f, String str, float f2, float f3, float f4, float f5, float f6) {
        this.mImgRect = new RectF();
        this.mWidgetRect = new RectF();
        this.mImgRect.set(rectF);
        this.mWidgetRect.set(rectF2);
        this.mScaleType = str;
        this.mDegrees = f;
        this.mCropX = f2;
        this.mCropY = f3;
        this.transitX = f4;
        this.transitY = f5;
        this.mScale = f6;
    }

    protected Info(Parcel parcel) {
        this.mImgRect = new RectF();
        this.mWidgetRect = new RectF();
        this.mImgRect = (RectF) parcel.readParcelable(RectF.class.getClassLoader());
        this.mWidgetRect = (RectF) parcel.readParcelable(RectF.class.getClassLoader());
        this.mScaleType = parcel.readString();
        this.mDegrees = parcel.readFloat();
        this.mCropX = parcel.readFloat();
        this.mCropY = parcel.readFloat();
        this.transitX = parcel.readFloat();
        this.transitY = parcel.readFloat();
        this.mScale = parcel.readFloat();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeParcelable(this.mImgRect, i);
        parcel.writeParcelable(this.mWidgetRect, i);
        parcel.writeString(this.mScaleType);
        parcel.writeFloat(this.mDegrees);
        parcel.writeFloat(this.mCropX);
        parcel.writeFloat(this.mCropY);
        parcel.writeFloat(this.transitX);
        parcel.writeFloat(this.transitY);
        parcel.writeFloat(this.mScale);
    }
}
