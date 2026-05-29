package com.dtf.face.ui;

import android.app.Activity;
import android.app.AlarmManager;
import android.app.PendingIntent;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Process;
import android.text.TextUtils;
import androidx.core.app.NotificationCompat;
import androidx.exifinterface.media.ExifInterface;
import com.dtf.face.ToygerConfig;
import com.dtf.face.ToygerConst;
import com.dtf.face.api.IDTUIListener;
import com.dtf.face.camera.utils.DisplayUtil;
import com.dtf.face.log.RecordService;
import com.dtf.face.utils.MobileUtil;
import com.dtf.face.utils.UriUtil;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
public class FaceBaseActivity extends Activity {
    public static final String FINISH_WITH_EXCEPTION = "FINISH_WITH_EXCEPTION";
    public static String S_LANGUAGE = "";
    public static final int TOYGER_PERMISSION_REQUEST_CODE = 1024;
    public boolean isActivityImmersive = ToygerConfig.getInstance().isEnableImmersive();
    public boolean isActivityLight = true;
    public boolean hasKeyboard = false;
    public boolean needTransparentBar = false;

    public FaceBaseActivity() {
        resetLanguage(false);
    }

    private void restartApp() {
        try {
            PackageManager packageManager = getPackageManager();
            if (packageManager != null) {
                Intent launchIntentForPackage = packageManager.getLaunchIntentForPackage(getPackageName());
                ((AlarmManager) getSystemService(NotificationCompat.CATEGORY_ALARM)).set(1, System.currentTimeMillis() + 100, Build.VERSION.SDK_INT < 30 ? PendingIntent.getActivity(this, Integer.MAX_VALUE, launchIntentForPackage, 268435456) : PendingIntent.getActivity(this, Integer.MAX_VALUE, launchIntentForPackage, 335544320));
                Process.killProcess(Process.myPid());
            }
        } catch (Throwable th) {
            RecordService.getInstance().recordException(th);
        }
    }

    public boolean checkAndRequestPermissions() {
        int i = Build.VERSION.SDK_INT;
        List<String> listGenUnGrantedToygerPermissions = genUnGrantedToygerPermissions();
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(listGenUnGrantedToygerPermissions);
        if (listGenUnGrantedToygerPermissions.size() <= 0) {
            return true;
        }
        RecordService.getInstance().recordEvent(2, "androidPermission", "status", "permissions not granted, left size=" + listGenUnGrantedToygerPermissions.size(), "android_sdk", String.valueOf(i));
        IDTUIListener uiCustomListener = ToygerConfig.getInstance().getUiCustomListener();
        String str = ToygerConfig.getInstance().getWishConfig() != null ? ToygerConst.TOYGER_WISH : ToygerConfig.getInstance().isOcrEnabled() ? ToygerConst.TOYGER_OCR : "FACE";
        if (uiCustomListener == null || !uiCustomListener.onPermissionRequest(this, arrayList, str)) {
            ToygerConfig.getInstance().getBaseDTUIListener().onPermissionRequest(this, arrayList, str);
        }
        requestPermissions((String[]) listGenUnGrantedToygerPermissions.toArray(new String[0]), 1024);
        return false;
    }

    @Override // android.app.Activity
    public void finish() {
        super.finish();
        ZimActivityLifeCircle.getInstance().onActivityFinish(this);
    }

    public List<String> genUnGrantedToygerPermissions() {
        ArrayList arrayList = new ArrayList();
        for (String str : getSDKRequestPermissions()) {
            if (checkSelfPermission(str) != 0) {
                arrayList.add(str);
            }
        }
        return arrayList;
    }

    public Bundle getBizExtras(Intent intent) {
        if (intent == null) {
            return null;
        }
        Bundle extras = intent.getExtras();
        return extras == null ? UriUtil.parseUrlData(intent.getData()) : UriUtil.mergeUrlData(extras, intent.getData());
    }

    public List<String> getSDKRequestPermissions() {
        ArrayList arrayList = new ArrayList();
        if (needCameraPermission()) {
            arrayList.add("android.permission.CAMERA");
        }
        if (needAudioPermission()) {
            arrayList.add("android.permission.RECORD_AUDIO");
        }
        return arrayList;
    }

    public void gotoAPPSettings() {
        Intent intent = new Intent();
        intent.setAction("android.settings.APPLICATION_DETAILS_SETTINGS");
        intent.setData(Uri.fromParts("package", getApplicationContext().getPackageName(), null));
        startActivity(intent);
    }

    public boolean isLanguageChange() {
        return S_LANGUAGE.contains(FINISH_WITH_EXCEPTION);
    }

    public boolean needAudioPermission() {
        return false;
    }

    public boolean needCameraPermission() {
        return true;
    }

    @Override // android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        ToygerConfig.getInstance().setContext(this);
        DisplayUtil.fixStatusBar(getWindow(), this.isActivityImmersive, this.isActivityLight, this.hasKeyboard, this.needTransparentBar);
        if (bundle != null && TextUtils.equals(bundle.getString(FINISH_WITH_EXCEPTION), ExifInterface.GPS_DIRECTION_TRUE)) {
            if (S_LANGUAGE.equals(MobileUtil.getSystemLanguage())) {
                RecordService.getInstance().recordEvent(4, "finishWithException", new String[0]);
                RecordService.getInstance().flush(false);
                finish();
                return;
            }
            S_LANGUAGE += FINISH_WITH_EXCEPTION + MobileUtil.getSystemLanguage();
        }
        ZimActivityLifeCircle.getInstance().onActivityCreated(this);
    }

    @Override // android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        ZimActivityLifeCircle.getInstance().onActivityFinish(this);
        ZimActivityLifeCircle.getInstance().onActivityDestroy(this);
    }

    public void onRequestPermissionsEnd(List<String> list) {
    }

    @Override // android.app.Activity
    public void onRequestPermissionsResult(int i, String[] strArr, int[] iArr) {
        super.onRequestPermissionsResult(i, strArr, iArr);
        List<String> listGenUnGrantedToygerPermissions = genUnGrantedToygerPermissions();
        if (i != 1024 || listGenUnGrantedToygerPermissions.size() > 0) {
            RecordService.getInstance().recordEvent(4, "androidPermission", "status", "permissions not granted after user confirm, exit sdk", "android_sdk", String.valueOf(Build.VERSION.SDK_INT));
        } else {
            RecordService.getInstance().recordEvent(4, "androidPermission", "status", "permissions granted, after user comfirm, enter sdk", "android_sdk", String.valueOf(Build.VERSION.SDK_INT));
        }
        onRequestPermissionsEnd(listGenUnGrantedToygerPermissions);
    }

    @Override // android.app.Activity
    public void onRestoreInstanceState(Bundle bundle) {
        super.onRestoreInstanceState(bundle);
    }

    @Override // android.app.Activity
    public void onResume() {
        super.onResume();
        ZimActivityLifeCircle.getInstance().onActivityResumed(this);
    }

    @Override // android.app.Activity
    public void onSaveInstanceState(Bundle bundle) {
        bundle.putString(FINISH_WITH_EXCEPTION, ExifInterface.GPS_DIRECTION_TRUE);
        super.onSaveInstanceState(bundle);
    }

    @Override // android.app.Activity
    public void onStop() {
        super.onStop();
        RecordService.getInstance().flush(false);
    }

    public void resetLanguage(boolean z) {
        if (z) {
            S_LANGUAGE = MobileUtil.getSystemLanguage();
        } else if (TextUtils.isEmpty(S_LANGUAGE)) {
            S_LANGUAGE = MobileUtil.getSystemLanguage();
        }
    }
}
