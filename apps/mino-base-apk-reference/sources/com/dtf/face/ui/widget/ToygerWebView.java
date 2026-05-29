package com.dtf.face.ui.widget;

import android.content.Context;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Handler;
import android.os.Message;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.webkit.JavascriptInterface;
import android.webkit.JsPromptResult;
import android.webkit.WebChromeClient;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import com.dtf.face.ToygerConfig;
import com.dtf.face.ToygerConst;
import com.dtf.face.config.IConstValues;
import com.dtf.face.log.RecordService;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes.dex */
public class ToygerWebView extends WebView {
    private Handler mHandler;

    public static class DTFJSBridge {
        @JavascriptInterface
        public String getStyleOptions() {
            return String.valueOf(ToygerConfig.getInstance().getJsonCustomGuideConfig());
        }
    }

    public class ToygerWebChromeClient extends WebChromeClient {
        public ToygerWebChromeClient() {
        }

        @Override // android.webkit.WebChromeClient
        public boolean onJsPrompt(WebView webView, String str, String str2, String str3, JsPromptResult jsPromptResult) {
            if (ToygerWebView.this.mHandler == null || str2 == null) {
                return super.onJsPrompt(webView, str, str2, str3, jsPromptResult);
            }
            Uri uri = Uri.parse(str2);
            Uri uri2 = Uri.parse(str);
            if (uri2 != null && "YES".equals(uri2.getQueryParameter(IConstValues.RARECHARACTER)) && str2.contains("face_auth") && uri != null) {
                String queryParameter = uri.getQueryParameter("name");
                String queryParameter2 = uri.getQueryParameter("idNumber");
                String queryParameter3 = uri.getQueryParameter("rareLoadStatus");
                RecordService recordService = RecordService.getInstance();
                String[] strArr = new String[2];
                strArr[0] = "rareLoadStatus";
                if (queryParameter3 == null) {
                    queryParameter3 = "null";
                }
                strArr[1] = queryParameter3;
                recordService.recordEvent(2, "rare", strArr);
                ToygerConfig.getInstance().setRareName(queryParameter);
                ToygerConfig.getInstance().setRareIdNumber(queryParameter2);
            }
            String path = (uri == null || TextUtils.isEmpty(uri.getPath())) ? str2 : uri.getPath();
            if (path.equalsIgnoreCase("face_auth_elderly")) {
                super.onJsPrompt(webView, str, str2, str3, jsPromptResult);
                jsPromptResult.cancel();
                ToygerWebView.this.mHandler.sendMessage(ToygerWebView.this.mHandler.obtainMessage(ToygerConst.TOYGER_UI_MSG_GUID_FACE_AUTH_SUITABLE));
                return true;
            }
            if (path.equalsIgnoreCase("face_auth")) {
                super.onJsPrompt(webView, str, str2, str3, jsPromptResult);
                jsPromptResult.cancel();
                ToygerWebView.this.mHandler.sendMessage(ToygerWebView.this.mHandler.obtainMessage(ToygerConst.TOYGER_UI_MSG_GUID_FACE_AUTH));
                return true;
            }
            if (path.equalsIgnoreCase("navi_close")) {
                super.onJsPrompt(webView, str, str2, str3, jsPromptResult);
                jsPromptResult.cancel();
                ToygerWebView.this.mHandler.sendMessage(ToygerWebView.this.mHandler.obtainMessage(ToygerConst.TOYGER_UI_MSG_GUID_CLOSE));
                return true;
            }
            if (path.equalsIgnoreCase("guide_log")) {
                super.onJsPrompt(webView, str, str2, str3, jsPromptResult);
                jsPromptResult.cancel();
                Message messageObtainMessage = ToygerWebView.this.mHandler.obtainMessage(ToygerConst.TOYGER_UI_MSG_GUID_LOG);
                messageObtainMessage.obj = str3;
                ToygerWebView.this.mHandler.sendMessage(messageObtainMessage);
                return true;
            }
            if (!path.equalsIgnoreCase("get_ocr_info")) {
                return super.onJsPrompt(webView, str, str2, str3, jsPromptResult);
            }
            super.onJsPrompt(webView, str, str2, str3, jsPromptResult);
            jsPromptResult.cancel();
            ToygerWebView.this.mHandler.sendMessage(ToygerWebView.this.mHandler.obtainMessage(ToygerConst.TOYGER_UI_MSG_AUG_OCR_RESUAL_GET_OCR_INFO));
            return true;
        }

        @Override // android.webkit.WebChromeClient
        public void onProgressChanged(WebView webView, int i) {
            if (ToygerWebView.this.mHandler != null) {
                Message messageObtainMessage = ToygerWebView.this.mHandler.obtainMessage(ToygerConst.TOYGER_UI_MSG_WEB_PROGRESS_UPDATE);
                messageObtainMessage.arg1 = i;
                ToygerWebView.this.mHandler.sendMessage(messageObtainMessage);
            }
            super.onProgressChanged(webView, i);
        }

        @Override // android.webkit.WebChromeClient
        public void onReceivedTitle(WebView webView, String str) {
            super.onReceivedTitle(webView, str);
            if (ToygerWebView.this.mHandler == null || str == null) {
                return;
            }
            if (str.contains("404") || str.contains("500") || str.contains("502")) {
                Message messageObtainMessage = ToygerWebView.this.mHandler.obtainMessage(ToygerConst.TOYGER_UI_MSG_WEB_LOAD_ERROR);
                messageObtainMessage.obj = str;
                ToygerWebView.this.mHandler.sendMessage(messageObtainMessage);
            }
        }
    }

