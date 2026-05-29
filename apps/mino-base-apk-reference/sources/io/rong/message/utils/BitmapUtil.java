package io.rong.message.utils;

import android.content.Context;
import android.database.Cursor;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Matrix;
import android.media.ExifInterface;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import android.text.TextUtils;
import android.util.Base64;
import io.rong.common.FileUtils;
import io.rong.common.LibStorageUtils;
import io.rong.common.fwlog.FwLog;
import io.rong.common.rlog.RLog;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;

/* loaded from: classes3.dex */
public class BitmapUtil {
    private static final int ASPECT_RATIO = 2;
    private static final String TAG = "Util";

    public static String getBase64FromBitmap(Bitmap bitmap) throws Throwable {
        String str;
        ByteArrayOutputStream byteArrayOutputStream;
        String str2;
        ByteArrayOutputStream byteArrayOutputStream2 = null;
        ByteArrayOutputStream byteArrayOutputStream3 = null;
        String strEncodeToString = null;
        byteArrayOutputStream2 = null;
        try {
            if (bitmap != null) {
                try {
                    byteArrayOutputStream = new ByteArrayOutputStream();
                } catch (IOException e) {
                    e = e;
                    str = null;
                }
                try {
                    bitmap.compress(Bitmap.CompressFormat.JPEG, 40, byteArrayOutputStream);
                    strEncodeToString = Base64.encodeToString(byteArrayOutputStream.toByteArray(), 2);
                    RLog.d("base64Str", "" + strEncodeToString.length());
                    byteArrayOutputStream.flush();
                    byteArrayOutputStream.close();
                    str2 = strEncodeToString;
                    byteArrayOutputStream3 = byteArrayOutputStream;
                } catch (IOException e2) {
                    e = e2;
                    str = strEncodeToString;
                    byteArrayOutputStream2 = byteArrayOutputStream;
                    RLog.e(TAG, "IOException ", e);
                    if (byteArrayOutputStream2 == null) {
                        return str;
                    }
                    try {
                        byteArrayOutputStream2.flush();
                        byteArrayOutputStream2.close();
                        return str;
                    } catch (IOException e3) {
                        RLog.e(TAG, "IOException ", e3);
                        return str;
                    }
                } catch (Throwable th) {
                    th = th;
                    byteArrayOutputStream2 = byteArrayOutputStream;
                    if (byteArrayOutputStream2 != null) {
                        try {
                            byteArrayOutputStream2.flush();
                            byteArrayOutputStream2.close();
                        } catch (IOException e4) {
                            RLog.e(TAG, "IOException ", e4);
                        }
                    }
                    throw th;
                }
            } else {
                str2 = null;
            }
            if (byteArrayOutputStream3 != null) {
                try {
                    byteArrayOutputStream3.flush();
                    byteArrayOutputStream3.close();
                } catch (IOException e5) {
                    RLog.e(TAG, "IOException ", e5);
                }
            }
            return str2;
        } catch (Throwable th2) {
            th = th2;
        }
    }

    public static Bitmap getBitmapFromBase64(String base64Str) {
        if (TextUtils.isEmpty(base64Str)) {
            return null;
        }
        byte[] bArrDecode = Base64.decode(base64Str, 2);
        return BitmapFactory.decodeByteArray(bArrDecode, 0, bArrDecode.length);
    }

