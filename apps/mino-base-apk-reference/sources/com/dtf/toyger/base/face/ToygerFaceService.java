package com.dtf.toyger.base.face;

import android.content.Context;
import android.graphics.Bitmap;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import android.text.TextUtils;
import androidx.exifinterface.media.ExifInterface;
import com.alibaba.fastjson.JSONObject;
import com.alipay.sdk.m.w.a;
import com.alipay.zoloz.toyger.SgomInfoManager;
import com.alipay.zoloz.toyger.algorithm.Astro;
import com.alipay.zoloz.toyger.blob.FaceDataFrameInfo;
import com.dtf.face.ToygerConst;
import com.dtf.face.log.RecordConst;
import com.dtf.face.log.RecordService;
import com.dtf.face.network.APICallback;
import com.dtf.face.thread.ThreadControl;
import com.dtf.face.utils.MiscUtil;
import com.dtf.face.utils.ModelDownloadUtil;
import com.dtf.toyger.base.HandlerThreadPool;
import com.dtf.toyger.base.ToygerAttr;
import com.dtf.toyger.base.algorithm.TGDepthFrame;
import com.dtf.toyger.base.algorithm.TGFrame;
import com.dtf.toyger.base.algorithm.TGSensorFrame;
import com.dtf.toyger.base.algorithm.Toyger;
import com.dtf.toyger.base.algorithm.ToygerCameraConfig;
import com.dtf.toyger.base.algorithm.ToygerCommonConfig;
import com.dtf.toyger.base.algorithm.ToygerConfig;
import faceverify.a0;
import faceverify.b0;
import faceverify.g0;
import faceverify.k0;
import java.io.InputStream;
import java.lang.Thread;
import java.nio.ByteBuffer;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.LinkedBlockingDeque;
import java.util.concurrent.Semaphore;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java2jni_do_not_delete_this.java2jni_do_not_delete_this_library_zkfv_1tj;
import xnn.DynamicLibUtil;
import xnn.XNNWrapper;

/* loaded from: classes.dex */
public class ToygerFaceService extends a0<ToygerFaceCallback, ToygerFaceState, ToygerFaceAttr, ToygerFaceInfo, ToygerFaceAlgorithmConfig> {
    public static final String KEY_TOYGER_ACTION_TYPE = "toyger_action";
    public static final String KEY_TOYGER_DEPTH_FRAME = "toyger_depth_frame";
    public static final String KEY_TOYGER_FRAME = "toyger_frame";
    public static final String KEY_TOYGER_TIME_CONSUMING = "toygerTimeConsuming";
    public static final String KEY_TOYGER_UID = "uid";
    private static final int QUEUE_LENGTH = 1;
    private static final String TOYGER_ACTION_DEREG = "dereg";
    private static final String TOYGER_ACTION_LOCAL_MATCHING = "local";
    private static final String TOYGER_ACTION_REGISTER = "register";
    private static final String TOYGER_ACTION_REMOTE_MATCHING = "remote";
    public static int TOYGER_CALLBACK_CODE_LOG = 0;
    public static int TOYGER_CALLBACK_CODE_UPDATE = 1;
    public static final int TOYGER_EVENT_INTERRUPT = 1;
    public static final int TOYGER_EVENT_RESUME = 2;
    private static final int TOYGER_LOGLEVEL_SAVE = 2;
    private static String licenses;
    private static long totalDropFrame;
    private static long totalFrame;
    private static long totalProcessFrame;
    private static Boolean toygerIsBusy;
    private FaceBlobManager blobManager;
    private ToygerRunnable cacheRunnable;
    private ByteBuffer depthImageBuffer;
    private ByteBuffer irImageBuffer;
    private String previewTrace;
    private ByteBuffer rgbImagebuffer;
    private HashMap<Integer, Double> frameSizeMap = new HashMap<>(3);
    private ToygerFaceAttr fppAttr = new ToygerFaceAttr();
    private HashMap<String, Object> callBackObject = new HashMap<>();
    private HandlerThread mProcessThread = null;
    private HandlerThread mSensorThread = null;
    private HandlerThread mCallbackThread = null;
    private Handler mCallbackThreadHandler = null;
    private Handler mProcessThreadHandler = null;
    private Handler mSensorThreadHandler = null;
    private final BlockingQueue<TGSensorFrame> mSensorQueue = new LinkedBlockingDeque(1);
    private final FrameProcessor mFrameProcessor = new FrameProcessor();
    private final AtomicBoolean mSensorRunning = new AtomicBoolean(false);
    private final AtomicBoolean mImageProcessing = new AtomicBoolean(false);
    private final Semaphore semaphore = new Semaphore(1);
    private float[] cacheGyroData = null;
    private float[] cacheRotationData = null;
    private long cacheTimeStamp = 0;
    public boolean initResult = false;
    private boolean localMatching = false;
    private String cacheUid = null;
    private String cacheToken = null;
    private Context cacheContext = null;
    private String cacheCommand = null;
    private String cacheIfaaMsg = null;
    private String faceStateSignature = null;
    private String faceAttrSignature = null;
    private String tgFrameSignature = null;
    private boolean isMirror = false;
    private ToygerFaceAlgorithmConfig faceAlgConfig = null;
    private boolean enableVideoCapture = false;
    private AtomicBoolean processStop = new AtomicBoolean(false);

    /* renamed from: com.dtf.toyger.base.face.ToygerFaceService$13, reason: invalid class name */
    public class AnonymousClass13 implements Runnable {
        public final /* synthetic */ ToygerFaceAttr val$attr;
        public final /* synthetic */ TGFrame val$frame;

        public AnonymousClass13(TGFrame tGFrame, ToygerFaceAttr toygerFaceAttr) {
            this.val$frame = tGFrame;
            this.val$attr = toygerFaceAttr;
        }

        @Override // java.lang.Runnable
        public void run() throws NoSuchAlgorithmException {
            MessageDigest messageDigest;
            System.currentTimeMillis();
            StringBuilder sb = new StringBuilder();
            try {
                messageDigest = MessageDigest.getInstance("MD5");
                try {
                    messageDigest.update(this.val$frame.data);
                } catch (NoSuchAlgorithmException unused) {
                }
            } catch (NoSuchAlgorithmException unused2) {
                messageDigest = null;
            }
            if (messageDigest != null) {
                for (byte b : messageDigest.digest()) {
                    sb.append(String.format("%02X", Byte.valueOf(b)));
                }
            }
            String lowerCase = sb.toString().toLowerCase();
            String str = HandlerThreadPool.result_image_frame_recently_hash;
            if (str == null || !str.equals(lowerCase)) {
                HandlerThreadPool.result_image_frame_recently_hash = lowerCase;
                HandlerThreadPool.result_image_frame_hash.add(lowerCase);
                TGFrame tGFrame = this.val$frame;
                Bitmap bitmapA = new k0().a(tGFrame, tGFrame.width, true ^ ToygerFaceService.this.isMirror);
                FaceDataFrameInfo.info_cache_bak = lowerCase;
                ToygerFaceAttr toygerFaceAttr = new ToygerFaceAttr(this.val$attr, ToygerFaceService.this.isMirror);
                if (ToygerFaceService.this.mToygerCallback != null) {
                    ((ToygerFaceCallback) ToygerFaceService.this.mToygerCallback).onHighQualityFrame(bitmapA, toygerFaceAttr);
                }
            }
        }
    }

