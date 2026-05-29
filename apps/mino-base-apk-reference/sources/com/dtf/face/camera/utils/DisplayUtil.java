package com.dtf.face.camera.utils;

import android.R;
import android.app.Activity;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.Color;
import android.graphics.Outline;
import android.graphics.Point;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.os.Build;
import android.util.DisplayMetrics;
import android.util.Log;
import android.view.Display;
import android.view.View;
import android.view.ViewOutlineProvider;
import android.view.Window;
import android.view.WindowManager;
import android.widget.RelativeLayout;
import androidx.core.view.ViewCompat;
import androidx.media3.common.C;
import com.alipay.alipaysecuritysdk.common.config.Constant;
import com.dtf.face.ToygerConfig;
import com.dtf.face.log.RecordConst;
import com.dtf.face.log.RecordService;
import com.dtf.face.ui.ZimActivityLifeCircle;
import io.agora.rtc2.internal.AudioRoutingController;

/* loaded from: classes.dex */
public class DisplayUtil {
    public static int STATUS_BAR_HEIGHT;
    public static int STATUS_BAR_HEIGHT_PX;

    public static class a extends ViewOutlineProvider {
        public final /* synthetic */ int a;

        public a(int i) {
            this.a = i;
        }

        @Override // android.view.ViewOutlineProvider
        public void getOutline(View view, Outline outline) {
            outline.setRoundRect(0, 0, view.getWidth(), view.getHeight(), this.a);
        }
    }

    public static int dip2px(Context context, float f) {
        if (context == null) {
            return 0;
        }
        return (int) ((f * context.getResources().getDisplayMetrics().density) + 0.5f);
    }

    public static void fixStatusBar(Window window, boolean z, boolean z2, boolean z3, boolean z4) {
        int i = 0;
        boolean z5 = z2 || z4;
        if (window != null) {
            try {
                View decorView = window.getDecorView();
                if (decorView != null) {
                    int i2 = ViewCompat.MEASURED_STATE_MASK;
                    if (z) {
                        window.addFlags(Integer.MIN_VALUE);
                        window.clearFlags(AudioRoutingController.DEVICE_OUT_USB_HEADSET);
                        window.clearFlags(C.BUFFER_FLAG_FIRST_SAMPLE);
                        int i3 = 8208;
                        if (z3) {
                            if (!z2) {
                                i3 = 0;
                            }
                            decorView.setSystemUiVisibility(i3 | 256);
                        } else {
                            if (!z2) {
                                i3 = 0;
                            }
                            decorView.setSystemUiVisibility(i3 | 1280);
                        }
                        window.setStatusBarColor(z5 ? 0 : -16777216);
                        if (!z5) {
                            i = -16777216;
                        }
                        window.setNavigationBarColor(i);
                        return;
                    }
                    int i4 = Build.VERSION.SDK_INT;
                    if (z3) {
                        window.clearFlags(AudioRoutingController.DEVICE_OUT_USB_HEADSET);
                    } else {
                        window.addFlags(AudioRoutingController.DEVICE_OUT_USB_HEADSET);
                    }
                    window.addFlags(Integer.MIN_VALUE);
                    if (i4 >= 28) {
                        WindowManager.LayoutParams attributes = window.getAttributes();
                        attributes.layoutInDisplayCutoutMode = 1;
                        window.setAttributes(attributes);
                    }
                    if (z3) {
                        decorView.setSystemUiVisibility(4356);
                    } else {
                        decorView.setSystemUiVisibility(5380);
                    }
                    if (!z5) {
                        i = -16777216;
                    }
                    window.setStatusBarColor(i);
                    if (z2) {
                        i2 = -1;
                    }
                    window.setNavigationBarColor(i2);
                }
            } catch (Throwable th) {
                RecordService.getInstance().recordException(th);
            }
        }
    }

    public static int getNavigationBarHeight(Activity activity) throws Resources.NotFoundException {
        int identifier;
        if (activity == null || (identifier = activity.getResources().getIdentifier("navigation_bar_height", "dimen", Constant.SDK_OS)) <= 0) {
            return 0;
        }
        int dimensionPixelSize = activity.getResources().getDimensionPixelSize(identifier);
        return dimensionPixelSize <= 0 ? activity.getWindow().findViewById(R.id.content).getHeight() - activity.getResources().getDisplayMetrics().heightPixels : dimensionPixelSize;
    }

    public static int getRealNavigationBarHeight(Activity activity) throws Resources.NotFoundException {
        if (activity != null && isNavBarVisible(activity)) {
            Display defaultDisplay = ((WindowManager) activity.getSystemService("window")).getDefaultDisplay();
            Point point = new Point();
            defaultDisplay.getRealSize(point);
            DisplayMetrics displayMetrics = new DisplayMetrics();
            defaultDisplay.getMetrics(displayMetrics);
            int navigationBarHeight = getNavigationBarHeight(activity);
            if (displayMetrics.heightPixels + navigationBarHeight <= point.y) {
                return navigationBarHeight;
            }
        }
        return 0;
    }

