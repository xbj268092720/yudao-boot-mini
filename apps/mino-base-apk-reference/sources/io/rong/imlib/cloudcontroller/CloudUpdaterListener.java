package io.rong.imlib.cloudcontroller;

/* loaded from: classes2.dex */
interface CloudUpdaterListener {
    void onFetchCloudInfoFailed(int code);

    void onFetchCloudInfoSuccess(String conf);
}
