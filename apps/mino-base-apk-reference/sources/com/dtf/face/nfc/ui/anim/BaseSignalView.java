package com.dtf.face.nfc.ui.anim;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.view.View;
import com.dtf.face.nfc.R;
import com.dtf.face.utils.MobileUtil;

/* loaded from: classes.dex */
public class BaseSignalView extends View {
    int dividerOffset;
    Paint mPaint;
    int pxHeight;
    int pxWidth;

    public BaseSignalView(Context context, AttributeSet attrs) {
        super(context, attrs);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attrs, R.styleable.DtfSignalView);
        this.pxWidth = typedArrayObtainStyledAttributes.getLayoutDimension(R.styleable.DtfSignalView_android_layout_width, 0);
        this.pxHeight = typedArrayObtainStyledAttributes.getLayoutDimension(R.styleable.DtfSignalView_android_layout_height, 0);
        int i = typedArrayObtainStyledAttributes.getInt(R.styleable.DtfSignalView_dtf_sign_view_strock_width, 0);
        this.dividerOffset = typedArrayObtainStyledAttributes.getInt(R.styleable.DtfSignalView_dtf_sign_view_offset, 0);
        int iDp2px = MobileUtil.dp2px(getContext(), i);
        Paint paint = new Paint(1);
        this.mPaint = paint;
        paint.setStyle(Paint.Style.STROKE);
        this.mPaint.setStrokeWidth(iDp2px);
    }
}
