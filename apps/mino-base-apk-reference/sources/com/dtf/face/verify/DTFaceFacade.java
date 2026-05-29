package com.dtf.face.verify;

import android.content.Context;
import android.content.Intent;
import com.dtf.face.ToygerConfig;
import com.dtf.face.camera.utils.DisplayUtil;
import com.dtf.face.log.RecordService;
import com.dtf.face.ui.ToygerLandActivity;
import com.dtf.face.ui.ToygerPortActivity;
import java.util.Map;

/* loaded from: classes.dex */
public class DTFaceFacade {
    public static Map<String, Object> S_EXTRAS;

    public static void release() {
        S_EXTRAS = null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void startFace(Context context, Map<String, Object> map) {
        String str;
        Intent intent;
        try {
            S_EXTRAS = map;
            Intent intent2 = null;
            str = null;
            String str2 = null;
            if (map != null) {
                Object obj = map.get("ext_params_key_screen_orientation");
                Object[] objArr = obj != null && (obj instanceof String) && "ext_params_val_screen_land".equals((String) obj);
                boolean zIsExpandedExceptionDevices = DisplayUtil.isExpandedExceptionDevices();
                if ((!objArr == true || ToygerConfig.getInstance().isElemUI() || ToygerConfig.getInstance().isNeedNearFar()) && !zIsExpandedExceptionDevices) {
                    intent = null;
                } else {
                    intent = new Intent(context, (Class<?>) ToygerLandActivity.class);
                    ToygerConfig.getInstance().setLand(true);
                }
                Object obj2 = map.get("comeFrom");
                if (obj2 != null && (obj2 instanceof String)) {
                    str2 = (String) obj2;
                }
                Intent intent3 = intent;
                str = str2;
                intent2 = intent3;
            } else {
                str = null;
            }
            if (intent2 == null) {
                intent2 = new Intent(context, (Class<?>) ToygerPortActivity.class);
                ToygerConfig.getInstance().setLand(false);
            }
            if (str != null) {
                intent2.putExtra("comeFrom", str);
            }
            if (map.containsKey("isEquipmentCheck")) {
                intent2.putExtra("isEquipmentCheck", String.valueOf(map.get("isEquipmentCheck")));
            }
            ToygerConfig.getInstance().setFlowCode("faceStart");
            context.startActivity(intent2);
        } catch (Throwable th) {
            RecordService.getInstance().recordException(th);
        }
    }
}
