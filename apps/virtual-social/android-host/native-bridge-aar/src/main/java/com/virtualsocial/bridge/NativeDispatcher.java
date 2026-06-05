package com.virtualsocial.bridge;

import com.virtualsocial.bridge.handlers.AuthHandler;
import com.virtualsocial.bridge.handlers.PaymentHandler;
import com.virtualsocial.bridge.handlers.PermissionHandler;
import com.virtualsocial.bridge.handlers.RtcHandler;
import com.virtualsocial.bridge.handlers.WebViewHandler;

public final class NativeDispatcher {

    private NativeDispatcher() {
    }

    public static void dispatch(String funcTag, String paramsJson) {
        if (funcTag == null || funcTag.isEmpty()) {
            return;
        }
        if (funcTag.startsWith("auth.")) {
            AuthHandler.handle(funcTag, paramsJson);
            return;
        }
        if (funcTag.startsWith("payment.")) {
            PaymentHandler.handle(funcTag, paramsJson);
            return;
        }
        if (funcTag.startsWith("permission.")) {
            PermissionHandler.handle(funcTag, paramsJson);
            return;
        }
        if (funcTag.startsWith("rtc.")) {
            RtcHandler.handle(funcTag, paramsJson);
            return;
        }
        if (funcTag.startsWith("webview.")) {
            WebViewHandler.handle(funcTag, paramsJson);
        }
    }
}
