package com.dtf.face.nfc.ui.widget.wheelpiker;

/* loaded from: classes.dex */
public interface IWheelDayPicker {
    int getCurrentDay();

    int getSelectedDay();

    void setMonth(int month, int years);

    void setSelectedDay(int day);

    void setYear(int year, int month);

    void setYearAndMonth(int year, int month);
}
