package com.mobile.auth.gatewayauth.activity;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.view.WindowManager;
import android.webkit.WebChromeClient;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.ImageButton;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.alipay.alipaysecuritysdk.common.config.Constant;
import com.mobile.auth.gatewayauth.AuthUIConfig;
import com.mobile.auth.gatewayauth.ExceptionProcessor;
import com.mobile.auth.gatewayauth.d;
import com.mobile.auth.gatewayauth.utils.k;
import com.mobile.auth.gatewayauth.utils.l;
import com.mobile.auth.o.a;
import com.nirvana.tools.core.AppUtils;

/* loaded from: classes2.dex */
public class AuthWebVeiwActivity extends AppCompatActivity {
    private String mName;
    private ProgressBar mProgressBar;
    private ImageButton mReturnBtn;
    private RelativeLayout mTitleRL;
    private TextView mTitleTV;
    private AuthUIConfig mUIConfig;
    private String mUrl;
    private WebView mWebView;

    static /* synthetic */ ProgressBar access$000(AuthWebVeiwActivity authWebVeiwActivity) {
        try {
            return authWebVeiwActivity.mProgressBar;
        } catch (Throwable th) {
            ExceptionProcessor.processException(th);
            return null;
        }
    }

    static /* synthetic */ TextView access$100(AuthWebVeiwActivity authWebVeiwActivity) {
        try {
            return authWebVeiwActivity.mTitleTV;
        } catch (Throwable th) {
            ExceptionProcessor.processException(th);
            return null;
        }
    }

    static /* synthetic */ String access$200(AuthWebVeiwActivity authWebVeiwActivity) {
        try {
            return authWebVeiwActivity.mName;
        } catch (Throwable th) {
            ExceptionProcessor.processException(th);
            return null;
        }
    }

    static /* synthetic */ AuthUIConfig access$300(AuthWebVeiwActivity authWebVeiwActivity) {
        try {
            return authWebVeiwActivity.mUIConfig;
        } catch (Throwable th) {
            ExceptionProcessor.processException(th);
            return null;
        }
    }

