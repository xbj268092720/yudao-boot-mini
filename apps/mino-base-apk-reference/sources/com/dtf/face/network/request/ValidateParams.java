package com.dtf.face.network.request;

import android.content.Context;
import android.graphics.Rect;
import android.graphics.RectF;
import android.util.Pair;
import com.dtf.face.config.ProtocolContent;
import com.dtf.face.network.model.NfcInfo;
import com.dtf.face.network.model.OCRInfo;
import java.util.List;

/* loaded from: classes.dex */
public class ValidateParams {
    private String appidToken;
    private List<String> chameleonFileName;
    private String chameleonMetaInfo;
    private Context context;
    private String data;
    private float faceAttrConfidence;
    private RectF faceAttrRect;
    private byte[] faceImageContent;
    private Rect faceRect;
    private String metaInfo;
    private NfcInfo nfcInfo;
    private List<byte[]> ocrFileContents;
    private List<String> ocrFileIds;
    private byte[] ocrFrontBitmap;
    private OCRInfo ocrInfo;
    private List<RectF> ocrRegions;
    private boolean ossError;
    private String ossFaceFile;
    private List<Pair<String, String>> ossOptionalFiles;
    private String ossPhotinusMetaFile;
    private String ossPhotinusVideoFile;
    private String ossVerifyVideo;
    private String ossVerifyVideoMd5;
    private ProtocolContent protocolContent;
    private String pubKey;
    private float quality;
    private int retry = 0;
    private List<String> screenVideoFileIds;
    private String uploadFaceImageMd5;
    private String verifyCollectSig;
    private byte[] verifyContent;
    private byte[] verifyContentSig;
    private List<String> voiceAudioFileIds;
    private String zimId;

    public String getAppidToken() {
        return this.appidToken;
    }

    public List<String> getChameleonFileName() {
        return this.chameleonFileName;
    }

    public String getChameleonMetaInfo() {
        return this.chameleonMetaInfo;
    }

    public Context getContext() {
        return this.context;
    }

    public String getData() {
        return this.data;
    }

    public float getFaceAttrConfidence() {
        return this.faceAttrConfidence;
    }

    public float getFaceAttrQuality() {
        return this.quality;
    }

    public RectF getFaceAttrRect() {
        return this.faceAttrRect;
    }

    public byte[] getFaceImageContent() {
        return this.faceImageContent;
    }

    public Rect getFaceInfo() {
        return this.faceRect;
    }

    public String getMetaInfo() {
        return this.metaInfo;
    }

    public NfcInfo getNfcInfo() {
        return this.nfcInfo;
    }

    public List<byte[]> getOcrFileContents() {
        return this.ocrFileContents;
    }

    public List<String> getOcrFileIds() {
        return this.ocrFileIds;
    }

    public byte[] getOcrFrontBitmap() {
        return this.ocrFrontBitmap;
    }

    public OCRInfo getOcrInfo() {
        return this.ocrInfo;
    }

    public List<RectF> getOcrRegions() {
        return this.ocrRegions;
    }

    public String getOssFaceFile() {
        return this.ossFaceFile;
    }

    public List<Pair<String, String>> getOssOptionalFiles() {
        return this.ossOptionalFiles;
    }

    public String getOssPhotinusMetaFile() {
        return this.ossPhotinusMetaFile;
    }

    public String getOssPhotinusVideoFile() {
        return this.ossPhotinusVideoFile;
    }

    public String getOssVerifyVideo() {
        return this.ossVerifyVideo;
    }

    public String getOssVerifyVideoMd5() {
        return this.ossVerifyVideoMd5;
    }

    public ProtocolContent getProtocolContent() {
        return this.protocolContent;
    }

    public String getPubKey() {
        return this.pubKey;
    }

    public int getRetry() {
        return this.retry;
    }

    public List<String> getScreenVideoFileIds() {
        return this.screenVideoFileIds;
    }

    public String getUploadFaceImageMd5() {
        return this.uploadFaceImageMd5;
    }

    public String getVerifyCollectSig() {
        return this.verifyCollectSig;
    }

    public byte[] getVerifyContent() {
        return this.verifyContent;
    }

    public byte[] getVerifyContentSig() {
        return this.verifyContentSig;
    }

    public List<String> getVoiceAudioFileIds() {
        return this.voiceAudioFileIds;
    }