    public class ToygerWebViewClient extends WebViewClient {
        private Map<String, Long> urlsLoadCost = new HashMap();

        public ToygerWebViewClient() {
        }

        public void markUrlEnd(String str, boolean z) {
            if (!TextUtils.isEmpty(str) && this.urlsLoadCost.containsKey(str)) {
                long jLongValue = this.urlsLoadCost.get(str).longValue();
                if (jLongValue > 0) {
                    RecordService recordService = RecordService.getInstance();
                    String[] strArr = new String[6];
                    strArr[0] = "url";
                    strArr[1] = str;
                    strArr[2] = "cost";
                    strArr[3] = String.valueOf(System.currentTimeMillis() - jLongValue);
                    strArr[4] = "status";
                    strArr[5] = z ? "true" : "false";
                    recordService.recordEvent(2, "webViewLoad", strArr);
                    this.urlsLoadCost.put(str, Long.valueOf(z ? 0L : -1L));
                }
            }
        }

        public void markUrlStart(String str) {
            if (TextUtils.isEmpty(str) || this.urlsLoadCost.containsKey(str)) {
                return;
            }
            this.urlsLoadCost.put(str, Long.valueOf(System.currentTimeMillis()));
        }

        @Override // android.webkit.WebViewClient
        public void onPageFinished(WebView webView, String str) {
            super.onPageFinished(webView, str);
            if (ToygerWebView.this.mHandler != null) {
                ToygerWebView.this.mHandler.sendMessage(ToygerWebView.this.mHandler.obtainMessage(ToygerConst.TOYGER_UI_MSG_WEB_LOAD_FINISH));
            }
            markUrlEnd(str, true);
        }

        @Override // android.webkit.WebViewClient
        public void onPageStarted(WebView webView, String str, Bitmap bitmap) {
            super.onPageStarted(webView, str, bitmap);
            if (ToygerWebView.this.mHandler != null) {
                Message messageObtainMessage = ToygerWebView.this.mHandler.obtainMessage(ToygerConst.TOYGER_UI_MSG_WEB_LOAD_START);
                messageObtainMessage.obj = str;
                ToygerWebView.this.mHandler.sendMessage(messageObtainMessage);
            }
            markUrlStart(str);
        }

        @Override // android.webkit.WebViewClient
        public void onReceivedError(WebView webView, WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
            super.onReceivedError(webView, webResourceRequest, webResourceError);
            if (ToygerWebView.this.mHandler != null) {
                Message messageObtainMessage = ToygerWebView.this.mHandler.obtainMessage(ToygerConst.TOYGER_UI_MSG_WEB_LOAD_ERROR);
                if (webResourceError != null) {
                    try {
                        messageObtainMessage.obj = webResourceError.getErrorCode() + webResourceError.getDescription().toString();
                    } catch (Throwable th) {
                        RecordService.getInstance().recordException(th);
                    }
                }
                ToygerWebView.this.mHandler.sendMessage(messageObtainMessage);
            }
            markUrlEnd(webView.getUrl(), false);
        }
    }

    public ToygerWebView(Context context, AttributeSet attributeSet) {
        super(getFixedContext(context), attributeSet);
        init();
    }

    private static Context getFixedContext(Context context) {
        return context;
    }

    public void init() {
        removeJavascriptInterface("searchBoxJavaBridge_");
        removeJavascriptInterface("accessibility");
        removeJavascriptInterface("accessibilityTraversal");
        WebSettings settings = getSettings();
        settings.setJavaScriptEnabled(true);
        settings.setCacheMode(-1);
        settings.setDomStorageEnabled(true);
        settings.setDatabaseEnabled(true);
        settings.setAllowFileAccess(false);
        settings.setSavePassword(false);
        settings.setSupportZoom(false);
        settings.setBuiltInZoomControls(false);
        setWebChromeClient(new ToygerWebChromeClient());
        setWebViewClient(new ToygerWebViewClient());
        addJavascriptInterface(new DTFJSBridge(), "AndroidInterface");
    }

    @Override // android.webkit.WebView
    public void loadUrl(String str) {
        String userAgentString;
        super.loadUrl(str);
        try {
            userAgentString = getSettings().getUserAgentString();
        } catch (Throwable th) {
            RecordService.getInstance().recordException(th);
            userAgentString = "";
        }
        RecordService recordService = RecordService.getInstance();
        String[] strArr = new String[4];
        strArr[0] = "url";
        strArr[1] = str;
        strArr[2] = "ua";
        if (TextUtils.isEmpty(userAgentString)) {
            userAgentString = "NULL";
        }
        strArr[3] = userAgentString;
        recordService.recordEvent(2, "webViewInfo", strArr);
    }

    public void setHandler(Handler handler) {
        this.mHandler = handler;
    }

    @Override // android.webkit.WebView
    public void setWebChromeClient(WebChromeClient webChromeClient) {
        if (webChromeClient == null || !(webChromeClient instanceof ToygerWebChromeClient)) {
            return;
        }
        super.setWebChromeClient(webChromeClient);
    }

    @Override // android.webkit.WebView
    public void setWebViewClient(WebViewClient webViewClient) {
        if (webViewClient == null || !(webViewClient instanceof ToygerWebViewClient)) {
            return;
        }
        super.setWebViewClient(webViewClient);
    }
}
