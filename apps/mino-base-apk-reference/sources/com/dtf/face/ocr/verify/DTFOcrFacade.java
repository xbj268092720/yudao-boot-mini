package com.dtf.face.ocr.verify;

import android.app.Activity;
import android.app.Fragment;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import com.dtf.face.ToygerConfig;
import com.dtf.face.camera.utils.DisplayUtil;
import com.dtf.face.ocr.OCRCustomConfigUtil;
import com.dtf.face.ocr.ui.OCRLandActivity;
import com.dtf.face.ocr.ui.OCRPortActivity;
import com.dtf.face.utils.MiscUtil;
import com.dtf.face.verify.IOcrResultCallback;
import java.util.Map;

/* loaded from: classes.dex */
public class DTFOcrFacade {
    public static Map<String, Object> S_EXTRAS;
    public static IOcrResultCallback ocrListener;

    public static void release() {
        ocrListener = null;
        S_EXTRAS = null;
    }

    public static void setOCRContentFragment(Class<? extends Fragment> cls) {
        OCRCustomConfigUtil.getInstance().setOcrContentFragment(cls);
    }

    public static void setOCRTakePhotoFragment(Class<? extends Fragment> cls) {
        OCRCustomConfigUtil.getInstance().setOcrTakePhotoFragment(cls);
    }

    public static void startOcr(Context context, Map<String, Object> map) {
        ToygerConfig toygerConfig;
        boolean z;
        S_EXTRAS = map;
        Intent intent = new Intent(context, (Class<?>) OCRPortActivity.class);
        if (context instanceof Activity) {
            if (DisplayUtil.isExpandedExceptionDevices()) {
                intent = new Intent(context, (Class<?>) OCRLandActivity.class);
                toygerConfig = ToygerConfig.getInstance();
                z = true;
            } else {
                toygerConfig = ToygerConfig.getInstance();
                z = false;
            }
            toygerConfig.setLand(z);
        }
        Bundle bundleMapToBundle = MiscUtil.mapToBundle(S_EXTRAS);
        if (map != null) {
        }
        intent.putExtras(bundleMapToBundle);
        context.startActivity(intent);
    }

    public static void updateOcrCallback(IOcrResultCallback iOcrResultCallback) {
        ocrListener = iOcrResultCallback;
    }
}
