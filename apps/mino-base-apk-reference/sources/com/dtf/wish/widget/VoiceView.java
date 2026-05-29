package com.dtf.wish.widget;

import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Handler;
import android.util.AttributeSet;
import android.view.Gravity;
import android.view.View;
import com.alipay.blueshield.TrustedErrorCode;
import com.dtf.wish.R;
import java.util.LinkedList;
import wishverify.b0;
import wishverify.c0;

/* loaded from: classes.dex */
public class VoiceView extends View {
    public LinkedList<Integer> a;
    public LinkedList<Integer> b;
    public LinkedList<Integer> c;
    public LinkedList<Integer> d;
    public float e;
    public float f;
    public long g;
    public int h;
    public Paint i;
    public Paint j;
    public Path k;
    public ValueAnimator l;
    public float m;
    public Handler n;
    public Runnable o;
    public boolean p;
    public c0 q;
    public b0 r;
    public int s;

    public VoiceView(Context context) {
        this(context, null);
    }

    public VoiceView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public VoiceView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.a = new LinkedList<>();
        this.b = new LinkedList<>();
        this.c = new LinkedList<>();
        this.d = new LinkedList<>();
        this.e = 10.0f;
        this.f = 10.0f;
        this.g = 300L;
        this.h = -16776961;
        this.i = new Paint(1);
        this.j = new Paint(1);
        this.k = new Path();
        this.l = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.m = 1.0f;
        this.n = new Handler();
        this.o = null;
        this.p = false;
        c0 c0Var = c0.LEFT_RIGHT;
        this.q = c0Var;
        b0 b0Var = b0.BAR_CHART;
        this.r = b0Var;
        this.s = 83;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.DtfVoiceView, 0, 0);
        this.f = typedArrayObtainStyledAttributes.getDimension(R.styleable.DtfVoiceView_lineWidth, 20.0f);
        this.e = typedArrayObtainStyledAttributes.getDimension(R.styleable.DtfVoiceView_lineSpace, 10.0f);
        this.g = typedArrayObtainStyledAttributes.getInt(R.styleable.DtfVoiceView_duration, TrustedErrorCode.CRYPTO_ERROR_CODE_BASE);
        this.s = typedArrayObtainStyledAttributes.getInt(R.styleable.DtfVoiceView_android_gravity, 83);
        this.h = typedArrayObtainStyledAttributes.getInt(R.styleable.DtfVoiceView_lineColor, -16776961);
        int i2 = typedArrayObtainStyledAttributes.getInt(R.styleable.DtfVoiceView_voiceMode, 0);
        if (i2 == 0) {
            this.q = c0.UP_DOWN;
        } else if (i2 == 1) {
            this.q = c0Var;
        }
        int i3 = typedArrayObtainStyledAttributes.getInt(R.styleable.DtfVoiceView_lineType, 0);
        if (i3 == 0) {
            this.r = b0Var;
        } else if (i3 == 1) {
            this.r = b0.LINE_GRAPH;
        }
        typedArrayObtainStyledAttributes.recycle();
        this.i.setAntiAlias(true);
        this.i.setStrokeCap(Paint.Cap.ROUND);
        this.j.setAntiAlias(true);
        this.j.setStyle(Paint.Style.STROKE);
    }

    public void a(int i) {
        if (i < 0 || i > 100) {
            return;
        }
        this.a.add(Integer.valueOf(i));
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x0104  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0117  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0132  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0142  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x015a A[SYNTHETIC] */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onDraw(Canvas canvas) {
        float f;
        float measuredWidth;
        float f2;
        float f3;
        int i;
        float measuredHeight;
        super.onDraw(canvas);
        super.onDraw(canvas);
        this.d.clear();
        this.d.addAll(this.b);
        this.d.addAll(this.a);
        this.d.addAll(this.c);
        this.k.reset();
        this.j.setStrokeWidth(this.f);
        this.j.setColor(this.h);
        this.i.setStrokeWidth(this.f);
        this.i.setColor(this.h);
        int i2 = 0;
        while (i2 < this.d.size()) {
            double dIntValue = (this.d.get(i2).intValue() / 100.0d) * getMeasuredHeight() * ((i2 < this.b.size() || i2 >= this.d.size() - this.c.size()) ? 1.0f : this.m);
            int absoluteGravity = Gravity.getAbsoluteGravity(this.s, getLayoutDirection()) & 7;
            float measuredHeight2 = 0.0f;
            if (absoluteGravity != 1) {
                if (absoluteGravity == 3) {
                    float f4 = this.e;
                    float f5 = this.f;
                    f3 = (i2 * (f4 + f5)) + (f5 / 2.0f);
                } else if (absoluteGravity != 5) {
                    f3 = 0.0f;
                } else {
                    float size = this.d.size() * (this.e + this.f);
                    if (size < getMeasuredWidth()) {
                        float f6 = this.e;
                        float f7 = this.f;
                        f = (i2 * (f6 + f7)) + (f7 / 2.0f);
                        measuredWidth = getMeasuredWidth() - size;
                        f2 = f + measuredWidth;
                    }
                    float f8 = this.e;
                    float f9 = this.f;
                    f2 = (i2 * (f8 + f9)) + (f9 / 2.0f);
                }
                f2 = f3;
                i = this.s & 112;
                if (i != 16) {
                    double d = dIntValue / 2.0d;
                    measuredHeight2 = (float) ((getMeasuredHeight() / 2) - d);
                    measuredHeight = (float) ((getMeasuredHeight() / 2) + d);
                } else if (i != 48) {
                    measuredHeight2 = (float) (getMeasuredHeight() - dIntValue);
                    measuredHeight = getMeasuredHeight();
                } else {
                    measuredHeight = (float) dIntValue;
                }
                if (this.r == b0.BAR_CHART) {
                    canvas.drawLine(f3, measuredHeight2, f2, measuredHeight, this.i);
                }
                if (this.r != b0.LINE_GRAPH) {
                    Path path = this.k;
                    if (i2 == 0) {
                        path.moveTo(f3, measuredHeight2);
                    } else {
                        path.lineTo(f3, measuredHeight2);
                    }
                    this.k.lineTo(f2 + (this.f / 2.0f) + (this.e / 2.0f), measuredHeight);
                }
                i2++;
            } else {
                float size2 = this.d.size() * (this.e + this.f);
                if (size2 < getMeasuredWidth()) {
                    float f10 = this.e;
                    float f11 = this.f;
                    f = (i2 * (f10 + f11)) + (f11 / 2.0f);
                    measuredWidth = (getMeasuredWidth() - size2) / 2.0f;
                    f2 = f + measuredWidth;
                }
                float f82 = this.e;
                float f92 = this.f;
                f2 = (i2 * (f82 + f92)) + (f92 / 2.0f);
            }
            f3 = f2;
            i = this.s & 112;
            if (i != 16) {
            }
            if (this.r == b0.BAR_CHART) {
            }
            if (this.r != b0.LINE_GRAPH) {
            }
            i2++;
        }
        if (this.r == b0.LINE_GRAPH) {
            canvas.drawPath(this.k, this.j);
        }
    }
}
