package io.rong.message;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.media.MediaMetadataRetriever;
import android.media.ThumbnailUtils;
import android.net.Uri;
import android.text.TextUtils;
import android.util.Base64;
import androidx.media3.extractor.ts.PsExtractor;
import io.rong.common.FileUtils;
import io.rong.common.rlog.RLog;
import io.rong.imlib.NativeClient;
import io.rong.imlib.RCConfiguration;
import io.rong.imlib.model.Message;
import io.rong.imlib.model.MessageContent;
import io.rong.message.utils.BitmapUtil;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.IOException;

/* loaded from: classes3.dex */
public class SightMessageHandler extends MessageHandler<SightMessage> {
    private static final String TAG = "Sight-SightMessageHandler";
    private static final String VIDEO_THUMBNAIL_PATH = "/video/thumbnail/";
    private int THUMB_COMPRESSED_MIN_SIZE;
    private int THUMB_COMPRESSED_QUALITY;
    private int THUMB_COMPRESSED_SIZE;

    public SightMessageHandler(Context context) {
        super(context);
        this.THUMB_COMPRESSED_SIZE = PsExtractor.VIDEO_STREAM_MASK;
        this.THUMB_COMPRESSED_MIN_SIZE = 100;
        this.THUMB_COMPRESSED_QUALITY = 30;
    }

    @Override // io.rong.message.MessageHandler
    public void decodeMessage(Message message, SightMessage model) throws Throwable {
        byte[] bArrDecode;
        Uri uriObtainMediaFileSavedUri = NativeClient.getInstance().obtainMediaFileSavedUri();
        String str = FileUtils.getFileKey(message) + ".jpg";
        String str2 = uriObtainMediaFileSavedUri.toString() + VIDEO_THUMBNAIL_PATH;
        File file = new File(str2 + str);
        if (!TextUtils.isEmpty(model.getBase64()) && !file.exists()) {
            try {
                bArrDecode = Base64.decode(model.getBase64(), 2);
            } catch (IllegalArgumentException e) {
                RLog.e(TAG, "decodeMessage afterDecodeMessage Not Base64 Content!", e);
                bArrDecode = null;
            }
            if (!isImageFile(bArrDecode)) {
                RLog.e(TAG, "afterDecodeMessage Not Image File!");
                return;
            }
            FileUtils.byte2File(bArrDecode, str2, str);
        }
        model.setThumbUri(Uri.parse("file://" + str2 + str));
    }

    @Override // io.rong.message.MessageHandler
    public void encodeMessage(Message message) throws Throwable {
        SightMessage sightMessage;
        if (message.getContent() instanceof ReferenceMessage) {
            MessageContent referenceContent = ((ReferenceMessage) message.getContent()).getReferenceContent();
            if (!(referenceContent instanceof SightMessage)) {
                return;
            } else {
                sightMessage = (SightMessage) referenceContent;
            }
        } else if (!(message.getContent() instanceof SightMessage)) {
            return;
        } else {
            sightMessage = (SightMessage) message.getContent();
        }
        Uri uriObtainMediaFileSavedUri = NativeClient.getInstance().obtainMediaFileSavedUri();
        String str = FileUtils.getFileKey(message) + ".jpg";
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = true;
        getConfigVal(getContext().getResources());
        if (validThumbUrlHandle(sightMessage, uriObtainMediaFileSavedUri, str, options)) {
            return;
        }
        withoutThumbUrlHandle(sightMessage, uriObtainMediaFileSavedUri, str);
    }

    private void withoutThumbUrlHandle(SightMessage model, Uri uri, String name) throws Throwable {
        Bitmap frameAtTime;
        if (model != null) {
            try {
                try {
                    if (model.getLocalPath() != null) {
                        String strSubstring = model.getLocalPath().toString().substring(7);
                        RLog.d(TAG, "beforeEncodeMessage Thumbnail not save yet! " + strSubstring);
                        if (FileUtils.uriStartWithFile(model.getLocalPath())) {
                            frameAtTime = ThumbnailUtils.createVideoThumbnail(strSubstring, 1);
                        } else {
                            try {
                                MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
                                mediaMetadataRetriever.setDataSource(getContext(), model.getLocalPath());
                                frameAtTime = mediaMetadataRetriever.getFrameAtTime();
                            } catch (Exception e) {
                                RLog.e(TAG, "video get thumbnail error", e);
                                frameAtTime = null;
                            }
                        }
                        if (frameAtTime != null) {
                            File file = BitmapUtil.getFile(getContext(), frameAtTime);
                            if (frameAtTime.getWidth() > this.THUMB_COMPRESSED_SIZE || frameAtTime.getHeight() > this.THUMB_COMPRESSED_SIZE) {
                                frameAtTime = BitmapUtil.getThumbBitmap(getContext(), Uri.parse("file://" + file.getPath()), this.THUMB_COMPRESSED_SIZE, this.THUMB_COMPRESSED_MIN_SIZE);
                            }
                            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                            if (frameAtTime != null) {
                                frameAtTime.compress(Bitmap.CompressFormat.JPEG, this.THUMB_COMPRESSED_QUALITY, byteArrayOutputStream);
                            }
                            byte[] byteArray = byteArrayOutputStream.toByteArray();
                            model.setBase64(Base64.encodeToString(byteArray, 2));
                            byteArrayOutputStream.close();
                            FileUtils.byte2File(byteArray, uri.toString() + VIDEO_THUMBNAIL_PATH, name);
                            model.setThumbUri(Uri.parse("file://" + uri.toString() + VIDEO_THUMBNAIL_PATH + name));
                            if (frameAtTime != null && !frameAtTime.isRecycled()) {
                                frameAtTime.recycle();
                            }
                            if (file.exists()) {
                                RLog.i(TAG, "result :" + file.delete());
                                return;
                            }
                            return;
                        }
                        return;
                    }
                } catch (Exception e2) {
                    RLog.e(TAG, "encodeMessage exception", e2);
                    return;
                }
            } catch (IOException e3) {
                RLog.e(TAG, "encodeMessage beforeEncodeMessage IOException", e3);
                return;
            } catch (IllegalArgumentException e4) {
                RLog.e(TAG, "encodeMessage beforeEncodeMessage Not Base64 Content!", e4);
                return;
            }
        }
        RLog.d(TAG, "model or model.getLocalPath() is null ");
    }

