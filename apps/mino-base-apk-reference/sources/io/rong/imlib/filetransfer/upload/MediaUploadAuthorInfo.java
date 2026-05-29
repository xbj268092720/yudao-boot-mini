package io.rong.imlib.filetransfer.upload;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.Gson;
import java.util.Map;

/* loaded from: classes2.dex */
public class MediaUploadAuthorInfo implements Parcelable {
    public static final Parcelable.Creator<MediaUploadAuthorInfo> CREATOR = new Parcelable.Creator<MediaUploadAuthorInfo>() { // from class: io.rong.imlib.filetransfer.upload.MediaUploadAuthorInfo.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public MediaUploadAuthorInfo createFromParcel(Parcel in) {
            return new MediaUploadAuthorInfo(in);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public MediaUploadAuthorInfo[] newArray(int size) {
            return new MediaUploadAuthorInfo[size];
        }
    };
    private String alternative;
    private String bucketName;
    private int code;
    private String date;
    private DownloadAuthInfo downloadAuthInfo;
    private String minioAuthorization;
    private String minioBucketName;
    private String minioContentSha256;
    private String minioDate;
    private String ossAccessKeyId;
    private String ossPolicy;
    private String ossSignature;
    private String path;
    private String s3Algorithm;
    private String s3BucketName;
    private String s3Credential;
    private String s3Date;
    private String s3Policy;
    private String s3Signature;
    private String stcAuthorization;
    private String stcBucketName;
    private String stcContentSha256;
    private String stcDate;
    private String token;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public MediaUploadAuthorInfo() {
    }

    public MediaUploadAuthorInfo(Builder builder) {
        this.token = builder.token;
        this.alternative = builder.alternative;
        this.date = builder.date;
        this.path = builder.path;
        this.bucketName = builder.bucketName;
        this.ossAccessKeyId = builder.ossAccessKeyId;
        this.ossPolicy = builder.ossPolicy;
        this.ossSignature = builder.ossSignature;
        this.s3Credential = builder.s3Credential;
        this.s3Algorithm = builder.s3Algorithm;
        this.s3Date = builder.s3Date;
        this.s3Policy = builder.s3Policy;
        this.s3Signature = builder.s3Signature;
        this.s3BucketName = builder.s3BucketName;
        this.stcAuthorization = builder.stcAuthorization;
        this.stcContentSha256 = builder.stcContentSha256;
        this.stcDate = builder.stcDate;
        this.stcBucketName = builder.stcBucketName;
        this.code = builder.code;
        setDownloadAuthInfo(builder.getDownloadAuthInfo());
    }

    protected MediaUploadAuthorInfo(Parcel in) {
        this.token = in.readString();
        this.alternative = in.readString();
        this.date = in.readString();
        this.path = in.readString();
        this.ossAccessKeyId = in.readString();
        this.ossPolicy = in.readString();
        this.ossSignature = in.readString();
        this.bucketName = in.readString();
        this.s3Credential = in.readString();
        this.s3Algorithm = in.readString();
        this.s3Date = in.readString();
        this.s3Policy = in.readString();
        this.s3Signature = in.readString();
        this.s3BucketName = in.readString();
        this.stcAuthorization = in.readString();
        this.stcContentSha256 = in.readString();
        this.stcDate = in.readString();
        this.stcBucketName = in.readString();
        this.minioAuthorization = in.readString();
        this.minioContentSha256 = in.readString();
        this.minioDate = in.readString();
        this.minioBucketName = in.readString();
        this.downloadAuthInfo = (DownloadAuthInfo) in.readParcelable(DownloadAuthInfo.class.getClassLoader());
        this.code = in.readInt();
    }

    public String getToken() {
        return this.token;
    }

    public void setToken(String token) {
        this.token = token;
    }

    public String getAlternative() {
        return this.alternative;
    }

    public void setAlternative(String alternative) {
        this.alternative = alternative;
    }

    public String getDate() {
        return this.date;
    }

    public void setDate(String date) {
        this.date = date;
    }

    public String getPath() {
        return this.path;
    }

    public void setPath(String path) {
        this.path = path;
    }

    public String getOssAccessKeyId() {
        return this.ossAccessKeyId;
    }

    public void setOssAccessKeyId(String ossAccessKeyId) {
        this.ossAccessKeyId = ossAccessKeyId;
    }

