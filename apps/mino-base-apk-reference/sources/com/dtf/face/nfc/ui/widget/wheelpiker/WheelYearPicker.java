package com.dtf.face.nfc.ui.widget.wheelpiker;

import android.content.Context;
import android.util.AttributeSet;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;

/* loaded from: classes.dex */
public class WheelYearPicker extends WheelPicker implements IWheelYearPicker {
    private int mSelectedYear;
    private int mYearEnd;
    private int mYearStart;

    public WheelYearPicker(Context context) {
        this(context, null);
    }

    public WheelYearPicker(Context context, AttributeSet attrs) {
        super(context, attrs);
        this.mYearStart = 1900;
        this.mYearEnd = 2100;
        updateYears();
        this.mSelectedYear = Calendar.getInstance().get(1);
        updateSelectedYear();
    }

    private void updateYears() {
        ArrayList arrayList = new ArrayList();
        for (int i = this.mYearStart; i <= this.mYearEnd; i++) {
            arrayList.add(Integer.valueOf(i));
        }
        super.setData(arrayList);
    }

    private void updateSelectedYear() {
        setSelectedItemPosition(this.mSelectedYear - this.mYearStart);
    }

    @Override // com.dtf.face.nfc.ui.widget.wheelpiker.WheelPicker, com.dtf.face.nfc.ui.widget.wheelpiker.IWheelPicker
    public void setData(List data) {
        throw new UnsupportedOperationException("You can not invoke setData in WheelYearPicker");
    }

    @Override // com.dtf.face.nfc.ui.widget.wheelpiker.IWheelYearPicker
    public void setYearFrame(int start, int end) {
        this.mYearStart = start;
        this.mYearEnd = end;
        this.mSelectedYear = getCurrentYear();
        updateYears();
        updateSelectedYear();
    }

    @Override // com.dtf.face.nfc.ui.widget.wheelpiker.IWheelYearPicker
    public int getYearStart() {
        return this.mYearStart;
    }

    @Override // com.dtf.face.nfc.ui.widget.wheelpiker.IWheelYearPicker
    public void setYearStart(int start) {
        this.mYearStart = start;
        this.mSelectedYear = getCurrentYear();
        updateYears();
        updateSelectedYear();
    }

    @Override // com.dtf.face.nfc.ui.widget.wheelpiker.IWheelYearPicker
    public int getYearEnd() {
        return this.mYearEnd;
    }

    @Override // com.dtf.face.nfc.ui.widget.wheelpiker.IWheelYearPicker
    public void setYearEnd(int end) {
        this.mYearEnd = end;
        updateYears();
    }

    @Override // com.dtf.face.nfc.ui.widget.wheelpiker.IWheelYearPicker
    public int getSelectedYear() {
        return this.mSelectedYear;
    }

    @Override // com.dtf.face.nfc.ui.widget.wheelpiker.IWheelYearPicker
    public void setSelectedYear(int year) {
        this.mSelectedYear = year;
        updateSelectedYear();
    }

    @Override // com.dtf.face.nfc.ui.widget.wheelpiker.IWheelYearPicker
    public int getCurrentYear() {
        return Integer.parseInt(String.valueOf(getData().get(getCurrentItemPosition())));
    }
}
