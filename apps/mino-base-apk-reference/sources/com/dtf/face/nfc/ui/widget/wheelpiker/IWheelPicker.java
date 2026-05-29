package com.dtf.face.nfc.ui.widget.wheelpiker;

import android.graphics.Typeface;
import com.dtf.face.nfc.ui.widget.wheelpiker.WheelPicker;
import java.util.List;

/* loaded from: classes.dex */
public interface IWheelPicker {
    int getCurrentItemPosition();

    List getData();

    int getIndicatorSize();

    int getItemSpace();

    int getItemTextColor();

    int getItemTextSize();

    int getSelectedItemTextColor();

    Typeface getTypeface();

    int getVisibleItemCount();

    boolean hasIndicator();

    boolean isCurved();

    boolean isCyclic();

    void setCurved(boolean isCurved);

    void setCyclic(boolean isCyclic);

    void setData(List data);

    void setIndicator(boolean hasIndicator);

    void setIndicatorColor(int color);

    void setIndicatorSize(int size);

    void setItemAlign(int align);

    void setItemSpace(int space);

    void setItemTextColor(int color);

    void setItemTextSize(int size);

    void setMaximumWidthText(String text);

    void setOnItemSelectedListener(WheelPicker.OnItemSelectedListener listener);

    void setSameWidth(boolean hasSameSize);

    void setSelectedItemPosition(int position);

    void setSelectedItemTextColor(int color);

    void setTypeface(Typeface tf);

    void setVisibleItemCount(int count);
}
