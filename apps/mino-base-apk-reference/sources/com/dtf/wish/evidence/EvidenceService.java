package com.dtf.wish.evidence;

import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.app.Service;
import android.content.Intent;
import android.media.projection.MediaProjection;
import android.media.projection.MediaProjectionManager;
import android.os.Binder;
import android.os.Build;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.IBinder;
import android.util.DisplayMetrics;
import com.dtf.face.log.RecordService;
import com.dtf.face.utils.FileUtil;
import com.dtf.face.utils.MiscUtil;
import com.dtf.voice.api.VoiceResponse;
import com.dtf.voice.constant.SDKConstants;
import com.dtf.wish.R;
import com.dtf.wish.api.WishResponse;
import com.google.android.gms.common.util.GmsVersion;
import io.agora.rtc2.internal.AudioRoutingController;
import wishverify.j;
import wishverify.k;
import wishverify.l;
import wishverify.m;
import wishverify.n;
import wishverify.o;
import wishverify.p;
import wishverify.q;
import wishverify.r;
import wishverify.s;
import wishverify.t;
import wishverify.u;
import wishverify.v;
import wishverify.w;

/* loaded from: classes.dex */
public class EvidenceService extends Service implements v.a {
    public static final String a = "EvidenceService";
    public static final Object b = new Object();
    public Handler c;
    public HandlerThread d;
    public MediaProjectionManager e;
    public MediaProjection f;
    public Intent g;
    public int h;
    public u j;
    public p k;
    public s i = new s();
    public String l = null;
    public volatile boolean m = false;

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            EvidenceService evidenceService = EvidenceService.this;
            Handler handler = evidenceService.c;
            if (handler != null) {
                handler.post(new l(evidenceService));
            }
            EvidenceService.this.stopSelf();
        }
    }

    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            EvidenceService evidenceService = EvidenceService.this;
            String str = EvidenceService.a;
            evidenceService.getClass();
            try {
                MediaProjectionManager mediaProjectionManager = (MediaProjectionManager) evidenceService.getSystemService("media_projection");
                evidenceService.e = mediaProjectionManager;
                MediaProjection mediaProjection = mediaProjectionManager.getMediaProjection(evidenceService.h, evidenceService.g);
                evidenceService.f = mediaProjection;
                if (mediaProjection == null) {
                    evidenceService.a(SDKConstants.ZCodeConstants.ZCODE_RECORDER_INIT_ERROR, "MediaProjection Null");
                    evidenceService.stopSelf();
                } else {
                    mediaProjection.registerCallback(new k(evidenceService), new Handler());
                }
            } catch (Throwable th) {
                evidenceService.a(SDKConstants.ZCodeConstants.ZCODE_RECORDER_INIT_ERROR, RecordService.getStackTraceString(th));
                evidenceService.stopSelf();
            }
            EvidenceService evidenceService2 = EvidenceService.this;
            if (evidenceService2.j != null || evidenceService2.f == null) {
                return;
            }
            DisplayMetrics displayMetrics = evidenceService2.getResources().getDisplayMetrics();
            try {
                u uVar = new u(evidenceService2, evidenceService2.i);
                evidenceService2.j = uVar;
                uVar.j = evidenceService2;
                MediaProjection mediaProjection2 = evidenceService2.f;
                s sVar = evidenceService2.i;
                new w(uVar, mediaProjection2, sVar.a, sVar.b, displayMetrics.densityDpi, sVar.c, sVar.d, sVar.e);
                new r(evidenceService2.j, evidenceService2.i);
                u uVar2 = evidenceService2.j;
                synchronized (uVar2) {
                    t tVar = uVar2.h;
                    if (tVar != null) {
                        tVar.f();
                    }
                    t tVar2 = uVar2.i;
                    if (tVar2 != null) {
                        tVar2.f();
                    }
                }
                u uVar3 = evidenceService2.j;
                synchronized (uVar3) {
                    t tVar3 = uVar3.h;
                    if (tVar3 != null) {
                        tVar3.k();
                    }
                    t tVar4 = uVar3.i;
                    if (tVar4 != null) {
                        tVar4.k();
                    }
                    RecordService.getInstance().recordEvent(2, "wishEvidence", "type", "startRecording");
                }
            } catch (Throwable th2) {
                RecordService.getInstance().recordException(th2);
            }
        }
    }

    public class c extends Binder implements q {
        public c() {
        }

        @Override // wishverify.q
        public void a(String str, String str2) {
            EvidenceService evidenceService = EvidenceService.this;
            Handler handler = evidenceService.c;
            if (handler != null) {
                handler.post(new o(evidenceService, str, str2));
            }
        }

        @Override // wishverify.q
        public void cancelRecord() {
            EvidenceService evidenceService = EvidenceService.this;
            String str = EvidenceService.a;
            ((NotificationManager) evidenceService.getSystemService("notification")).cancel(8191);
            evidenceService.stopForeground(true);
            Handler handler = evidenceService.c;
            if (handler != null) {
                handler.post(new m(evidenceService));
            }
        }

        @Override // wishverify.q
        public void a() {
            EvidenceService evidenceService = EvidenceService.this;
            Handler handler = evidenceService.c;
            if (handler != null) {
                handler.post(new n(evidenceService));
            }
        }

        @Override // wishverify.q
        public void a(Intent intent, p pVar) {
            EvidenceService evidenceService = EvidenceService.this;
            String str = EvidenceService.a;
            evidenceService.a((Intent) null, pVar);
        }
    }

    public final WishResponse a(String str, String str2, long j, int i, long j2) {
        s sVar = this.i;
        int i2 = sVar.j;
        String str3 = (i2 < 0 || ((long) i2) >= j) ? SDKConstants.ZCodeConstants.ZCODE_RECORD_SUCCESS : SDKConstants.ZCodeConstants.RECORDER_TIME_LONG;
        int i3 = sVar.h;
        if (i3 > 0 && i < i3) {
            str3 = SDKConstants.ZCodeConstants.RECORDER_VOLUME_QUITE;
        }
        int i4 = sVar.i;
        if (i4 >= 0 && i4 > j - j2) {
            str3 = SDKConstants.ZCodeConstants.RECORDER_TIME_SHORT;
        }
        String str4 = this.l;
        if (str4 != null && !SDKConstants.ZCodeConstants.ZCODE_RECORD_SUCCESS.equals(str4)) {
            str3 = this.l;
        }
        WishResponse wishResponse = new WishResponse();
        wishResponse.code = SDKConstants.ZCodeConstants.ZCODE_RECORD_SUCCESS.equals(str3) ? 1000 : 1001;
        wishResponse.reason = str3;
        wishResponse.voiceContent = str2;
        wishResponse.evidenceContent = str;
        wishResponse.durationMills = j;
        wishResponse.dbLevelMatchDurationMills = j2;
        wishResponse.maxDbLevel = i;
        return wishResponse;
    }

    public final void b() {
        ((NotificationManager) getSystemService("notification")).cancel(8191);
        stopForeground(true);
        Handler handler = this.c;
        if (handler != null) {
            handler.post(new a());
        }
    }

    public void b(String str, String str2, long j, int i, long j2) {
        if (this.k == null || this.m) {
            return;
        }
        WishResponse wishResponseA = a(str, str2, j, i, j2);
        wishResponseA.msg = SDKConstants.ZCodeConstants.RECORDER_FAST_CHECK;
        this.l = wishResponseA.reason;
        ((j.a) this.k).a(wishResponseA);
    }

    public void c(String str, String str2, long j, int i, long j2) {
        if (this.k == null || this.m) {
            return;
        }
        WishResponse wishResponseA = a(str, str2, j, i, j2);
        this.l = null;
        wishResponseA.voiceMD5 = MiscUtil.getFileMd5(str2);
        wishResponseA.evidenceMD5 = MiscUtil.getFileMd5(str);
        if (!SDKConstants.ZCodeConstants.ZCODE_RECORD_SUCCESS.equals(wishResponseA.reason)) {
            FileUtil.deleteFile(str);
            FileUtil.deleteFile(str2);
        }
        ((j.a) this.k).a(wishResponseA);
    }

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        a(intent, (p) null);
        return new c();
    }

    @Override // android.app.Service
    public void onCreate() {
        super.onCreate();
        HandlerThread handlerThread = new HandlerThread(a);
        this.d = handlerThread;
        handlerThread.setDaemon(true);
        this.d.setPriority(10);
        this.d.start();
        this.c = new Handler(this.d.getLooper());
        RecordService.getInstance().recordEvent(2, "wishEvidence", "type", "EvidenceService.onCreate");
    }

    @Override // android.app.Service
    public void onDestroy() {
        Handler handler = this.c;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
        }
        HandlerThread handlerThread = this.d;
        if (handlerThread != null) {
            handlerThread.quitSafely();
            this.d = null;
        }
        RecordService.getInstance().recordEvent(2, "wishEvidence", "type", "EvidenceService.onDestroy");
        super.onDestroy();
    }

    @Override // android.app.Service
    public int onStartCommand(Intent intent, int i, int i2) {
        if ("ACTION_INIT".equals(intent.getAction())) {
            a(intent, (p) null);
        } else if ("ACTION_START".equals(intent.getAction())) {
            a();
        } else if ("ACTION_STOP".equals(intent.getAction())) {
            b();
        }
        return super.onStartCommand(intent, i, i2);
    }

    public final void a(Intent intent, p pVar) {
        this.k = pVar;
        if (intent == null) {
            return;
        }
        this.h = intent.getIntExtra("INTENT_RESULT_CODE", 0);
        this.g = intent;
        s sVar = this.i;
        intent.getStringExtra("INTENT_VIDEO_CODEC");
        sVar.getClass();
        this.i.d = intent.getIntExtra("INTENT_VIDEO_FRAME_RATE", 60);
        this.i.c = intent.getIntExtra("INTENT_VIDEO_BITRATE", GmsVersion.VERSION_MANCHEGO);
        this.i.a = intent.getIntExtra("INTENT_WIDTH", 720);
        this.i.b = intent.getIntExtra("INTENT_HEIGHT", 1280);
        this.i.e = intent.getIntExtra("INTENT_I_FRAME", 1);
        this.i.k = intent.getStringExtra("INTENT_VIDEO_PATH");
        this.i.f = intent.getIntExtra("INTENT_AUDIO_CHANNEL_COUNT", 1);
        s sVar2 = this.i;
        intent.getIntExtra("INTENT_AUDIO_BIT_RATE", 16);
        sVar2.getClass();
        this.i.g = intent.getIntExtra("INTENT_AUDIO_SAMPLE_RATE", 16000);
        this.i.h = intent.getIntExtra("INTENT_AUDIO_MINI_DB", 45);
        this.i.l = intent.getStringExtra("INTENT_AUDIO_PATH");
        this.i.i = intent.getIntExtra("INTENT_MINI_TIME", -1) * 1000;
        this.i.j = intent.getIntExtra("INTENT_MAX_TIME", -1) * 1000;
        this.i.m = intent.getBooleanExtra("INTENT_FAST_MODE", false);
    }

    public void a(String str, String str2) {
        RecordService.getInstance().recordEvent(2, "wishEvidence", "type", "onError", "exception", str + "|" + str2);
        if (this.k != null) {
            VoiceResponse voiceResponse = new VoiceResponse();
            voiceResponse.code = 1001;
            voiceResponse.reason = str;
            s sVar = this.i;
            if (sVar != null && sVar.m) {
                voiceResponse.msg = SDKConstants.ZCodeConstants.RECORDER_FAST_CHECK;
            }
            ((j.a) this.k).a(voiceResponse);
            this.m = true;
            b();
        }
    }

    public final void a() {
        Notification.Builder builder = new Notification.Builder(getApplicationContext());
        Intent intent = new Intent(this, (Class<?>) EvidenceService.class);
        builder.setContentIntent(Build.VERSION.SDK_INT < 30 ? PendingIntent.getActivity(this, 0, intent, 0) : PendingIntent.getActivity(this, 0, intent, AudioRoutingController.DEVICE_OUT_USB_HEADSET)).setSmallIcon(R.mipmap.dtf_face_nothing).setContentText("操作中").setWhen(System.currentTimeMillis());
        builder.setChannelId("notification_id");
        ((NotificationManager) getSystemService("notification")).createNotificationChannel(new NotificationChannel("notification_id", "notification_name", 2));
        Notification notificationBuild = builder.build();
        notificationBuild.defaults = 1;
        NotificationManager notificationManager = (NotificationManager) getSystemService("notification");
        startForeground(8191, notificationBuild);
        notificationManager.notify(8191, notificationBuild);
        Handler handler = this.c;
        if (handler != null) {
            handler.post(new b());
        }
    }
}
