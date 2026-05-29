package io.rong.imlib.filetransfer;

import androidx.exifinterface.media.ExifInterface;
import androidx.media3.common.MimeTypes;
import com.alibaba.sdk.android.oss.common.OSSConstants;
import com.dtf.face.ToygerConst;
import io.rong.common.LibStorageUtils;

/* loaded from: classes2.dex */
public class FtConst {
    public static final String TEMP_TRANSFER_FILE_DIR = "TempFile";

    public enum MimeType {
        NONE(0, "none"),
        FILE_IMAGE(1, "image/jpeg"),
        FILE_AUDIO(2, MimeTypes.AUDIO_AMR),
        FILE_TEXT_PLAIN(3, OSSConstants.DEFAULT_OBJECT_CONTENT_TYPE),
        FILE_SIGHT(4, "video/mpeg4"),
        FILE_HTML(5, "text/html");

        private String name;
        private int value;

        MimeType(int value, String name) {
            this.value = value;
            this.name = name;
        }

        public int getValue() {
            return this.value;
        }

        public String getName() {
            return this.name;
        }

        public static MimeType setValue(int code) {
            for (MimeType mimeType : values()) {
                if (code == mimeType.getValue()) {
                    return mimeType;
                }
            }
            return NONE;
        }
    }

    public enum MediaType {
        NONE(0, "none"),
        MEDIA_TYPE_IMAGE(1, "image_jpeg"),
        MEDIA_TYPE_AUDIO(2, "audio_amr"),
        MEDIA_TYPE_VIDEO(3, "video_3gpp"),
        MEDIA_TYPE_FILE(4, LibStorageUtils.FILE),
        MEDIA_TYPE_SIGHT(5, "sight"),
        MEDIA_TYPE_HTML(6, "html");

        private String name;
        private int value;

        MediaType(int value, String name) {
            this.value = value;
            this.name = name;
        }

        public int getValue() {
            return this.value;
        }

        public String getName() {
            return this.name;
        }

        public static MediaType setValue(int code) {
            for (MediaType mediaType : values()) {
                if (code == mediaType.getValue()) {
                    return mediaType;
                }
            }
            return NONE;
        }
    }

    public enum ServiceType {
        PRIVATE_CLOUD(null, "private"),
        QI_NIU("1", "qiniu"),
        BAI_DU("2", "baidu"),
        ALI_OSS(ExifInterface.GPS_MEASUREMENT_3D, ToygerConst.PRODUCT_ALIYUN),
        AWS_S3("4", "s3"),
        STC("5", "stc"),
        MINIO("6", "minio");

        private String name;
        private String priority;

        public String getPriority() {
            return this.priority;
        }

        public String getName() {
            return this.name;
        }

        ServiceType(String priority, String name) {
            this.priority = priority;
            this.name = name;
        }

        public static ServiceType reverse(String name) {
            name.hashCode();
            switch (name) {
                case "aliyun":
                    return ALI_OSS;
                case "private":
                    return PRIVATE_CLOUD;
                case "s3":
                    return AWS_S3;
                case "stc":
                    return STC;
                case "baidu":
                    return BAI_DU;
                case "minio":
                    return MINIO;
                case "qiniu":
                    return QI_NIU;
                default:
                    return null;
            }
        }
    }
}
