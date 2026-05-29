package com.dtf.face.ocr.ui.widget;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import android.widget.TextView;
import com.dtf.face.ToygerConfig;
import com.dtf.face.ocr.OCRConst;
import com.dtf.face.ocr.OCRCustomConfigUtil;
import com.dtf.face.ocr.R;
import com.dtf.face.ocr.api.IDTOCRContentFragment;
import com.dtf.face.utils.MultiLangUtils;
import com.dtf.face.utils.ResourceUtil;
import ocrverify.k;

/* loaded from: classes.dex */
public class OCRGuideStageView extends k implements IDTOCRContentFragment.IGuideStageView {
    public final TextView b;
    public final TextView c;
    public final TextView d;
    public final TextView e;
    public final TextView f;
    public final TextView g;
    public final Drawable h;
    public final Drawable i;
    public final Drawable j;
    public final int k;
    public final int l;
    public final int m;
    public final int n;

    public OCRGuideStageView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        a(this.a);
        this.b = (TextView) findViewById(R.id.img_stage_idcard_front);
        this.c = (TextView) findViewById(R.id.img_stage_idcard_back);
        this.d = (TextView) findViewById(R.id.img_stage_liveness);
        this.e = (TextView) findViewById(R.id.txt_stage_idcard_front);
        this.f = (TextView) findViewById(R.id.txt_stage_idcard_back);
        this.g = (TextView) findViewById(R.id.txt_stage_liveness);
        this.h = OCRCustomConfigUtil.getOCRStageSelected();
        this.i = OCRCustomConfigUtil.getOCRStageDefault();
        this.j = OCRCustomConfigUtil.getOCRStageDone();
        this.k = OCRCustomConfigUtil.getDocConfig().getStageSelectedTxtColor(ToygerConfig.getInstance().getContext(), R.color.dtf_ocr_black_text);
        this.l = OCRCustomConfigUtil.getDocConfig().getStageDefaultTxtColor(ToygerConfig.getInstance().getContext(), R.color.dtf_ocr_gray_text);
        this.m = OCRCustomConfigUtil.getDocConfig().getStageLineSelectedColor(ToygerConfig.getInstance().getContext(), ResourceUtil.getResourceID("dtf_ocr_theme"));
        this.n = OCRCustomConfigUtil.getDocConfig().getStageLineDefaultColor(ToygerConfig.getInstance().getContext(), R.color.dtf_ocr_gray_line);
    }

    public void a(View view) {
        if (view == null) {
            return;
        }
        TextView textView = (TextView) view.findViewById(R.id.txt_stage_idcard_front);
        if (textView != null) {
            textView.setText(MultiLangUtils.getDocLanguageValue(getContext(), R.string.dtf_ocr_bottom_tips_front_simple, "stageFrontTips"));
        }
        TextView textView2 = (TextView) view.findViewById(R.id.txt_stage_idcard_back);
        if (textView2 != null) {
            textView2.setText(MultiLangUtils.getDocLanguageValue(getContext(), R.string.dtf_ocr_bottom_tips_back_simple, "stageBackTips"));
        }
        TextView textView3 = (TextView) view.findViewById(R.id.txt_stage_liveness);
        if (textView3 != null) {
            textView3.setText(MultiLangUtils.getDocLanguageValue(getContext(), R.string.dtf_face_name, "stageLivenessTips"));
        }
    }

    @Override // ocrverify.k
    public int getLayoutID() {
        return R.layout.dtf_ocr_section_layout_stage;
    }

    @Override // com.dtf.face.ocr.api.IDTOCRContentFragment.IGuideStageView
    public void setStage(OCRConst.OCRStage oCRStage) {
        int i;
        Drawable drawable;
        int i2;
        int i3;
        int resourceID;
        int i4;
        int i5;
        int i6;
        int i7;
        Drawable drawable2;
        Drawable drawable3;
        View viewFindViewById = findViewById(R.id.ocr_stage_line_left);
        View viewFindViewById2 = findViewById(R.id.ocr_stage_line_right);
        if (OCRConst.OCRStage.DTFOCRVerifyFront == oCRStage) {
            i = this.n;
            int resourceID2 = ResourceUtil.getResourceID("comm_stage_icon");
            drawable = this.h;
            i3 = this.k;
            i6 = R.mipmap.dtf_comm_stage_gray_icon;
            i7 = this.l;
            drawable2 = this.i;
            drawable3 = drawable2;
            resourceID = resourceID2;
            i5 = i7;
            i2 = i;
            i4 = i6;
        } else if (OCRConst.OCRStage.DTFOCRVerifyBack == oCRStage) {
            i = this.m;
            i2 = this.n;
            resourceID = ResourceUtil.getResourceID("comm_stage_finish_icon");
            int i8 = this.k;
            Drawable drawable4 = this.j;
            this.b.setText("");
            int resourceID3 = ResourceUtil.getResourceID("comm_stage_icon");
            int i9 = this.k;
            drawable2 = this.h;
            i6 = R.mipmap.dtf_comm_stage_gray_icon;
            i7 = this.l;
            drawable3 = this.i;
            i4 = resourceID3;
            drawable = drawable4;
            i5 = i9;
            i3 = i8;
        } else if (OCRConst.OCRStage.DTFOCRVerifyTransition == oCRStage) {
            i = this.m;
            this.b.setText("");
            int resourceID4 = ResourceUtil.getResourceID("comm_stage_finish_icon");
            int i10 = this.k;
            Drawable drawable5 = this.j;
            this.c.setText("");
            int resourceID5 = ResourceUtil.getResourceID("comm_stage_finish_icon");
            int i11 = this.k;
            drawable2 = this.j;
            int resourceID6 = ResourceUtil.getResourceID("comm_stage_icon");
            int i12 = this.k;
            drawable3 = this.h;
            i7 = i12;
            i6 = resourceID6;
            drawable = drawable5;
            i5 = i11;
            i3 = i10;
            i4 = resourceID5;
            resourceID = resourceID4;
            i2 = i;
        } else {
            i = 0;
            drawable = null;
            i2 = 0;
            i3 = 0;
            resourceID = 0;
            i4 = 0;
            i5 = 0;
            i6 = 0;
            i7 = 0;
            drawable2 = null;
            drawable3 = null;
        }
        if (viewFindViewById != null) {
            viewFindViewById.setBackgroundColor(i);
        }
        if (viewFindViewById2 != null) {
            viewFindViewById2.setBackgroundColor(i2);
        }
        TextView textView = this.b;
        if (textView != null) {
            if (drawable != null) {
                textView.setBackground(drawable);
            } else {
                textView.setBackgroundResource(resourceID);
            }
        }
        TextView textView2 = this.c;
        if (textView2 != null) {
            if (drawable2 != null) {
                textView2.setBackground(drawable2);
            } else {
                textView2.setBackgroundResource(i4);
            }
        }
        TextView textView3 = this.d;
        if (textView3 != null) {
            if (drawable3 != null) {
                textView3.setBackground(drawable3);
            } else {
                textView3.setBackgroundResource(i6);
            }
        }
        TextView textView4 = this.e;
        if (textView4 != null) {
            textView4.setTextColor(i3);
        }
        TextView textView5 = this.f;
        if (textView5 != null) {
            textView5.setTextColor(i5);
        }
        TextView textView6 = this.g;
        if (textView6 != null) {
            textView6.setTextColor(i7);
        }
    }
}