    private boolean validThumbUrlHandle(SightMessage model, Uri uri, String name, BitmapFactory.Options options) throws Throwable {
        if (model == null || !FileUtils.isValidateLocalUri(model.getThumbUri())) {
            return false;
        }
        File file = new File(uri.toString() + VIDEO_THUMBNAIL_PATH + name);
        if (file.exists()) {
            model.setThumbUri(Uri.parse("file://" + uri.toString() + VIDEO_THUMBNAIL_PATH + name));
            byte[] bArrFile2byte = FileUtils.file2byte(file);
            if (bArrFile2byte.length > 0) {
                model.setBase64(Base64.encodeToString(bArrFile2byte, 2));
            }
            return true;
        }
        try {
            BitmapUtil.getFactoryBitmap(getContext(), model.getThumbUri(), options);
            if (options.outWidth <= this.THUMB_COMPRESSED_SIZE && options.outHeight <= this.THUMB_COMPRESSED_SIZE) {
                byte[] bArrFile2byte2 = FileUtils.file2byte(getContext(), model.getThumbUri());
                if (bArrFile2byte2.length <= 0) {
                    return false;
                }
                model.setBase64(Base64.encodeToString(bArrFile2byte2, 2));
                String str = uri + VIDEO_THUMBNAIL_PATH;
                if (!FileUtils.copyFileToInternal(getContext(), model.getThumbUri(), str, name)) {
                    return false;
                }
                model.setThumbUri(Uri.parse("file://" + str + name));
                return true;
            }
            Bitmap thumbBitmap = BitmapUtil.getThumbBitmap(getContext(), model.getThumbUri(), this.THUMB_COMPRESSED_SIZE, this.THUMB_COMPRESSED_MIN_SIZE);
            if (thumbBitmap == null) {
                return false;
            }
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            if (!thumbBitmap.compress(Bitmap.CompressFormat.JPEG, this.THUMB_COMPRESSED_QUALITY, byteArrayOutputStream)) {
                thumbBitmap.compress(Bitmap.CompressFormat.PNG, this.THUMB_COMPRESSED_QUALITY, byteArrayOutputStream);
            }
            byte[] byteArray = byteArrayOutputStream.toByteArray();
            model.setBase64(Base64.encodeToString(byteArray, 2));
            byteArrayOutputStream.close();
            FileUtils.byte2File(byteArray, uri.toString() + VIDEO_THUMBNAIL_PATH, name);
            model.setThumbUri(Uri.parse("file://" + uri.toString() + VIDEO_THUMBNAIL_PATH + name));
            if (!thumbBitmap.isRecycled()) {
                thumbBitmap.recycle();
            }
            return true;
        } catch (IOException e) {
            RLog.e(TAG, e.toString());
            return false;
        }
    }

    private void getConfigVal(Resources resources) {
        try {
            this.THUMB_COMPRESSED_QUALITY = RCConfiguration.getInstance().getThumbQuality();
            this.THUMB_COMPRESSED_SIZE = RCConfiguration.getInstance().getThumbCompressSize();
            this.THUMB_COMPRESSED_MIN_SIZE = RCConfiguration.getInstance().getThumbCompressMinSize();
        } catch (Resources.NotFoundException e) {
            RLog.e(TAG, e.toString());
        }
    }

    private static boolean isImageFile(byte[] data) {
        if (data == null || data.length == 0) {
            return false;
        }
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = true;
        BitmapFactory.decodeByteArray(data, 0, data.length, options);
        return options.outWidth != -1;
    }
}
