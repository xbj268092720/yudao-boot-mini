package io.rong.common;

import android.content.Context;
import android.util.AttributeSet;
import android.webkit.WebView;

/* loaded from: classes2.dex */
public class RongWebView extends WebView {
    private static Context getFixedContext(Context context) {
        if (context == null) {
            return null;
        }
        return context;
    }

    public RongWebView(Context context) {
        super(getFixedContext(context));
    }

    public RongWebView(Context context, AttributeSet attrs) {
        super(getFixedContext(context), attrs);
    }

    public RongWebView(Context context, AttributeSet attrs, int defStyleAttr) {
        super(getFixedContext(context), attrs, defStyleAttr);
    }
}
