package com.dtf.face.config;

import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.dtf.face.ToygerConfig;
import com.dtf.face.ToygerConst;
import com.dtf.face.config.WishConfig;
import com.dtf.face.log.RecordConst;
import com.dtf.face.log.RecordService;
import com.dtf.face.utils.ClientConfigUtil;
import com.dtf.face.utils.ResourceUtil;
import com.dtf.toyger.base.face.ToygerFaceAlgorithmConfig;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes.dex */
public class ToygerExtConfig {
    private static void addActionCaptureConfig(JSONArray jSONArray, JSONArray jSONArray2) {
        if (jSONArray == null || jSONArray2 == null) {
            return;
        }
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        Boolean bool = Boolean.TRUE;
        jSONObject2.put("videoCapture", (Object) bool);
        jSONObject2.put("videoFrameCount", (Object) 33);
        jSONObject2.put("videoEvidence", (Object) bool);
        int i = 0;
        while (true) {
            if (i >= jSONArray2.size()) {
                break;
            }
            String string = jSONArray2.getString(i);
            if (ToygerFaceAlgorithmConfig.ZFACE_BLINK_LIVENESS.equals(string)) {
                jSONObject.put(string, (Object) jSONObject2);
                break;
            } else {
                i++;
                if (i == jSONObject.size()) {
                    jSONObject.put(jSONArray2.getString(0), (Object) jSONObject2);
                }
            }
        }
        jSONArray.add(jSONObject);
    }

    public static void checkProtocol() {
        AndroidClientConfig androidClientConfig;
        Upload upload;
        JSONArray jSONArray;
        JSONArray jSONArray2;
        checkVideoProtocol();
        if (ToygerConfig.getInstance().isClientOpenVideo() && ClientConfigUtil.enablePictureCapture() && (androidClientConfig = ToygerConfig.getInstance().getAndroidClientConfig()) != null && (upload = androidClientConfig.getUpload()) != null) {
            JSONArray jSONArray3 = upload.captureConfig;
            if (jSONArray3 == null || jSONArray3.size() == 0) {
                upload.captureConfig = new JSONArray();
                if (androidClientConfig.getAlgorithm() != null) {
                    jSONArray = androidClientConfig.getAlgorithm().getJSONArray("liveness_combination");
                    jSONArray2 = androidClientConfig.getAlgorithm().getJSONArray("liveness_combination_retries");
                } else {
                    jSONArray = null;
                    jSONArray2 = null;
                }
                if (jSONArray == null || jSONArray.size() == 0) {
                    jSONArray = new JSONArray();
                    jSONArray.add(ToygerFaceAlgorithmConfig.ZFACE_BLINK_LIVENESS);
                }
                addActionCaptureConfig(upload.captureConfig, jSONArray);
                for (int i = 0; i < jSONArray2.size(); i++) {
                    JSONArray jSONArray4 = jSONArray2.getJSONArray(i);
                    if (jSONArray4.size() > 0) {
                        addActionCaptureConfig(upload.captureConfig, jSONArray4);
                    }
                }
            } else {
                for (int i2 = 0; i2 < upload.captureConfig.size(); i2++) {
                    JSONObject jSONObject = upload.captureConfig.getJSONObject(i2);
                    boolean booleanValue = false;
                    boolean booleanValue2 = false;
                    boolean zEquals = false;
                    for (String str : jSONObject.keySet()) {
                        JSONObject jSONObject2 = jSONObject.getJSONObject(str);
                        zEquals = ToygerFaceAlgorithmConfig.ZFACE_BLINK_LIVENESS.equals(str);
                        booleanValue = jSONObject2.getBooleanValue("videoEvidence");
                        booleanValue2 = jSONObject2.getBooleanValue("videoCapture");
                        if (booleanValue && booleanValue2) {
                            break;
                        }
                    }
                    if (!booleanValue || !booleanValue2) {
                        if (zEquals) {
                            JSONObject jSONObject3 = jSONObject.getJSONObject(ToygerFaceAlgorithmConfig.ZFACE_BLINK_LIVENESS);
                            Boolean bool = Boolean.TRUE;
                            jSONObject3.put("videoEvidence", (Object) bool);
                            jSONObject3.put("videoCapture", (Object) bool);
                        } else {
                            JSONObject jSONObject4 = jSONObject.getJSONObject(jSONObject.keySet().iterator().next());
                            Boolean bool2 = Boolean.TRUE;
                            jSONObject4.put("videoEvidence", (Object) bool2);
                            jSONObject4.put("videoCapture", (Object) bool2);
                        }
                    }
                }
            }
        }
        AndroidClientConfig androidClientConfig2 = ToygerConfig.getInstance().getAndroidClientConfig();
        if (androidClientConfig2 == null || androidClientConfig2.getUpload() == null || !androidClientConfig2.getUpload().photinusVideo) {
            return;
        }
        Upload upload2 = androidClientConfig2.getUpload();
        JSONObject algorithm = androidClientConfig2.getAlgorithm();
        if (algorithm != null) {
            JSONArray jSONArray5 = algorithm.getJSONArray("photinus_colours");
            if (jSONArray5 == null || jSONArray5.size() == 0) {
                upload2.photinusVideo = false;
                RecordService recordService = RecordService.getInstance();
                String[] strArr = new String[2];
                strArr[0] = "msg";
                strArr[1] = jSONArray5 == null ? "photinusColoursIsNull" : "photinusColoursIsEmpty";
                recordService.recordEvent(4, "randomPhotinus", strArr);
                return;
            }
            for (int i3 = 0; i3 < jSONArray5.size(); i3++) {
                try {
                    JSONArray jSONArray6 = jSONArray5.getJSONArray(i3);
                    if (jSONArray6 != null && jSONArray6.size() != 0) {
                        Iterator<Object> it = jSONArray6.iterator();
                        while (it.hasNext()) {
                            if (!ResourceUtil.isValidColor(String.valueOf(it.next()))) {
                                upload2.photinusVideo = false;
                                RecordService.getInstance().recordEvent(4, "randomPhotinus", RecordConst.LOG_ERR_MSG, "invalidColor");
                                return;
                            }
                        }
                    }
                    upload2.photinusVideo = false;
                    RecordService.getInstance().recordEvent(4, "randomPhotinus", "msg", "colorsArrayIsNull");
                    return;
                } catch (Throwable th) {
                    RecordService.getInstance().recordException(th);
                    upload2.photinusVideo = false;
                    return;
                }
            }
        }
    }

