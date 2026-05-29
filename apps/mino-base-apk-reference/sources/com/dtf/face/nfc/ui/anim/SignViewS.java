package com.dtf.face.nfc.ui.anim;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.util.AttributeSet;
import com.dtf.face.utils.MobileUtil;
import com.dtf.face.utils.ResourceUtil;

/* loaded from: classes.dex */
public class SignViewS extends BaseSignalView {
    private final Path mPath;

    public SignViewS(Context context, AttributeSet attrs) {
        super(context, attrs);
        this.mPaint.setColor(getResources().getColor(ResourceUtil.getResourceID("dtf_color_signal")));
        Path path = new Path();
        this.mPath = path;
        path.addArc(new RectF(MobileUtil.dp2px(getContext(), 15.0f), MobileUtil.dp2px(getContext(), 26.0f) - (this.dividerOffset * 2), this.pxWidth - MobileUtil.dp2px(getContext(), 15.0f), (this.pxHeight + MobileUtil.dp2px(getContext(), 8.0f)) - (this.dividerOffset * 2)), -40.0f, -100.0f);
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        canvas.drawPath(this.mPath, this.mPaint);
    }
}
