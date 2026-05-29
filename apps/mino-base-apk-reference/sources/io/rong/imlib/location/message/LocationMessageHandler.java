package io.rong.imlib.location.message;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.net.Uri;
import android.text.TextUtils;
import android.util.Base64;
import androidx.media3.extractor.ts.PsExtractor;
import androidx.vectordrawable.graphics.drawable.PathInterpolatorCompat;
import com.alipay.sdk.m.n.a;
import io.rong.common.FileUtils;
import io.rong.common.LibStorageUtils;
import io.rong.common.rlog.RLog;
import io.rong.imlib.NativeClient;
import io.rong.imlib.common.NetUtils;
import io.rong.imlib.filetransfer.download.BaseRequest;
import io.rong.imlib.model.Message;
import io.rong.imlib.model.MessageContent;
import io.rong.message.MessageHandler;
import io.rong.message.ReferenceMessage;
import io.rong.message.utils.BitmapUtil;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URL;

/* loaded from: classes.dex */
public class LocationMessageHandler extends MessageHandler<LocationMessage> {
    private static final String TAG = "LocationMessageHandler";
    private int THUMB_COMPRESSED_QUALITY;
    private int THUMB_HEIGHT;
    private int THUMB_WIDTH;

    public LocationMessageHandler(Context context) {
        super(context);
        this.THUMB_WIDTH = 408;
        this.THUMB_HEIGHT = PsExtractor.VIDEO_STREAM_MASK;
        this.THUMB_COMPRESSED_QUALITY = 70;
    }

    @Override // io.rong.message.MessageHandler
    public void decodeMessage(Message message, LocationMessage content) throws Throwable {
        String str = FileUtils.getFileKey(message) + "";
        Uri uriObtainMediaFileSavedUri = NativeClient.getInstance().obtainMediaFileSavedUri();
        File file = new File(uriObtainMediaFileSavedUri.toString() + str);
        if (file.exists()) {
            content.setImgUri(Uri.fromFile(file));
            return;
        }
        if (content != null) {
            String base64 = content.getBase64();
            if (TextUtils.isEmpty(base64)) {
                return;
            }
            if (base64.startsWith(a.s)) {
                content.setImgUri(Uri.parse(base64));
                content.setBase64(null);
                return;
            }
            try {
                File fileByte2File = FileUtils.byte2File(Base64.decode(content.getBase64(), 2), uriObtainMediaFileSavedUri.toString(), str + "");
                if (content.getImgUri() == null) {
                    if (fileByte2File != null && fileByte2File.exists()) {
                        content.setImgUri(Uri.fromFile(fileByte2File));
                    } else {
                        RLog.e(TAG, "getImgUri is null");
                    }
                }
            } catch (IllegalArgumentException e) {
                RLog.e(TAG, "Not Base64 Content!");
                RLog.e(TAG, "IllegalArgumentException", e);
            }
            message.setContent(content);
            content.setBase64(null);
        }
    }

