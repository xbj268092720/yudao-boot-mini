package com.dtf.face.nfc.ui.widget;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.text.style.ImageSpan;
import com.dtf.face.log.RecordService;

/* loaded from: classes.dex */
public class DtfCenteredImageSpan extends ImageSpan {
    private final Drawable drawable;

    public DtfCenteredImageSpan(Drawable drawable) {
        super(drawable, 1);
        this.drawable = drawable;
    }

    @Override // android.text.style.DynamicDrawableSpan, android.text.style.ReplacementSpan
    public void draw(Canvas canvas, CharSequence text, int start, int end, float x, int top, int y, int bottom, Paint paint) {
        if (canvas != null) {
            try {
                canvas.save();
                Paint.FontMetricsInt fontMetricsInt = paint.getFontMetricsInt();
                canvas.translate(x, y + (((fontMetricsInt.descent - fontMetricsInt.ascent) - this.drawable.getBounds().height()) / 2) + fontMetricsInt.ascent);
                this.drawable.draw(canvas);
                canvas.restore();
            } catch (Throwable th) {
                RecordService.getInstance().recordException(th);
            }
        }
    }
}
