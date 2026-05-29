package com.dtf.face.ui.widget;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.graphics.SweepGradient;
import android.util.AttributeSet;

/* loaded from: classes.dex */
public class NearFarHoleView extends CircleHoleView {
    public RectF holeRectF;
    public float ratio;
    private int startAngle;
    private float strokeCenterX;
    private float strokeCenterY;
    private int[] strokeColorSweep;
    private SweepGradient strokeGradient;
    private Paint strokePaint;
    private int strokeWidth;

    public NearFarHoleView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.ratio = 1.0f;
        this.strokeWidth = 0;
        this.startAngle = 1;
        this.strokeColorSweep = new int[2];
        this.strokeCenterX = 0.0f;
        this.strokeCenterY = 0.0f;
        initStokePaint();
    }

    private void initStokePaint() {
        Paint paint = new Paint();
        this.strokePaint = paint;
        paint.setAntiAlias(true);
        this.strokePaint.setDither(true);
        this.strokePaint.setFilterBitmap(true);
        this.strokePaint.setStyle(Paint.Style.STROKE);
        this.strokePaint.setStrokeCap(Paint.Cap.ROUND);
        this.strokePaint.setStrokeWidth(this.strokeWidth);
        this.strokePaint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_ATOP));
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0046 A[PHI: r5
  0x0046: PHI (r5v2 float) = (r5v1 float), (r5v12 float) binds: [B:7:0x0039, B:9:0x0043] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // com.dtf.face.ui.widget.CircleHoleView
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Bitmap createMask1() {
        float f;
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(getWidth(), getHeight(), Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        Paint paint = new Paint(1);
        paint.setAntiAlias(true);
        paint.setColor(-1);
        float width = getWidth();
        float height = getHeight();
        float f2 = this.leftAttr;
        if (f2 <= -1.0f) {
            f2 = 0.0f;
        }
        if (this.holeHCenter) {
            f2 = (width / 2.0f) - (this.widthAttr / 2.0f);
            f = f2 >= 0.0f ? f2 : 0.0f;
        }
        float f3 = this.strokeWidth / 2;
        if (f < f3) {
            f = f3;
        }
        float f4 = (height / 2.0f) - (this.heightAttr / 2.0f);
        if (f4 < f3) {
            f4 = f3;
        }
        float f5 = this.widthAttr;
        float f6 = f5 > -1.0f ? f + f5 : width;
        float f7 = this.ratio * f5;
        this.heightAttr = f7;
        float height2 = width + f4;
        if (f7 > -1.0f) {
            height2 = f4 + f7;
        }
        if (f3 + height2 > getHeight()) {
            height2 = getHeight() - (this.strokeWidth / 2);
        }
        RectF rectF = new RectF(f, f4, f6, height2);
        this.holeRectF = rectF;
        canvas.drawOval(rectF, paint);
        return bitmapCreateBitmap;
    }

    @Override // com.dtf.face.ui.widget.CircleHoleView
    public void drawStroke(Canvas canvas) {
        RectF rectF = this.holeRectF;
        if (rectF == null) {
            return;
        }
        float f = rectF.left;
        float f2 = this.strokeWidth / 2;
        float f3 = f - f2;
        float f4 = rectF.top;
        float f5 = f4 - f2;
        float f6 = rectF.right;
        float f7 = f6 + f2;
        float f8 = rectF.bottom;
        float f9 = f2 + f8;
        float f10 = (f + f6) / 2.0f;
        if (this.strokeCenterX != f10 || this.strokeCenterY != (f4 + f8) / 2.0f) {
            this.strokeCenterX = f10;
            this.strokeCenterY = (f4 + f8) / 2.0f;
            this.strokeGradient = new SweepGradient(this.strokeCenterX, this.strokeCenterY, this.strokeColorSweep, (float[]) null);
        }
        if (this.strokeGradient == null) {
            return;
        }
        Matrix matrix = new Matrix();
        matrix.setRotate(this.startAngle % 360, this.strokeCenterX, this.strokeCenterY);
        this.strokeGradient.setLocalMatrix(matrix);
        this.strokePaint.setShader(this.strokeGradient);
        canvas.drawArc(new RectF(f3, f5, f7, f9), (this.startAngle + 2) % 360, 360.0f, false, this.strokePaint);
        this.startAngle++;
        postInvalidateDelayed(0L);
    }

    public float getHeightAttr() {
        return this.heightAttr;
    }

    public float getWidthAttr() {
        return this.widthAttr;
    }

    public void setRatio(float f) {
        this.ratio = f;
    }

    public void setStokeStyle(int i, int i2, int i3) {
        this.strokeWidth = i;
        int[] iArr = this.strokeColorSweep;
        iArr[0] = i3;
        iArr[1] = i2;
        this.strokePaint.setColor(i2);
        this.strokePaint.setStrokeWidth(i);
    }

    @Override // com.dtf.face.ui.widget.CircleHoleView
    public CircleHoleView setWidthAttr(float f) {
        this.widthAttr = f - this.strokeWidth;
        return this;
    }
}