    /* renamed from: com.dtf.toyger.base.face.ToygerFaceService$14, reason: invalid class name */
    public class AnonymousClass14 implements Runnable {
        public final /* synthetic */ Map val$extIno;
        public final /* synthetic */ List val$infos;

        /* renamed from: com.dtf.toyger.base.face.ToygerFaceService$14$1, reason: invalid class name */
        public class AnonymousClass1 implements Runnable {
            public final /* synthetic */ byte[] val$content;
            public final /* synthetic */ Map val$extInfo;
            public final /* synthetic */ int val$finalResult;
            public final /* synthetic */ byte[] val$key;

            public AnonymousClass1(byte[] bArr, Map map, int i, byte[] bArr2) {
                this.val$key = bArr;
                this.val$extInfo = map;
                this.val$finalResult = i;
                this.val$content = bArr2;
            }

            @Override // java.lang.Runnable
            public void run() {
                ((ToygerFaceCallback) ToygerFaceService.this.mToygerCallback).onEncodeFaceInfo(AnonymousClass14.this.val$infos, new APICallback<String>() { // from class: com.dtf.toyger.base.face.ToygerFaceService.14.1.1
                    @Override // com.dtf.face.network.APICallback
                    public void onError(String str, String str2, String str3) {
                        RecordService.getInstance().recordEvent(4, "ToygerCompletedError", "status", "New", RecordConst.LOG_ERR_MSG, str2, RecordConst.LOG_ERR_CODE, str);
                        ToygerFaceCallback toygerFaceCallback = (ToygerFaceCallback) ToygerFaceService.this.mToygerCallback;
                        AnonymousClass1 anonymousClass1 = AnonymousClass1.this;
                        toygerFaceCallback.onComplete(anonymousClass1.val$finalResult, anonymousClass1.val$content, anonymousClass1.val$key, ToygerFaceService.this.blobManager.isUTF8());
                    }

                    @Override // com.dtf.face.network.APICallback
                    public void onSuccess(final String str) {
                        if (ToygerFaceService.this.mProcessThreadHandler != null) {
                            if (str == null) {
                                str = "";
                            }
                            ToygerFaceService.this.mProcessThreadHandler.post(new Runnable() { // from class: com.dtf.toyger.base.face.ToygerFaceService.14.1.1.1
                                @Override // java.lang.Runnable
                                public void run() {
                                    try {
                                        String strUpdateState = Toyger.updateState(str, 100);
                                        String strUpdateState2 = Toyger.updateState("", 101);
                                        AnonymousClass1 anonymousClass1 = AnonymousClass1.this;
                                        byte[] bArrBase64Decode = anonymousClass1.val$key;
                                        if (ToygerFaceService.this.mToygerCallback != null) {
                                            if (!TextUtils.isEmpty(ToygerFaceService.this.previewTrace)) {
                                                AnonymousClass1 anonymousClass12 = AnonymousClass1.this;
                                                anonymousClass12.val$extInfo.put(a0.KEY_PREVIEW_TRACE, ToygerFaceService.this.previewTrace);
                                            }
                                            if (!TextUtils.isEmpty(strUpdateState2)) {
                                                AnonymousClass1.this.val$extInfo.put(a0.KEY_COLLECT_SIG, strUpdateState);
                                                AnonymousClass1.this.val$extInfo.put(a0.KEY_CONTENT_SIG, strUpdateState2);
                                                bArrBase64Decode = MiscUtil.base64Decode(strUpdateState2);
                                            }
                                            RecordService.getInstance().recordEvent(4, "ToygerCompleted", "status", "New");
                                            ((ToygerFaceCallback) ToygerFaceService.this.mToygerCallback).onEncryptUploadInfo(AnonymousClass1.this.val$extInfo);
                                            ToygerFaceCallback toygerFaceCallback = (ToygerFaceCallback) ToygerFaceService.this.mToygerCallback;
                                            AnonymousClass1 anonymousClass13 = AnonymousClass1.this;
                                            toygerFaceCallback.onComplete(anonymousClass13.val$finalResult, anonymousClass13.val$content, bArrBase64Decode, ToygerFaceService.this.blobManager.isUTF8());
                                        }
                                    } catch (Throwable th) {
                                        RecordService.getInstance().recordEvent(4, "ToygerCompletedError", "status", "New", RecordConst.LOG_ERR_MSG, RecordService.getStackTraceString(th));
                                        ToygerFaceCallback toygerFaceCallback2 = (ToygerFaceCallback) ToygerFaceService.this.mToygerCallback;
                                        AnonymousClass1 anonymousClass14 = AnonymousClass1.this;
                                        toygerFaceCallback2.onComplete(anonymousClass14.val$finalResult, anonymousClass14.val$content, anonymousClass14.val$key, ToygerFaceService.this.blobManager.isUTF8());
                                    }
                                }
                            });
                        }
                    }
                });
            }
        }

        public AnonymousClass14(List list, Map map) {
            this.val$infos = list;
            this.val$extIno = map;
        }

        @Override // java.lang.Runnable
        public void run() throws NoSuchAlgorithmException {
            MessageDigest messageDigest;
            ((ToygerFaceCallback) ToygerFaceService.this.mToygerCallback).onEncodeLoading();
            SgomInfoManager.updateSgomInfo(1196460533, null);
            System.currentTimeMillis();
            Astro.sub_message_channel_ack(((ToygerFaceInfo) this.val$infos.get(0)).frame.data, ((ToygerFaceInfo) this.val$infos.get(0)).frame.data.length);
            SgomInfoManager.updateSgomInfo(-1178656689, null);
            StringBuilder sb = new StringBuilder();
            try {
                messageDigest = MessageDigest.getInstance("MD5");
                try {
                    messageDigest.update(((ToygerFaceInfo) this.val$infos.get(0)).frame.data);
                } catch (NoSuchAlgorithmException unused) {
                }
            } catch (NoSuchAlgorithmException unused2) {
                messageDigest = null;
            }
            if (messageDigest != null) {
                for (byte b : messageDigest.digest()) {
                    sb.append(String.format("%02X", Byte.valueOf(b)));
                }
            }
            String lowerCase = sb.toString().toLowerCase();
            HandlerThreadPool.result_image_frame_hash.add(lowerCase);
            FaceDataFrameInfo.info_cache = lowerCase;
            SgomInfoManager.updateSgomInfo(-67947074, null);
            ToygerFaceService.this.blobManager.isMirror = ToygerFaceService.this.isMirror;
            HashMap map = new HashMap();
            if (this.val$extIno != null) {
                map.putAll(map);
            }
            byte[] bArrGenerateBlob = ToygerFaceService.this.blobManager.generateBlob(this.val$infos, map);
            SgomInfoManager.updateSgomInfo(1127347459, null);
            byte[] key = ToygerFaceService.this.blobManager.getKey();
            long unused3 = ToygerFaceService.totalDropFrame = 0L;
            long unused4 = ToygerFaceService.totalProcessFrame = 0L;
            long unused5 = ToygerFaceService.totalFrame = 0L;
            if (ToygerFaceService.this.mToygerCallback != null) {
                int iIntValue = 0;
                for (int i = 0; i < HandlerThreadPool.check_raw_frame_result.size(); i++) {
                    iIntValue += HandlerThreadPool.check_raw_frame_result.get(i).intValue();
                }
                int iIntValue2 = iIntValue;
                for (int i2 = 0; i2 < HandlerThreadPool.check_image_frame_result.size(); i2++) {
                    iIntValue2 += HandlerThreadPool.check_image_frame_result.get(i2).intValue();
                }
                Astro.sub_message_channel_init();
                FaceDataFrameInfo.info_cache = String.valueOf(iIntValue2) + "." + SgomInfoManager.isSELinuxEnforcing();
                SgomInfoManager.updateSgomInfo(429088411, null);
                HandlerThreadPool.clear();
                ThreadControl.runOnMultiThread(new AnonymousClass1(key, map, iIntValue2, bArrGenerateBlob));
            }
        }
    }

