package com.dtf.face.photinus;

import android.content.Context;
import android.hardware.Camera;
import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import androidx.exifinterface.media.ExifInterface;
import com.alibaba.fastjson.JSONObject;
import com.dtf.face.ToygerConfig;
import com.dtf.face.ToygerConst;
import com.dtf.face.config.AndroidClientConfig;
import com.dtf.face.config.Upload;
import com.dtf.face.log.RecordConst;
import com.dtf.face.log.RecordService;
import com.dtf.face.network.APICallback;
import com.dtf.face.utils.ClientConfigUtil;
import com.dtf.face.utils.MiscUtil;
import faceverify.g0;
import io.rong.imlib.filetransfer.sse.SSEManager;
import java.io.File;
import java.io.FileOutputStream;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;

/* loaded from: classes.dex */
public class PhotinusHelper implements SensorEventListener {
    public static final String[] S_PHOTINUS_EXTRA_EXI_FTAGS = {ExifInterface.TAG_APERTURE_VALUE, ExifInterface.TAG_CONTRAST, ExifInterface.TAG_CUSTOM_RENDERED, ExifInterface.TAG_DEFAULT_CROP_SIZE, ExifInterface.TAG_DEVICE_SETTING_DESCRIPTION, ExifInterface.TAG_DIGITAL_ZOOM_RATIO, ExifInterface.TAG_DATETIME, ExifInterface.TAG_EXIF_VERSION, ExifInterface.TAG_EXPOSURE_BIAS_VALUE, ExifInterface.TAG_EXPOSURE_INDEX, ExifInterface.TAG_EXPOSURE_MODE, ExifInterface.TAG_EXPOSURE_PROGRAM, ExifInterface.TAG_FOCAL_LENGTH, ExifInterface.TAG_FOCAL_LENGTH_IN_35MM_FILM, ExifInterface.TAG_FOCAL_PLANE_RESOLUTION_UNIT, ExifInterface.TAG_FOCAL_PLANE_X_RESOLUTION, ExifInterface.TAG_FOCAL_PLANE_Y_RESOLUTION, ExifInterface.TAG_GAIN_CONTROL, ExifInterface.TAG_MAKE, ExifInterface.TAG_METERING_MODE, ExifInterface.TAG_REFERENCE_BLACK_WHITE, ExifInterface.TAG_SATURATION, ExifInterface.TAG_SHUTTER_SPEED_VALUE, ExifInterface.TAG_SPECTRAL_SENSITIVITY, ExifInterface.TAG_WHITE_BALANCE, ExifInterface.TAG_WHITE_POINT, ExifInterface.TAG_EXPOSURE_TIME, ExifInterface.TAG_F_NUMBER, ExifInterface.TAG_ISO_SPEED_RATINGS};
    private float _currentLightSensorValue;
    private SensorManager _sensorManager;
    private File cacheFilePath;
    private boolean isReady;
    private float maxRange;
    private String metaData;
    private int accuracy = -2;
    private Map<String, String> lightSensorDefines = new HashMap();
    private int zeroValueCount = 0;
    private List<Float> outOfRangeValues = new ArrayList();
    private Handler photinus = new Handler(Looper.getMainLooper());
    private APICallback<String> photoExifCallback = null;