    @Override // io.rong.message.MessageHandler
    public void encodeMessage(Message message) throws Throwable {
        LocationMessage locationMessage;
        String path;
        if (message.getContent() instanceof ReferenceMessage) {
            MessageContent referenceContent = ((ReferenceMessage) message.getContent()).getReferenceContent();
            if (!(referenceContent instanceof LocationMessage)) {
                return;
            } else {
                locationMessage = (LocationMessage) referenceContent;
            }
        } else if (!(message.getContent() instanceof LocationMessage)) {
            return;
        } else {
            locationMessage = (LocationMessage) message.getContent();
        }
        if (locationMessage.getImgUri() == null) {
            RLog.w(TAG, "No thumbnail uri.");
            if (this.mHandleMessageListener != null) {
                this.mHandleMessageListener.onHandleResult(message, 0);
                return;
            }
            return;
        }
        Uri uriObtainMediaFileSavedUri = NativeClient.getInstance().obtainMediaFileSavedUri();
        String scheme = locationMessage.getImgUri().getScheme();
        if (!TextUtils.isEmpty(scheme) && scheme.equalsIgnoreCase(LibStorageUtils.FILE)) {
            path = locationMessage.getImgUri().getPath();
        } else {
            File fileLoadLocationThumbnail = loadLocationThumbnail(locationMessage, FileUtils.getFileKey(message) + "");
            path = fileLoadLocationThumbnail != null ? fileLoadLocationThumbnail.getPath() : null;
        }
        if (path == null) {
            RLog.e(TAG, "load thumbnailPath null!");
            if (this.mHandleMessageListener != null) {
                this.mHandleMessageListener.onHandleResult(message, -1);
                return;
            }
            return;
        }
        Resources resources = getContext().getResources();
        try {
            this.THUMB_COMPRESSED_QUALITY = resources.getInteger(resources.getIdentifier("rc_location_thumb_quality", "integer", getContext().getPackageName()));
            this.THUMB_WIDTH = resources.getInteger(resources.getIdentifier("rc_location_thumb_width", "integer", getContext().getPackageName()));
            this.THUMB_HEIGHT = resources.getInteger(resources.getIdentifier("rc_location_thumb_height", "integer", getContext().getPackageName()));
        } catch (Resources.NotFoundException e) {
            e.printStackTrace();
        }
        this.THUMB_WIDTH = (int) (((this.THUMB_WIDTH / 2.0f) * resources.getDisplayMetrics().density) + 0.5f);
        int i = (int) (((this.THUMB_HEIGHT / 2.0f) * resources.getDisplayMetrics().density) + 0.5f);
        this.THUMB_HEIGHT = i;
        try {
            Bitmap bitmapInterceptBitmap = BitmapUtil.interceptBitmap(path, this.THUMB_WIDTH, i);
            if (bitmapInterceptBitmap != null) {
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                bitmapInterceptBitmap.compress(Bitmap.CompressFormat.JPEG, this.THUMB_COMPRESSED_QUALITY, byteArrayOutputStream);
                byte[] byteArray = byteArrayOutputStream.toByteArray();
                byteArrayOutputStream.close();
                locationMessage.setBase64(Base64.encodeToString(byteArray, 2));
                File fileByte2File = FileUtils.byte2File(byteArray, uriObtainMediaFileSavedUri.toString(), FileUtils.getFileKey(message) + "");
                if (fileByte2File != null && fileByte2File.exists()) {
                    locationMessage.setImgUri(Uri.fromFile(fileByte2File));
                }
                if (!bitmapInterceptBitmap.isRecycled()) {
                    bitmapInterceptBitmap.recycle();
                }
                if (this.mHandleMessageListener != null) {
                    this.mHandleMessageListener.onHandleResult(message, 0);
                    return;
                }
                return;
            }
            RLog.e(TAG, "get null bitmap!");
            if (this.mHandleMessageListener != null) {
                this.mHandleMessageListener.onHandleResult(message, -1);
            }
        } catch (Exception e2) {
            RLog.e(TAG, "Not Base64 Content!");
            RLog.e(TAG, "Exception ", e2);
            if (this.mHandleMessageListener != null) {
                this.mHandleMessageListener.onHandleResult(message, -1);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:101:0x0121 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:103:0x0100 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:110:0x00f7 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00f2  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x011c  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x012a A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r7v0 */
    /* JADX WARN: Type inference failed for: r7v1 */
    /* JADX WARN: Type inference failed for: r7v13 */
    /* JADX WARN: Type inference failed for: r7v19 */
    /* JADX WARN: Type inference failed for: r7v2, types: [java.io.FileOutputStream] */
    /* JADX WARN: Type inference failed for: r7v20 */
    /* JADX WARN: Type inference failed for: r7v21 */
    /* JADX WARN: Type inference failed for: r7v22, types: [java.io.FileOutputStream] */
    /* JADX WARN: Type inference failed for: r7v24 */
    /* JADX WARN: Type inference failed for: r7v25 */
    /* JADX WARN: Type inference failed for: r7v26 */
    /* JADX WARN: Type inference failed for: r7v3, types: [java.io.FileOutputStream] */
    /* JADX WARN: Type inference failed for: r7v4 */
    /* JADX WARN: Type inference failed for: r7v7 */
    /* JADX WARN: Type inference failed for: r8v6, types: [java.io.File] */
    /* JADX WARN: Type inference failed for: r9v0, types: [java.io.File] */
    /* JADX WARN: Type inference failed for: r9v1 */
    /* JADX WARN: Type inference failed for: r9v2, types: [java.io.File] */
    /* JADX WARN: Type inference failed for: r9v4, types: [java.io.File] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private File loadLocationThumbnail(LocationMessage locationMessage, String str) throws Throwable {
        InputStream inputStream;
        ?? fileOutputStream;
        InputStream inputStream2;
        Object obj;
        InputStream inputStream3;
        FileOutputStream fileOutputStream2;
        ?? file;
        InputStream inputStream4;
        InputStream inputStream5;
        InputStream inputStream6;
        HttpURLConnection httpURLConnection = null;
        InputStream inputStream7 = null;
        httpURLConnection = null;
        if (getContext() == null) {
            return null;
        }
        int i = 0;
        try {
            HttpURLConnection httpURLConnectionCreateURLConnection = NetUtils.createURLConnection(new URL(locationMessage.getImgUri().toString()).toString());
            try {
                httpURLConnectionCreateURLConnection.setRequestMethod(BaseRequest.METHOD_GET);
                httpURLConnectionCreateURLConnection.setReadTimeout(PathInterpolatorCompat.MAX_NUM_POINTS);
                httpURLConnectionCreateURLConnection.connect();
                int responseCode = httpURLConnectionCreateURLConnection.getResponseCode();
                if (responseCode < 200 || responseCode >= 300) {
                    fileOutputStream2 = null;
                    file = null;
                } else {
                    try {
                        try {
                            String internalCachePath = FileUtils.getInternalCachePath(getContext(), "location");
                            ?? file2 = new File(internalCachePath);
                            try {
                                if (!file2.exists() && !file2.mkdirs()) {
                                    RLog.e(TAG, "Created folders unSuccessfully");
                                }
                                file = new File(internalCachePath, str);
                            } catch (Exception e) {
                                e = e;
                                inputStream4 = null;
                                i = responseCode;
                                inputStream5 = file2;
                            }
                        } catch (Throwable th) {
                            th = th;
                            fileOutputStream = 0;
                            i = responseCode;
                            httpURLConnection = httpURLConnectionCreateURLConnection;
                            inputStream = fileOutputStream;
                            if (httpURLConnection != null) {
                                httpURLConnection.disconnect();
                            }
                            if (inputStream != null) {
                                try {
                                    inputStream.close();
                                } catch (IOException unused) {
                                    RLog.d(TAG, "is close error");
                                }
                            }
                            if (fileOutputStream != 0) {
                                try {
                                    fileOutputStream.close();
                                } catch (IOException unused2) {
                                    RLog.d(TAG, "os close error");
                                }
                            }
                            RLog.d(TAG, "loadLocationThumbnail result : " + i);
                            throw th;
                        }
                    } catch (Exception e2) {
                        e = e2;
                        obj = null;
                        inputStream3 = null;
                        i = responseCode;
                        httpURLConnection = httpURLConnectionCreateURLConnection;
                        inputStream = inputStream3;
                        fileOutputStream = obj;
                        inputStream2 = inputStream3;
                        try {
                            RLog.e(TAG, "Exception ", e);
                            if (httpURLConnection != null) {
                                httpURLConnection.disconnect();
                            }
                            if (inputStream != null) {
                                try {
                                    inputStream.close();
                                } catch (IOException unused3) {
                                    RLog.d(TAG, "is close error");
                                }
                            }
                            if (fileOutputStream != 0) {
                                try {
                                    fileOutputStream.close();
                                } catch (IOException unused4) {
                                    RLog.d(TAG, "os close error");
                                }
                            }
                            RLog.d(TAG, "loadLocationThumbnail result : " + i);
                            return inputStream2;
                        } catch (Throwable th2) {
                            th = th2;
                            if (httpURLConnection != null) {
                            }
                            if (inputStream != null) {
                            }
                            if (fileOutputStream != 0) {
                            }
                            RLog.d(TAG, "loadLocationThumbnail result : " + i);
                            throw th;
                        }
                    }
                    try {
                        inputStream6 = httpURLConnectionCreateURLConnection.getInputStream();
                        try {
                            fileOutputStream = new FileOutputStream((File) file);
                        } catch (Exception e3) {
                            fileOutputStream = 0;
                            inputStream2 = file;
                            httpURLConnection = httpURLConnectionCreateURLConnection;
                            inputStream = inputStream6;
                            e = e3;
                            i = responseCode;
                        } catch (Throwable th3) {
                            th = th3;
                            fileOutputStream = 0;
                        }
                    } catch (Exception e4) {
                        e = e4;
                        inputStream4 = null;
                        i = responseCode;
                        inputStream5 = file;
                        httpURLConnection = httpURLConnectionCreateURLConnection;
                        inputStream = inputStream4;
                        fileOutputStream = inputStream4;
                        inputStream2 = inputStream5;
                        RLog.e(TAG, "Exception ", e);
                        if (httpURLConnection != null) {
                        }
                        if (inputStream != null) {
                        }
                        if (fileOutputStream != 0) {
                        }
                        RLog.d(TAG, "loadLocationThumbnail result : " + i);
                        return inputStream2;
                    }
                    try {
                        byte[] bArr = new byte[1024];
                        while (true) {
                            int i2 = inputStream6.read(bArr);
                            if (i2 == -1) {
                                break;
                            }
                            fileOutputStream.write(bArr, 0, i2);
                        }
                        inputStream7 = inputStream6;
                        fileOutputStream2 = fileOutputStream;
                    } catch (Exception e5) {
                        httpURLConnection = httpURLConnectionCreateURLConnection;
                        inputStream = inputStream6;
                        e = e5;
                        i = responseCode;
                        inputStream2 = file;
                        fileOutputStream = fileOutputStream;
                        RLog.e(TAG, "Exception ", e);
                        if (httpURLConnection != null) {
                        }
                        if (inputStream != null) {
                        }
                        if (fileOutputStream != 0) {
                        }
                        RLog.d(TAG, "loadLocationThumbnail result : " + i);
                        return inputStream2;
                    } catch (Throwable th4) {
                        th = th4;
                        httpURLConnection = httpURLConnectionCreateURLConnection;
                        inputStream = inputStream6;
                        th = th;
                        i = responseCode;
                        if (httpURLConnection != null) {
                        }
                        if (inputStream != null) {
                        }
                        if (fileOutputStream != 0) {
                        }
                        RLog.d(TAG, "loadLocationThumbnail result : " + i);
                        throw th;
                    }
                }
                if (httpURLConnectionCreateURLConnection != null) {
                    httpURLConnectionCreateURLConnection.disconnect();
                }
                if (inputStream7 != null) {
                    try {
                        inputStream7.close();
                    } catch (IOException unused5) {
                        RLog.d(TAG, "is close error");
                    }
                }
                if (fileOutputStream2 != null) {
                    try {
                        fileOutputStream2.close();
                    } catch (IOException unused6) {
                        RLog.d(TAG, "os close error");
                    }
                }
                RLog.d(TAG, "loadLocationThumbnail result : " + responseCode);
                return file;
            } catch (Exception e6) {
                e = e6;
                obj = null;
                inputStream3 = null;
            } catch (Throwable th5) {
                th = th5;
                fileOutputStream = 0;
            }
        } catch (Exception e7) {
            e = e7;
            inputStream = null;
            fileOutputStream = 0;
            inputStream2 = null;
        } catch (Throwable th6) {
            th = th6;
            inputStream = null;
            fileOutputStream = 0;
        }
    }
}