    /* renamed from: com.dtf.toyger.base.face.ToygerFaceService$4, reason: invalid class name */
    public class AnonymousClass4 extends ToygerRunnable {
        public AnonymousClass4(List list, TGDepthFrame tGDepthFrame, ToygerAttr toygerAttr) {
            super(list, tGDepthFrame, toygerAttr);
        }

        @Override // com.dtf.toyger.base.face.ToygerRunnable, java.lang.Runnable
        public void run() {
            try {
                super.run();
            } catch (Throwable th) {
                RecordService.getInstance().recordEvent(4, "ToygerError", RecordConst.LOG_ERR_MSG, RecordService.getStackTraceString(th));
            }
            ToygerFaceService.this.mImageProcessing.set(false);
        }
    }

    /* renamed from: com.dtf.toyger.base.face.ToygerFaceService$5, reason: invalid class name */
    public class AnonymousClass5 implements Runnable {
        public final /* synthetic */ List val$tgFrames;

        public AnonymousClass5(List list) {
            this.val$tgFrames = list;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (ToygerFaceService.this.processStop.get()) {
                return;
            }
            int iCalculateNeedSize = (int) ToygerFaceService.this.calculateNeedSize((TGFrame) this.val$tgFrames.get(0), null);
            ByteBuffer byteBuffer = ((TGFrame) this.val$tgFrames.get(0)).byteBuffer;
            if (byteBuffer != null) {
                ByteBuffer byteBufferAllocData = Toyger.allocData(iCalculateNeedSize);
                int iLimit = byteBuffer.limit();
                int iMin = Math.min(iLimit, iCalculateNeedSize);
                byteBufferAllocData.rewind();
                if (iLimit == iCalculateNeedSize) {
                    byteBufferAllocData.put(byteBuffer);
                } else {
                    byteBufferAllocData.put(byteBuffer.array(), 0, iMin);
                }
                byteBufferAllocData.rewind();
                Toyger.processSkipImage((TGFrame) this.val$tgFrames.get(0), byteBufferAllocData);
                Toyger.releaseData(byteBufferAllocData);
            }
        }
    }

    static {
        java2jni_do_not_delete_this_library_zkfv_1tj.loadLibrary();
        toygerIsBusy = Boolean.FALSE;
        totalFrame = 0L;
        totalProcessFrame = 0L;
        totalDropFrame = 0L;
    }

