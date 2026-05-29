package baseverify;

import android.content.Context;
import android.hardware.Camera;
import android.hardware.camera2.CameraManager;
import android.os.Build;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.alipay.sdk.m.y.l;
import com.dtf.face.ToygerConfig;
import com.dtf.face.config.DeviceSetting;
import com.dtf.face.log.RecordConst;
import com.dtf.face.log.RecordService;
import com.dtf.face.ocr.OCRConst;
import com.dtf.face.utils.ClientConfigUtil;
import com.mobile.auth.gatewayauth.Constant;
import io.rong.rtslog.RtsLogConst;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes.dex */
public class c {
    public static c a;

    public static synchronized c a() {
        c cVar = a;
        if (cVar != null) {
            return cVar;
        }
        c cVar2 = new c();
        a = cVar2;
        return cVar2;
    }

    public Camera.Size a(List<Camera.Size> list, float f, int i, int i2) {
        Camera.Size next;
        int i3;
        if (list == null || list.size() == 0) {
            return null;
        }
        Collections.sort(list, new a(this, f, i2));
        Iterator<Camera.Size> it = list.iterator();
        int i4 = 0;
        while (true) {
            if (!it.hasNext() || (i3 = (next = it.next()).width) >= i) {
                break;
            }
            if (i3 == next.height) {
                i4 = -1;
                break;
            }
            i4++;
        }
        if (i4 == -1) {
            return a(list, i, 0, i2);
        }
        return list.get(i4 != list.size() ? i4 : 0);
    }

    public class a implements Comparator<Camera.Size> {
        public float a;
        public float b;
        public int c;
        public int d;

        public a(c cVar, int i, int i2, int i3) {
            this.a = 0.0f;
            this.b = i;
            this.c = i2;
            this.d = i3;
        }

        public final Integer a(int i, int i2, int i3, int i4) {
            if (i <= i2) {
                return null;
            }
            if (i3 < i4) {
                return 1;
            }
            float f = (i2 / i) - (i4 / i3);
            if (f > 0.0f) {
                return -1;
            }
            return f < 0.0f ? 1 : null;
        }

        @Override // java.util.Comparator
        public int compare(Camera.Size size, Camera.Size size2) {
            Camera.Size size3 = size;
            Camera.Size size4 = size2;
            int i = size4.width;
            if (i == this.c && size4.height == this.d) {
                return 1;
            }
            int i2 = size3.width;
            int i3 = size3.height;
            if (i2 == i3) {
                if (i != size4.height) {
                    return 1;
                }
                return i2 - i;
            }
            int i4 = size4.height;
            if (i != i4) {
                float f = this.a;
                if (f != 0.0f) {
                    float fAbs = f == 0.0f ? 0.0f : Math.abs((i2 / i3) - f) - Math.abs((size4.width / size4.height) - this.a);
                    int i5 = size3.width > size4.width ? -1 : 1;
                    if (Math.abs(fAbs) >= 0.01d) {
                        if (fAbs >= 0.0f) {
                            if (fAbs > 0.0f) {
                                return 1;
                            }
                        }
                    }
                    return i5;
                }
                if (this.b % 180.0f != 0.0f) {
                    Integer numA = a(i3, i2, i4, i);
                    if (numA != null) {
                        return numA.intValue();
                    }
                } else {
                    Integer numA2 = a(i2, i3, i, i4);
                    if (numA2 != null) {
                        return numA2.intValue();
                    }
                }
                int i6 = size3.width;
                int i7 = size4.width;
                if (i6 == i7) {
                    return size3.height - size4.height;
                }
                if (i6 > i7) {
                    return 1;
                }
            }
            return -1;
        }

        public a(c cVar, float f, int i) {
            this.c = 0;
            this.d = 0;
            this.a = f;
            this.b = i;
        }
    }

