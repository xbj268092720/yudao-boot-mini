package com.dtf.face.nfc.ui.widget.wheelpiker;

import android.content.Context;
import android.graphics.Typeface;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.widget.LinearLayout;
import com.dtf.face.nfc.R;
import com.dtf.face.nfc.ui.widget.wheelpiker.WheelPicker;
import java.util.Calendar;
import java.util.List;

/* loaded from: classes.dex */
public class WheelDatePicker extends LinearLayout implements WheelPicker.OnItemSelectedListener, IWheelPicker, IWheelYearPicker, IWheelMonthPicker, IWheelDayPicker {
    private int mDay;
    private int mDayEnd;
    private int mMonth;
    private int mMonthEnd;
    private final WheelDayPicker mPickerDay;
    private final WheelMonthPicker mPickerMonth;
    private final WheelYearPicker mPickerYear;
    private int mYear;
    private int mYearEnd;
    protected boolean needCheckEndDate;

    @Override // com.dtf.face.nfc.ui.widget.wheelpiker.IWheelPicker
    @Deprecated
    public void setData(List data) {
    }

    @Override // com.dtf.face.nfc.ui.widget.wheelpiker.IWheelPicker
    @Deprecated
    public void setMaximumWidthText(String text) {
    }

    @Override // com.dtf.face.nfc.ui.widget.wheelpiker.IWheelPicker
    @Deprecated
    public void setOnItemSelectedListener(WheelPicker.OnItemSelectedListener listener) {
    }

    @Override // com.dtf.face.nfc.ui.widget.wheelpiker.IWheelPicker
    @Deprecated
    public void setSameWidth(boolean hasSameSize) {
    }

    @Override // com.dtf.face.nfc.ui.widget.wheelpiker.IWheelPicker
    @Deprecated
    public void setSelectedItemPosition(int position) {
    }

    public void setNeedCheckEndDate(boolean needCheckEndDate) {
        this.needCheckEndDate = needCheckEndDate;
        setEndDataChecker();
    }

    public WheelDatePicker(Context context) {
        this(context, null);
    }

    public WheelDatePicker(Context context, AttributeSet attrs) {
        super(context, attrs);
        this.needCheckEndDate = true;
        LayoutInflater.from(context).inflate(R.layout.dtf_view_wheel_date_picker, this);
        WheelYearPicker wheelYearPicker = (WheelYearPicker) findViewById(R.id.wheel_date_picker_year);
        this.mPickerYear = wheelYearPicker;
        WheelMonthPicker wheelMonthPicker = (WheelMonthPicker) findViewById(R.id.wheel_date_picker_month);
        this.mPickerMonth = wheelMonthPicker;
        WheelDayPicker wheelDayPicker = (WheelDayPicker) findViewById(R.id.wheel_date_picker_day);
        this.mPickerDay = wheelDayPicker;
        wheelYearPicker.setOnItemSelectedListener(this);
        wheelMonthPicker.setOnItemSelectedListener(this);
        wheelDayPicker.setOnItemSelectedListener(this);
        setMaximumWidthTextYear();
        wheelMonthPicker.setMaximumWidthText("00");
        wheelDayPicker.setMaximumWidthText("00");
        this.mYear = wheelYearPicker.getCurrentYear();
        this.mMonth = wheelMonthPicker.getCurrentMonth();
        this.mDay = wheelDayPicker.getCurrentDay();
    }

    public void setEndDataChecker() {
        if (this.needCheckEndDate) {
            this.mYearEnd = Calendar.getInstance().get(1);
            this.mMonthEnd = Calendar.getInstance().get(2) + 1;
            this.mDayEnd = Calendar.getInstance().get(5);
            this.mPickerYear.setYearEnd(this.mYearEnd);
            setOnSelectedChangeListener();
        }
    }

