package com.dtf.toyger.base.face;

import android.graphics.Bitmap;
import com.dtf.toyger.base.algorithm.TGDepthFrame;
import com.dtf.toyger.base.algorithm.TGFrame;
import java.io.File;
import java.io.OutputStream;

/* loaded from: classes.dex */
public class FrameProcessor {
    private TGDepthFrame mTgDepthFrame;
    private TGFrame mTgFrame;

    public static void bitmap2File(Bitmap bitmap, File file) {
    }

    public static void clearOldBinFiles() {
    }

    public static void close(OutputStream outputStream) {
    }

    public static synchronized boolean save(File file, byte[] bArr) {
        return false;
    }

    public static void saveBitmap(Bitmap bitmap, String str) {
    }

    public static void saveBitmap(TGFrame tGFrame, TGDepthFrame tGDepthFrame, ToygerFaceAttr toygerFaceAttr, boolean z, String str) {
    }

    public TGDepthFrame getTgDepthFrame() {
        return this.mTgDepthFrame;
    }

    public TGFrame getTgFrame() {
        return this.mTgFrame;
    }

    public void initFame(TGFrame tGFrame, TGDepthFrame tGDepthFrame) {
        this.mTgFrame = tGFrame;
        this.mTgDepthFrame = tGDepthFrame;
    }

    public void saveTgDepthFrame(String str) {
    }

    public void saveTgFrame(String str) {
    }
}