    public Camera.Size a(List<Camera.Size> list, int i, int i2, int i3, DeviceSetting deviceSetting, int i4, Camera.CameraInfo cameraInfo) {
        int iIntValue;
        int iIntValue2;
        Camera.Size size = null;
        if (list != null && list.size() != 0) {
            JSONObject specialPreview = ClientConfigUtil.getSpecialPreview();
            if (specialPreview != null) {
                try {
                    iIntValue = specialPreview.containsKey("w") ? specialPreview.getInteger("w").intValue() : 640;
                    iIntValue2 = specialPreview.containsKey("h") ? specialPreview.getInteger("h").intValue() : 480;
                    RecordService.getInstance().recordEvent(2, "aimSize", "aimW", String.valueOf(iIntValue), "aimH", String.valueOf(iIntValue2));
                } catch (Throwable th) {
                    RecordService.getInstance().recordException(th);
                }
            } else {
                iIntValue = 0;
                iIntValue2 = 0;
            }
            Collections.sort(list, new a(this, i3, iIntValue, iIntValue2));
            Iterator<Camera.Size> it = list.iterator();
            while (true) {
                if (it.hasNext()) {
                    Camera.Size next = it.next();
                    int i5 = next.width;
                    if (i5 >= i && next.height >= i2) {
                        size = next;
                        break;
                    }
                    if (next.height != i5) {
                        size = next;
                    }
                }
            }
            try {
                StringBuilder sb = new StringBuilder();
                for (Camera.Size size2 : list) {
                    sb.append(size2.width).append(RtsLogConst.COMMA).append(size2.height).append(l.b);
                }
                sb.append("suitableSize:").append(size.width).append(RtsLogConst.COMMA).append(size.height).append(".");
                RecordService recordService = RecordService.getInstance();
                String[] strArr = new String[12];
                strArr[0] = "sizeList";
                strArr[1] = sb.toString();
                strArr[2] = "angle";
                strArr[3] = String.valueOf(i3);
                strArr[4] = "displayAngle";
                String strValueOf = "deviceSetting is NULL";
                strArr[5] = deviceSetting == null ? "deviceSetting is NULL" : String.valueOf(deviceSetting.getDisplayAngle());
                strArr[6] = "displayAuto";
                if (deviceSetting != null) {
                    strValueOf = String.valueOf(deviceSetting.isDisplayAuto());
                }
                strArr[7] = strValueOf;
                strArr[8] = "rotation";
                strArr[9] = String.valueOf(i4);
                strArr[10] = Constant.PROTOCOL_WEB_VIEW_ORIENTATION;
                strArr[11] = cameraInfo == null ? "cameraInfo is NULL" : String.valueOf(cameraInfo.orientation);
                recordService.recordEvent(2, "previewSize", strArr);
            } catch (Throwable th2) {
                RecordService.getInstance().recordException(th2);
            }
            return size;
        }
        RecordService recordService2 = RecordService.getInstance();
        String[] strArr2 = new String[2];
        strArr2[0] = RecordConst.LOG_ERR_MSG;
        strArr2[1] = "list is ".concat(list == null ? "null" : "empty");
        recordService2.recordEvent(2, "previewSize", strArr2);
        return null;
    }

    public static int a(int i) {
        CameraManager cameraManager;
        String[] cameraIdList;
        Camera.CameraInfo cameraInfo;
        try {
        } catch (Throwable th) {
            RecordService.getInstance().recordException(th);
        }
        int numberOfCameras = Integer.parseInt(Build.VERSION.SDK) > 8 ? Camera.getNumberOfCameras() : -1;
        if (numberOfCameras <= 0) {
            try {
                Context context = ToygerConfig.getInstance().getContext();
                if (context != null && (cameraManager = (CameraManager) context.getSystemService(OCRConst.SOURCE_CAMERA)) != null && (cameraIdList = cameraManager.getCameraIdList()) != null) {
                    numberOfCameras = cameraIdList.length;
                }
            } catch (Throwable th2) {
                RecordService.getInstance().recordException(th2);
            }
        }
        if (numberOfCameras == 0) {
            RecordService.getInstance().recordEvent(2, "noCamera", new String[0]);
        }
        StringBuilder sb = new StringBuilder();
        int i2 = 0;
        while (true) {
            if (i2 >= numberOfCameras) {
                i2 = -1;
                break;
            }
            try {
                cameraInfo = new Camera.CameraInfo();
                Camera.getCameraInfo(i2, cameraInfo);
                sb.append(JSON.toJSON(cameraInfo));
            } catch (Throwable th3) {
                RecordService.getInstance().recordException(th3);
            }
            if (cameraInfo.facing == i) {
                break;
            }
            i2++;
        }
        if (i2 == -1) {
            RecordService.getInstance().recordEvent(4, "CameraInfos", "CameraInfo", sb.toString(), "numberOfCameras", String.valueOf(numberOfCameras));
        }
        return i2;
    }
}