    private static void checkVideoProtocol() {
        JSONArray jSONArray;
        AndroidClientConfig androidClientConfig = ToygerConfig.getInstance().getAndroidClientConfig();
        if (androidClientConfig == null || androidClientConfig.getUpload() == null || (jSONArray = androidClientConfig.getUpload().captureConfig) == null || jSONArray.size() <= 0) {
            return;
        }
        for (int i = 0; i < jSONArray.size(); i++) {
            JSONObject jSONObject = jSONArray.getJSONObject(i);
            Iterator<String> it = jSONObject.keySet().iterator();
            while (it.hasNext()) {
                if (jSONObject.getJSONObject(it.next()).getBooleanValue("videoCapture")) {
                    ToygerConfig.getInstance().setServerOpenVideo(true);
                    return;
                }
            }
        }
    }

    public static String checkWishProtocol(WishConfig wishConfig, Protocol protocol, String str) {
        if (wishConfig == null) {
            return null;
        }
        List<WishConfig.WishContent> list = wishConfig.wishContent;
        if (list == null || list.size() == 0) {
            RecordService.getInstance().recordEvent(2, "protocolContent", "protocolContent", "wishContent null", "protocol", str);
            return ToygerConst.ZcodeConstants.ZCODE_NET_INIT_ERROR;
        }
        for (int i = 0; i < list.size(); i++) {
            if (list.get(i) == null || list.get(i).content.size() == 0) {
                RecordService.getInstance().recordEvent(2, "protocolContent", "protocolContent", "wishContent item null", "protocol", str);
                return ToygerConst.ZcodeConstants.ZCODE_NET_INIT_ERROR;
            }
            WishConfig.WishContent wishContent = list.get(i);
            if (!WishConfig.WISH_MODE_READ.equals(wishContent.recognizeType) && !WishConfig.WISH_MODE_QA.equals(wishContent.recognizeType) && !WishConfig.WISH_MODE_CODE.equals(wishContent.recognizeType) && !WishConfig.WISH_MODE_REGISTER.equals(wishContent.recognizeType)) {
                RecordService.getInstance().recordEvent(2, "protocolContent", "protocolContent", "wishContent invalid type", "protocol", str);
                return ToygerConst.ZcodeConstants.ZCODE_NET_INIT_ERROR;
            }
        }
        if (protocol.protocolContent.androidvoicecfg != null) {
            return null;
        }
        RecordService.getInstance().recordEvent(2, "protocolContent", "protocolContent", "wishContent voice null", "protocol", str);
        return ToygerConst.ZcodeConstants.ZCODE_NET_INIT_ERROR;
    }
}
