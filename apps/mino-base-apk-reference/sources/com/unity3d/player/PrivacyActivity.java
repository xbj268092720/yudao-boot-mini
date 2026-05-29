package com.unity3d.player;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.SharedPreferences;
import android.net.Uri;
import android.os.Bundle;
import android.util.DisplayMetrics;
import android.view.Window;
import android.view.WindowManager;
import android.webkit.WebView;
import android.webkit.WebViewClient;

/* loaded from: classes2.dex */
public class PrivacyActivity extends Activity implements DialogInterface.OnClickListener {
    private WebView webView;
    final String privacyContext = "欢迎使用本应用，在使用本应用前，请您充分阅读并理解 <a href=\"http://more.gyxc.top/some/UserAgreement.html\">《用户协议》</a>和<a href=\"http://more.gyxc.top/some/PrivacyPolicy.html\">《隐私政策》</a>各条:\n<br>1.保护用户隐私是本游戏的一项基本政策，本游戏不会泄露您的个人信息；\n<br>2.我们会根据您使用的具体功能需要，收集必要的用户信息（如申请设备信息，存储等相关权限）；\n<br>3.在您同意App隐私政策后，我们将进行集成SDK的初始化工作，会收集您的android_id、Mac地址、IMEI和应用安装列表，以保障App正常数据统计和安全风控；\n<br>4.为了方便您的查阅，您可以通过“设置”重新查看该协议；\n<br>5.您可以阅读完整版的隐私保护政策了解我们申请使用相关权限的情况，以及对您个人隐私的保护措施。";
    private boolean isLoadFinished = false;

    @Override // android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (GetPrivacyAccept()) {
            EnterUnityActivity();
        } else {
            ShowPrivacyDialog();
        }
    }

    private void ShowPrivacyDialog() {
        this.webView = new WebView(this);
        int i = getResources().getDisplayMetrics().heightPixels / 2;
        this.webView.getSettings().setJavaScriptEnabled(true);
        this.webView.setWebViewClient(new WebViewClient() { // from class: com.unity3d.player.PrivacyActivity.1
            @Override // android.webkit.WebViewClient
            public boolean shouldOverrideUrlLoading(WebView webView, String str) {
                webView.getContext().startActivity(new Intent("android.intent.action.VIEW", Uri.parse(str)));
                return true;
            }

            @Override // android.webkit.WebViewClient
            public void onPageFinished(WebView webView, String str) {
                super.onPageFinished(webView, str);
            }

            @Override // android.webkit.WebViewClient
            public void onPageCommitVisible(WebView webView, String str) {
                super.onPageCommitVisible(webView, str);
                if (PrivacyActivity.this.isLoadFinished) {
                    return;
                }
                AlertDialog.Builder builder = new AlertDialog.Builder(PrivacyActivity.this);
                builder.setCancelable(false);
                builder.setView(PrivacyActivity.this.webView);
                builder.setTitle("提示");
                builder.setNegativeButton("拒绝", PrivacyActivity.this);
                builder.setPositiveButton("同意", PrivacyActivity.this);
                AlertDialog alertDialogCreate = builder.create();
                alertDialogCreate.show();
                WindowManager windowManager = (WindowManager) PrivacyActivity.this.getSystemService("window");
                DisplayMetrics displayMetrics = new DisplayMetrics();
                windowManager.getDefaultDisplay().getMetrics(displayMetrics);
                int i2 = displayMetrics.heightPixels;
                Window window = alertDialogCreate.getWindow();
                if (window != null) {
                    WindowManager.LayoutParams attributes = window.getAttributes();
                    attributes.height = (i2 * 3) / 5;
                    attributes.width = -1;
                    window.setAttributes(attributes);
                }
                PrivacyActivity.this.isLoadFinished = true;
            }
        });
        this.webView.loadData("欢迎使用本应用，在使用本应用前，请您充分阅读并理解 <a href=\"http://more.gyxc.top/some/UserAgreement.html\">《用户协议》</a>和<a href=\"http://more.gyxc.top/some/PrivacyPolicy.html\">《隐私政策》</a>各条:\n<br>1.保护用户隐私是本游戏的一项基本政策，本游戏不会泄露您的个人信息；\n<br>2.我们会根据您使用的具体功能需要，收集必要的用户信息（如申请设备信息，存储等相关权限）；\n<br>3.在您同意App隐私政策后，我们将进行集成SDK的初始化工作，会收集您的android_id、Mac地址、IMEI和应用安装列表，以保障App正常数据统计和安全风控；\n<br>4.为了方便您的查阅，您可以通过“设置”重新查看该协议；\n<br>5.您可以阅读完整版的隐私保护政策了解我们申请使用相关权限的情况，以及对您个人隐私的保护措施。", "text/html", "utf-8");
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i) {
        if (i == -2) {
            finish();
        } else {
            if (i != -1) {
                return;
            }
            SetPrivacyAccept(true);
            EnterUnityActivity();
        }
    }

    private void EnterUnityActivity() {
        Intent intent = new Intent();
        intent.setClassName(this, "com.unity3d.player.UnityPlayerActivity");
        startActivity(intent);
        finish();
    }

    private void SetPrivacyAccept(boolean z) {
        SharedPreferences.Editor editorEdit = getSharedPreferences("PlayerPrefs", 0).edit();
        editorEdit.putBoolean("PrivacyAcceptedKey", z);
        editorEdit.apply();
    }

    private boolean GetPrivacyAccept() {
        return getSharedPreferences("PlayerPrefs", 0).getBoolean("PrivacyAcceptedKey", false);
    }
}
