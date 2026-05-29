package com.alipay.zoloz.toyger.algorithm;

import com.dtf.face.log.RecordService;

/* loaded from: classes.dex */
public class Astro {
    static {
        try {
            System.loadLibrary("toyger");
        } catch (Throwable th) {
            RecordService.getInstance().recordException(th);
        }
    }

    public static native void sub_message_channel_ack(byte[] bArr, long j);

    public static native void sub_message_channel_get(byte[] bArr, long j);

    public static native boolean sub_message_channel_init();

    public static native void sub_message_channel_notification(byte[] bArr, long j);

    public static native void sub_message_channel_post(byte[] bArr, long j);
}
