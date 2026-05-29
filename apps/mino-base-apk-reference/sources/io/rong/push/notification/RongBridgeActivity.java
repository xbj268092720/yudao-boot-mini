package io.rong.push.notification;

import android.app.Activity;
import android.content.pm.ActivityInfo;
import android.content.res.TypedArray;
import android.os.Build;
import android.os.Bundle;
import android.view.WindowManager;
import io.rong.common.rlog.RLog;
import io.rong.push.platform.PushAdapter;
import java.lang.reflect.Field;
import java.lang.reflect.Method;

/* loaded from: classes3.dex */
public class RongBridgeActivity extends Activity {
    private static final String TAG = "RongBridgeActivity";

    @Override // android.app.Activity
    protected void onCreate(Bundle savedInstanceState) throws NoSuchFieldException {
        if (Build.VERSION.SDK_INT == 26 && isTranslucentOrFloating()) {
            fixOrientation();
        }
        super.onCreate(savedInstanceState);
        RLog.d(TAG, "onCreate: ");
        WindowManager.LayoutParams attributes = getWindow().getAttributes();
        attributes.width = 1;
        attributes.height = 1;
        attributes.gravity = 8388661;
        getWindow().setAttributes(attributes);
        getWindow().addFlags(8);
        getWindow().addFlags(16);
        if (getIntent() != null) {
            if (PushAdapter.getHandler() != null) {
                if (PushAdapter.getHandler().handlePushIntent(PushAdapter.getPushType(this), this, getIntent())) {
                    return;
                }
                PushAdapter.getAdapter(this).handlePushIntent(this, getIntent());
                return;
            }
            PushAdapter.getAdapter(this).handlePushIntent(this, getIntent());
        }
    }

    private boolean isTranslucentOrFloating() throws NoSuchMethodException, SecurityException {
        boolean zBooleanValue;
        Exception e;
        Method method;
        try {
            TypedArray typedArrayObtainStyledAttributes = obtainStyledAttributes((int[]) Class.forName("com.android.internal.R$styleable").getField("Window").get(null));
            method = ActivityInfo.class.getMethod("isTranslucentOrFloating", TypedArray.class);
            method.setAccessible(true);
            zBooleanValue = ((Boolean) method.invoke(null, typedArrayObtainStyledAttributes)).booleanValue();
        } catch (Exception e2) {
            zBooleanValue = false;
            e = e2;
        }
        try {
            method.setAccessible(false);
        } catch (Exception e3) {
            e = e3;
            RLog.e(TAG, "isTranslucentOrFloating: " + e.getMessage());
            return zBooleanValue;
        }
        return zBooleanValue;
    }

    private void fixOrientation() throws NoSuchFieldException {
        try {
            Field declaredField = Activity.class.getDeclaredField("mActivityInfo");
            declaredField.setAccessible(true);
            ((ActivityInfo) declaredField.get(this)).screenOrientation = -1;
            declaredField.setAccessible(false);
        } catch (Exception e) {
            RLog.e(TAG, "fixOrientation: " + e.getMessage());
        }
    }

    @Override // android.app.Activity
    protected void onStop() {
        super.onStop();
        prepareFinish();
    }

    protected void prepareFinish() {
        if (isFinishing()) {
            return;
        }
        new Thread(new Runnable() { // from class: io.rong.push.notification.RongBridgeActivity$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.m431x9f2e6d88();
            }
        }).start();
    }

    /* renamed from: lambda$prepareFinish$0$io-rong-push-notification-RongBridgeActivity, reason: not valid java name */
    /* synthetic */ void m431x9f2e6d88() {
        if (isFinishing()) {
            return;
        }
        finish();
    }
}
