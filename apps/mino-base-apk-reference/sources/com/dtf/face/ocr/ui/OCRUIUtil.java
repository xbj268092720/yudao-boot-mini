package com.dtf.face.ocr.ui;

import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.ImageView;

/* loaded from: classes.dex */
public class OCRUIUtil {
    public static void setViewDrawable(View view, Drawable drawable, int i) {
        boolean viewDrawable = setViewDrawable(view, drawable);
        if (view == null || viewDrawable || !(view instanceof ImageView)) {
            return;
        }
        ((ImageView) view).setImageResource(i);
    }

    public static boolean setViewDrawable(View view, Drawable drawable) {
        if (view == null || drawable == null) {
            return false;
        }
        if (!(view instanceof ImageView)) {
            return true;
        }
        ((ImageView) view).setImageDrawable(drawable);
        return true;
    }
}
