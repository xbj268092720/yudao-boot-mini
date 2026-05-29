package com.dtf.face.ui.widget;

import android.content.Context;
import android.graphics.Bitmap;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.dtf.face.ToygerConfig;
import com.dtf.face.baseverify.R;
import com.dtf.face.camera.utils.DisplayUtil;
import com.dtf.face.log.RecordService;
import com.dtf.face.utils.CustomConfigUtil;
import com.dtf.face.utils.MultiLangUtils;

/* loaded from: classes.dex */
public class FaceNoticeView extends LinearLayout {
    public FaceNoticeView(Context context) {
        this(context, null);
    }

    public void initView() {
        boolean zEquals = ToygerConfig.getInstance().getSuitableType().equals("1");
        Bitmap customFaceNoticeBitmap = CustomConfigUtil.getCustomFaceNoticeBitmap();
        String faceLanguageValue = MultiLangUtils.getFaceLanguageValue(getContext(), "verifyNotice", -1);
        TextView textView = (TextView) findViewById(R.id.txt_notice);
        if (textView != null) {
            if (!TextUtils.isEmpty(faceLanguageValue)) {
                textView.setText(faceLanguageValue);
                if (zEquals) {
                    textView.setTextSize(1, 19.0f);
                }
            }
            textView.setTextColor(CustomConfigUtil.faceConfig.getNoticeTxtColor(getContext(), R.color.dtf_face_notice_txt_color));
        }
        ImageView imageView = (ImageView) findViewById(R.id.iv_notice_icon);
        if (imageView != null) {
            if (customFaceNoticeBitmap != null) {
                imageView.setImageBitmap(customFaceNoticeBitmap);
                if (zEquals) {
                    ViewGroup.LayoutParams layoutParams = imageView.getLayoutParams();
                    int iDip2px = DisplayUtil.dip2px(ToygerConfig.getInstance().getContext(), 32.0f);
                    layoutParams.width = iDip2px;
                    layoutParams.height = iDip2px;
                    imageView.setLayoutParams(layoutParams);
                }
            } else {
                imageView.setVisibility(8);
            }
        }
        LinearLayout linearLayout = (LinearLayout) findViewById(R.id.ll_notice);
        if (linearLayout != null) {
            linearLayout.setBackgroundColor(CustomConfigUtil.faceConfig.getNoticeBgColor(getContext(), R.color.dtf_face_notice_bg_color));
            try {
                LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-2, -2);
                int i = (int) (DisplayUtil.getScreenMetrics(ToygerConfig.getInstance().getContext()).x * 0.1d);
                layoutParams2.leftMargin = i;
                layoutParams2.rightMargin = i;
                layoutParams2.gravity = 1;
                linearLayout.setLayoutParams(layoutParams2);
            } catch (Throwable th) {
                RecordService.getInstance().recordEvent(4, RecordService.getStackTraceString(th), new String[0]);
            }
        }
    }

    public FaceNoticeView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public FaceNoticeView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        LayoutInflater.from(context).inflate(R.layout.layout_notice, this);
        initView();
    }
}
