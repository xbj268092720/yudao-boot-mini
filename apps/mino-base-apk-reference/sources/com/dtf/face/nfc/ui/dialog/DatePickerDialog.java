package com.dtf.face.nfc.ui.dialog;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.dtf.face.ToygerConfig;
import com.dtf.face.nfc.R;
import com.dtf.face.nfc.ui.NFCCustomConfigUtil;
import com.dtf.face.nfc.ui.widget.wheelpiker.WheelDatePicker;
import com.dtf.face.utils.MultiLangUtils;
import com.dtf.face.utils.ResourceUtil;
import com.dtf.face.utils.StringUtil;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Locale;

/* loaded from: classes.dex */
public class DatePickerDialog extends BaseBottomDialog {
    public WheelDatePicker datePicker;
    private String defaultDate;
    private final boolean mIsBirthDay;
    private final StringBuilder selecteddateStr;

    public DatePickerDialog(Context context, boolean isBirthDayPicker) {
        super(context, R.layout.dtf_dialog_date_picker);
        this.selecteddateStr = new StringBuilder();
        this.defaultDate = "";
        this.mContext = context;
        this.mIsBirthDay = isBirthDayPicker;
    }

    @Override // com.dtf.face.nfc.ui.dialog.BaseBottomDialog, android.app.Dialog
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        initDatePicker(this.mIsBirthDay);
        applyCustomUI();
        View viewFindViewById = findViewById(R.id.fl_sure);
        if (viewFindViewById != null) {
            viewFindViewById.setOnClickListener(new View.OnClickListener() { // from class: com.dtf.face.nfc.ui.dialog.DatePickerDialog.1
                @Override // android.view.View.OnClickListener
                public void onClick(View v) {
                    DatePickerDialog.this.createDataString();
                    DatePickerDialog.this.dismiss();
                }
            });
        }
        View viewFindViewById2 = findViewById(R.id.fl_cancel);
        if (viewFindViewById2 != null) {
            viewFindViewById2.setOnClickListener(new View.OnClickListener() { // from class: com.dtf.face.nfc.ui.dialog.DatePickerDialog.2
                @Override // android.view.View.OnClickListener
                public void onClick(View v) {
                    DatePickerDialog.this.selecteddateStr.setLength(0);
                    DatePickerDialog.this.dismiss();
                }
            });
        }
    }

    public void initDatePicker(boolean needCheckEndDate) {
        this.datePicker = getDatePicker();
        Calendar calendar = Calendar.getInstance();
        WheelDatePicker wheelDatePicker = this.datePicker;
        if (wheelDatePicker != null) {
            wheelDatePicker.setNeedCheckEndDate(needCheckEndDate);
            if (StringUtil.isNullorEmpty(this.defaultDate)) {
                this.datePicker.setSelectedYear(calendar.get(1));
                this.datePicker.setSelectedMonth((calendar.get(2) + 1) % 12);
                this.datePicker.setSelectedDay(calendar.get(5));
                return;
            }
            String[] strArrSplit = this.defaultDate.split("-");
            if (strArrSplit == null || strArrSplit.length <= 2) {
                return;
            }
            this.datePicker.setSelectedYear(Integer.parseInt(strArrSplit[0]));
            this.datePicker.setSelectedMonth(Integer.parseInt(strArrSplit[1]));
            this.datePicker.setSelectedDay(Integer.parseInt(strArrSplit[2]));
        }
    }

    private void applyCustomUI() {
        LinearLayout linearLayout = (LinearLayout) findViewById(R.id.ll_picker_container);
        if (linearLayout != null) {
            Drawable background = linearLayout.getBackground();
            if (background instanceof GradientDrawable) {
                ((GradientDrawable) background).setColor(NFCCustomConfigUtil.getNFCConfig().getDatePickerBgColor(ToygerConfig.getInstance().getContext(), R.color.dtf_nfc_color_white));
            }
        }
        TextView textView = (TextView) findViewById(R.id.txt_sure);
        if (textView != null) {
            textView.setText(MultiLangUtils.getNFCLanguageValue(ToygerConfig.getInstance().getContext(), "datePickerConfirm", R.string.dtf_nfc_sure));
            textView.setTextColor(NFCCustomConfigUtil.getNFCConfig().getDatePickerConfirmColor(ToygerConfig.getInstance().getContext(), ResourceUtil.getResourceID("dtf_color_nfc_main_color")));
        }
        TextView textView2 = (TextView) findViewById(R.id.txt_cancel);
        if (textView2 != null) {
            textView2.setText(MultiLangUtils.getNFCLanguageValue(ToygerConfig.getInstance().getContext(), "datePickerCancel", R.string.dtf_nfc_cancel));
            textView2.setTextColor(NFCCustomConfigUtil.getNFCConfig().getDatePickerCancelColor(ToygerConfig.getInstance().getContext(), R.color.dtf_nfc_000000));
        }
        View viewFindViewById = findViewById(R.id.view_divider);
        if (viewFindViewById != null) {
            viewFindViewById.setBackgroundColor(NFCCustomConfigUtil.getNFCConfig().getDatePickerDividerColor(ToygerConfig.getInstance().getContext(), R.color.dtf_nfc_e5));
        }
        this.datePicker.setIndicatorColor(NFCCustomConfigUtil.getNFCConfig().getDatePickerLineColor(ToygerConfig.getInstance().getContext(), R.color.dtf_nfc_date_picker_indicator_color));
        this.datePicker.setItemTextColor(NFCCustomConfigUtil.getNFCConfig().getDatePickerDefaultColor(ToygerConfig.getInstance().getContext(), R.color.dtf_nfc_date_picker_text_color));
        this.datePicker.setSelectedItemTextColor(NFCCustomConfigUtil.getNFCConfig().getDatePickerSelectedColor(ToygerConfig.getInstance().getContext(), R.color.dtf_nfc_333333));
    }

    public void setDetaultDate(String defaultDate) {
        this.defaultDate = defaultDate;
    }

    public WheelDatePicker getDatePicker() {
        if (this.datePicker == null) {
            this.datePicker = (WheelDatePicker) findViewById(R.id.date_picker);
        }
        return this.datePicker;
    }

    public boolean createDataString() {
        if (this.mIsBirthDay) {
            try {
                if (new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault()).parse(this.datePicker.getCurrentYear() + "-" + this.datePicker.getCurrentMonth() + "-" + this.datePicker.getCurrentDay()).compareTo(new Date(System.currentTimeMillis())) > 0) {
                    this.selecteddateStr.setLength(0);
                    return false;
                }
            } catch (ParseException unused) {
            }
        }
        String str = format2(getDatePicker().getCurrentMonth());
        this.selecteddateStr.setLength(0);
        this.selecteddateStr.append(this.datePicker.getCurrentYear()).append("-").append(str).append("-").append(format2(getDatePicker().getCurrentDay()));
        return true;
    }

    public String getSelectedDateString() {
        initDatePicker(this.mIsBirthDay);
        return this.selecteddateStr.toString();
    }

    public String format2(int num) {
        if (num < 10) {
            return "0" + num;
        }
        return Integer.toString(num);
    }
}
