package wishverify;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.util.AttributeSet;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.dtf.face.camera.utils.DisplayUtil;
import com.dtf.wish.R;

/* loaded from: classes3.dex */
public class a0 extends LinearLayout {
    public int a;
    public int b;
    public int c;
    public int d;
    public int e;
    public int f;
    public Paint g;
    public Path h;
    public float i;
    public TextView j;
    public ImageView k;
    public int l;
    public int m;
    public int n;
    public int o;

    public a0(Context context, AttributeSet attributeSet) {
        this(context, null, 0);
    }

    public a0(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        a();
    }

    public a0 a(float f) {
        this.i = f;
        this.g.setStrokeWidth(f);
        return this;
    }

    public a0 a(int i) {
        if (this.c == 0) {
            if (i == 0) {
                setPadding(0, getPaddingTop(), getPaddingRight(), getPaddingBottom());
            } else {
                setPadding(this.n, getPaddingTop(), getPaddingRight(), getPaddingBottom());
            }
        }
        this.k.setVisibility(i);
        return this;
    }

    public final void a() {
        this.l = DisplayUtil.dip2px(getContext(), 15.0f);
        int iDip2px = DisplayUtil.dip2px(getContext(), 5.0f);
        this.m = iDip2px;
        this.n = this.l - iDip2px;
        this.o = DisplayUtil.dip2px(getContext(), 6.0f);
        this.h = new Path();
        Paint paint = new Paint(1);
        this.g = paint;
        paint.setStyle(Paint.Style.STROKE);
        this.g.setStrokeWidth(this.i);
        setWillNotDraw(false);
        ImageView imageView = new ImageView(getContext());
        this.k = imageView;
        imageView.setImageResource(R.mipmap.dtf_wish_circle_done);
        this.k.setScaleType(ImageView.ScaleType.FIT_XY);
        int i = this.l;
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(i, i);
        layoutParams.gravity = 16;
        layoutParams.leftMargin = this.m;
        this.k.setVisibility(8);
        addView(this.k, layoutParams);
        TextView textView = new TextView(getContext());
        this.j = textView;
        textView.setTextSize(0, DisplayUtil.dip2px(getContext(), 12.0f));
        this.j.setTextAlignment(4);
        this.j.setLetterSpacing(0.05f);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams2.gravity = 16;
        int i2 = this.m;
        layoutParams2.leftMargin = i2;
        layoutParams2.rightMargin = i2;
        addView(this.j, layoutParams2);
        int i3 = this.n;
        int i4 = this.o;
        setPadding(i3, i4, i3, i4);
    }

    public void b() {
        int i;
        Path path;
        float f;
        int i2;
        int i3;
        if (this.a <= 0 || this.b <= 0) {
            return;
        }
        this.h.reset();
        int i4 = this.c;
        if (i4 != 1 || (i3 = this.d) <= 0) {
            if (i4 == 2 && (i = this.d) > 0) {
                this.h.lineTo(i, this.b / 2);
            }
            this.h.lineTo(0.0f, this.b - (this.i * 2.0f));
        } else {
            this.h.moveTo(i3, 0.0f);
            this.h.lineTo(0.0f, this.b / 2);
            this.h.lineTo(this.d, this.b - (this.i * 2.0f));
        }
        int i5 = this.e;
        if (i5 != 1 || (i2 = this.f) <= 0) {
            if (i5 != 2 || this.f <= 0) {
                Path path2 = this.h;
                float f2 = this.a;
                float f3 = this.i * 2.0f;
                path2.lineTo(f2 - f3, this.b - f3);
            } else {
                Path path3 = this.h;
                float f4 = this.a;
                float f5 = this.i * 2.0f;
                path3.lineTo(f4 - f5, this.b - f5);
                this.h.lineTo(this.a - this.f, this.b / 2);
            }
            path = this.h;
            f = this.a - (this.i * 2.0f);
        } else {
            this.h.lineTo(this.a - i2, this.b - (this.i * 2.0f));
            this.h.lineTo(this.a - (this.i * 2.0f), this.b / 2);
            path = this.h;
            f = this.a - this.f;
        }
        path.lineTo(f, 0.0f);
        this.h.close();
        invalidate();
    }

    public void b(int i) {
        this.j.setTextColor(i);
        b();
    }

    @Override // android.widget.LinearLayout, android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        canvas.save();
        canvas.translate(this.g.getStrokeWidth(), this.g.getStrokeWidth());
        canvas.drawPath(this.h, this.g);
        canvas.restore();
    }

    @Override // android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        this.a = getWidth();
        this.b = getHeight();
        b();
    }
}
