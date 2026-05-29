package io.rong.imlib.filetransfer;

import android.net.Uri;
import android.text.TextUtils;
import android.util.Base64;
import com.alibaba.sdk.android.oss.signer.SignParameters;
import io.rong.common.LibStorageUtils;
import io.rong.common.rlog.RLog;
import io.rong.imlib.common.DeviceUtils;
import io.rong.imlib.filetransfer.FtConst;
import io.rong.imlib.model.Message;
import io.rong.imlib.model.MessageContent;
import io.rong.imlib.navigation.NavigationConstant;
import io.rong.message.FileMessage;
import io.rong.message.GIFMessage;
import io.rong.message.HQVoiceMessage;
import io.rong.message.ImageMessage;
import io.rong.message.MediaMessageContent;
import io.rong.message.SightMessage;
import java.io.File;
import java.nio.charset.StandardCharsets;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import java.util.Set;
import java.util.regex.Pattern;

/* loaded from: classes2.dex */
public class FtUtilities {
    private static final String TAG = "FtUtilities";

    public static String getCateDir(int categoryId) {
        return categoryId != 1 ? categoryId != 2 ? categoryId != 3 ? categoryId != 4 ? categoryId != 5 ? "private" : "reception" : "chatroom" : "group" : "discussion" : "private";
    }

    public static String getMediaDir(int fileType) {
        return fileType != 1 ? fileType != 2 ? fileType != 3 ? fileType != 4 ? "image" : LibStorageUtils.FILE : "video" : "audio" : "image";
    }

    public static FtConst.MimeType getMimeType(Message message) {
        MessageContent content = message.getContent();
        String objectName = message.getObjectName();
        if (!(content instanceof MediaMessageContent) || TextUtils.isEmpty(objectName)) {
            RLog.e(TAG, "this is not a media message!!!");
            return FtConst.MimeType.FILE_TEXT_PLAIN;
        }
        if ((content instanceof ImageMessage) || (content instanceof GIFMessage)) {
            return FtConst.MimeType.FILE_IMAGE;
        }
        if (content instanceof HQVoiceMessage) {
            return FtConst.MimeType.FILE_AUDIO;
        }
        if (content instanceof SightMessage) {
            return FtConst.MimeType.FILE_SIGHT;
        }
        if ("RC:CombineMsg".equals(objectName)) {
            return FtConst.MimeType.FILE_HTML;
        }
        return FtConst.MimeType.FILE_TEXT_PLAIN;
    }

    public static FtConst.MediaType getMediaType(Message message) {
        MessageContent content = message.getContent();
        String objectName = message.getObjectName();
        if (!(content instanceof MediaMessageContent) || TextUtils.isEmpty(objectName)) {
            RLog.e(TAG, "this is not a media message!!!");
            return FtConst.MediaType.NONE;
        }
        if ((content instanceof ImageMessage) || (content instanceof GIFMessage)) {
            return FtConst.MediaType.MEDIA_TYPE_IMAGE;
        }
        if (content instanceof HQVoiceMessage) {
            return FtConst.MediaType.MEDIA_TYPE_AUDIO;
        }
        if (content instanceof FileMessage) {
            return FtConst.MediaType.MEDIA_TYPE_FILE;
        }
        if (content instanceof SightMessage) {
            return FtConst.MediaType.MEDIA_TYPE_SIGHT;
        }
        if ("RC:CombineMsg".equals(objectName)) {
            return FtConst.MediaType.MEDIA_TYPE_HTML;
        }
        return FtConst.MediaType.MEDIA_TYPE_FILE;
    }

    public static String generateKey(String mimeType) {
        String str = mimeType.replace("/", "_") + "__RC-";
        long jCurrentTimeMillis = System.currentTimeMillis();
        return ((str + new SimpleDateFormat("yyyy-MM-dd", Locale.US).format(new Date(jCurrentTimeMillis))) + "_" + (((int) (Math.random() * 1000.0d)) % 10000)) + "_" + jCurrentTimeMillis;
    }

    public static String generateKey(String appKey, String userId) {
        byte[] bytes = (appKey + userId + System.currentTimeMillis()).getBytes();
        int length = bytes.length - 4;
        int i = 0;
        int i2 = length;
        while (i < length) {
            bytes[i] = (byte) (bytes[i2] ^ bytes[i]);
            i++;
            i2 = (i % 4) + length;
        }
        return Base64.encodeToString(bytes, 8).replace(SignParameters.NEW_LINE, "");
    }

