package com.dtf.toyger.base.face;

import android.graphics.Bitmap;
import android.graphics.PointF;
import com.dtf.face.network.APICallback;
import com.dtf.toyger.base.ToygerAttr;
import faceverify.b0;
import faceverify.c0;
import java.util.List;
import java.util.Map;

/* loaded from: classes.dex */
public interface ToygerFaceCallback extends b0<ToygerFaceState, ToygerFaceAttr> {
    @Override // faceverify.b0
    /* synthetic */ PointF onAlignDepthPoint(PointF pointF);

    /* synthetic */ void onAsyncUpload(int i, byte[] bArr, byte[] bArr2, boolean z);

    /* synthetic */ boolean onComplete(int i, byte[] bArr, byte[] bArr2, boolean z);

    /* synthetic */ void onEncodeFaceInfo(List<ToygerFaceInfo> list, APICallback<String> aPICallback);

    /* synthetic */ void onEncodeLoading();

    /* synthetic */ void onEncryptUploadInfo(Map<String, Object> map);

    @Override // faceverify.b0
    /* synthetic */ boolean onEvent(int i, Map<String, Object> map);

    /* JADX WARN: Incorrect types in method signature: (Landroid/graphics/Bitmap;TAttr;)Z */
    /* synthetic */ boolean onHighQualityFrame(Bitmap bitmap, ToygerAttr toygerAttr);

    /* synthetic */ void onNativeDataUpdate(int i, List<ToygerPairFaceInfo> list, Map<String, String> map);

    /* JADX WARN: Incorrect types in method signature: (TState;TAttr;Ljava/util/Map<Ljava/lang/String;Ljava/lang/Object;>;)Z */
    /* synthetic */ boolean onStateUpdated(c0 c0Var, ToygerAttr toygerAttr, Map map);
}