    public String getZimId() {
        return this.zimId;
    }

    public boolean isOssError() {
        return this.ossError;
    }

    public void preClean() {
        this.verifyContent = null;
        this.verifyContentSig = null;
        this.faceImageContent = null;
        this.ocrFrontBitmap = null;
        this.ocrFileContents.clear();
    }

    public ValidateParams setAppidToken(String str) {
        this.appidToken = str;
        return this;
    }

    public ValidateParams setChameleonFileName(List<String> list) {
        this.chameleonFileName = list;
        return this;
    }

    public ValidateParams setChameleonMetaInfo(String str) {
        this.chameleonMetaInfo = str;
        return this;
    }

    public ValidateParams setContext(Context context) {
        this.context = context;
        return this;
    }

    public ValidateParams setData(String str) {
        this.data = str;
        return this;
    }

    public ValidateParams setFaceAttrConfidence(float f) {
        this.faceAttrConfidence = f;
        return this;
    }

    public ValidateParams setFaceAttrQuality(float f) {
        this.quality = f;
        return this;
    }

    public ValidateParams setFaceAttrRect(RectF rectF) {
        this.faceAttrRect = rectF;
        return this;
    }

    public ValidateParams setFaceImage(byte[] bArr) {
        this.faceImageContent = bArr;
        return this;
    }

    public void setFaceRect(Rect rect) {
        this.faceRect = rect;
    }

    public ValidateParams setMetaInfo(String str) {
        this.metaInfo = str;
        return this;
    }

    public ValidateParams setNfcInfo(NfcInfo nfcInfo) {
        this.nfcInfo = nfcInfo;
        return this;
    }

    public void setOcrFileContents(List<byte[]> list) {
        this.ocrFileContents = list;
    }

    public void setOcrFileIds(List<String> list) {
        this.ocrFileIds = list;
    }

    public ValidateParams setOcrFrontBitmap(byte[] bArr) {
        this.ocrFrontBitmap = bArr;
        return this;
    }

    public ValidateParams setOcrInfo(OCRInfo oCRInfo) {
        this.ocrInfo = oCRInfo;
        return this;
    }

    public void setOcrRegions(List<RectF> list) {
        this.ocrRegions = list;
    }

    public ValidateParams setOssError(boolean z) {
        this.ossError = z;
        return this;
    }

    public ValidateParams setOssFaceFile(String str) {
        this.ossFaceFile = str;
        return this;
    }

    public void setOssOptionalFiles(List<Pair<String, String>> list) {
        this.ossOptionalFiles = list;
    }

    public ValidateParams setOssPhotinusMetaFile(String str) {
        this.ossPhotinusMetaFile = str;
        return this;
    }

    public ValidateParams setOssPhotinusVideoFile(String str) {
        this.ossPhotinusVideoFile = str;
        return this;
    }

    public ValidateParams setOssVerifyVideo(String str) {
        this.ossVerifyVideo = str;
        return this;
    }

    public ValidateParams setOssVerifyVideoMd5(String str) {
        this.ossVerifyVideoMd5 = str;
        return this;
    }

    public ValidateParams setProtocolContent(ProtocolContent protocolContent) {
        this.protocolContent = protocolContent;
        return this;
    }

    public ValidateParams setPubKey(String str) {
        this.pubKey = str;
        return this;
    }

    public ValidateParams setRetry(int i) {
        this.retry = i;
        return this;
    }

    public ValidateParams setScreenVideoFileIds(List<String> list) {
        this.screenVideoFileIds = list;
        return this;
    }

    public ValidateParams setUploadFaceImageMd5(String str) {
        this.uploadFaceImageMd5 = str;
        return this;
    }

    public ValidateParams setVerifyCollectSig(String str) {
        this.verifyCollectSig = str;
        return this;
    }

    public ValidateParams setVerifyContent(byte[] bArr) {
        this.verifyContent = bArr;
        return this;
    }

    public ValidateParams setVerifyContentSig(byte[] bArr) {
        this.verifyContentSig = bArr;
        return this;
    }

    public ValidateParams setVoiceAudioFileIds(List<String> list) {
        this.voiceAudioFileIds = list;
        return this;
    }

    public ValidateParams setZimId(String str) {
        this.zimId = str;
        return this;
    }
}