    private FaceBlobManager blobManagerByExtInfo(Map<String, Object> map, ToygerFaceBlobConfig toygerFaceBlobConfig) {
        FaceBlobManagerJson faceBlobManagerJson;
        try {
            faceBlobManagerJson = new FaceBlobManagerJson(toygerFaceBlobConfig, map.containsKey(a0.KEY_ENABLE_ENCUP) ? ((Boolean) map.get(a0.KEY_ENABLE_ENCUP)).booleanValue() : true, (ToygerFaceCallback) this.mToygerCallback);
        } catch (Throwable th) {
            RecordService.getInstance().recordEvent(4, "ToygerInit", "status", "false", RecordConst.LOG_ERR_MSG, RecordService.getStackTraceString(th));
            faceBlobManagerJson = null;
        }
        faceBlobManagerJson.compressFormat = toygerFaceBlobConfig.uploadImageType;
        faceBlobManagerJson.compressRate = toygerFaceBlobConfig.upload_compress_rate;
        return faceBlobManagerJson;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public double calculateNeedSize(TGFrame tGFrame, TGDepthFrame tGDepthFrame) {
        double d;
        double d2 = -1.0d;
        Double dValueOf = Double.valueOf(-1.0d);
        if (tGFrame != null) {
            dValueOf = this.frameSizeMap.get(Integer.valueOf(tGFrame.frameMode));
        }
        if (tGDepthFrame != null) {
            dValueOf = this.frameSizeMap.get(7);
        }
        if (dValueOf != null) {
            return dValueOf.doubleValue();
        }
        if (tGFrame != null) {
            double d3 = tGFrame.width * tGFrame.height;
            if (tGFrame.frameType != 2) {
                switch (tGFrame.frameMode) {
                    case 0:
                        d = 1.5d;
                        break;
                    case 1:
                    case 3:
                        d = 4.0d;
                        break;
                    case 2:
                    case 4:
                        d = 3.0d;
                        break;
                    case 5:
                        d = 1.0d;
                        break;
                    case 6:
                        d = 2.0d;
                        break;
                    default:
                        d = 0.0d;
                        break;
                }
                double d4 = d3 * d;
                dValueOf = new Double(d4);
                d2 = d4;
            }
            this.frameSizeMap.put(Integer.valueOf(tGFrame.frameMode), dValueOf);
        }
        if (tGDepthFrame == null) {
            return d2;
        }
        double d5 = tGDepthFrame.width * tGDepthFrame.height * 2.0d;
        this.frameSizeMap.put(7, new Double(d5));
        return d5;
    }

    private String collectionStringFromBlobConfig(ToygerFaceBlobConfig toygerFaceBlobConfig) {
        String strConcat = "";
        if (toygerFaceBlobConfig.collection != null) {
            for (int i = 0; i < toygerFaceBlobConfig.collection.size(); i++) {
                strConcat = strConcat.length() > 0 ? strConcat.concat("#").concat(toygerFaceBlobConfig.collection.get(i)) : toygerFaceBlobConfig.collection.get(i);
            }
        }
        return strConcat;
    }

    private String combinationRetryStringFromFaceAlgorithm(ToygerFaceAlgorithmConfig toygerFaceAlgorithmConfig) {
        String strConcat = "";
        for (int i = 0; i < toygerFaceAlgorithmConfig.liveness_combination_retries.size(); i++) {
            String strConcat2 = "";
            for (int i2 = 0; i2 < toygerFaceAlgorithmConfig.liveness_combination_retries.get(i).size(); i2++) {
                strConcat2 = strConcat2.length() > 0 ? strConcat2.concat("#").concat(toygerFaceAlgorithmConfig.liveness_combination_retries.get(i).get(i2)) : toygerFaceAlgorithmConfig.liveness_combination_retries.get(i).get(i2);
            }
            strConcat = strConcat.length() > 0 ? strConcat.concat(a.p).concat(strConcat2) : strConcat2;
        }
        return strConcat;
    }

    private String combinationStringFromFaceAlgorithm(ToygerFaceAlgorithmConfig toygerFaceAlgorithmConfig) {
        String strConcat = "";
        for (int i = 0; i < toygerFaceAlgorithmConfig.liveness_combination.size(); i++) {
            strConcat = strConcat.length() > 0 ? strConcat.concat("#").concat(toygerFaceAlgorithmConfig.liveness_combination.get(i)) : toygerFaceAlgorithmConfig.liveness_combination.get(i);
        }
        return strConcat;
    }

    private void deepCopyIRFrame(TGFrame tGFrame) {
        if (tGFrame != null) {
            try {
                int iCalculateNeedSize = (int) calculateNeedSize(tGFrame, null);
                if (this.irImageBuffer == null) {
                    this.irImageBuffer = Toyger.allocIRFrameData(iCalculateNeedSize);
                }
                ByteBuffer byteBuffer = tGFrame.byteBuffer;
                if (byteBuffer != null) {
                    int iLimit = byteBuffer.limit();
                    int iMin = Math.min(iCalculateNeedSize, iLimit);
                    this.irImageBuffer.rewind();
                    if (iLimit == iCalculateNeedSize) {
                        this.irImageBuffer.put(byteBuffer);
                    } else {
                        this.irImageBuffer.put(byteBuffer.array(), 0, iMin);
                    }
                    this.irImageBuffer.rewind();
                    Toyger.fetchIRFrameData(tGFrame.byteBuffer, iMin);
                }
            } catch (Throwable th) {
                RecordService.getInstance().recordEvent(4, "ToygerError", RecordConst.LOG_ERR_MSG, RecordService.getStackTraceString(th));
            }
        }
    }

    private void deepCopyRGBFrame(TGFrame tGFrame) {
        if (tGFrame != null) {
            try {
                int iCalculateNeedSize = (int) calculateNeedSize(tGFrame, null);
                ByteBuffer byteBuffer = tGFrame.byteBuffer;
                if (this.rgbImagebuffer == null) {
                    this.rgbImagebuffer = Toyger.allocRGBFrameData(iCalculateNeedSize);
                }
                if (byteBuffer != null) {
                    int iLimit = byteBuffer.limit();
                    int iMin = Math.min(iLimit, iCalculateNeedSize);
                    byteBuffer.position();
                    this.rgbImagebuffer.rewind();
                    if (iLimit == iCalculateNeedSize) {
                        this.rgbImagebuffer.put(byteBuffer);
                    } else {
                        this.rgbImagebuffer.put(byteBuffer.array(), 0, iMin);
                    }
                    this.rgbImagebuffer.rewind();
                    Toyger.fetchRGBFrameData(this.rgbImagebuffer, iMin);
                }
            } catch (Throwable th) {
                RecordService.getInstance().recordEvent(4, "ToygerError", RecordConst.LOG_ERR_MSG, RecordService.getStackTraceString(th));
            }
        }
    }

    private void deepCopyTGDepthFrame(TGDepthFrame tGDepthFrame) {
        if (tGDepthFrame != null) {
            try {
                int iCalculateNeedSize = (int) calculateNeedSize(null, tGDepthFrame);
                ByteBuffer byteBuffer = tGDepthFrame.byteBuffer;
                if (this.depthImageBuffer == null) {
                    this.depthImageBuffer = Toyger.allocDepthFrameData(iCalculateNeedSize);
                }
                if (byteBuffer != null) {
                    int iLimit = byteBuffer.limit();
                    int iMin = Math.min(iLimit, iCalculateNeedSize);
                    this.depthImageBuffer.rewind();
                    if (iLimit != iCalculateNeedSize) {
                        this.depthImageBuffer.put(byteBuffer.array(), 0, iMin);
                    } else {
                        this.depthImageBuffer.put(byteBuffer);
                    }
                    this.depthImageBuffer.rewind();
                    Toyger.fetchDepthFrameData(this.depthImageBuffer.asShortBuffer(), iMin);
                }
            } catch (Throwable th) {
                RecordService.getInstance().recordEvent(4, "ToygerError", RecordConst.LOG_ERR_MSG, RecordService.getStackTraceString(th));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean initToygerNative(Context context, ToygerConfig toygerConfig) {
        String str;
        boolean zInit;
        HashMap map = new HashMap(4);
        this.faceStateSignature = ToygerFaceState.class.getName().replace(".", "/");
        this.faceAttrSignature = ToygerFaceAttr.class.getName().replace(".", "/");
        this.tgFrameSignature = TGFrame.class.getName().replace(".", "/");
        map.put("Capacity", ExifInterface.GPS_MEASUREMENT_3D);
        String str2 = this.faceStateSignature;
        str = "";
        if (str2 == null || this.faceAttrSignature == null || this.tgFrameSignature == null) {
            str = str2 == null ? "faceStateSignature == null;" : "";
            if (this.faceAttrSignature == null) {
                str = str + "faceAttrSignature == null;";
            }
            if (this.tgFrameSignature == null) {
                str = str + "tgFrameSignature == null;";
            }
            zInit = false;
        } else {
            map.put("StateSignature", str2);
            map.put("AttrSignature", this.faceAttrSignature);
            map.put("FrameSignature", this.tgFrameSignature);
            map.put("Algorithm", "Face");
            Toyger.loadLibrary(context);
            zInit = Toyger.init(context, new byte[0], licenses, context.getPackageName(), map);
        }
        if (!TextUtils.isEmpty(str)) {
            RecordService.getInstance().recordEvent(4, "ToygerInit", "status", "false", RecordConst.LOG_ERR_MSG, str);
        }
        return zInit;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean initXNN(Context context, ToygerConfig toygerConfig) {
        boolean zTryLoadXnn;
        ToygerCommonConfig toygerCommonConfig;
        ToygerCommonConfig toygerCommonConfig2;
        try {
            DynamicLibUtil.context = context;
            zTryLoadXnn = Toyger.tryLoadXnn(XNNWrapper.getxNNContext(this.cacheContext), null);
        } catch (Throwable th) {
            RecordService.getInstance().recordEvent(4, "initXNNFailed", RecordConst.LOG_ERR_MSG, RecordService.getStackTraceString(th));
            zTryLoadXnn = false;
        }
        if (!zTryLoadXnn) {
            zTryLoadXnn = (MiscUtil.getLoadedSoPath("xnn", null) == null || MiscUtil.getLoadedSoPath("xnnloader", null) == null) ? false : true;
        }
        if (!zTryLoadXnn) {
            ToygerFaceAlgorithmConfig toygerFaceAlgorithmConfig = this.faceAlgConfig;
            toygerFaceAlgorithmConfig.usexnnModel = 0L;
            toygerFaceAlgorithmConfig.useGrayModel = false;
            if (toygerConfig != null && (toygerCommonConfig2 = toygerConfig.commonConfig) != null) {
                toygerCommonConfig2.useXNN = 0L;
            }
            toygerFaceAlgorithmConfig.useBetaLivenessModel = false;
        } else if (toygerConfig != null && (toygerCommonConfig = toygerConfig.commonConfig) != null) {
            toygerCommonConfig.useXNN = 1705984L;
        }
        RecordService.getInstance().recordEvent(4, "toygerInit", "initXNN", String.valueOf(zTryLoadXnn));
        return zTryLoadXnn;
    }

    private static boolean load(Context context) {
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0045  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00af  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x00fa  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public String loadToygerModel(ToygerConfig toygerConfig, Map<String, Object> map) {
        byte[] file;
        boolean zLoadModel;
        String str;
        byte[] file2;
        boolean zLoadModel2;
        byte[] file3 = null;
        if (map == null || map.get(a0.ASSET_FACE_HIGH) == null) {
            file = null;
            zLoadModel = false;
        } else {
            try {
                file = (byte[]) map.get(a0.ASSET_FACE_HIGH);
                zLoadModel = Toyger.loadModel(file, 1);
                try {
                    RecordService.getInstance().recordEvent(4, "highFaceModel", "status", String.valueOf(zLoadModel));
                } catch (Throwable th) {
                    th = th;
                    RecordService.getInstance().recordException(th);
                    file = null;
                    str = a0.ASSET_FACE;
                    if (!zLoadModel) {
                    }
                    String str2 = "";
                    if (!zLoadModel) {
                    }
                    if (toygerConfig != null) {
                    }
                    if (!TextUtils.isEmpty(str)) {
                    }
                    return str;
                }
            } catch (Throwable th2) {
                th = th2;
                zLoadModel = false;
            }
        }
        str = a0.ASSET_FACE;
        if (!zLoadModel) {
            if (map != null && map.get(a0.ASSET_FACE) != null) {
                try {
                    file = (byte[]) map.get(a0.ASSET_FACE);
                } catch (Throwable th3) {
                    RecordService.getInstance().recordException(th3);
                    file = null;
                }
            }
            if (file == null) {
                file = readFile(this.cacheContext, a0.ASSET_FACE);
            }
            zLoadModel = file != null ? Toyger.loadModel(file, 1) : false;
        }
        String str22 = "";
        if (!zLoadModel) {
            str = "";
        } else if (file == null) {
            str22 = a0.ASSET_FACE;
        }
        if (toygerConfig != null) {
            if (zLoadModel && toygerConfig.enableMouthLiveness()) {
                if (map == null || map.get(a0.ASSET_MOUTH) == null) {
                    file2 = null;
                    if (file2 == null) {
                        file2 = readFile(this.cacheContext, a0.ASSET_MOUTH);
                    }
                    zLoadModel2 = file2 == null ? Toyger.loadModel(file2, 32) : false;
                    if (!zLoadModel2) {
                        str = a0.ASSET_MOUTH;
                        if (file2 == null) {
                            str22 = str;
                        }
                    }
                    zLoadModel = zLoadModel2;
                } else {
                    try {
                        file2 = (byte[]) map.get(a0.ASSET_MOUTH);
                    } catch (Throwable th4) {
                        RecordService.getInstance().recordException(th4);
                    }
                    if (file2 == null) {
                    }
                    if (file2 == null) {
                    }
                    if (!zLoadModel2) {
                    }
                    zLoadModel = zLoadModel2;
                }
            }
            if (zLoadModel && toygerConfig.enableQualityConfig()) {
                if (map != null && map.get(a0.ASSET_QUALITY) != null) {
                    try {
                        file3 = (byte[]) map.get(a0.ASSET_QUALITY);
                    } catch (Throwable th5) {
                        RecordService.getInstance().recordException(th5);
                    }
                }
                if (file3 == null) {
                    file3 = readFile(this.cacheContext, a0.ASSET_QUALITY);
                }
                if (!(file3 != null ? Toyger.loadModel(file3, 64) : false)) {
                    ModelDownloadUtil.cleanLocalModel(this.cacheContext);
                    str = a0.ASSET_QUALITY;
                    if (file3 == null) {
                        str22 = str;
                    }
                }
            }
        }
        if (!TextUtils.isEmpty(str)) {
            RecordService.getInstance().recordEvent(4, "toygerInit", "status", "false", RecordConst.LOG_ERR_MSG, "Load error ".concat(str), "msg", str22);
        }
        return str;
    }

    private ToygerConfig parseToygerConfig(ToygerFaceAlgorithmConfig toygerFaceAlgorithmConfig, ToygerFaceBlobConfig toygerFaceBlobConfig, Map<String, Object> map) {
        ToygerCameraConfig toygerCameraConfig;
        Map<String, List<Float>> map2 = toygerFaceAlgorithmConfig.threshold;
        ToygerConfig toygerConfig = toygerFaceAlgorithmConfig.toToygerConfig();
        toygerConfig.livenessConfig.collection = collectionStringFromBlobConfig(toygerFaceBlobConfig);
        toygerConfig.livenessConfig.livenessCombinations = combinationStringFromFaceAlgorithm(toygerFaceAlgorithmConfig);
        toygerConfig.livenessConfig.retryLivenessCombinations = combinationRetryStringFromFaceAlgorithm(toygerFaceAlgorithmConfig);
        toygerConfig.commonConfig.parseConfig(map);
        String str = toygerConfig.livenessConfig.livenessCombinations;
        if (str != null && str.contains(ToygerFaceAlgorithmConfig.ZFACE_EQUIPMENT_LIVENESS)) {
            JSONObject jSONObject = (map == null || !map.containsKey(a0.KEY_FACE_AREA)) ? null : (JSONObject) map.get(a0.KEY_FACE_AREA);
            if (jSONObject != null) {
                toygerFaceAlgorithmConfig.resetRegion(toygerConfig.qualityConfig, jSONObject);
            }
        }
        if (map2 != null) {
            List<Float> list = map2.get(ToygerFaceAlgorithmConfig.DRAGONFLY_LIVENESS);
            if (list != null && list.size() == 1) {
                toygerConfig.livenessConfig.dragonflyMax = list.get(0).floatValue();
            }
            List<Float> list2 = map2.get(ToygerFaceAlgorithmConfig.GEMINI_LIVENESS);
            if (list2 != null) {
                for (int i = 0; i < list2.size(); i++) {
                    float fFloatValue = list2.get(i).floatValue();
                    if (i == 0) {
                        toygerConfig.livenessConfig.geminiMin = fFloatValue;
                    } else if (i == 1) {
                        toygerConfig.livenessConfig.geminiMax = fFloatValue;
                    }
                }
            }
            List<Float> list3 = map2.get(ToygerFaceAlgorithmConfig.BAT_LIVENESS);
            if (list3 != null && list3.size() > 0) {
                toygerConfig.livenessConfig.batLivenessThreshold = list3.get(0).floatValue();
            }
            List<Float> list4 = map2.get(ToygerFaceAlgorithmConfig.ZFACE_BLINK_LIVENESS);
            if (list4 != null && list4.size() == 2) {
                toygerConfig.livenessConfig.eye_blink_threshold = list4.get(0).floatValue();
                toygerConfig.livenessConfig.eye_occlusion_threshold = list4.get(1).floatValue();
            }
            if (map != null && (toygerCameraConfig = (ToygerCameraConfig) map.get(a0.KEY_CAMERA_CONFIG)) != null) {
                toygerConfig.cameraConfig = toygerCameraConfig;
                toygerCameraConfig.isMirror = this.isMirror;
            }
        }
        return toygerConfig;
    }

    public static boolean preLoad(Context context) {
        return false;
    }

    private static byte[] readFile(Context context, String str) {
        byte[] bArr = null;
        try {
            InputStream inputStreamOpen = context.getAssets().open(str);
            try {
                if (inputStreamOpen.available() != 0) {
                    bArr = new byte[inputStreamOpen.available()];
                    inputStreamOpen.read(bArr);
                }
                inputStreamOpen.close();
            } finally {
            }
        } catch (Throwable unused) {
        }
        return bArr;
    }

    private int setupWorkingThread() {
        if (this.mProcessThread == null) {
            HandlerThreadPool.setKeepAliveTime(3000L);
            HandlerThread handlerThreadBorrowHandlerThread = HandlerThreadPool.borrowHandlerThread("ToygerProcessQueue");
            this.mProcessThread = handlerThreadBorrowHandlerThread;
            if (handlerThreadBorrowHandlerThread.getState() == Thread.State.NEW) {
                this.mProcessThread.start();
            }
            if (this.mProcessThread == null) {
                return -1;
            }
        }
        if (this.mProcessThreadHandler == null) {
            if (this.mProcessThread.getLooper() == null) {
                this.mProcessThread = HandlerThreadPool.borrowHandlerThread("ToygerProcessQueue" + hashCode());
            }
            this.mProcessThreadHandler = new Handler(this.mProcessThread.getLooper());
        }
        if (this.mCallbackThread == null) {
            HandlerThread handlerThread = new HandlerThread("ToygerCallbackQueue");
            this.mCallbackThread = handlerThread;
            handlerThread.start();
            if (this.mCallbackThread == null) {
                return -3;
            }
        }
        if (this.mCallbackThreadHandler != null) {
            return 0;
        }
        this.mCallbackThreadHandler = new Handler(this.mCallbackThread.getLooper()) { // from class: com.dtf.toyger.base.face.ToygerFaceService.2
            @Override // android.os.Handler
            public void handleMessage(Message message) {
                if (message.what != 0) {
                    super.handleMessage(message);
                }
            }
        };
        return 0;
    }

    private void startGyroServiceWithFaceBlobConfig(ToygerFaceBlobConfig toygerFaceBlobConfig) {
        if (toygerFaceBlobConfig.collection.contains("Gyro")) {
            if (this.mSensorThread == null) {
                HandlerThread handlerThread = new HandlerThread("ToygerSensorProcessQueue");
                this.mSensorThread = handlerThread;
                handlerThread.start();
            }
            if (this.mSensorThreadHandler == null) {
                this.mSensorThreadHandler = new Handler(this.mSensorThread.getLooper());
            }
            super.handleEventTriggered(-8, "");
        }
    }

    private void startLocalMatching(Context context, Map<String, Object> map, ToygerFaceAlgorithmConfig toygerFaceAlgorithmConfig) {
    }

    @Override // faceverify.a0
    public boolean config(final Map<String, Object> map) {
        if (map != null) {
            String str = (String) map.get(a0.KEY_PUBLIC_KEY);
            Object obj = map.get(a0.KEY_UPLOAD_CONFIG);
            String str2 = (String) map.get(a0.KEY_IS_MIRROR);
            Boolean bool = (Boolean) map.get(a0.KEY_ENABLE_VIDEO_CAPTURE_CONFIG);
            if (bool != null) {
                this.enableVideoCapture = bool.booleanValue();
            }
            boolean z = false;
            if (TextUtils.isEmpty(str) || obj == null) {
                StringBuilder sb = new StringBuilder(100);
                if (TextUtils.isEmpty(str)) {
                    sb.append("pubKeyIsNull");
                }
                if (obj == null) {
                    sb.append("uploadConfigIsNull");
                }
                RecordService.getInstance().recordEvent(4, "faceServiceConfigError", RecordConst.LOG_ERR_MSG, sb.toString());
                return false;
            }
            ToygerFaceBlobConfig toygerFaceBlobConfigFrom = ToygerFaceBlobConfig.from(obj, str);
            this.blobManager = blobManagerByExtInfo(map, toygerFaceBlobConfigFrom);
            this.faceAlgConfig = ToygerFaceAlgorithmConfig.from(map.get(a0.KEY_ALGORITHM_CONFIG), map);
            this.blobManager.isNano = toygerFaceBlobConfigFrom.collection.contains(g0.SUB_TYPE_NANO);
            this.faceAlgConfig.liveness_combination.contains(ToygerFaceAlgorithmConfig.DRAGONFLY_LIVENESS);
            if (this.blobManager.isNano && !this.faceAlgConfig.liveness_combination.contains(ToygerFaceAlgorithmConfig.DRAGONFLY_LIVENESS)) {
                this.faceAlgConfig.liveness_combination.add(ToygerFaceAlgorithmConfig.DRAGONFLY_LIVENESS);
                if (!this.faceAlgConfig.threshold.containsKey(ToygerFaceAlgorithmConfig.DRAGONFLY_LIVENESS)) {
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(Float.valueOf(0.5f));
                    this.faceAlgConfig.threshold.put(ToygerFaceAlgorithmConfig.DRAGONFLY_LIVENESS, arrayList);
                }
            }
            if (str != null) {
                if (str2 != null && Boolean.parseBoolean(str2)) {
                    z = true;
                }
                this.isMirror = z;
                final ToygerConfig toygerConfig = parseToygerConfig(this.faceAlgConfig, toygerFaceBlobConfigFrom, map);
                startGyroServiceWithFaceBlobConfig(toygerFaceBlobConfigFrom);
                Handler handler = this.mProcessThreadHandler;
                if (handler != null) {
                    handler.post(new Runnable() { // from class: com.dtf.toyger.base.face.ToygerFaceService.1
                        @Override // java.lang.Runnable
                        public void run() {
                            String str3;
                            try {
                                if (ToygerFaceService.this.localMatching) {
                                    return;
                                }
                                HashMap map2 = new HashMap();
                                ToygerConfig toygerConfig2 = toygerConfig;
                                if (toygerConfig2 == null || !toygerConfig2.enableQualityConfig()) {
                                    ToygerFaceService.this.initResult = true;
                                } else {
                                    ToygerFaceService toygerFaceService = ToygerFaceService.this;
                                    toygerFaceService.initResult = toygerFaceService.initXNN(toygerFaceService.cacheContext, toygerConfig);
                                }
                                ToygerFaceService toygerFaceService2 = ToygerFaceService.this;
                                if (toygerFaceService2.initResult) {
                                    toygerFaceService2.initResult = toygerFaceService2.initToygerNative(toygerFaceService2.cacheContext, toygerConfig);
                                    str3 = "";
                                } else {
                                    str3 = ToygerConst.ZcodeConstants.ZCODE_FACE_QUALITY_ERROR;
                                }
                                if (ToygerFaceService.this.initResult) {
                                    Toyger.config(this, toygerConfig);
                                    if (!TextUtils.isEmpty(ToygerFaceService.this.loadToygerModel(toygerConfig, map))) {
                                        str3 = ToygerConst.ZcodeConstants.ZCODE_FACE_MODEL_ERROR;
                                    }
                                }
                                ToygerFaceService toygerFaceService3 = ToygerFaceService.this;
                                if (toygerFaceService3.initResult) {
                                    ((ToygerFaceCallback) toygerFaceService3.mToygerCallback).onEvent(-100, null);
                                } else {
                                    map2.put("errSubCode", str3);
                                    ((ToygerFaceCallback) ToygerFaceService.this.mToygerCallback).onEvent(-4, map2);
                                }
                            } catch (Throwable th) {
                                if (ToygerFaceService.this.mToygerCallback != null) {
                                    ((ToygerFaceCallback) ToygerFaceService.this.mToygerCallback).onEvent(-4, null);
                                    RecordService.getInstance().recordEvent(4, "ToygerError", RecordConst.LOG_ERR_MSG, RecordService.getStackTraceString(th));
                                }
                            }
                        }
                    });
                }
            }
        }
        return true;
    }

    @Override // faceverify.a0, com.dtf.toyger.base.algorithm.IToygerDelegate
    public native void handleCaptureCompleted(int i, List<ToygerFaceInfo> list, Map<String, Object> map);

    public void handleDepthInfoReady(final ToygerDepthInfo toygerDepthInfo) {
        this.mCallbackThreadHandler.post(new Runnable() { // from class: com.dtf.toyger.base.face.ToygerFaceService.10
            @Override // java.lang.Runnable
            public void run() {
                FaceBlobManager faceBlobManager = ToygerFaceService.this.blobManager;
                ToygerDepthInfo toygerDepthInfo2 = toygerDepthInfo;
                faceBlobManager.depthInfo = toygerDepthInfo2;
                if (toygerDepthInfo2 != null) {
                    ToygerFaceService.this.blobManager.bestDepthImage = ToygerFaceService.this.blobManager.processDepthInfo(toygerDepthInfo);
                }
            }
        });
    }

    @Override // faceverify.a0, com.dtf.toyger.base.algorithm.IToygerDelegate
    public void handleEventTriggered(final int i, final String str) {
        if (i == -32 && "ALL".equals(str)) {
            this.processStop.set(true);
        }
        this.mCallbackThreadHandler.post(new Runnable() { // from class: com.dtf.toyger.base.face.ToygerFaceService.9
            @Override // java.lang.Runnable
            public void run() {
                ToygerFaceService.super.handleEventTriggered(i, str);
            }
        });
    }

    @Override // faceverify.a0, com.dtf.toyger.base.algorithm.IToygerDelegate
    public native void handleInfoReady(TGFrame tGFrame, ToygerFaceAttr toygerFaceAttr);

    public void handleInfraRedInfoReady(final TGFrame tGFrame) {
        this.mCallbackThreadHandler.post(new Runnable() { // from class: com.dtf.toyger.base.face.ToygerFaceService.11
            @Override // java.lang.Runnable
            public void run() {
                FaceBlobManager faceBlobManager = ToygerFaceService.this.blobManager;
                TGFrame tGFrame2 = tGFrame;
                faceBlobManager.irFrame = tGFrame2;
                if (tGFrame2 != null) {
                    ToygerFaceService.this.blobManager.bestIRImage = ToygerFaceService.this.blobManager.processIRFrameInfo(tGFrame, !ToygerFaceService.this.isMirror);
                }
            }
        });
    }

    public void handleLocalMatchingEvent(int i) {
    }

    @Override // faceverify.a0, com.dtf.toyger.base.algorithm.IToygerDelegate
    public void handleLog(int i, HashMap<String, Object> map) {
        String str = "handleLog params: level:" + i + ",log:" + map;
    }

    @Override // com.dtf.toyger.base.algorithm.IToygerDelegate
    public boolean handleModelLoad(int i) {
        return false;
    }

    @Override // com.dtf.toyger.base.algorithm.IToygerDelegate
    public void handleNativeDataUpdate(int i, List<ToygerPairFaceInfo> list, Map<String, String> map) {
        ((ToygerFaceCallback) this.mToygerCallback).onNativeDataUpdate(i, list, map);
    }

    @Override // faceverify.a0, com.dtf.toyger.base.algorithm.IToygerDelegate
    public void handleScanCompleted(int i, List<ToygerFaceInfo> list, Map<String, Object> map) {
    }

    @Override // faceverify.a0
    public /* bridge */ /* synthetic */ boolean init(Context context, b0 b0Var, String str, String str2, Map map) {
        return init(context, (ToygerFaceCallback) b0Var, str, str2, (Map<String, Object>) map);
    }

    @Override // faceverify.a0
    public native boolean processImage(List<TGFrame> list, TGDepthFrame tGDepthFrame);

    public boolean processSensorData(final TGSensorFrame tGSensorFrame) {
        if (tGSensorFrame != null && this.mSensorQueue.offer(tGSensorFrame)) {
            Handler handler = this.mSensorThreadHandler;
            if (handler != null) {
                handler.post(new Runnable() { // from class: com.dtf.toyger.base.face.ToygerFaceService.3
                    @Override // java.lang.Runnable
                    public void run() {
                        try {
                            if (ToygerFaceService.this.mSensorRunning.get()) {
                                TGSensorFrame tGSensorFrame2 = (TGSensorFrame) ToygerFaceService.this.mSensorQueue.poll(1L, TimeUnit.SECONDS);
                                if (tGSensorFrame.gyroData != null) {
                                    ToygerFaceService.this.cacheGyroData = tGSensorFrame2.gyroData;
                                    ToygerFaceService.this.cacheTimeStamp = tGSensorFrame2.timeStamp;
                                }
                                if (tGSensorFrame.rotationData != null) {
                                    ToygerFaceService.this.cacheRotationData = tGSensorFrame2.rotationData;
                                }
                                if (tGSensorFrame2 == null || ToygerFaceService.this.cacheGyroData == null) {
                                    return;
                                }
                                Toyger.processSensorData(ToygerFaceService.this.cacheGyroData, null, ToygerFaceService.this.cacheRotationData, ToygerFaceService.this.cacheTimeStamp);
                                ToygerFaceService.this.cacheGyroData = null;
                                ToygerFaceService.this.cacheTimeStamp = 0L;
                            }
                        } catch (Throwable unused) {
                        }
                    }
                });
            }
        }
        return true;
    }

    @Override // faceverify.a0
    public void release() {
        toygerIsBusy = Boolean.FALSE;
        System.currentTimeMillis();
        this.mSensorRunning.set(false);
        HandlerThread handlerThread = this.mSensorThread;
        if (handlerThread != null) {
            handlerThread.quitSafely();
        }
        final CountDownLatch countDownLatch = new CountDownLatch(1);
        System.currentTimeMillis();
        Handler handler = this.mProcessThreadHandler;
        if (handler != null) {
            handler.post(new Runnable() { // from class: com.dtf.toyger.base.face.ToygerFaceService.8
                @Override // java.lang.Runnable
                public void run() {
                    if (!ToygerFaceService.this.localMatching) {
                        if (ToygerFaceService.this.rgbImagebuffer != null) {
                            Toyger.releaseRGBFrameData(ToygerFaceService.this.rgbImagebuffer);
                            ToygerFaceService.this.rgbImagebuffer = null;
                        }
                        if (ToygerFaceService.this.depthImageBuffer != null) {
                            Toyger.releaseDepthFrameData(ToygerFaceService.this.depthImageBuffer);
                            ToygerFaceService.this.depthImageBuffer = null;
                        }
                        if (ToygerFaceService.this.irImageBuffer != null) {
                            Toyger.releaseIRFrameData(ToygerFaceService.this.irImageBuffer);
                            ToygerFaceService.this.irImageBuffer = null;
                        }
                        try {
                            Toyger.reset(true);
                            Toyger.release();
                        } catch (Throwable th) {
                            RecordService.getInstance().recordEvent(4, "ToygerError", RecordConst.LOG_ERR_MSG, RecordService.getStackTraceString(th));
                        }
                    }
                    countDownLatch.countDown();
                }
            });
        }
        System.currentTimeMillis();
        try {
            countDownLatch.await(1L, TimeUnit.SECONDS);
            HandlerThread handlerThread2 = this.mProcessThread;
            if (handlerThread2 != null) {
                HandlerThreadPool.returnHandlerThread(handlerThread2);
            }
            this.mProcessThread = null;
            this.mProcessThreadHandler.removeCallbacksAndMessages(null);
            this.mProcessThreadHandler = null;
            HandlerThread handlerThread3 = this.mCallbackThread;
            if (handlerThread3 != null) {
                handlerThread3.quitSafely();
            }
            this.mCallbackThread = null;
            Handler handler2 = this.mCallbackThreadHandler;
            if (handler2 != null) {
                handler2.removeCallbacksAndMessages(null);
                this.mCallbackThreadHandler = null;
            }
        } catch (Throwable th) {
            RecordService.getInstance().recordEvent(4, "ToygerError", RecordConst.LOG_ERR_MSG, RecordService.getStackTraceString(th));
        }
        this.mImageProcessing.set(false);
        this.localMatching = false;
        this.cacheGyroData = null;
        this.cacheRotationData = null;
        this.cacheContext = null;
        this.cacheUid = null;
        this.cacheToken = null;
        this.cacheCommand = null;
        this.mToygerCallback = null;
        this.tgFrameSignature = null;
        this.faceAttrSignature = null;
        this.faceStateSignature = null;
        this.cacheRunnable = null;
    }

    @Override // faceverify.a0
    public void reset() {
        this.mImageProcessing.set(false);
        Handler handler = this.mProcessThreadHandler;
        if (handler != null) {
            handler.post(new Runnable() { // from class: com.dtf.toyger.base.face.ToygerFaceService.6
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        Toyger.reset();
                    } catch (Throwable th) {
                        RecordService.getInstance().recordEvent(4, "ToygerError", RecordConst.LOG_ERR_MSG, RecordService.getStackTraceString(th));
                    }
                }
            });
        }
    }

    @Override // faceverify.a0
    public void updateNativeState(final int i, final String str) {
        Handler handler = this.mProcessThreadHandler;
        if (handler != null) {
            handler.post(new Runnable() { // from class: com.dtf.toyger.base.face.ToygerFaceService.7
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        Toyger.updateState(str, i);
                    } catch (Throwable th) {
                        RecordService.getInstance().recordEvent(4, "ToygerError", RecordConst.LOG_ERR_MSG, RecordService.getStackTraceString(th));
                    }
                }
            });
        }
    }

    @Override // faceverify.a0, com.dtf.toyger.base.algorithm.IToygerDelegate
    public void handleStateUpdated(final ToygerFaceState toygerFaceState, final ToygerFaceAttr toygerFaceAttr) {
        this.mCallbackThreadHandler.post(new Runnable() { // from class: com.dtf.toyger.base.face.ToygerFaceService.12
            @Override // java.lang.Runnable
            public void run() {
                ToygerFaceAttr toygerFaceAttr2 = new ToygerFaceAttr(toygerFaceAttr, ToygerFaceService.this.isMirror);
                HashMap map = new HashMap(2);
                map.put(ToygerFaceService.KEY_TOYGER_FRAME, ToygerFaceService.this.mFrameProcessor.getTgFrame());
                map.put(ToygerFaceService.KEY_TOYGER_DEPTH_FRAME, ToygerFaceService.this.mFrameProcessor.getTgDepthFrame());
                if (ToygerFaceService.this.mToygerCallback != null) {
                    ((ToygerFaceCallback) ToygerFaceService.this.mToygerCallback).onStateUpdated(toygerFaceState, toygerFaceAttr2, map);
                }
            }
        });
    }

    public boolean init(Context context, ToygerFaceCallback toygerFaceCallback, String str, String str2, Map<String, Object> map) {
        boolean zInit = init(context, false, toygerFaceCallback);
        if (!zInit) {
            return zInit;
        }
        if (map == null) {
            map = new HashMap<>(2);
        }
        map.put(a0.KEY_ALGORITHM_CONFIG, str);
        map.put(a0.KEY_UPLOAD_CONFIG, str2);
        return config(map);
    }

    @Override // faceverify.a0
    public boolean init(Context context, boolean z, ToygerFaceCallback toygerFaceCallback) {
        this.previewTrace = "";
        toygerIsBusy = Boolean.TRUE;
        if (setupWorkingThread() < 0) {
            return false;
        }
        this.localMatching = z;
        this.mToygerCallback = toygerFaceCallback;
        this.cacheContext = context;
        if (this.mProcessThreadHandler != null) {
            return true;
        }
        toygerFaceCallback.onEvent(-4, null);
        this.initResult = false;
        return true;
    }
}