    public static int getRotation(Context context) {
        if (context == null) {
            context = ZimActivityLifeCircle.getInstance().getTopActivity();
        }
        if (context != null) {
            try {
                return ((WindowManager) context.getSystemService("window")).getDefaultDisplay().getRotation();
            } catch (Throwable th) {
                RecordService.getInstance().recordException(th);
            }
        }
        return 1;
    }

    public static Point getScreenDp(Configuration configuration) {
        Point point = new Point();
        if (configuration == null) {
            configuration = ToygerConfig.getInstance().getContext().getResources().getConfiguration();
        }
        point.x = configuration.screenWidthDp;
        point.y = configuration.screenHeightDp;
        return point;
    }

    public static Point getScreenMetrics(Context context) {
        if (context == null) {
            return new Point(1, 1);
        }
        DisplayMetrics displayMetrics = context.getResources().getDisplayMetrics();
        return new Point(displayMetrics.widthPixels, displayMetrics.heightPixels);
    }

    public static float getScreenRate(Context context) {
        Point screenMetrics = getScreenMetrics(context);
        float f = screenMetrics.y;
        float f2 = screenMetrics.x;
        if (f2 == 0.0f) {
            return 1.0f;
        }
        return f / f2;
    }

    public static int getStatusBarHeight(Context context) {
        if (context != null && STATUS_BAR_HEIGHT == 0) {
            STATUS_BAR_HEIGHT = px2dip(context, getStatusBarHeightPx(context));
        }
        return STATUS_BAR_HEIGHT;
    }

    public static int getStatusBarHeightPx(Context context) {
        if (context != null && STATUS_BAR_HEIGHT_PX == 0) {
            STATUS_BAR_HEIGHT_PX = context.getResources().getDimensionPixelSize(context.getResources().getIdentifier("status_bar_height", "dimen", Constant.SDK_OS));
        }
        return STATUS_BAR_HEIGHT_PX;
    }

    public static boolean isExpandedExceptionDevices() {
        boolean zIsLand = ToygerConfig.getInstance().isLand();
        Activity topActivity = ZimActivityLifeCircle.getInstance().getTopActivity();
        if (topActivity != null) {
            try {
                int rotation = topActivity.getWindowManager().getDefaultDisplay().getRotation();
                return !(rotation == 0 || zIsLand) || (rotation != 1 && zIsLand);
            } catch (Throwable th) {
                RecordService.getInstance().recordEvent(4, RecordConst.LOG_ERR_MSG, Log.getStackTraceString(th));
            }
        }
        return false;
    }

    public static boolean isNavBarVisible(Activity activity) {
        return activity != null && (activity.getWindow().getDecorView().getSystemUiVisibility() & 2) == 0;
    }

    public static int px2dip(Context context, float f) {
        if (context == null) {
            return 0;
        }
        return (int) ((f / context.getResources().getDisplayMetrics().density) + 0.5f);
    }

    public static int setAlphaToColor(int i, float f) {
        if (f <= 0.0f) {
            f = 0.5f;
        }
        try {
            return Color.argb((int) (f * 255.0f), Color.red(i), Color.green(i), Color.blue(i));
        } catch (Throwable th) {
            RecordService.getInstance().recordException(th);
            return i;
        }
    }

    public static void setViewDrawableStyle(View view, int i, float[] fArr) {
        setViewDrawableStyle(view, i, fArr, 0, -1);
    }

    public static void setViewLeft(boolean z, View... viewArr) {
        for (View view : viewArr) {
            if (view != null) {
                try {
                    if (view.getLayoutParams() instanceof RelativeLayout.LayoutParams) {
                        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) view.getLayoutParams();
                        layoutParams.removeRule(z ? 11 : 9);
                        layoutParams.addRule(z ? 9 : 11);
                        view.setLayoutParams(layoutParams);
                    }
                } catch (Throwable th) {
                    RecordService.getInstance().recordEvent(1, "setLayoutParamsErr", RecordConst.LOG_ERR_MSG, RecordService.getStackTraceString(th));
                }
            }
        }
    }

    public static void setVisibility(int i, View... viewArr) {
        if (i == 0 || i == 4 || i == 8) {
            for (View view : viewArr) {
                if (view != null) {
                    view.setVisibility(i);
                }
            }
        }
    }

    public static void setViewDrawableStyle(View view, int i, float[] fArr, int i2, int i3) {
        Drawable background = view.getBackground();
        if (background instanceof GradientDrawable) {
            try {
                GradientDrawable gradientDrawable = (GradientDrawable) background;
                if (i2 > 0 && i3 != -1) {
                    gradientDrawable.setStroke(i2, i3);
                }
                gradientDrawable.setColor(i);
                float f = fArr[1];
                float f2 = fArr[2];
                float f3 = fArr[3];
                gradientDrawable.setCornerRadii(new float[]{fArr[0], fArr[0], f, f, f2, f2, f3, f3});
            } catch (Throwable th) {
                RecordService.getInstance().recordException(th);
            }
        }
    }

    public static void setViewRoundedCorner(View view, int i) {
        if (view == null || i < 0) {
            return;
        }
        view.setClipToOutline(i > 0);
        view.setOutlineProvider(new a(i));
    }
}
