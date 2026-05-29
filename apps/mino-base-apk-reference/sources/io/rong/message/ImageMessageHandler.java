package io.rong.message;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.net.Uri;
import android.text.TextUtils;
import android.util.Base64;
import androidx.media3.common.MimeTypes;
import androidx.media3.extractor.ts.PsExtractor;
import com.tencent.mm.opensdk.constants.ConstantsAPI;
import io.rong.common.FileInfo;
import io.rong.common.FileUtils;
import io.rong.common.rlog.RLog;
import io.rong.imlib.NativeClient;
import io.rong.imlib.RCConfiguration;
import io.rong.imlib.model.Message;
import io.rong.imlib.model.MessageContent;
import io.rong.message.utils.BitmapUtil;
import java.io.BufferedOutputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;

/* loaded from: classes3.dex */
public class ImageMessageHandler extends MessageHandler<ImageMessage> {
    private static final int COMPRESSED_FULL_QUALITY = 100;
    private static final String IMAGE_LOCAL_PATH = "/image/local/";
    private static final String IMAGE_THUMBNAIL_PATH = "/image/thumbnail/";
    private static final int MAX_FILE_LENGTH = 20480;
    private static final String TAG = "ImageMessageHandler";
    private int COMPRESSED_QUALITY;
    private int COMPRESSED_SIZE;
    private int MAX_ORIGINAL_IMAGE_SIZE;
    private int THUMB_COMPRESSED_MIN_SIZE;
    private int THUMB_COMPRESSED_QUALITY;
    private int THUMB_COMPRESSED_SIZE;

    public ImageMessageHandler(Context context) {
        super(context);
        this.COMPRESSED_SIZE = 1080;
        this.COMPRESSED_QUALITY = 70;
        this.MAX_ORIGINAL_IMAGE_SIZE = 500;
        this.THUMB_COMPRESSED_SIZE = PsExtractor.VIDEO_STREAM_MASK;
        this.THUMB_COMPRESSED_MIN_SIZE = 100;
        this.THUMB_COMPRESSED_QUALITY = 30;
    }