    public void setOnSelectedChangeListener() {
        this.mPickerYear.setOnItemSelectedListener(new WheelPicker.OnItemSelectedListener() { // from class: com.dtf.face.nfc.ui.widget.wheelpiker.WheelDatePicker.1
            @Override // com.dtf.face.nfc.ui.widget.wheelpiker.WheelPicker.OnItemSelectedListener
            public void onItemSelected(WheelPicker picker, Object data, int position) {
                if (Integer.parseInt(data.toString()) >= WheelDatePicker.this.mYearEnd) {
                    if (WheelDatePicker.this.mPickerMonth.getCurrentMonth() > WheelDatePicker.this.mMonthEnd) {
                        if (WheelDatePicker.this.mPickerDay.getCurrentDay() > WheelDatePicker.this.mDayEnd) {
                            WheelDatePicker.this.mPickerMonth.setSelectedMonth(WheelDatePicker.this.mMonthEnd - 1);
                            return;
                        } else {
                            WheelDatePicker.this.mPickerMonth.setSelectedMonth(WheelDatePicker.this.mMonthEnd);
                            return;
                        }
                    }
                    if (WheelDatePicker.this.mPickerMonth.getCurrentMonth() != WheelDatePicker.this.mMonthEnd || WheelDatePicker.this.mPickerDay.getCurrentDay() <= WheelDatePicker.this.mDayEnd) {
                        return;
                    }
                    WheelDatePicker.this.mPickerDay.setSelectedDay(WheelDatePicker.this.mDayEnd);
                    return;
                }
                if (WheelDatePicker.this.mPickerMonth.getCurrentMonth() == 2) {
                    WheelDatePicker.this.setSelectedMonth(2);
                }
            }
        });
        this.mPickerMonth.setOnItemSelectedListener(new WheelPicker.OnItemSelectedListener() { // from class: com.dtf.face.nfc.ui.widget.wheelpiker.WheelDatePicker.2
            @Override // com.dtf.face.nfc.ui.widget.wheelpiker.WheelPicker.OnItemSelectedListener
            public void onItemSelected(WheelPicker picker, Object data, int position) {
                if (WheelDatePicker.this.mPickerYear.getCurrentYear() >= WheelDatePicker.this.mYearEnd) {
                    if (WheelDatePicker.this.mPickerMonth.getCurrentMonth() > WheelDatePicker.this.mMonthEnd) {
                        WheelDatePicker.this.mPickerYear.setSelectedYear(WheelDatePicker.this.mYearEnd - 1);
                        WheelDatePicker.this.mPickerMonth.setSelectedMonth(Integer.parseInt(data.toString()));
                    } else if (WheelDatePicker.this.mPickerMonth.getCurrentMonth() == WheelDatePicker.this.mMonthEnd && WheelDatePicker.this.mPickerDay.getCurrentDay() > WheelDatePicker.this.mDayEnd) {
                        WheelDatePicker.this.mPickerDay.setSelectedDay(WheelDatePicker.this.mDayEnd);
                    }
                }
                WheelDatePicker.this.setSelectedMonth(Integer.parseInt(data.toString()));
            }
        });
        this.mPickerDay.setOnItemSelectedListener(new WheelPicker.OnItemSelectedListener() { // from class: com.dtf.face.nfc.ui.widget.wheelpiker.WheelDatePicker.3
            @Override // com.dtf.face.nfc.ui.widget.wheelpiker.WheelPicker.OnItemSelectedListener
            public void onItemSelected(WheelPicker picker, Object data, int position) {
                if (WheelDatePicker.this.mPickerYear.getCurrentYear() >= WheelDatePicker.this.mYearEnd) {
                    if (Integer.parseInt(data.toString()) > WheelDatePicker.this.mDayEnd) {
                        if (WheelDatePicker.this.mPickerMonth.getCurrentMonth() + 1 >= WheelDatePicker.this.mMonthEnd) {
                            WheelDatePicker.this.mPickerMonth.setSelectedMonth(WheelDatePicker.this.mMonthEnd - 1);
                        }
                    } else {
                        if (Integer.parseInt(data.toString()) != WheelDatePicker.this.mDayEnd || WheelDatePicker.this.mPickerMonth.getCurrentMonth() < WheelDatePicker.this.mMonthEnd) {
                            return;
                        }
                        WheelDatePicker.this.mPickerMonth.setSelectedMonth(WheelDatePicker.this.mMonthEnd);
                    }
                }
            }
        });
    }