    private int getStatusBarHeight(Context context) {
        try {
            return context.getResources().getDimensionPixelSize(context.getResources().getIdentifier("status_bar_height", "dimen", Constant.SDK_OS));
        } catch (Throwable th) {
            ExceptionProcessor.processException(th);
            return -1;
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        AuthUIConfig authUIConfigR;
        AuthUIConfig authUIConfig;
        TextView textView;
        int navTextSize;
        try {
            this.mUrl = getIntent().getStringExtra("url");
            this.mName = getIntent().getStringExtra("name");
            int intExtra = getIntent().getIntExtra(com.mobile.auth.gatewayauth.Constant.LOGIN_ACTIVITY_UI_MANAGER_ID, 0);
            setRequestedOrientation(getIntent().getIntExtra(com.mobile.auth.gatewayauth.Constant.PROTOCOL_WEB_VIEW_ORIENTATION, 1));
            super.onCreate(bundle);
            d dVarA = d.a(intExtra);
            if (dVarA == null) {
                a.a(getApplicationContext()).e("UIManager is null!|ID:", String.valueOf(intExtra));
                authUIConfigR = d.a;
            } else {
                authUIConfigR = dVarA.r();
            }
            this.mUIConfig = authUIConfigR;
            if (dVarA.f() && Build.VERSION.SDK_INT >= 28) {
                WindowManager.LayoutParams attributes = getWindow().getAttributes();
                attributes.layoutInDisplayCutoutMode = 1;
                getWindow().setAttributes(attributes);
            }
            setContentView(AppUtils.getResID(this, "authsdk_dialog_layout", TtmlNode.TAG_LAYOUT));
            int webViewStatusBarColor = this.mUIConfig.getWebViewStatusBarColor();
            if (AuthUIConfig.DEFAULT_WEB_STATUS_BAR_COLOR == webViewStatusBarColor) {
                webViewStatusBarColor = this.mUIConfig.getWebNavColor();
            }
            d.a(this.mUIConfig, webViewStatusBarColor, this);
            this.mTitleTV = (TextView) findViewById(AppUtils.getResID(this, "authsdk_title_tv", TtmlNode.ATTR_ID));
            this.mTitleRL = (RelativeLayout) findViewById(AppUtils.getResID(this, "authsdk_title_rl", TtmlNode.ATTR_ID));
            if (l.a(this.mUIConfig.getBottomNavBarColor())) {
                this.mTitleRL.setY(getStatusBarHeight(this));
            }
            this.mReturnBtn = (ImageButton) findViewById(AppUtils.getResID(this, "authsdk_back_btn", TtmlNode.ATTR_ID));
            this.mTitleRL.setBackgroundColor(this.mUIConfig.getWebNavColor());
            this.mTitleTV.setTextColor(this.mUIConfig.getWebNavTextColor());
            if (this.mUIConfig.getWebNavTextSize() != -1) {
                authUIConfig = this.mUIConfig;
                textView = this.mTitleTV;
                navTextSize = authUIConfig.getWebNavTextSize();
            } else {
                authUIConfig = this.mUIConfig;
                textView = this.mTitleTV;
                navTextSize = authUIConfig.getNavTextSize();
            }
            authUIConfig.setTextSize(textView, navTextSize);
            this.mReturnBtn.setBackgroundColor(0);
            this.mReturnBtn.setScaleType(this.mUIConfig.getNavReturnScaleType());
            this.mReturnBtn.setPadding(0, 0, 0, 0);
            Drawable webNavReturnImgDrawable = this.mUIConfig.getWebNavReturnImgDrawable();
            if (webNavReturnImgDrawable == null) {
                webNavReturnImgDrawable = k.c(this, this.mUIConfig.getWebNavReturnImgPath());
            }
            if (webNavReturnImgDrawable == null) {
                webNavReturnImgDrawable = this.mUIConfig.getNavReturnImgDrawable();
            }
            if (webNavReturnImgDrawable == null) {
                webNavReturnImgDrawable = k.a(this, this.mUIConfig.getNavReturnImgPath(), "authsdk_return_bg");
            }
            this.mReturnBtn.setImageDrawable(webNavReturnImgDrawable);
            RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) this.mReturnBtn.getLayoutParams();
            layoutParams.width = AppUtils.dp2px(this, this.mUIConfig.getNavReturnImgWidth());
            layoutParams.height = AppUtils.dp2px(this, this.mUIConfig.getNavReturnImgHeight());
            this.mReturnBtn.setOnClickListener(new View.OnClickListener() { // from class: com.mobile.auth.gatewayauth.activity.AuthWebVeiwActivity.1
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    try {
                        AuthWebVeiwActivity.this.finish();
                    } catch (Throwable th) {
                        ExceptionProcessor.processException(th);
                    }
                }
            });
            if (dVarA.b()) {
                getWindow().getDecorView().setSystemUiVisibility(3074);
                if (!this.mUIConfig.isStatusBarHidden()) {
                    this.mTitleRL.setY(getStatusBarHeight(this));
                }
            }
            this.mProgressBar = (ProgressBar) findViewById(AppUtils.getResID(this, "authsdk_progressBar", TtmlNode.ATTR_ID));
            if (this.mUIConfig.isWebHiddeProgress()) {
                this.mProgressBar.setVisibility(8);
            } else {
                this.mProgressBar.setVisibility(0);
            }
            this.mWebView = (WebView) findViewById(AppUtils.getResID(this, "authsdk_webview", TtmlNode.ATTR_ID));
            if (l.a(this.mUIConfig.getBottomNavBarColor())) {
                this.mWebView.setY(this.mTitleRL.getHeight() + this.mTitleRL.getY());
            }
            if (dVarA.b() && !this.mUIConfig.isStatusBarHidden()) {
                this.mWebView.setY(this.mTitleRL.getHeight() + getStatusBarHeight(this));
            }
            this.mWebView.setWebChromeClient(new WebChromeClient() { // from class: com.mobile.auth.gatewayauth.activity.AuthWebVeiwActivity.2
                @Override // android.webkit.WebChromeClient
                public void onProgressChanged(WebView webView, int i) {
                    TextView textViewAccess$100;
                    String strAccess$200;
                    try {
                        if (i != 100) {
                            if (AuthWebVeiwActivity.access$300(AuthWebVeiwActivity.this).isWebHiddeProgress()) {
                                AuthWebVeiwActivity.access$000(AuthWebVeiwActivity.this).setVisibility(8);
                                return;
                            } else {
                                AuthWebVeiwActivity.access$000(AuthWebVeiwActivity.this).setVisibility(0);
                                AuthWebVeiwActivity.access$000(AuthWebVeiwActivity.this).setProgress(i);
                                return;
                            }
                        }
                        AuthWebVeiwActivity.access$000(AuthWebVeiwActivity.this).setVisibility(8);
                        String title = webView.getTitle();
                        if (!TextUtils.isEmpty(title)) {
                            AuthWebVeiwActivity.access$100(AuthWebVeiwActivity.this).setText(title);
                            return;
                        }
                        if (TextUtils.isEmpty(AuthWebVeiwActivity.access$200(AuthWebVeiwActivity.this))) {
                            textViewAccess$100 = AuthWebVeiwActivity.access$100(AuthWebVeiwActivity.this);
                            strAccess$200 = "服务协议";
                        } else {
                            textViewAccess$100 = AuthWebVeiwActivity.access$100(AuthWebVeiwActivity.this);
                            strAccess$200 = AuthWebVeiwActivity.access$200(AuthWebVeiwActivity.this);
                        }
                        textViewAccess$100.setText(strAccess$200);
                    } catch (Throwable th) {
                        ExceptionProcessor.processException(th);
                    }
                }
            });
            this.mWebView.setWebViewClient(new WebViewClient() { // from class: com.mobile.auth.gatewayauth.activity.AuthWebVeiwActivity.3
                @Override // android.webkit.WebViewClient
                public boolean shouldOverrideUrlLoading(WebView webView, String str) {
                    return false;
                }
            });
            this.mWebView.setVerticalScrollBarEnabled(false);
            this.mWebView.setHorizontalScrollBarEnabled(false);
            WebSettings settings = this.mWebView.getSettings();
            settings.setUseWideViewPort(true);
            settings.setLoadWithOverviewMode(true);
            settings.setDomStorageEnabled(true);
            settings.setSavePassword(false);
            settings.setAllowFileAccess(false);
            settings.setJavaScriptEnabled(this.mUIConfig.isWebSupportedJavascript());
            this.mWebView.setVerticalScrollbarOverlay(false);
            settings.setUseWideViewPort(true);
            settings.setBuiltInZoomControls(true);
            settings.setDisplayZoomControls(false);
            settings.setSupportZoom(true);
            settings.setCacheMode(this.mUIConfig.getWebCacheMode());
            this.mWebView.loadUrl(this.mUrl);
        } catch (Throwable th) {
            ExceptionProcessor.processException(th);
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onDestroy() {
        try {
            WebView webView = this.mWebView;
            if (webView != null) {
                webView.removeAllViews();
                this.mWebView.destroy();
                this.mWebView = null;
            }
            super.onDestroy();
            this.mUIConfig = null;
        } catch (Throwable th) {
            ExceptionProcessor.processException(th);
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onResume() {
        try {
            super.onResume();
            AuthUIConfig authUIConfig = this.mUIConfig;
            d.a(authUIConfig, authUIConfig.getStatusBarColor(), this);
        } catch (Throwable th) {
            ExceptionProcessor.processException(th);
        }
    }
}
