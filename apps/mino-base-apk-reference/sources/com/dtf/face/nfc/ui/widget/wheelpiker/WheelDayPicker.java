package com.dtf.face.nfc.ui.widget.wheelpiker;

import android.content.Context;
import android.util.AttributeSet;
import com.alipay.blueshield.TrustedErrorCode;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* loaded from: classes.dex */
public class WheelDayPicker extends WheelPicker implements IWheelDayPicker {
    private static final Map<Integer, List<Integer>> DAYS = new HashMap();
    private final Calendar mCalendar;
    public int mEndDay;
    private int mMonth;
    private int mSelectedDay;
    private int mYear;

    public int getDaysOfMonth(int month, int year) {
        if (month != 1) {
            return month != 2 ? (month == 3 || month == 5 || month == 10 || month == 12 || month == 7 || month == 8) ? 31 : 30 : (year % 4 != 0 || year % TrustedErrorCode.SIGN_ERROR_CODE_BASE == 0) ? 28 : 29;
        }
        return 31;
    }

    public WheelDayPicker(Context context) {
        this(context, null);
    }

    public WheelDayPicker(Context context, AttributeSet attrs) {
        super(context, attrs);
        Calendar calendar = Calendar.getInstance();
        this.mCalendar = calendar;
        this.mEndDay = calendar.getActualMaximum(5);
        this.mYear = calendar.get(1);
        int i = calendar.get(2);
        this.mMonth = i;
        updateDays(this.mYear, i);
        this.mSelectedDay = calendar.get(5);
        updateSelectedDay();
    }

    private void updateDays(int year, int month) {
        this.mCalendar.set(1, this.mYear);
        this.mCalendar.set(2, this.mMonth);
        if (month == -1) {
            month = this.mMonth;
        }
        int daysOfMonth = getDaysOfMonth(month, year);
        this.mEndDay = daysOfMonth;
        List<Integer> arrayList = DAYS.get(Integer.valueOf(daysOfMonth));
        if (arrayList == null) {
            arrayList = new ArrayList<>();
            for (int i = 1; i <= daysOfMonth; i++) {
                arrayList.add(Integer.valueOf(i));
            }
            DAYS.put(Integer.valueOf(daysOfMonth), arrayList);
        }
        super.setData(arrayList);
    }

    private void updateSelectedDay() {
        setSelectedItemPosition(this.mSelectedDay - 1);
    }

    @Override // com.dtf.face.nfc.ui.widget.wheelpiker.WheelPicker, com.dtf.face.nfc.ui.widget.wheelpiker.IWheelPicker
    public void setData(List data) {
        throw new UnsupportedOperationException("You can not invoke setData in WheelDayPicker");
    }

    @Override // com.dtf.face.nfc.ui.widget.wheelpiker.IWheelDayPicker
    public int getSelectedDay() {
        return this.mSelectedDay;
    }

    @Override // com.dtf.face.nfc.ui.widget.wheelpiker.IWheelDayPicker
    public void setSelectedDay(int day) {
        this.mSelectedDay = day;
        updateSelectedDay();
    }

    @Override // com.dtf.face.nfc.ui.widget.wheelpiker.IWheelDayPicker
    public int getCurrentDay() {
        return Integer.parseInt(String.valueOf(getData().get(getCurrentItemPosition())));
    }

    @Override // com.dtf.face.nfc.ui.widget.wheelpiker.IWheelDayPicker
    public void setYearAndMonth(int year, int month) {
        this.mYear = year;
        this.mMonth = month - 1;
        updateDays(year, month);
    }

    @Override // com.dtf.face.nfc.ui.widget.wheelpiker.IWheelDayPicker
    public void setYear(int year, int month) {
        this.mYear = year;
        updateDays(year, month);
    }

    @Override // com.dtf.face.nfc.ui.widget.wheelpiker.IWheelDayPicker
    public void setMonth(int month, int year) {
        this.mMonth = month - 1;
        updateDays(year, month);
    }
}
