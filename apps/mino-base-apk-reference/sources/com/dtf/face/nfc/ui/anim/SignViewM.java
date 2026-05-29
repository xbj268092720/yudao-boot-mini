package com.dtf.face.nfc.ui.anim;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.util.AttributeSet;
import com.dtf.face.utils.MobileUtil;
import com.dtf.face.utils.ResourceUtil;

/* loaded from: classes.dex */
public class SignViewM extends BaseSignalView {
    private final Path mPath;

    public SignViewM(Context context, AttributeSet attrs) {
        super(context, attrs);
        this.mPaint.setColor(getResources().getColor(ResourceUtil.getResourceID("dtf_color_signal")));
        RectF rectF = new RectF(MobileUtil.dp2px(getContext(), 4.0f), MobileUtil.dp2px(getContext(), 15.0f) - this.dividerOffset, this.pxWidth - MobileUtil.dp2px(getContext(), 4.0f), (this.pxHeight + MobileUtil.dp2px(getContext(), 15.0f)) - this.dividerOffset);
        Path path = new Path();
        this.mPath = path;
        path.addArc(rectF, -40.0f, -100.0f);
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        canvas.drawPath(this.mPath, this.mPaint);
    }
}