    public static boolean isFileExist(String fileName) {
        return new File(fileName).exists();
    }

    public static String getFileKey(String fileUri) {
        int iIndexOf = fileUri.indexOf(NavigationConstant.NAVI_QUERY_SYMBOL);
        if (iIndexOf != -1) {
            fileUri = fileUri.substring(0, iIndexOf);
        }
        int iLastIndexOf = fileUri.lastIndexOf("/");
        if (iLastIndexOf != -1) {
            fileUri = fileUri.substring(iLastIndexOf + 1);
        }
        return fileUri.replace("%2F", "_");
    }

    public static String getFileName(String cachePath, String fileName) {
        return getFileName(cachePath, fileName, true, null);
    }

    public static String getFileName(String cachePath, String fileName, boolean replace) {
        return getFileName(cachePath, fileName, replace, null);
    }

    public static String getFileName(String cachePath, String fileName, boolean replace, Set<String> downloadingFilePaths) {
        String strSubstring = "";
        if (fileName == null) {
            return "";
        }
        int i = 0;
        if (fileName.lastIndexOf(".") > 0) {
            strSubstring = fileName.substring(fileName.lastIndexOf("."));
            fileName = fileName.substring(0, fileName.lastIndexOf("."));
        }
        String strReplaceAll = Pattern.compile("[`!@#$%^&*()+=|{}':;',\\[\\].<>/?！@#￥%……&*（）——+|{}【】‘；：”“’。，、？~～《》]").matcher(fileName).replaceAll("_");
        int utf8ByteLength = 235 - getUtf8ByteLength(strSubstring);
        if (utf8ByteLength < 50) {
            utf8ByteLength = 50;
        }
        String strTruncateToByteLength = truncateToByteLength(strReplaceAll, utf8ByteLength);
        File file = new File(cachePath, strTruncateToByteLength + strSubstring);
        if (!replace) {
            return file.getPath();
        }
        while (true) {
            if (!file.exists() && (downloadingFilePaths == null || !downloadingFilePaths.contains(file.getPath()))) {
                break;
            }
            i++;
            file = new File(cachePath, !TextUtils.isEmpty(strSubstring) ? strTruncateToByteLength + "(" + i + ")" + strSubstring : strTruncateToByteLength + "(" + i + ")");
        }
        return file.getPath();
    }

    private static int getUtf8ByteLength(String str) {
        if (TextUtils.isEmpty(str)) {
            return 0;
        }
        try {
            return str.getBytes(StandardCharsets.UTF_8).length;
        } catch (Exception unused) {
            return str.length() * 3;
        }
    }

    private static String truncateToByteLength(String str, int maxBytes) {
        if (TextUtils.isEmpty(str)) {
            return str;
        }
        try {
            byte[] bytes = str.getBytes(StandardCharsets.UTF_8);
            if (bytes.length <= maxBytes) {
                return str;
            }
            char[] charArray = str.toCharArray();
            int length = charArray.length;
            int i = 0;
            int i2 = 0;
            int i3 = 0;
            while (i < length) {
                int length2 = String.valueOf(charArray[i]).getBytes(StandardCharsets.UTF_8).length + i2;
                if (length2 > maxBytes) {
                    break;
                }
                i3++;
                i++;
                i2 = length2;
            }
            String strSubstring = str.substring(0, i3);
            RLog.d(TAG, "truncateToByteLength: original length=" + bytes.length + ", truncated to " + i3 + " chars (" + i2 + " bytes)");
            return strSubstring;
        } catch (Exception e) {
            RLog.e(TAG, "truncateToByteLength error", e);
            int i4 = maxBytes / 3;
            return str.length() > i4 ? str.substring(0, i4) : str;
        }
    }

    public static String getFileSuffix(String file) {
        if (TextUtils.isEmpty(file)) {
            return "";
        }
        int iMax = Math.max(file.lastIndexOf(47), file.lastIndexOf(92));
        if (iMax >= 0) {
            file = file.substring(iMax + 1);
        }
        int iLastIndexOf = file.lastIndexOf(".");
        if (iLastIndexOf <= 0 || iLastIndexOf == file.length() - 1) {
            return "";
        }
        String strSubstring = file.substring(iLastIndexOf);
        return !isValidFileSuffix(strSubstring) ? "" : strSubstring;
    }