    public String getOssPolicy() {
        return this.ossPolicy;
    }

    public void setOssPolicy(String ossPolicy) {
        this.ossPolicy = ossPolicy;
    }

    public String getOssSignature() {
        return this.ossSignature;
    }

    public void setOssSignature(String ossSignature) {
        this.ossSignature = ossSignature;
    }

    public String getBucketName() {
        return this.bucketName;
    }

    public void setBucketName(String bucketName) {
        this.bucketName = bucketName;
    }

    public String getS3Credential() {
        return this.s3Credential;
    }

    public void setS3Credential(String s3Credential) {
        this.s3Credential = s3Credential;
    }

    public String getS3Algorithm() {
        return this.s3Algorithm;
    }

    public void setS3Algorithm(String s3Algorithm) {
        this.s3Algorithm = s3Algorithm;
    }

    public String getS3Date() {
        return this.s3Date;
    }

    public void setS3Date(String s3Date) {
        this.s3Date = s3Date;
    }

    public String getS3Policy() {
        return this.s3Policy;
    }

    public void setS3Policy(String s3Policy) {
        this.s3Policy = s3Policy;
    }

    public String getS3Signature() {
        return this.s3Signature;
    }

    public void setS3Signature(String s3Signature) {
        this.s3Signature = s3Signature;
    }

    public String getS3BucketName() {
        return this.s3BucketName;
    }

    public void setS3BucketName(String s3BucketName) {
        this.s3BucketName = s3BucketName;
    }

    public String getStcAuthorization() {
        return this.stcAuthorization;
    }

    public void setStcAuthorization(String stcAuthorization) {
        this.stcAuthorization = stcAuthorization;
    }

    public String getStcContentSha256() {
        return this.stcContentSha256;
    }

    public void setStcContentSha256(String stcContentSha256) {
        this.stcContentSha256 = stcContentSha256;
    }

    public String getStcDate() {
        return this.stcDate;
    }

    public void setStcDate(String stcDate) {
        this.stcDate = stcDate;
    }

    public String getStcBucketName() {
        return this.stcBucketName;
    }

    public void setStcBucketName(String stcBucketName) {
        this.stcBucketName = stcBucketName;
    }

    public DownloadAuthInfo getDownloadAuthInfo() {
        return this.downloadAuthInfo;
    }

    public void setDownloadAuthInfo(DownloadAuthInfo downloadAuthInfo) {
        this.downloadAuthInfo = downloadAuthInfo;
    }

    public void setDownloadAuthInfo(String downloadAuthInfo) {
        this.downloadAuthInfo = (DownloadAuthInfo) new Gson().fromJson(downloadAuthInfo, DownloadAuthInfo.class);
    }

    public String getMinioAuthorization() {
        return this.minioAuthorization;
    }

    public void setMinioAuthorization(String minioAuthorization) {
        this.minioAuthorization = minioAuthorization;
    }

    public String getMinioContentSha256() {
        return this.minioContentSha256;
    }

    public void setMinioContentSha256(String minioContentSha256) {
        this.minioContentSha256 = minioContentSha256;
    }

    public String getMinioDate() {
        return this.minioDate;
    }

    public void setMinioDate(String minioDate) {
        this.minioDate = minioDate;
    }

    public String getMinioBucketName() {
        return this.minioBucketName;
    }

    public void setMinioBucketName(String minioBucketName) {
        this.minioBucketName = minioBucketName;
    }

    public int getCode() {
        return this.code;
    }

    public void setCode(int code) {
        this.code = code;
    }

    public static Builder newBuilder() {
        return new Builder();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(this.token);
        dest.writeString(this.alternative);
        dest.writeString(this.date);
        dest.writeString(this.path);
        dest.writeString(this.ossAccessKeyId);
        dest.writeString(this.ossPolicy);
        dest.writeString(this.ossSignature);
        dest.writeString(this.bucketName);
        dest.writeString(this.s3Credential);
        dest.writeString(this.s3Algorithm);
        dest.writeString(this.s3Date);
        dest.writeString(this.s3Policy);
        dest.writeString(this.s3Signature);
        dest.writeString(this.s3BucketName);
        dest.writeString(this.stcAuthorization);
        dest.writeString(this.stcContentSha256);
        dest.writeString(this.stcDate);
        dest.writeString(this.stcBucketName);
        dest.writeString(this.minioAuthorization);
        dest.writeString(this.minioContentSha256);
        dest.writeString(this.minioDate);
        dest.writeString(this.minioBucketName);
        dest.writeParcelable(this.downloadAuthInfo, flags);
        dest.writeInt(this.code);
    }