    private void setMaximumWidthTextYear() {
        String strValueOf = String.valueOf(this.mPickerYear.getData().get(r0.size() - 1));
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < strValueOf.length(); i++) {
            sb.append("0");
        }
        this.mPickerYear.setMaximumWidthText(sb.toString());
    }

    @Override // com.dtf.face.nfc.ui.widget.wheelpiker.WheelPicker.OnItemSelectedListener
    public void onItemSelected(WheelPicker picker, Object data, int position) {
        if (picker.getId() == R.id.wheel_date_picker_year) {
            int iIntValue = ((Integer) data).intValue();
            this.mYear = iIntValue;
            this.mPickerDay.setYear(iIntValue, this.mPickerMonth.getCurrentMonth());
        } else if (picker.getId() == R.id.wheel_date_picker_month) {
            int iIntValue2 = ((Integer) data).intValue();
            this.mMonth = iIntValue2;
            this.mPickerDay.setMonth(iIntValue2, this.mYear);
        }
        this.mDay = this.mPickerDay.getCurrentDay();
    }

    @Override // com.dtf.face.nfc.ui.widget.wheelpiker.IWheelPicker
    public int getVisibleItemCount() {
        if (this.mPickerYear.getVisibleItemCount() == this.mPickerMonth.getVisibleItemCount() && this.mPickerMonth.getVisibleItemCount() == this.mPickerDay.getVisibleItemCount()) {
            return this.mPickerYear.getVisibleItemCount();
        }
        throw new ArithmeticException("Can not get visible item count correctly fromWheelDatePicker!");
    }

    @Override // com.dtf.face.nfc.ui.widget.wheelpiker.IWheelPicker
    public void setVisibleItemCount(int count) {
        this.mPickerYear.setVisibleItemCount(count);
        this.mPickerMonth.setVisibleItemCount(count);
        this.mPickerDay.setVisibleItemCount(count);
    }

    @Override // com.dtf.face.nfc.ui.widget.wheelpiker.IWheelPicker
    public boolean isCyclic() {
        return this.mPickerYear.isCyclic() && this.mPickerMonth.isCyclic() && this.mPickerDay.isCyclic();
    }

    @Override // com.dtf.face.nfc.ui.widget.wheelpiker.IWheelPicker
    public void setCyclic(boolean isCyclic) {
        this.mPickerYear.setCyclic(isCyclic);
        this.mPickerMonth.setCyclic(isCyclic);
        this.mPickerDay.setCyclic(isCyclic);
    }

    @Override // com.dtf.face.nfc.ui.widget.wheelpiker.IWheelPicker
    @Deprecated
    public int getCurrentItemPosition() {
        throw new UnsupportedOperationException("You can not get position of current item fromWheelDatePicker");
    }

    @Override // com.dtf.face.nfc.ui.widget.wheelpiker.IWheelPicker
    @Deprecated
    public List getData() {
        throw new UnsupportedOperationException("You can not get data source from WheelDatePicker");
    }

    @Override // com.dtf.face.nfc.ui.widget.wheelpiker.IWheelPicker
    public int getSelectedItemTextColor() {
        if (this.mPickerYear.getSelectedItemTextColor() == this.mPickerMonth.getSelectedItemTextColor() && this.mPickerMonth.getSelectedItemTextColor() == this.mPickerDay.getSelectedItemTextColor()) {
            return this.mPickerYear.getSelectedItemTextColor();
        }
        throw new RuntimeException("Can not get color of selected item text correctly fromWheelDatePicker!");
    }

    @Override // com.dtf.face.nfc.ui.widget.wheelpiker.IWheelPicker
    public void setSelectedItemTextColor(int color) {
        this.mPickerYear.setSelectedItemTextColor(color);
        this.mPickerMonth.setSelectedItemTextColor(color);
        this.mPickerDay.setSelectedItemTextColor(color);
    }

    @Override // com.dtf.face.nfc.ui.widget.wheelpiker.IWheelPicker
    public int getItemTextColor() {
        if (this.mPickerYear.getItemTextColor() == this.mPickerMonth.getItemTextColor() && this.mPickerMonth.getItemTextColor() == this.mPickerDay.getItemTextColor()) {
            return this.mPickerYear.getItemTextColor();
        }
        throw new RuntimeException("Can not get color of item text correctly fromWheelDatePicker!");
    }

    @Override // com.dtf.face.nfc.ui.widget.wheelpiker.IWheelPicker
    public void setItemTextColor(int color) {
        this.mPickerYear.setItemTextColor(color);
        this.mPickerMonth.setItemTextColor(color);
        this.mPickerDay.setItemTextColor(color);
    }

    @Override // com.dtf.face.nfc.ui.widget.wheelpiker.IWheelPicker
    public int getItemTextSize() {
        if (this.mPickerYear.getItemTextSize() == this.mPickerMonth.getItemTextSize() && this.mPickerMonth.getItemTextSize() == this.mPickerDay.getItemTextSize()) {
            return this.mPickerYear.getItemTextSize();
        }
        throw new RuntimeException("Can not get size of item text correctly fromWheelDatePicker!");
    }

    @Override // com.dtf.face.nfc.ui.widget.wheelpiker.IWheelPicker
    public void setItemTextSize(int size) {
        this.mPickerYear.setItemTextSize(size);
        this.mPickerMonth.setItemTextSize(size);
        this.mPickerDay.setItemTextSize(size);
    }

    @Override // com.dtf.face.nfc.ui.widget.wheelpiker.IWheelPicker
    public int getItemSpace() {
        if (this.mPickerYear.getItemSpace() == this.mPickerMonth.getItemSpace() && this.mPickerMonth.getItemSpace() == this.mPickerDay.getItemSpace()) {
            return this.mPickerYear.getItemSpace();
        }
        throw new RuntimeException("Can not get item space correctly from WheelDatePicker!");
    }

    @Override // com.dtf.face.nfc.ui.widget.wheelpiker.IWheelPicker
    public void setItemSpace(int space) {
        this.mPickerYear.setItemSpace(space);
        this.mPickerMonth.setItemSpace(space);
        this.mPickerDay.setItemSpace(space);
    }

    @Override // com.dtf.face.nfc.ui.widget.wheelpiker.IWheelPicker
    public void setIndicator(boolean hasIndicator) {
        this.mPickerYear.setIndicator(hasIndicator);
        this.mPickerMonth.setIndicator(hasIndicator);
        this.mPickerDay.setIndicator(hasIndicator);
    }

    @Override // com.dtf.face.nfc.ui.widget.wheelpiker.IWheelPicker
    public boolean hasIndicator() {
        return this.mPickerYear.hasIndicator() && this.mPickerMonth.hasIndicator() && this.mPickerDay.hasIndicator();
    }

    @Override // com.dtf.face.nfc.ui.widget.wheelpiker.IWheelPicker
    public int getIndicatorSize() {
        if (this.mPickerYear.getIndicatorSize() == this.mPickerMonth.getIndicatorSize() && this.mPickerMonth.getIndicatorSize() == this.mPickerDay.getIndicatorSize()) {
            return this.mPickerYear.getIndicatorSize();
        }
        throw new RuntimeException("Can not get indicator size correctly from WheelDatePicker!");
    }

    @Override // com.dtf.face.nfc.ui.widget.wheelpiker.IWheelPicker
    public void setIndicatorSize(int size) {
        this.mPickerYear.setIndicatorSize(size);
        this.mPickerMonth.setIndicatorSize(size);
        this.mPickerDay.setIndicatorSize(size);
    }

    @Override // com.dtf.face.nfc.ui.widget.wheelpiker.IWheelPicker
    public void setIndicatorColor(int color) {
        this.mPickerYear.setIndicatorColor(color);
        this.mPickerMonth.setIndicatorColor(color);
        this.mPickerDay.setIndicatorColor(color);
    }

    @Override // com.dtf.face.nfc.ui.widget.wheelpiker.IWheelPicker
    public boolean isCurved() {
        return this.mPickerYear.isCurved() && this.mPickerMonth.isCurved() && this.mPickerDay.isCurved();
    }

    @Override // com.dtf.face.nfc.ui.widget.wheelpiker.IWheelPicker
    public void setCurved(boolean isCurved) {
        this.mPickerYear.setCurved(isCurved);
        this.mPickerMonth.setCurved(isCurved);
        this.mPickerDay.setCurved(isCurved);
    }

    @Override // com.dtf.face.nfc.ui.widget.wheelpiker.IWheelPicker
    @Deprecated
    public void setItemAlign(int align) {
        throw new UnsupportedOperationException("You don't need to set item align forWheelDatePicker");
    }

    @Override // com.dtf.face.nfc.ui.widget.wheelpiker.IWheelPicker
    public Typeface getTypeface() {
        if (this.mPickerYear.getTypeface().equals(this.mPickerMonth.getTypeface()) && this.mPickerMonth.getTypeface().equals(this.mPickerDay.getTypeface())) {
            return this.mPickerYear.getTypeface();
        }
        throw new RuntimeException("Can not get typeface correctly from WheelDatePicker!");
    }

    @Override // com.dtf.face.nfc.ui.widget.wheelpiker.IWheelPicker
    public void setTypeface(Typeface tf) {
        this.mPickerYear.setTypeface(tf);
        this.mPickerMonth.setTypeface(tf);
        this.mPickerDay.setTypeface(tf);
    }

    @Override // com.dtf.face.nfc.ui.widget.wheelpiker.IWheelYearPicker
    public void setYearFrame(int start, int end) {
        this.mPickerYear.setYearFrame(start, end);
    }

    @Override // com.dtf.face.nfc.ui.widget.wheelpiker.IWheelYearPicker
    public int getYearStart() {
        return this.mPickerYear.getYearStart();
    }

    @Override // com.dtf.face.nfc.ui.widget.wheelpiker.IWheelYearPicker
    public void setYearStart(int start) {
        this.mPickerYear.setYearStart(start);
    }

    @Override // com.dtf.face.nfc.ui.widget.wheelpiker.IWheelYearPicker
    public int getYearEnd() {
        return this.mPickerYear.getYearEnd();
    }

    @Override // com.dtf.face.nfc.ui.widget.wheelpiker.IWheelYearPicker
    public void setYearEnd(int end) {
        this.mPickerYear.setYearEnd(end);
    }

    @Override // com.dtf.face.nfc.ui.widget.wheelpiker.IWheelYearPicker
    public int getSelectedYear() {
        return this.mPickerYear.getSelectedYear();
    }

    @Override // com.dtf.face.nfc.ui.widget.wheelpiker.IWheelYearPicker
    public void setSelectedYear(int year) {
        this.mYear = year;
        this.mPickerYear.setSelectedYear(year);
        this.mPickerDay.setYear(year, this.mPickerMonth.getCurrentMonth());
    }

    @Override // com.dtf.face.nfc.ui.widget.wheelpiker.IWheelYearPicker
    public int getCurrentYear() {
        return this.mPickerYear.getCurrentYear();
    }

    @Override // com.dtf.face.nfc.ui.widget.wheelpiker.IWheelMonthPicker
    public int getSelectedMonth() {
        return this.mPickerMonth.getSelectedMonth();
    }

    @Override // com.dtf.face.nfc.ui.widget.wheelpiker.IWheelMonthPicker
    public void setSelectedMonth(int month) {
        this.mMonth = month;
        this.mPickerMonth.setSelectedMonth(month);
        this.mPickerDay.setMonth(month, this.mPickerYear.getCurrentYear());
    }

    @Override // com.dtf.face.nfc.ui.widget.wheelpiker.IWheelMonthPicker
    public int getCurrentMonth() {
        return this.mPickerMonth.getCurrentMonth();
    }

    @Override // com.dtf.face.nfc.ui.widget.wheelpiker.IWheelDayPicker
    public int getSelectedDay() {
        return this.mPickerDay.getSelectedDay();
    }

    @Override // com.dtf.face.nfc.ui.widget.wheelpiker.IWheelDayPicker
    public void setSelectedDay(int day) {
        this.mDay = day;
        this.mPickerDay.setSelectedDay(day);
    }

    @Override // com.dtf.face.nfc.ui.widget.wheelpiker.IWheelDayPicker
    public int getCurrentDay() {
        return this.mPickerDay.getCurrentDay();
    }

    @Override // com.dtf.face.nfc.ui.widget.wheelpiker.IWheelDayPicker
    public void setYearAndMonth(int year, int month) {
        this.mYear = year;
        this.mMonth = month;
        this.mPickerYear.setSelectedYear(year);
        this.mPickerMonth.setSelectedMonth(month);
        this.mPickerDay.setYearAndMonth(year, month);
    }

    @Override // com.dtf.face.nfc.ui.widget.wheelpiker.IWheelDayPicker
    public void setYear(int year, int mMonth) {
        this.mYear = year;
        this.mPickerYear.setSelectedYear(year);
        this.mPickerDay.setYear(year, this.mPickerMonth.getCurrentMonth());
    }

    @Override // com.dtf.face.nfc.ui.widget.wheelpiker.IWheelDayPicker
    public void setMonth(int month, int year) {
        this.mMonth = month;
        this.mPickerMonth.setSelectedMonth(month);
        this.mPickerDay.setMonth(month, year);
    }
}
