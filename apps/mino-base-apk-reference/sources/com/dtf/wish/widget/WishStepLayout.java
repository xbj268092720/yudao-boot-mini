package com.dtf.wish.widget;

import android.content.Context;
import android.graphics.Color;
import android.os.Looper;
import android.util.AttributeSet;
import android.widget.LinearLayout;
import com.dtf.face.camera.utils.DisplayUtil;
import java.util.ArrayList;
import java.util.List;
import wishverify.a0;

/* loaded from: classes.dex */
public class WishStepLayout extends LinearLayout {
    public List<a0> a;
    public int b;
    public int c;
    public int d;
    public int e;
    public int f;

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            WishStepLayout.this.a();
        }
    }

    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            WishStepLayout.this.a();
        }
    }

    public WishStepLayout(Context context) {
        super(context);
        this.a = new ArrayList();
    }

    public WishStepLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.a = new ArrayList();
    }

    public WishStepLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.a = new ArrayList();
    }

    public void a() {
        if (Looper.getMainLooper() != Looper.myLooper()) {
            post(new b());
        }
        if (this.b < this.a.size()) {
            a0 a0VarA = this.a.get(this.b).a(0);
            a0VarA.g.setColor(this.f);
            a0VarA.b(this.e);
        }
        int i = this.b + 1;
        this.b = i;
        if (i < this.a.size()) {
            a0 a0VarA2 = this.a.get(this.b).a(8);
            a0VarA2.g.setColor(this.d);
            a0VarA2.b(this.c);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x0136 A[PHI: r5
  0x0136: PHI (r5v10 wishverify.a0) = (r5v8 wishverify.a0), (r5v9 wishverify.a0), (r5v13 wishverify.a0) binds: [B:33:0x0134, B:26:0x00eb, B:17:0x00af] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0139 A[PHI: r5
  0x0139: PHI (r5v12 wishverify.a0) = (r5v8 wishverify.a0), (r5v9 wishverify.a0), (r5v13 wishverify.a0) binds: [B:33:0x0134, B:26:0x00eb, B:17:0x00af] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void setStepTitles(List<String> list) {
        a0 a0VarA;
        int i;
        if (Looper.getMainLooper() != Looper.myLooper()) {
            post(new a());
        }
        if (list.size() <= 1) {
            setVisibility(8);
            return;
        }
        int i2 = 0;
        setVisibility(0);
        this.b = 0;
        removeAllViews();
        this.a.clear();
        int size = list.size();
        int iDip2px = DisplayUtil.dip2px(getContext(), 10.0f);
        int iDip2px2 = DisplayUtil.dip2px(getContext(), 1.0f);
        int color = Color.parseColor("#FA6400");
        this.c = color;
        this.d = color;
        this.e = Color.parseColor("#5A000000");
        this.f = Color.parseColor("#0A000000");
        while (i2 < size) {
            a0 a0Var = new a0(getContext(), null);
            addView(a0Var, new LinearLayout.LayoutParams(-2, -2));
            this.a.add(a0Var);
            if (i2 == 0) {
                a0Var.e = 1;
                a0Var.f = iDip2px;
                a0Var.setPadding(a0Var.getPaddingLeft(), a0Var.getPaddingTop(), iDip2px, a0Var.getPaddingBottom());
                a0VarA = a0Var.a(iDip2px2);
                a0VarA.j.setText(list.get(i2));
                a0VarA.g.setColor(this.b == i2 ? this.d : this.f);
                i = this.b == i2 ? this.c : this.e;
            } else if (i2 == size - 1) {
                a0Var.c = 2;
                a0Var.d = iDip2px;
                a0Var.setPadding(iDip2px, a0Var.getPaddingTop(), a0Var.getPaddingRight(), a0Var.getPaddingBottom());
                a0VarA = a0Var.a(iDip2px2);
                a0VarA.j.setText(list.get(i2));
                a0VarA.g.setColor(this.b == i2 ? this.d : this.f);
                if (this.b == i2) {
                }
            } else {
                a0Var.c = 2;
                a0Var.d = iDip2px;
                a0Var.setPadding(iDip2px, a0Var.getPaddingTop(), a0Var.getPaddingRight(), a0Var.getPaddingBottom());
                a0Var.e = 1;
                a0Var.f = iDip2px;
                a0Var.setPadding(a0Var.getPaddingLeft(), a0Var.getPaddingTop(), iDip2px, a0Var.getPaddingBottom());
                a0VarA = a0Var.a(iDip2px2);
                a0VarA.j.setText(list.get(i2));
                a0VarA.g.setColor(this.b == i2 ? this.d : this.f);
                if (this.b == i2) {
                }
            }
            a0VarA.b(i);
            i2++;
        }
    }
}
