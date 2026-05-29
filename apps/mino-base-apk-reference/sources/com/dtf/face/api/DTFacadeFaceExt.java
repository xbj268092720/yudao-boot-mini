package com.dtf.face.api;

import android.content.Context;
import android.content.Intent;
import com.dtf.face.ToygerConfig;
import com.dtf.face.ToygerPresenter;
import com.dtf.face.ToygerResponse;
import com.dtf.face.WorkState;
import com.dtf.face.ZIMFinallImage;
import com.dtf.face.entity.OCRResultCallBack;
import com.dtf.face.log.RecordService;
import com.dtf.face.security.SecurityExt;
import com.dtf.face.sms.verify.DTFSMSFacade;
import com.dtf.face.verify.ISMSResultCallback;
import com.dtf.face.verify.IVerifyResultCallBack;
import com.dtf.toyger.base.HandlerThreadPool;
import com.dtf.toyger.base.algorithm.Toyger;
import java.util.ArrayList;
import java.util.HashMap;

/* loaded from: classes.dex */
public class DTFacadeFaceExt {
    public static String getFaceGuardVersion() {
        return SecurityExt.getFaceGuardVersion();
    }

    public static void init() {
        try {
            Toyger.loadLibrary(ToygerConfig.getInstance().getContext());
            HandlerThreadPool.clear();
        } catch (Throwable th) {
            RecordService.getInstance().recordException(th);
        }
    }

    public static void initCallBack(final DTFacade dTFacade, HashMap<String, String> map, Intent intent) {
        try {
            ToygerConfig.getInstance().setOcrResultCallback(new OCRResultCallBack());
            if (map != null) {
                if (map.containsKey("ext_params_key_use_video") && "true".equals(map.get("ext_params_key_use_video"))) {
                    ToygerConfig.getInstance().setClientOpenVideo(true);
                } else {
                    ToygerConfig.getInstance().setClientOpenVideo(false);
                }
            }
            ToygerPresenter.getInstance().setZimRetCallback(new IVerifyResultCallBack() { // from class: com.dtf.face.api.DTFacadeFaceExt.1
                @Override // com.dtf.face.verify.IVerifyResultCallBack
                public void sendResAndExit(String str, String str2) {
                    try {
                        DTFSMSFacade.updateSMSCallback(new ISMSResultCallback() { // from class: com.dtf.face.api.DTFacadeFaceExt.1.1
                            @Override // com.dtf.face.verify.ISMSResultCallback
                            public IDTUIListener getUiCustomListener() {
                                return ToygerConfig.getInstance().getUiCustomListener();
                            }

                            @Override // com.dtf.face.verify.ISMSResultCallback
                            public void sendResponse(String str3, String str4) {
                                dTFacade.sendResponse(str3, str4);
                            }
                        });
                        if (DTFSMSFacade.verify(ToygerConfig.getInstance().getContext(), str, str2, ToygerConfig.getInstance().getZimId(), (Intent) null)) {
                            return;
                        }
                        dTFacade.sendResponse(ToygerConfig.getInstance().getZimId(), str);
                    } catch (Throwable unused) {
                        dTFacade.sendResponse(ToygerConfig.getInstance().getZimId(), str);
                    }
                }
            });
        } catch (Throwable th) {
            RecordService.getInstance().recordException(th);
        }
    }

    public static void initOthers(Context context, boolean z) {
        try {
            SecurityExt.initFG(context, z);
        } catch (Throwable th) {
            RecordService.getInstance().recordException(th);
        }
    }

    public static void initWorkState() {
        try {
            ZIMFinallImage.getInstance().clean();
            ToygerPresenter.getInstance().setWorkState(WorkState.INIT);
        } catch (Throwable th) {
            RecordService.getInstance().recordException(th);
        }
    }

    public static void release() {
        try {
            HandlerThreadPool.clear();
            ZIMFinallImage.getInstance().release();
        } catch (Throwable th) {
            RecordService.getInstance().recordException(th);
        }
    }

    public static void updateResult(DTResponse dTResponse) {
        try {
            dTResponse.lastBitmap = ToygerResponse.getInstance().lastBitmap;
            if (ToygerConfig.getInstance().isClientOpenVideo()) {
                dTResponse.videoFilePath = ToygerResponse.getInstance().videoFilePath;
            }
            dTResponse.bitmap = ToygerResponse.getInstance().bitmap;
            if (ToygerResponse.getInstance().faceImageContent != null && ToygerResponse.getInstance().faceImageContent.size() > 0) {
                ArrayList arrayList = new ArrayList();
                dTResponse.faceImageContent = arrayList;
                arrayList.addAll(ToygerResponse.getInstance().faceImageContent);
            }
            if (ToygerConfig.getInstance().isOcrEnabled()) {
                dTResponse.ocrFrontBitmap = ToygerResponse.getInstance().ocrFrontBitmap;
                dTResponse.ocrBackBitmap = ToygerResponse.getInstance().ocrBackBitmap;
            }
            if (ToygerResponse.getInstance().extInfo != null && ToygerResponse.getInstance().extInfo.size() > 0) {
                HashMap map = new HashMap();
                dTResponse.extInfo = map;
                map.putAll(ToygerResponse.getInstance().extInfo);
            }
            ToygerResponse.getInstance().release();
        } catch (Throwable th) {
            RecordService.getInstance().recordException(th);
        }
    }
}