    public PhotinusHelper(Context context) {
        this._currentLightSensorValue = -1.0f;
        this.isReady = false;
        this.maxRange = -1.0f;
        this.cacheFilePath = context.getCacheDir();
        SensorManager sensorManager = (SensorManager) context.getSystemService(g0.BLOB_ELEM_TYPE_SENSOR);
        this._sensorManager = sensorManager;
        Sensor defaultSensor = sensorManager.getDefaultSensor(5);
        if (defaultSensor != null) {
            this._sensorManager.registerListener(this, defaultSensor, 0);
            float maximumRange = defaultSensor.getMaximumRange();
            this.maxRange = maximumRange;
            this.lightSensorDefines.put("MAX_RANGE", String.valueOf(maximumRange));
            if (this.maxRange == 0.0f) {
                RecordService.getInstance().recordEvent(2, "sensorEx", "maxRange", String.valueOf(this.maxRange));
            }
        } else {
            this.isReady = true;
            this.lightSensorDefines.put("MAX_RANGE", String.valueOf(-1000000));
            this._currentLightSensorValue = -1000000.0f;
        }
        this.lightSensorDefines.put("NO_MOON", String.valueOf(0.001f));
        this.lightSensorDefines.put("FULLMOON", String.valueOf(0.25f));
        this.lightSensorDefines.put("CLOUDY", String.valueOf(100.0f));
        this.lightSensorDefines.put("SUNRISE", String.valueOf(400.0f));
        this.lightSensorDefines.put("OVERCAST", String.valueOf(10000.0f));
        this.lightSensorDefines.put("SHADE", String.valueOf(20000.0f));
        this.lightSensorDefines.put("SUNLIGHT", String.valueOf(110000.0f));
        this.lightSensorDefines.put("SUNLIGHT_MAX", String.valueOf(120000.0f));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static Float photinusGetExifNullableFloat(android.media.ExifInterface exifInterface, String str) {
        String attribute = exifInterface.getAttribute(str);
        if (attribute == null || attribute.isEmpty()) {
            return null;
        }
        return Float.valueOf((float) exifInterface.getAttributeDouble(str, Double.NaN));
    }

    public void discard() {
        if (this.zeroValueCount > 0 || this.outOfRangeValues.size() > 0) {
            RecordService.getInstance().recordEvent(2, "sensorEx", "zeroValueCount", String.valueOf(this.zeroValueCount), "outOfRangeValues", Arrays.toString(this.outOfRangeValues.toArray()), "maxRange", String.valueOf(this.maxRange));
            this.outOfRangeValues.clear();
        }
        SensorManager sensorManager = this._sensorManager;
        if (sensorManager != null) {
            sensorManager.unregisterListener(this);
            this._sensorManager = null;
        }
    }

    public void getCameraExif(final Camera camera, APICallback<String> aPICallback) {
        try {
            this.photoExifCallback = aPICallback;
            AndroidClientConfig androidClientConfig = ToygerConfig.getInstance().getAndroidClientConfig();
            Upload upload = androidClientConfig != null ? androidClientConfig.getUpload() : null;
            if (upload == null || upload.photinusPicture) {
                boolean zIsNativePhotinusExDevice = ClientConfigUtil.isNativePhotinusExDevice();
                this.photinus.postDelayed(new Runnable() { // from class: com.dtf.face.photinus.PhotinusHelper.1
                    @Override // java.lang.Runnable
                    public void run() {
                        if (PhotinusHelper.this.photoExifCallback != null) {
                            JSONObject jSONObject = new JSONObject();
                            jSONObject.put(SSEManager.SDK_VERSION, (Object) ToygerConst.TOYGER_SDK_VERSION);
                            jSONObject.put("device-name", (Object) Build.MODEL);
                            jSONObject.put("data-source", (Object) "antfincloud-production-android-2");
                            PhotinusHelper.this.metaData = jSONObject.toJSONString();
                            PhotinusHelper.this.photoExifCallback.onSuccess(PhotinusHelper.this.metaData);
                        }
                        try {
                            camera.startPreview();
                        } catch (Throwable th) {
                            PhotinusHelper.this.photoExifCallback.onError("", Log.getStackTraceString(th), "stopPreviewError");
                        }
                        PhotinusHelper.this.photoExifCallback = null;
                    }
                }, zIsNativePhotinusExDevice ? 0L : 800L);
                if (zIsNativePhotinusExDevice) {
                    return;
                }
                camera.takePicture(null, null, new Camera.PictureCallback() { // from class: com.dtf.face.photinus.PhotinusHelper.2
                    @Override // android.hardware.Camera.PictureCallback
                    public void onPictureTaken(byte[] bArr, Camera camera2) {
                        try {
                            try {
                                try {
                                    PhotinusHelper.this.photinus.removeCallbacks(null);
                                } catch (Throwable th) {
                                    if (PhotinusHelper.this.photoExifCallback != null) {
                                        PhotinusHelper.this.photoExifCallback.onSuccess(PhotinusHelper.this.metaData);
                                    }
                                    try {
                                        camera2.startPreview();
                                    } catch (Throwable th2) {
                                        PhotinusHelper.this.photoExifCallback.onError("", Log.getStackTraceString(th2), "stopPreviewError");
                                        PhotinusHelper.this.photoExifCallback = null;
                                    }
                                    throw th;
                                }
                            } catch (Exception e) {
                                if (PhotinusHelper.this.photoExifCallback != null) {
                                    PhotinusHelper.this.photoExifCallback.onError(null, RecordService.getStackTraceString(e), null);
                                }
                                if (PhotinusHelper.this.photoExifCallback != null) {
                                    PhotinusHelper.this.photoExifCallback.onSuccess(PhotinusHelper.this.metaData);
                                }
                                camera2.startPreview();
                            }
                            if (PhotinusHelper.this.photoExifCallback == null) {
                                camera2.startPreview();
                                RecordService.getInstance().recordEvent(2, "onPictureTaken", RecordConst.LOG_ERR_MSG, "photoExifCallbackIsNull");
                                if (PhotinusHelper.this.photoExifCallback != null) {
                                    PhotinusHelper.this.photoExifCallback.onSuccess(PhotinusHelper.this.metaData);
                                }
                                try {
                                    camera2.startPreview();
                                    return;
                                } catch (Throwable th3) {
                                    PhotinusHelper.this.photoExifCallback.onError("", Log.getStackTraceString(th3), "stopPreviewError");
                                    PhotinusHelper.this.photoExifCallback = null;
                                    return;
                                }
                            }
                            File file = new File(PhotinusHelper.this.cacheFilePath, "probe.jpg");
                            FileOutputStream fileOutputStream = new FileOutputStream(file);
                            fileOutputStream.write(bArr);
                            fileOutputStream.close();
                            android.media.ExifInterface exifInterface = new android.media.ExifInterface(file.getAbsolutePath());
                            JSONObject jSONObject = new JSONObject();
                            jSONObject.put("iso-speed", (Object) PhotinusHelper.photinusGetExifNullableFloat(exifInterface, ExifInterface.TAG_ISO_SPEED_RATINGS));
                            jSONObject.put("exposure-time", (Object) PhotinusHelper.photinusGetExifNullableFloat(exifInterface, ExifInterface.TAG_EXPOSURE_TIME));
                            jSONObject.put("f-number", (Object) PhotinusHelper.photinusGetExifNullableFloat(exifInterface, ExifInterface.TAG_F_NUMBER));
                            jSONObject.put("brightness-value", (Object) PhotinusHelper.photinusGetExifNullableFloat(exifInterface, ExifInterface.TAG_BRIGHTNESS_VALUE));
                            jSONObject.put("horizontal-view-angle", (Object) Float.valueOf(camera2.getParameters().getHorizontalViewAngle()));
                            jSONObject.put("vertical-view-angle", (Object) Float.valueOf(camera2.getParameters().getVerticalViewAngle()));
                            jSONObject.put(SSEManager.SDK_VERSION, (Object) ToygerConst.TOYGER_SDK_VERSION);
                            jSONObject.put("light-sensor-config", (Object) PhotinusHelper.this.getSensorConfig());
                            jSONObject.put("device-name", (Object) Build.MODEL);
                            jSONObject.put("data-source", (Object) "antfincloud-production-android-2");
                            JSONObject jSONObject2 = new JSONObject();
                            for (String str : PhotinusHelper.S_PHOTINUS_EXTRA_EXI_FTAGS) {
                                String attribute = exifInterface.getAttribute(str);
                                if (attribute != null && !attribute.isEmpty()) {
                                    jSONObject2.put(str, (Object) attribute);
                                }
                            }
                            if (!jSONObject2.containsKey(ExifInterface.TAG_DATETIME)) {
                                jSONObject2.put(ExifInterface.TAG_DATETIME, (Object) new SimpleDateFormat("yyyy:MM:dd HH:mm:ss", Locale.US).format(new Date()));
                            }
                            jSONObject.put("extra-exif", (Object) jSONObject2);
                            PhotinusHelper.this.metaData = jSONObject.toJSONString();
                            if (file.exists() && file.isFile()) {
                                file.delete();
                            }
                            if (PhotinusHelper.this.photoExifCallback != null) {
                                PhotinusHelper.this.photoExifCallback.onSuccess(PhotinusHelper.this.metaData);
                            }
                            camera2.startPreview();
                        } catch (Throwable th4) {
                            PhotinusHelper.this.photoExifCallback.onError("", Log.getStackTraceString(th4), "stopPreviewError");
                            PhotinusHelper.this.photoExifCallback = null;
                        }
                    }
                });
                return;
            }
            if (this.photoExifCallback != null) {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put(SSEManager.SDK_VERSION, (Object) ToygerConst.TOYGER_SDK_VERSION);
                jSONObject.put("device-name", (Object) Build.MODEL);
                jSONObject.put("data-source", (Object) "antfincloud-production-android-2");
                String jSONString = jSONObject.toJSONString();
                this.metaData = jSONString;
                this.photoExifCallback.onSuccess(jSONString);
            }
        } catch (Throwable th) {
            this.photinus.removeCallbacks(null);
            APICallback<String> aPICallback2 = this.photoExifCallback;
            if (aPICallback2 != null) {
                aPICallback2.onError(null, RecordService.getStackTraceString(th), null);
            }
        }
    }

    public float getReading() {
        return this._currentLightSensorValue;
    }

    public int getSensorAccuracy() {
        return this.accuracy;
    }

    public String getSensorConfig() {
        return MiscUtil.object2Json(this.lightSensorDefines);
    }

    public boolean isReady() {
        return this.isReady;
    }

    @Override // android.hardware.SensorEventListener
    public void onAccuracyChanged(Sensor sensor, int i) {
        this.accuracy = i;
        if (!this.lightSensorDefines.containsKey("SENSOR_INFO")) {
            this.lightSensorDefines.put("SENSOR_INFO", sensor.toString());
        }
        this.lightSensorDefines.put("SENSOR_ACCURACY", String.valueOf(i));
        if (i < 3) {
            RecordService.getInstance().recordEvent(2, "sensorEx", "accuracy", String.valueOf(i));
        }
    }

    @Override // android.hardware.SensorEventListener
    public void onSensorChanged(SensorEvent sensorEvent) {
        this.isReady = true;
        if (sensorEvent.sensor.getType() == 5) {
            float f = sensorEvent.values[0];
            this._currentLightSensorValue = f;
            if (f == 0.0f) {
                this.zeroValueCount++;
            }
            float f2 = this.maxRange;
            if (f2 <= 0.0f || f <= f2) {
                return;
            }
            this.outOfRangeValues.add(Float.valueOf(f));
        }
    }
}