    @Override // io.rong.message.MessageHandler
    public void decodeMessage(Message message, ImageMessage model) throws Throwable {
        byte[] bArrDecode;
        Uri uriObtainMediaFileSavedUri = NativeClient.getInstance().obtainMediaFileSavedUri();
        String str = FileUtils.getFileKey(message) + ".jpg";
        String str2 = uriObtainMediaFileSavedUri.toString() + IMAGE_THUMBNAIL_PATH;
        if (FileUtils.isFileExistsWithUri(getContext(), model.getLocalUri())) {
            if (model.getLocalUri() != null) {
                String string = model.getLocalUri().toString();
                if (!FileUtils.uriStartWithFile(model.getLocalUri()) && !FileUtils.uriStartWithContent(model.getLocalUri())) {
                    model.setLocalUri(Uri.parse("file://" + string));
                }
            }
        } else {
            model.setLocalUri(null);
        }
        File file = new File(str2 + str);
        if (!TextUtils.isEmpty(model.getBase64()) && !file.exists()) {
            try {
                bArrDecode = Base64.decode(model.getBase64(), 2);
            } catch (IllegalArgumentException e) {
                RLog.e(TAG, "afterDecodeMessage Not Base64 Content!");
                RLog.e(TAG, "IllegalArgumentException ", e);
                bArrDecode = null;
            }
            if (!isImageFile(bArrDecode)) {
                RLog.e(TAG, "afterDecodeMessage Not Image File!");
                return;
            }
            FileUtils.byte2File(bArrDecode, str2, str);
        }
        model.setThumUri(Uri.parse("file://" + str2 + str));
        model.setBase64(null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:40:0x015a  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0255 A[Catch: Exception -> 0x0365, TryCatch #1 {Exception -> 0x0365, blocks: (B:20:0x0105, B:22:0x0114, B:24:0x0119, B:26:0x012f, B:29:0x0137, B:43:0x015f, B:45:0x016d, B:49:0x017d, B:51:0x0195, B:53:0x01f3, B:54:0x01f8, B:56:0x0207, B:58:0x023b, B:46:0x0172, B:59:0x0255, B:61:0x027e, B:34:0x0146, B:37:0x0150), top: B:121:0x0105 }] */
    /* JADX WARN: Removed duplicated region for block: B:61:0x027e A[Catch: Exception -> 0x0365, TRY_LEAVE, TryCatch #1 {Exception -> 0x0365, blocks: (B:20:0x0105, B:22:0x0114, B:24:0x0119, B:26:0x012f, B:29:0x0137, B:43:0x015f, B:45:0x016d, B:49:0x017d, B:51:0x0195, B:53:0x01f3, B:54:0x01f8, B:56:0x0207, B:58:0x023b, B:46:0x0172, B:59:0x0255, B:61:0x027e, B:34:0x0146, B:37:0x0150), top: B:121:0x0105 }] */
    /* JADX WARN: Type inference failed for: r9v13, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r9v26 */
    /* JADX WARN: Type inference failed for: r9v27 */
    /* JADX WARN: Type inference failed for: r9v8 */
    /* JADX WARN: Type inference failed for: r9v9 */
    @Override // io.rong.message.MessageHandler
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void encodeMessage(Message message) throws Throwable {
        ImageMessage imageMessage;
        int i;
        long size;
        String str;
        char c;
        Bitmap factoryBitmap;
        long size2;
        if (message.getContent() instanceof ReferenceMessage) {
            MessageContent referenceContent = ((ReferenceMessage) message.getContent()).getReferenceContent();
            if (!(referenceContent instanceof ImageMessage)) {
                return;
            } else {
                imageMessage = (ImageMessage) referenceContent;
            }
        } else if (!(message.getContent() instanceof ImageMessage)) {
            return;
        } else {
            imageMessage = (ImageMessage) message.getContent();
        }
        Uri uriObtainMediaFileSavedUri = NativeClient.getInstance().obtainMediaFileSavedUri();
        String str2 = FileUtils.getFileKey(message) + ".jpg";
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = true;
        this.COMPRESSED_QUALITY = RCConfiguration.getInstance().getImageQuality();
        this.COMPRESSED_SIZE = RCConfiguration.getInstance().getImageSize();
        this.MAX_ORIGINAL_IMAGE_SIZE = RCConfiguration.getInstance().getMaxOriginalImageSize();
        this.THUMB_COMPRESSED_QUALITY = RCConfiguration.getInstance().getThumbQuality();
        this.THUMB_COMPRESSED_SIZE = RCConfiguration.getInstance().getThumbCompressSize();
        this.THUMB_COMPRESSED_MIN_SIZE = RCConfiguration.getInstance().getThumbCompressMinSize();
        if (imageMessage == null || !FileUtils.isValidateLocalUri(imageMessage.getThumUri())) {
            i = 100;
        } else {
            File file = new File(uriObtainMediaFileSavedUri.toString() + IMAGE_THUMBNAIL_PATH + str2);
            if (file.exists()) {
                imageMessage.setThumUri(Uri.parse("file://" + uriObtainMediaFileSavedUri + IMAGE_THUMBNAIL_PATH + str2));
                byte[] bArrFile2byte = FileUtils.file2byte(file);
                if (bArrFile2byte.length > 0) {
                    int[] imageSize = getImageSize(bArrFile2byte);
                    imageMessage.setThumWidth(imageSize[0]);
                    imageMessage.setThumHeight(imageSize[1]);
                    imageMessage.setBase64(Base64.encodeToString(bArrFile2byte, 2));
                }
            } else {
                try {
                    BitmapUtil.getFactoryBitmap(getContext(), imageMessage.getThumUri(), options);
                    str = options.outMimeType != null ? options.outMimeType : "";
                    RLog.d(TAG, "Image format:" + ((String) str));
                } catch (Exception e) {
                    e = e;
                    str = 100;
                }
                try {
                    if (options.outWidth > this.THUMB_COMPRESSED_SIZE || options.outHeight > this.THUMB_COMPRESSED_SIZE) {
                        i = 100;
                        i = 100;
                        i = 100;
                        Bitmap thumbBitmap = BitmapUtil.getThumbBitmap(getContext(), imageMessage.getThumUri(), this.THUMB_COMPRESSED_SIZE, this.THUMB_COMPRESSED_MIN_SIZE);
                        if (thumbBitmap != null) {
                            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                            if (!thumbBitmap.compress(Bitmap.CompressFormat.JPEG, this.THUMB_COMPRESSED_QUALITY, byteArrayOutputStream)) {
                                thumbBitmap.compress(Bitmap.CompressFormat.PNG, this.THUMB_COMPRESSED_QUALITY, byteArrayOutputStream);
                            }
                            byte[] byteArray = byteArrayOutputStream.toByteArray();
                            imageMessage.setThumWidth(thumbBitmap.getWidth());
                            imageMessage.setThumHeight(thumbBitmap.getHeight());
                            imageMessage.setBase64(Base64.encodeToString(byteArray, 2));
                            byteArrayOutputStream.close();
                            FileUtils.byte2File(byteArray, uriObtainMediaFileSavedUri + IMAGE_THUMBNAIL_PATH, str2);
                            imageMessage.setThumUri(Uri.parse("file://" + uriObtainMediaFileSavedUri + IMAGE_THUMBNAIL_PATH + str2));
                            if (!thumbBitmap.isRecycled()) {
                                thumbBitmap.recycle();
                            }
                        }
                    } else {
                        int iHashCode = str.hashCode();
                        if (iHashCode != -1487018032) {
                            c = (iHashCode == -879267568 && str.equals("image/gif")) ? (char) 0 : (char) 65535;
                            if (c != 0 || c == 1) {
                                BitmapFactory.Options options2 = new BitmapFactory.Options();
                                options2.inJustDecodeBounds = false;
                                RLog.d(TAG, "beforeEncodeMessage Thumbnail not save yet! " + imageMessage.getThumUri());
                                factoryBitmap = BitmapUtil.getFactoryBitmap(getContext(), imageMessage.getThumUri(), options2);
                                if (factoryBitmap == null) {
                                    ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream();
                                    i = 100;
                                    i = 100;
                                    factoryBitmap.compress(Bitmap.CompressFormat.JPEG, 100, byteArrayOutputStream2);
                                    byte[] byteArray2 = byteArrayOutputStream2.toByteArray();
                                    byteArrayOutputStream2.close();
                                    if (byteArray2 != null) {
                                        imageMessage.setThumWidth(factoryBitmap.getWidth());
                                        imageMessage.setThumHeight(factoryBitmap.getHeight());
                                        imageMessage.setBase64(Base64.encodeToString(byteArray2, 2));
                                        FileUtils.byte2File(byteArray2, uriObtainMediaFileSavedUri + IMAGE_THUMBNAIL_PATH, str2);
                                        imageMessage.setThumUri(Uri.parse("file://" + uriObtainMediaFileSavedUri + IMAGE_THUMBNAIL_PATH + str2));
                                    }
                                    if (!factoryBitmap.isRecycled()) {
                                        factoryBitmap.recycle();
                                    }
                                }
                            } else {
                                FileInfo fileInfoByUri = FileUtils.getFileInfoByUri(getContext(), imageMessage.getThumUri());
                                if (fileInfoByUri != null) {
                                    size2 = fileInfoByUri.getSize();
                                } else {
                                    RLog.e(TAG, "ContentDocument is null");
                                    size2 = 0;
                                }
                                if (size2 > 20480) {
                                    Bitmap thumbBitmap2 = BitmapUtil.getThumbBitmap(getContext(), imageMessage.getThumUri(), Math.max(options.outWidth, options.outHeight), this.THUMB_COMPRESSED_MIN_SIZE);
                                    if (thumbBitmap2 != null) {
                                        ByteArrayOutputStream byteArrayOutputStream3 = new ByteArrayOutputStream();
                                        thumbBitmap2.compress(Bitmap.CompressFormat.JPEG, this.THUMB_COMPRESSED_QUALITY, byteArrayOutputStream3);
                                        byte[] byteArray3 = byteArrayOutputStream3.toByteArray();
                                        imageMessage.setThumWidth(thumbBitmap2.getWidth());
                                        imageMessage.setThumHeight(thumbBitmap2.getHeight());
                                        imageMessage.setBase64(Base64.encodeToString(byteArray3, 2));
                                        byteArrayOutputStream3.close();
                                        FileUtils.byte2File(byteArray3, uriObtainMediaFileSavedUri + IMAGE_THUMBNAIL_PATH, str2);
                                        imageMessage.setThumUri(Uri.parse("file://" + uriObtainMediaFileSavedUri + IMAGE_THUMBNAIL_PATH + str2));
                                        if (!thumbBitmap2.isRecycled()) {
                                            thumbBitmap2.recycle();
                                        }
                                    }
                                } else {
                                    byte[] bArrFile2byte2 = FileUtils.file2byte(getContext(), imageMessage.getThumUri());
                                    if (bArrFile2byte2.length > 0) {
                                        int[] imageSize2 = getImageSize(bArrFile2byte2);
                                        imageMessage.setThumWidth(imageSize2[0]);
                                        imageMessage.setThumHeight(imageSize2[1]);
                                        imageMessage.setBase64(Base64.encodeToString(bArrFile2byte2, 2));
                                        String str3 = uriObtainMediaFileSavedUri + IMAGE_THUMBNAIL_PATH;
                                        if (FileUtils.copyFileToInternal(getContext(), imageMessage.getThumUri(), str3, str2)) {
                                            imageMessage.setThumUri(Uri.parse("file://" + str3 + str2));
                                        }
                                    }
                                }
                            }
                        } else {
                            if (str.equals(MimeTypes.IMAGE_WEBP)) {
                                c = 1;
                            }
                            if (c != 0) {
                                BitmapFactory.Options options22 = new BitmapFactory.Options();
                                options22.inJustDecodeBounds = false;
                                RLog.d(TAG, "beforeEncodeMessage Thumbnail not save yet! " + imageMessage.getThumUri());
                                factoryBitmap = BitmapUtil.getFactoryBitmap(getContext(), imageMessage.getThumUri(), options22);
                                if (factoryBitmap == null) {
                                }
                            }
                        }
                    }
                } catch (Exception e2) {
                    e = e2;
                    RLog.e(TAG, "Exception ", e);
                    i = str;
                    if (imageMessage == null) {
                    } else {
                        return;
                    }
                }
            }
            i = 100;
        }
        if (imageMessage == null && FileUtils.isValidateLocalUri(imageMessage.getLocalUri())) {
            if (new File(uriObtainMediaFileSavedUri.toString() + IMAGE_LOCAL_PATH + str2).exists()) {
                imageMessage.setLocalUri(Uri.parse("file://" + uriObtainMediaFileSavedUri + IMAGE_LOCAL_PATH + str2));
                return;
            }
            try {
                BitmapUtil.getFactoryBitmap(getContext(), imageMessage.getLocalUri(), options);
                FileInfo fileInfoByUri2 = FileUtils.getFileInfoByUri(getContext(), imageMessage.getLocalUri());
                if (fileInfoByUri2 != null) {
                    size = fileInfoByUri2.getSize();
                } else {
                    RLog.e(TAG, "ContentDocument is null");
                    size = 0;
                }
                long j = size / ConstantsAPI.AppSupportContentFlag.MMAPP_SUPPORT_XLS;
                if (!imageMessage.isFull()) {
                    Bitmap newResizedBitmap = BitmapUtil.getNewResizedBitmap(getContext(), imageMessage.getLocalUri(), this.COMPRESSED_SIZE);
                    if (newResizedBitmap != null) {
                        String str4 = uriObtainMediaFileSavedUri + IMAGE_LOCAL_PATH;
                        File file2 = new File(str4);
                        if (!file2.exists() && !file2.mkdirs()) {
                            RLog.e(TAG, "Created folders unSuccessfully");
                        }
                        BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(new FileOutputStream(new File(str4 + str2)));
                        int i2 = j > ((long) this.MAX_ORIGINAL_IMAGE_SIZE) ? this.COMPRESSED_QUALITY : i;
                        if (!newResizedBitmap.compress(Bitmap.CompressFormat.JPEG, i2, bufferedOutputStream)) {
                            newResizedBitmap.compress(Bitmap.CompressFormat.PNG, i2, bufferedOutputStream);
                        }
                        bufferedOutputStream.close();
                        imageMessage.setLocalUri(Uri.parse("file://" + str4 + str2));
                        if (newResizedBitmap.isRecycled()) {
                            return;
                        }
                        newResizedBitmap.recycle();
                        return;
                    }
                    return;
                }
                if (FileUtils.copyFileToInternal(getContext(), imageMessage.getLocalUri(), uriObtainMediaFileSavedUri + IMAGE_LOCAL_PATH, str2)) {
                    imageMessage.setLocalUri(Uri.parse("file://" + uriObtainMediaFileSavedUri + IMAGE_LOCAL_PATH + str2));
                }
            } catch (IOException e3) {
                RLog.e(TAG, "IOException  ", e3);
                RLog.e(TAG, "beforeEncodeMessage IOException");
            }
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

    public static int[] getImageSize(byte[] data) {
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = true;
        BitmapFactory.decodeByteArray(data, 0, data.length, options);
        return new int[]{options.outWidth, options.outHeight};
    }
}