    public static Bitmap getResizedBitmap(Context context, Uri uri, int widthLimit, int heightLimit) throws IOException {
        String string;
        int i;
        int i2;
        Bitmap bitmapDecodeFile;
        if (LibStorageUtils.FILE.equals(uri.getScheme())) {
            string = uri.toString().substring(5);
        } else {
            if ("content".equals(uri.getScheme())) {
                Cursor cursorQuery = context.getContentResolver().query(uri, new String[]{"_data"}, null, null, null);
                if (cursorQuery == null) {
                    RLog.e(TAG, "cursor is null");
                    return null;
                }
                cursorQuery.moveToFirst();
                string = cursorQuery.getString(0);
                cursorQuery.close();
            }
            return null;
        }
        ExifInterface exifInterface = new ExifInterface(string);
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = true;
        BitmapFactory.decodeFile(string, options);
        int attributeInt = exifInterface.getAttributeInt(androidx.exifinterface.media.ExifInterface.TAG_ORIENTATION, 0);
        if (attributeInt == 6 || attributeInt == 8 || attributeInt == 5 || attributeInt == 7) {
            i = widthLimit;
            i2 = heightLimit;
        } else {
            i2 = widthLimit;
            i = heightLimit;
        }
        int i3 = options.outWidth;
        int i4 = options.outHeight;
        int i5 = 1;
        while (true) {
            i3 /= 2;
            if (i3 <= i2) {
                break;
            }
            i5 <<= 1;
        }
        int i6 = 1;
        while (true) {
            i4 /= 2;
            if (i4 <= i) {
                break;
            }
            i6 <<= 1;
        }
        BitmapFactory.Options options2 = new BitmapFactory.Options();
        options2.inSampleSize = Math.max(i5, i6);
        try {
            bitmapDecodeFile = BitmapFactory.decodeFile(string, options2);
        } catch (OutOfMemoryError e) {
            RLog.e(TAG, "OutOfMemoryError ", e);
            options2.inSampleSize <<= 1;
            bitmapDecodeFile = BitmapFactory.decodeFile(string, options2);
        }
        Bitmap bitmap = bitmapDecodeFile;
        Matrix matrix = new Matrix();
        if (bitmap == null) {
            return null;
        }
        orientationPreprocess(matrix, attributeInt, bitmap.getWidth(), bitmap.getHeight());
        float width = i2 / bitmap.getWidth();
        float height = i / bitmap.getHeight();
        float fMin = Math.min(width, height);
        if (width < height) {
            matrix.postScale(fMin, ((int) Math.ceil(bitmap.getHeight() * fMin)) / bitmap.getHeight());
        } else {
            matrix.postScale(((int) Math.ceil(bitmap.getWidth() * fMin)) / bitmap.getWidth(), fMin);
        }
        try {
            return Bitmap.createBitmap(bitmap, 0, 0, bitmap.getWidth(), bitmap.getHeight(), matrix, true);
        } catch (OutOfMemoryError e2) {
            RLog.e(TAG, "OutOfMemoryError ", e2);
            RLog.d("ResourceCompressHandler", "OOMHeight:" + bitmap.getHeight() + "Width:" + bitmap.getHeight() + "matrix:" + width + " " + height);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0087  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Bitmap getNewResizedBitmap(Context context, Uri uri, int limit) throws IOException {
        Bitmap factoryBitmap;
        float f;
        float f2;
        int i;
        float f3;
        float f4;
        int i2 = limit;
        float f5 = i2 * 1.0f;
        ExifInterface exifInterfaceFromUri = getExifInterfaceFromUri(context, uri);
        if (exifInterfaceFromUri == null) {
            RLog.e(TAG, "getNewResizedBitmap exifInterface is null");
            return null;
        }
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = true;
        getFactoryBitmap(context, uri, options);
        int attributeInt = exifInterfaceFromUri.getAttributeInt(androidx.exifinterface.media.ExifInterface.TAG_ORIENTATION, 0);
        BitmapFactory.Options options2 = new BitmapFactory.Options();
        options2.inSampleSize = calculateInSampleSize(options2, i2, i2);
        try {
            factoryBitmap = getFactoryBitmap(context, uri, options2);
        } catch (OutOfMemoryError e) {
            RLog.e(TAG, "OutOfMemoryError ", e);
            options2.inSampleSize <<= 1;
            factoryBitmap = getFactoryBitmap(context, uri, options2);
        }
        Bitmap bitmap = factoryBitmap;
        Matrix matrix = new Matrix();
        if (bitmap == null) {
            return null;
        }
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        if (width <= i2 && height <= i2) {
            i2 = width;
            i = height;
        } else if (width < i2 || height < i2) {
            if ((width > i2 && height < i2) || (width < i2 && height > i2)) {
                if (width >= height) {
                    f = width * 1.0f;
                    f2 = height;
                } else {
                    f = height * 1.0f;
                    f2 = width;
                }
                if (f / f2 <= 2.0f) {
                    if (width <= height) {
                        int i3 = (int) ((width * f5) / height);
                        i = i2;
                        i2 = i3;
                    } else {
                        i = (int) ((height * f5) / width);
                    }
                }
            }
            i2 = width;
            i = height;
        } else {
            if (width >= height) {
                f3 = width * 1.0f;
                f4 = height;
            } else {
                f3 = height * 1.0f;
                f4 = width;
            }
            if (f3 / f4 > 2.0f ? width < height : width > height) {
            }
        }
        switch (attributeInt) {
            case 2:
                matrix.preScale(-1.0f, 1.0f);
                break;
            case 3:
                matrix.setRotate(180.0f, width / 2.0f, height / 2.0f);
                break;
            case 4:
                matrix.preScale(1.0f, -1.0f);
                break;
            case 5:
                matrix.setRotate(90.0f, width / 2.0f, height / 2.0f);
                matrix.preScale(1.0f, -1.0f);
                break;
            case 6:
                matrix.setRotate(90.0f, width / 2.0f, height / 2.0f);
                break;
            case 7:
                matrix.setRotate(270.0f, width / 2.0f, height / 2.0f);
                matrix.preScale(1.0f, -1.0f);
                break;
            case 8:
                matrix.setRotate(270.0f, width / 2.0f, height / 2.0f);
                break;
        }
        float width2 = i2 / bitmap.getWidth();
        float height2 = i / bitmap.getHeight();
        matrix.postScale(Math.min(width2, height2), Math.min(width2, height2));
        try {
            return Bitmap.createBitmap(bitmap, 0, 0, bitmap.getWidth(), bitmap.getHeight(), matrix, true);
        } catch (OutOfMemoryError e2) {
            RLog.e(TAG, "OutOfMemoryError ", e2);
            RLog.d("ResourceCompressHandler", "OOMHeight:" + bitmap.getHeight() + "Width:" + bitmap.getHeight() + "matrix:" + width2 + " " + height2);
            return null;
        }
    }

    public static Bitmap interceptBitmap(String filePath, int w, int h) {
        Bitmap bitmapDecodeFile = BitmapFactory.decodeFile(filePath);
        int width = bitmapDecodeFile.getWidth();
        int height = bitmapDecodeFile.getHeight();
        int i = (width - w) / 2;
        int i2 = (height - h) / 2;
        if (i <= 0 || i2 <= 0) {
            RLog.w(TAG, "ignore intercept [" + width + ", " + height + ":" + w + ", " + h + "]");
            return bitmapDecodeFile;
        }
        try {
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(bitmapDecodeFile, i, i2, w, h);
            if (!bitmapDecodeFile.isRecycled()) {
                bitmapDecodeFile.recycle();
            }
            return bitmapCreateBitmap;
        } catch (OutOfMemoryError unused) {
            return null;
        }
    }

    private static ExifInterface getExifInterfaceFromUri(Context context, Uri uri) {
        ParcelFileDescriptor parcelFileDescriptorOpenFileDescriptor;
        try {
            if (FileUtils.uriStartWithFile(uri)) {
                return new ExifInterface(uri.toString().substring(7));
            }
            if (!FileUtils.uriStartWithContent(uri) || (parcelFileDescriptorOpenFileDescriptor = context.getContentResolver().openFileDescriptor(uri, "r")) == null) {
                return null;
            }
            return new ExifInterface(new FileInputStream(parcelFileDescriptorOpenFileDescriptor.getFileDescriptor()));
        } catch (Exception unused) {
            RLog.e(TAG, "getExifInterfaceFromUri error");
            return null;
        }
    }

    public static Bitmap getFactoryBitmap(Context context, Uri uri, BitmapFactory.Options options) throws FileNotFoundException {
        if (FileUtils.uriStartWithFile(uri)) {
            return BitmapFactory.decodeFile(uri.toString().substring(7), options);
        }
        if (FileUtils.uriStartWithContent(uri)) {
            try {
                ParcelFileDescriptor parcelFileDescriptorOpenFileDescriptor = context.getContentResolver().openFileDescriptor(uri, "r");
                if (parcelFileDescriptorOpenFileDescriptor != null) {
                    return BitmapFactory.decodeFileDescriptor(parcelFileDescriptorOpenFileDescriptor.getFileDescriptor(), null, options);
                }
            } catch (FileNotFoundException unused) {
            }
        }
        return null;
    }

    public static Bitmap getFactoryBitmap(Context context, Uri uri) {
        return getFactoryBitmap(context, uri, null);
    }

    public static Bitmap getThumbBitmap(Context context, Uri uri, int size, int minSize) throws IOException {
        Bitmap factoryBitmap;
        BitmapFactory.Options options = new BitmapFactory.Options();
        Matrix matrix = new Matrix();
        options.inJustDecodeBounds = true;
        ExifInterface exifInterfaceFromUri = getExifInterfaceFromUri(context, uri);
        if (exifInterfaceFromUri == null) {
            RLog.e(TAG, "getThumbBitmap exifInterface is null");
            return null;
        }
        getFactoryBitmap(context, uri, options);
        int attributeInt = exifInterfaceFromUri.getAttributeInt(androidx.exifinterface.media.ExifInterface.TAG_ORIENTATION, 0);
        int i = options.outWidth;
        int i2 = options.outHeight;
        if (i <= 0 || i2 <= 0) {
            RLog.e(TAG, "getThumbBitmap width or height is less than 0");
            return null;
        }
        int iMax = Math.max(i, i2);
        int iMin = Math.min(i, i2);
        float f = iMax / iMin;
        options.inJustDecodeBounds = false;
        options.inSampleSize = calculateInSampleSize(options, size, size);
        try {
            factoryBitmap = getFactoryBitmap(context, uri, options);
        } catch (OutOfMemoryError e) {
            RLog.e(TAG, "OutOfMemoryError ", e);
            options.inSampleSize <<= 1;
            factoryBitmap = getFactoryBitmap(context, uri, options);
        }
        Bitmap bitmapExpandShortToMinSize = factoryBitmap;
        if (bitmapExpandShortToMinSize == null) {
            return null;
        }
        orientationPreprocess(matrix, attributeInt, i, i2);
        try {
            if (f <= size / minSize) {
                if (iMax > size) {
                    return reduceLongToSize(bitmapExpandShortToMinSize, size, matrix);
                }
                return (iMax >= size || iMin >= minSize) ? bitmapExpandShortToMinSize : expandShortToMinSize(bitmapExpandShortToMinSize, minSize, matrix);
            }
            if (iMin > minSize) {
                bitmapExpandShortToMinSize = reduceShortToMinSize(bitmapExpandShortToMinSize, minSize, matrix);
            } else if (iMin < minSize) {
                bitmapExpandShortToMinSize = expandShortToMinSize(bitmapExpandShortToMinSize, minSize, matrix);
            }
            return cutLongToSize(bitmapExpandShortToMinSize, size, minSize);
        } catch (OutOfMemoryError e2) {
            RLog.e(TAG, "OutOfMemoryError ", e2);
            if (!bitmapExpandShortToMinSize.isRecycled()) {
                bitmapExpandShortToMinSize.recycle();
            }
            return null;
        }
    }

    private static void orientationPreprocess(Matrix matrix, int orientation, int width, int height) {
        if (orientation == 6 || orientation == 8 || orientation == 5 || orientation == 7) {
            height = width;
            width = height;
        }
        switch (orientation) {
            case 2:
                matrix.preScale(-1.0f, 1.0f);
                break;
            case 3:
                matrix.setRotate(180.0f, width / 2.0f, height / 2.0f);
                break;
            case 4:
                matrix.preScale(1.0f, -1.0f);
                break;
            case 5:
                matrix.setRotate(90.0f, width / 2.0f, height / 2.0f);
                matrix.preScale(1.0f, -1.0f);
                break;
            case 6:
                matrix.setRotate(90.0f, width / 2.0f, height / 2.0f);
                break;
            case 7:
                matrix.setRotate(270.0f, width / 2.0f, height / 2.0f);
                matrix.preScale(1.0f, -1.0f);
                break;
            case 8:
                matrix.setRotate(270.0f, width / 2.0f, height / 2.0f);
                break;
        }
    }

    private static int calculateInSampleSize(BitmapFactory.Options options, int reqWidth, int reqHeight) {
        int i = options.outHeight;
        int i2 = options.outWidth;
        if (i > reqHeight || i2 > reqWidth) {
            return Math.min(Math.round(i / reqHeight), Math.round(i2 / reqWidth));
        }
        return 1;
    }

    private static Bitmap reduceShortToMinSize(Bitmap bitmap, int minSize, Matrix matrix) {
        return disposeBitmapToExactSize(bitmap, minSize, matrix);
    }

    private static Bitmap disposeBitmapToExactSize(Bitmap bitmap, int minSize, Matrix matrix) {
        float fMin = minSize / Math.min(bitmap.getWidth(), bitmap.getHeight());
        matrix.postScale(fMin, fMin);
        return Bitmap.createBitmap(bitmap, 0, 0, bitmap.getWidth(), bitmap.getHeight(), matrix, true);
    }

    private static Bitmap expandShortToMinSize(Bitmap bitmap, int minSize, Matrix matrix) {
        return disposeBitmapToExactSize(bitmap, minSize, matrix);
    }

    private static Bitmap reduceLongToSize(Bitmap bitmap, int size, Matrix matrix) {
        float fMax = size / Math.max(bitmap.getWidth(), bitmap.getHeight());
        if (bitmap.getWidth() > bitmap.getHeight()) {
            matrix.postScale(fMax, (float) (Math.floor(bitmap.getHeight() * fMax) / bitmap.getHeight()));
        } else {
            matrix.postScale((float) (Math.floor(bitmap.getWidth() * fMax) / bitmap.getWidth()), fMax);
        }
        return Bitmap.createBitmap(bitmap, 0, 0, bitmap.getWidth(), bitmap.getHeight(), matrix, true);
    }

    private static Bitmap cutLongToSize(Bitmap bitmap, int size, int minSize) {
        int height;
        int width = 0;
        if (bitmap.getWidth() > bitmap.getHeight()) {
            width = (bitmap.getWidth() - size) / 2;
            height = 0;
        } else {
            height = (bitmap.getHeight() - size) / 2;
            minSize = size;
            size = minSize;
        }
        return Bitmap.createBitmap(bitmap, width, height, size, minSize);
    }

    public static File getFile(Context context, Bitmap bitmap) throws Throwable {
        FileOutputStream fileOutputStream;
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        String mediaDownloadDir = LibStorageUtils.getMediaDownloadDir(context, "image");
        if (mediaDownloadDir.startsWith("file://")) {
            mediaDownloadDir = mediaDownloadDir.substring(7);
        }
        File file = new File(mediaDownloadDir + File.separator + "/sightTemp.jpg");
        FileOutputStream fileOutputStream2 = null;
        try {
            try {
                try {
                    if (!file.createNewFile()) {
                        RLog.e(TAG, "createNewFile failed!");
                    }
                    fileOutputStream = new FileOutputStream(file);
                } catch (Throwable th) {
                    th = th;
                }
            } catch (Exception e) {
                e = e;
            }
        } catch (IOException e2) {
            RLog.e(TAG, e2.toString());
        }
        try {
            bitmap.compress(Bitmap.CompressFormat.JPEG, 100, byteArrayOutputStream);
            ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(byteArrayOutputStream.toByteArray());
            byte[] bArr = new byte[FwLog.MAX_CONTENT_SIZE];
            while (true) {
                int i = byteArrayInputStream.read(bArr);
                if (i == -1) {
                    break;
                }
                fileOutputStream.write(bArr, 0, i);
            }
            fileOutputStream.close();
        } catch (Exception e3) {
            e = e3;
            fileOutputStream2 = fileOutputStream;
            RLog.e(TAG, e.toString());
            if (fileOutputStream2 != null) {
                fileOutputStream2.close();
            }
            return file;
        } catch (Throwable th2) {
            th = th2;
            fileOutputStream2 = fileOutputStream;
            if (fileOutputStream2 != null) {
                try {
                    fileOutputStream2.close();
                } catch (IOException e4) {
                    RLog.e(TAG, e4.toString());
                }
            }
            throw th;
        }
        return file;
    }
}
