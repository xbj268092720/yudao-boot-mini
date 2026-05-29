package com.dtf.face.nfc.ui.anim;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.util.AttributeSet;
import com.dtf.face.ToygerConfig;
import com.dtf.face.nfc.ui.NFCCustomConfigUtil;
import com.dtf.face.utils.MobileUtil;
import com.dtf.face.utils.ResourceUtil;

/* loaded from: classes.dex */
public class SignViewL extends BaseSignalView {
    private final Path mPath;

    public SignViewL(Context context, AttributeSet attrs) {
        super(context, attrs);
        this.mPaint.setColor(NFCCustomConfigUtil.getNFCConfig().getAnimSignLightColor(ToygerConfig.getInstance().getContext(), ResourceUtil.getResourceID("dtf_color_signal")));
        Path path = new Path();
        this.mPath = path;
        path.addArc(new RectF(MobileUtil.dp2px(getContext(), -3.0f), MobileUtil.dp2px(getContext(), 5.0f), this.pxWidth + MobileUtil.dp2px(getContext(), 3.0f), this.pxHeight + MobileUtil.dp2px(getContext(), 5.0f)), -35.0f, -110.0f);
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        canvas.drawPath(this.mPath, this.mPaint);
    }
}
