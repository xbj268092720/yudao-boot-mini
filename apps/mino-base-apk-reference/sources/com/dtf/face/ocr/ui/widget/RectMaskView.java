package com.dtf.face.ocr.ui.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.graphics.Xfermode;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.widget.ImageView;
import com.dtf.face.ocr.R;
import java.lang.ref.WeakReference;

/* loaded from: classes.dex */
public class RectMaskView extends ImageView {
    public static final Xfermode a = new PorterDuffXfermode(PorterDuff.Mode.XOR);
    public Bitmap b;
    public Paint c;
    public Paint d;
    public WeakReference<Bitmap> e;
    public float f;
    public float g;
    public float h;
    public float i;
    public boolean j;
    public boolean k;
    public int l;
    public int m;
    public int n;

    public RectMaskView(Context context) {
        super(context);
        this.f = -1.0f;
        this.g = -1.0f;
        this.h = -1.0f;
        this.i = -1.0f;
        this.j = false;
        this.k = false;
        this.l = -1;
        this.m = 5;
        this.n = 35;
        b();
    }

    public RectMaskView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f = -1.0f;
        this.g = -1.0f;
        this.h = -1.0f;
        this.i = -1.0f;
        this.j = false;
        this.k = false;
        this.l = -1;
        this.m = 5;
        this.n = 35;
        a(context, attributeSet);
        b();
    }

    public RectMaskView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f = -1.0f;
        this.g = -1.0f;
        this.h = -1.0f;
        this.i = -1.0f;
        this.j = false;
        this.k = false;
        this.l = -1;
        this.m = 5;
        this.n = 35;
        a(context, attributeSet);
        b();
    }

    public Bitmap a() {
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(getWidth(), getHeight(), Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        Paint paint = new Paint(1);
        paint.setAntiAlias(true);
        paint.setColor(-1);
        float width = getWidth();
        float height = getHeight();
        float f = this.f;
        if (f <= -1.0f) {
            f = 0.0f;
        }
        if (this.j) {
            f = (width / 2.0f) - (this.h / 2.0f);
            if (f < 0.0f) {
                f = 0.0f;
            }
            this.f = f;
        }
        float f2 = (height - width) / 2.0f;
        float f3 = this.g;
        if (f3 > -1.0f) {
            f2 = f3;
        }
        if (this.k) {
            float f4 = (height / 2.0f) - (this.i / 2.0f);
            float f5 = f4 >= 0.0f ? f4 : 0.0f;
            this.g = f5;
            f2 = f5;
        }
        float f6 = this.h;
        float f7 = f6 > -1.0f ? f6 + f : width;
        float f8 = width + f2;
        float f9 = this.i;
        if (f9 > -1.0f) {
            f8 = f2 + f9;
        }
        RectF rectF = new RectF(f, f2, f7, f8);
        float f10 = this.n;
        canvas.drawRoundRect(rectF, f10, f10, paint);
        return bitmapCreateBitmap;
    }

    public final void a(Context context, AttributeSet attributeSet) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.DTFRectMaskView);
        if (typedArrayObtainStyledAttributes != null) {
            this.f = typedArrayObtainStyledAttributes.getDimension(R.styleable.DTFRectMaskView_rectLeft, 0.0f);
            this.g = typedArrayObtainStyledAttributes.getDimension(R.styleable.DTFRectMaskView_rectTop, 0.0f);
            this.h = typedArrayObtainStyledAttributes.getDimension(R.styleable.DTFRectMaskView_rectWidth, 0.0f);
            this.i = typedArrayObtainStyledAttributes.getDimension(R.styleable.DTFRectMaskView_rectHeight, 0.0f);
            this.j = typedArrayObtainStyledAttributes.getBoolean(R.styleable.DTFRectMaskView_rectHCenter, false);
            this.k = typedArrayObtainStyledAttributes.getBoolean(R.styleable.DTFRectMaskView_rectVCenter, false);
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    public final void b() {
        this.c = new Paint(1);
        this.d = new Paint(1);
    }

    public int getRectColor() {
        return this.l;
    }

    public float getRectHeigth() {
        return this.i;
    }

    public float getRectLeft() {
        return this.f;
    }

    public int getRectRoundCx() {
        return this.n;
    }

    public float getRectTop() {
        return this.g;
    }

    public float getRectWidth() {
        return this.h;
    }

    public int getStrokeWidth() {
        return this.m;
    }

    @Override // android.view.View
    public void invalidate() {
        this.e = null;
        Bitmap bitmap = this.b;
        if (bitmap != null) {
            bitmap.recycle();
        }
        super.invalidate();
    }

    @Override // android.widget.ImageView, android.view.View
    public void onDraw(Canvas canvas) {
        Drawable drawable;
        if (isInEditMode()) {
            super.onDraw(canvas);
            return;
        }
        int iSaveLayer = canvas.saveLayer(0.0f, 0.0f, getWidth(), getHeight(), null, 31);
        try {
            WeakReference<Bitmap> weakReference = this.e;
            Bitmap bitmapCreateBitmap = weakReference != null ? weakReference.get() : null;
            float f = 0.0f;
            if ((bitmapCreateBitmap == null || bitmapCreateBitmap.isRecycled()) && (drawable = getDrawable()) != null) {
                try {
                    bitmapCreateBitmap = Bitmap.createBitmap(getWidth(), getHeight(), Bitmap.Config.ARGB_8888);
                    Canvas canvas2 = new Canvas(bitmapCreateBitmap);
                    drawable.setBounds(0, 0, getWidth(), getHeight());
                    drawable.draw(canvas2);
                    Bitmap bitmap = this.b;
                    if (bitmap == null || bitmap.isRecycled()) {
                        this.b = a();
                    }
                    this.c.reset();
                    this.c.setFilterBitmap(false);
                    this.c.setXfermode(a);
                    canvas2.drawBitmap(this.b, 0.0f, 0.0f, this.c);
                    this.e = new WeakReference<>(bitmapCreateBitmap);
                } catch (OutOfMemoryError unused) {
                    System.gc();
                    return;
                }
            }
            if (bitmapCreateBitmap != null) {
                this.c.setXfermode(null);
                canvas.drawBitmap(bitmapCreateBitmap, 0.0f, 0.0f, this.c);
                if (-1 != this.l) {
                    float f2 = this.g;
                    if (f2 < 0.0f) {
                        f2 = 0.0f;
                    }
                    float f3 = this.f;
                    if (f3 >= 0.0f) {
                        f = f3;
                    }
                    RectF rectF = new RectF(f, f2, this.h + f, this.i + f2);
                    this.d.setColor(this.l);
                    this.d.setStrokeWidth(this.m);
                    this.d.setStyle(Paint.Style.STROKE);
                    float f4 = this.n;
                    canvas.drawRoundRect(rectF, f4, f4, this.d);
                }
            }
        } catch (Exception unused2) {
        } finally {
            canvas.restoreToCount(iSaveLayer);
        }
    }

    public void setRectColor(int i) {
        this.l = i;
    }

    public void setRectHeight(int i) {
        this.i = i;
    }

    public void setRectLeft(int i) {
        this.f = i;
    }

    public void setRectRoundCx(int i) {
        this.n = i;
    }

    public void setRectTop(int i) {
        this.g = i;
    }

    public void setRectWidth(int i) {
        this.h = i;
    }

    public void setStrokeWidth(int i) {
        this.m = i;
    }
}
