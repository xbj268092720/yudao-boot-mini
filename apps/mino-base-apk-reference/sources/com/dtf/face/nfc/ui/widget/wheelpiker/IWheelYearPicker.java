package com.dtf.face.nfc.ui.widget.wheelpiker;

/* loaded from: classes.dex */
public interface IWheelYearPicker {
    int getCurrentYear();

    int getSelectedYear();

    int getYearEnd();

    int getYearStart();

    void setSelectedYear(int year);

    void setYearEnd(int end);

    void setYearFrame(int start, int end);

    void setYearStart(int start);
}
