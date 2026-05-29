package com.dtf.face.nfc.ui.anim;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.util.AttributeSet;
import com.dtf.face.ToygerConfig;
import com.dtf.face.nfc.R;
import com.dtf.face.nfc.ui.NFCCustomConfigUtil;
import com.dtf.face.utils.MobileUtil;
import com.dtf.face.utils.ResourceUtil;

/* loaded from: classes.dex */
public class SignViewGray extends BaseSignalView {
    private final Path mPath1;
    private final Path mPath2;
    private final Path mPath3;

    public SignViewGray(Context context, AttributeSet attrs) {
        super(context, attrs);
        context.obtainStyledAttributes(attrs, R.styleable.DtfSignalView);
        this.mPaint.setColor(NFCCustomConfigUtil.getNFCConfig().getAnimSignDarkColor(ToygerConfig.getInstance().getContext(), ResourceUtil.getResourceID("dtf_color_signal_gray")));
        RectF rectF = new RectF(MobileUtil.dp2px(getContext(), -3.0f), MobileUtil.dp2px(getContext(), 5.0f), this.pxWidth + MobileUtil.dp2px(getContext(), 3.0f), this.pxHeight + MobileUtil.dp2px(getContext(), 5.0f));
        RectF rectF2 = new RectF(MobileUtil.dp2px(getContext(), 4.0f), MobileUtil.dp2px(getContext(), 15.0f) - this.dividerOffset, this.pxWidth - MobileUtil.dp2px(getContext(), 4.0f), (this.pxHeight + MobileUtil.dp2px(getContext(), 15.0f)) - this.dividerOffset);
        RectF rectF3 = new RectF(MobileUtil.dp2px(getContext(), 15.0f), MobileUtil.dp2px(getContext(), 26.0f) - (this.dividerOffset * 2), this.pxWidth - MobileUtil.dp2px(getContext(), 15.0f), (this.pxHeight + MobileUtil.dp2px(getContext(), 8.0f)) - (this.dividerOffset * 2));
        Path path = new Path();
        this.mPath1 = path;
        path.addArc(rectF, -35.0f, -110.0f);
        Path path2 = new Path();
        this.mPath2 = path2;
        path2.addArc(rectF2, -40.0f, -100.0f);
        Path path3 = new Path();
        this.mPath3 = path3;
        path3.addArc(rectF3, -40.0f, -100.0f);
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        canvas.drawPath(this.mPath1, this.mPaint);
        canvas.drawPath(this.mPath2, this.mPaint);
        canvas.drawPath(this.mPath3, this.mPaint);
    }
}