    private static boolean isValidFileSuffix(String suffix) {
        if (suffix.length() > 10) {
            return false;
        }
        return suffix.matches("^\\.[a-zA-Z0-9]+$");
    }

    public static String getSuffixName(String fileName) {
        if (!TextUtils.isEmpty(fileName)) {
            String[] strArrSplit = fileName.split("\\.");
            if (strArrSplit.length > 1) {
                return "." + strArrSplit[strArrSplit.length - 1];
            }
        }
        return "";
    }

    public static String extractFileNameFromUrl(String url, long messageId, String suffix) {
        if (TextUtils.isEmpty(url)) {
            RLog.w(TAG, "extractFileNameFromUrl: url is empty");
            return generateFallbackFileName(url, messageId, suffix);
        }
        try {
            Uri uri = Uri.parse(url);
            RLog.d(TAG, "extractFileNameFromUrl: parsing URL - " + url);
            String queryParameter = uri.getQueryParameter("attname");
            if (!TextUtils.isEmpty(queryParameter)) {
                String strEnsureFileSuffix = ensureFileSuffix(Uri.decode(queryParameter), suffix);
                RLog.d(TAG, "extractFileNameFromUrl: found attname parameter - original: " + queryParameter + ", decoded: " + strEnsureFileSuffix);
                return strEnsureFileSuffix;
            }
            RLog.d(TAG, "extractFileNameFromUrl: attname parameter not found");
            String path = uri.getPath();
            RLog.d(TAG, "extractFileNameFromUrl: path = " + path);
            if (!TextUtils.isEmpty(path)) {
                int iLastIndexOf = path.lastIndexOf(47);
                RLog.d(TAG, "extractFileNameFromUrl: lastSlashIndex = " + iLastIndexOf + ", path.length = " + path.length());
                if (iLastIndexOf >= 0 && iLastIndexOf < path.length() - 1) {
                    String strSubstring = path.substring(iLastIndexOf + 1);
                    if (!TextUtils.isEmpty(strSubstring)) {
                        String strEnsureFileSuffix2 = ensureFileSuffix(Uri.decode(strSubstring), suffix);
                        RLog.d(TAG, "extractFileNameFromUrl: extracted from path - original: " + strSubstring + ", decoded: " + strEnsureFileSuffix2);
                        return strEnsureFileSuffix2;
                    }
                }
            }
            RLog.d(TAG, "extractFileNameFromUrl: fallback to MD5-based filename");
            return generateFallbackFileName(url, messageId, suffix);
        } catch (Exception e) {
            RLog.e(TAG, "extractFileNameFromUrl error: " + e.getMessage(), e);
            return generateFallbackFileName(url, messageId, suffix);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0018  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static String ensureFileSuffix(String fileName, String suffix) {
        boolean z;
        if (TextUtils.isEmpty(fileName)) {
            return fileName;
        }
        int iLastIndexOf = fileName.lastIndexOf(46);
        if (iLastIndexOf > 0) {
            z = iLastIndexOf < fileName.length() - 1;
        }
        if (!z && !TextUtils.isEmpty(suffix)) {
            if (!suffix.startsWith(".")) {
                fileName = fileName + "." + suffix;
            } else {
                fileName = fileName + suffix;
            }
            RLog.d(TAG, "ensureFileSuffix: appended suffix - result: " + fileName);
        }
        return fileName;
    }

    private static String generateFallbackFileName(String url, long messageId, String suffix) {
        try {
            String strShortMD5 = DeviceUtils.ShortMD5(2, url);
            if (!TextUtils.isEmpty(suffix)) {
                strShortMD5 = strShortMD5 + suffix;
            }
            if (!TextUtils.isEmpty(strShortMD5) && strShortMD5.length() > 25) {
                strShortMD5 = strShortMD5.substring(strShortMD5.length() - 25);
            }
            String str = messageId + "_" + strShortMD5;
            RLog.d(TAG, "generateFallbackFileName: " + str);
            return str;
        } catch (Exception e) {
            RLog.e(TAG, "generateFallbackFileName error", e);
            return messageId + "_unknown";
        }
    }
}
