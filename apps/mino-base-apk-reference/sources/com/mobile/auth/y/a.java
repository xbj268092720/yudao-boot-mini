package com.mobile.auth.y;

import android.app.Dialog;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.view.animation.LinearInterpolator;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.appcompat.app.AppCompatActivity;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.mobile.auth.gatewayauth.AuthUIConfig;
import com.mobile.auth.gatewayauth.ExceptionProcessor;
import com.mobile.auth.gatewayauth.utils.k;
import com.mobile.auth.gatewayauth.utils.l;
import com.nirvana.tools.core.AppUtils;
import java.lang.ref.WeakReference;

/* loaded from: classes2.dex */
public class a extends Dialog {
    private WeakReference<AppCompatActivity> a;
    private Animation b;
    private ImageView c;
    private LinearLayout d;
    private AuthUIConfig e;
    private boolean f;

    public a(WeakReference<AppCompatActivity> weakReference, int i) {
        super(weakReference.get(), i);
        this.f = false;
        this.a = weakReference;
    }

    public a(WeakReference<AppCompatActivity> weakReference, AuthUIConfig authUIConfig, boolean z) {
        this(weakReference, AppUtils.getResID(weakReference.get().getApplicationContext(), "authsdk_loading_dialog", TtmlNode.TAG_STYLE));
        this.e = authUIConfig;
        this.f = z;
    }

    private void a() {
        try {
            setContentView(AppUtils.getResID(getContext(), "authsdk_loading_dialog_layout", TtmlNode.TAG_LAYOUT));
            setCancelable(false);
            this.c = (ImageView) findViewById(AppUtils.getResID(getContext(), "authsdk_iv_loading", TtmlNode.ATTR_ID));
            this.d = (LinearLayout) findViewById(AppUtils.getResID(getContext(), "authsdk_lly_loading", TtmlNode.ATTR_ID));
            Drawable loadingImgDrawable = this.e.getLoadingImgDrawable();
            if (loadingImgDrawable == null) {
                Drawable drawableC = k.c(getContext(), this.e.getLoadingImgPath());
                if (drawableC != null) {
                    this.c.setImageDrawable(drawableC);
                }
                this.b = AnimationUtils.loadAnimation(this.a.get(), AppUtils.getResID(getContext(), "authsdk_anim_loading", "anim"));
                this.b.setInterpolator(new LinearInterpolator());
                this.c.startAnimation(this.b);
            } else {
                this.c.setImageDrawable(loadingImgDrawable);
            }
            Drawable loadingBackgroundDrawable = this.e.getLoadingBackgroundDrawable();
            if (loadingBackgroundDrawable == null && (loadingBackgroundDrawable = k.c(getContext(), this.e.getLoadingBackgroundPath())) == null) {
                return;
            }
            LinearLayout linearLayout = this.d;
            linearLayout.setBackgroundDrawable(loadingBackgroundDrawable);
        } catch (Throwable th) {
            ExceptionProcessor.processException(th);
        }
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        try {
            Animation animation = this.b;
            if (animation != null) {
                animation.cancel();
            }
            super.dismiss();
            this.e = null;
        } catch (Throwable th) {
            ExceptionProcessor.processException(th);
        }
    }

    @Override // android.app.Dialog
    protected void onCreate(Bundle bundle) {
        try {
            super.onCreate(bundle);
            a();
        } catch (Throwable th) {
            ExceptionProcessor.processException(th);
        }
    }

    @Override // android.app.Dialog
    public void show() {
        try {
            if (this.f || this.e.isStatusBarHidden()) {
                l.b(getWindow());
            }
            super.show();
            Animation animation = this.b;
            if (animation != null) {
                animation.start();
                this.c.startAnimation(this.b);
            }
            if (this.f || this.e.isStatusBarHidden()) {
                l.a(getWindow());
                l.c(getWindow());
            }
        } catch (Throwable th) {
            ExceptionProcessor.processException(th);
        }
    }
}