    public static class Builder {
        private String alternative;
        private String bucketName;
        private int code;
        private String date;
        private String downloadAuthInfo;
        private String ossAccessKeyId;
        private String ossPolicy;
        private String ossSignature;
        private String path;
        private String s3Algorithm;
        private String s3BucketName;
        private String s3Credential;
        private String s3Date;
        private String s3Policy;
        private String s3Signature;
        private String stcAuthorization;
        private String stcBucketName;
        private String stcContentSha256;
        private String stcDate;
        private String token;

        public Builder bucket(String bucket) {
            this.bucketName = bucket;
            return this;
        }

        public Builder token(String token) {
            this.token = token;
            return this;
        }

        public Builder alternative(String alternative) {
            this.alternative = alternative;
            return this;
        }

        public Builder date(String date) {
            this.date = date;
            return this;
        }

        public Builder path(String path) {
            this.path = path;
            return this;
        }

        public MediaUploadAuthorInfo build() {
            return new MediaUploadAuthorInfo(this);
        }

        public Builder ossAccessKeyId(String ossAccessKeyId) {
            this.ossAccessKeyId = ossAccessKeyId;
            return this;
        }

        public Builder ossPolicy(String ossPolicy) {
            this.ossPolicy = ossPolicy;
            return this;
        }

        public Builder ossSignature(String ossSignature) {
            this.ossSignature = ossSignature;
            return this;
        }

        public Builder s3Credential(String s3Credential) {
            this.s3Credential = s3Credential;
            return this;
        }

        public Builder s3Algorithm(String s3Algorithm) {
            this.s3Algorithm = s3Algorithm;
            return this;
        }

        public Builder s3Date(String s3Date) {
            this.s3Date = s3Date;
            return this;
        }

        public Builder s3Policy(String s3Policy) {
            this.s3Policy = s3Policy;
            return this;
        }

        public Builder s3Signature(String s3Signature) {
            this.s3Signature = s3Signature;
            return this;
        }

        public Builder s3BucketName(String s3BucketName) {
            this.s3BucketName = s3BucketName;
            return this;
        }

        public Builder stcAuthorization(String stcAuthorization) {
            this.stcAuthorization = stcAuthorization;
            return this;
        }

        public Builder stcContentSha256(String stcContentSha256) {
            this.stcContentSha256 = stcContentSha256;
            return this;
        }

        public Builder stcDate(String stcDate) {
            this.stcDate = stcDate;
            return this;
        }

        public Builder stcBucketName(String stcBucketName) {
            this.stcBucketName = stcBucketName;
            return this;
        }

        public Builder code(int code) {
            this.code = code;
            return this;
        }

        public String getDownloadAuthInfo() {
            return this.downloadAuthInfo;
        }

        public Builder DownloadAuthInfo(String downloadAuthInfo) {
            this.downloadAuthInfo = downloadAuthInfo;
            return this;
        }
    }

    public static class DownloadAuthInfo implements Parcelable {
        public static final Parcelable.Creator<DownloadAuthInfo> CREATOR = new Parcelable.Creator<DownloadAuthInfo>() { // from class: io.rong.imlib.filetransfer.upload.MediaUploadAuthorInfo.DownloadAuthInfo.1
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public DownloadAuthInfo createFromParcel(Parcel in) {
                return new DownloadAuthInfo(in);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public DownloadAuthInfo[] newArray(int size) {
                return new DownloadAuthInfo[size];
            }
        };
        Map<String, String> authParams;
        int type;
        String url;

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public DownloadAuthInfo() {
        }

        protected DownloadAuthInfo(Parcel in) {
            this.type = in.readInt();
            this.url = in.readString();
        }

        public int getType() {
            return this.type;
        }

        public void setType(int type) {
            this.type = type;
        }

        public String getUrl() {
            return this.url;
        }

        public void setUrl(String url) {
            this.url = url;
        }

        public Map<String, String> getAuthParams() {
            return this.authParams;
        }

        public void setAuthParams(Map<String, String> authParams) {
            this.authParams = authParams;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel dest, int flags) {
            dest.writeInt(this.type);
            dest.writeString(this.url);
        }
    }
}
