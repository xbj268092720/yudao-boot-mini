package com.dtf.face.ocr.ui.widget;

import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.widget.Button;
import com.dtf.face.ToygerConfig;
import com.dtf.face.ocr.OCRCustomConfigUtil;
import com.dtf.face.ocr.R;
import com.dtf.face.ocr.api.IDTOCRContentFragment;
import com.dtf.face.utils.ResourceUtil;
import ocrverify.k;

/* loaded from: classes.dex */
public class OCRBottomBtnView extends k implements IDTOCRContentFragment.IBottomBtnView {
    public View.OnClickListener b;
    public final Button c;
    public int d;
    public int e;
    public int f;
    public int g;

    public class a implements View.OnClickListener {
        public a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            View.OnClickListener onClickListener = OCRBottomBtnView.this.b;
            if (onClickListener != null) {
                onClickListener.onClick(null);
            }
        }
    }

    public OCRBottomBtnView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.d = -1;
        this.e = -1;
        this.f = -1;
        this.g = -1;
        Button button = (Button) findViewById(R.id.ocr_comm_next_button);
        this.c = button;
        if (button != null) {
            button.setOnClickListener(new a());
        }
        this.d = OCRCustomConfigUtil.getDocConfig().getNextBgColor(ToygerConfig.getInstance().getContext(), ResourceUtil.getResourceID("dtf_ocr_theme"));
        this.e = OCRCustomConfigUtil.getDocConfig().getNextTxtColor(ToygerConfig.getInstance().getContext(), R.color.dtf_ocr_white);
        this.f = OCRCustomConfigUtil.getDocConfig().getNextDisableBgColor(ToygerConfig.getInstance().getContext(), R.color.dtf_ocr_gray_line);
        this.g = OCRCustomConfigUtil.getDocConfig().getNextDisableTxtColor(ToygerConfig.getInstance().getContext(), R.color.dtf_ocr_white);
    }

    @Override // ocrverify.k
    public int getLayoutID() {
        return R.layout.dtf_layout_bottom_btn;
    }

    @Override // android.view.View, com.dtf.face.ocr.api.IDTOCRContentFragment.IBottomBtnView
    public void setOnClickListener(View.OnClickListener onClickListener) {
        this.b = onClickListener;
    }

    @Override // com.dtf.face.ocr.api.IDTOCRContentFragment.IBottomBtnView
    public void setTxtAndEnable(String str, boolean z) {
        if (this.c != null) {
            if (!TextUtils.isEmpty(str)) {
                this.c.setText(str);
            }
            Drawable background = this.c.getBackground();
            if (background instanceof ColorDrawable) {
                ((ColorDrawable) background).setColor(z ? this.d : this.f);
            }
            this.c.setEnabled(z);
            this.c.setTextColor(z ? this.e : this.g);
        }
    }
}
