package io.rong.imlib.filetransfer;

import android.net.Uri;
import android.text.TextUtils;
import io.rong.imlib.filetransfer.FtConst;
import io.rong.imlib.model.Message;
import java.io.File;

/* loaded from: classes2.dex */
public class RequestOption {
    private String fileName;
    private String filePath;
    private FtConst.MediaType mediaType;
    private int messageId;
    private FtConst.MimeType mimeType;
    private RequestCallBack requestCallBack;
    private String serverIp;

    public RequestOption(String filePath, FtConst.MimeType mimeType, FtConst.MediaType mediaType, RequestCallBack requestCallBack) {
        this(filePath, mimeType, mediaType, 0, requestCallBack);
    }

    public RequestOption(String filePath, FtConst.MimeType mimeType, FtConst.MediaType mediaType, int messageId, RequestCallBack requestCallBack) {
        this(filePath, null, mimeType, mediaType, null, messageId, requestCallBack);
    }

    public RequestOption(String filePath, String fileName, FtConst.MimeType mimeType, FtConst.MediaType mediaType, String serverIp, int messageId, RequestCallBack requestCallBack) {
        this.filePath = filePath;
        this.mimeType = mimeType;
        this.mediaType = mediaType;
        this.serverIp = serverIp;
        this.messageId = messageId;
        this.requestCallBack = requestCallBack;
        if (TextUtils.isEmpty(fileName) && !TextUtils.isEmpty(fileName)) {
            this.fileName = new File(filePath).getName();
        } else {
            this.fileName = fileName;
        }
    }

    public RequestOption(String fileName, FtConst.MimeType mimeType, FtConst.MediaType mediaType, String serverIp, int messageId, RequestCallBack requestCallBack) {
        this.fileName = fileName;
        this.mimeType = mimeType;
        this.mediaType = mediaType;
        this.serverIp = serverIp;
        this.messageId = messageId;
        this.requestCallBack = requestCallBack;
    }

    public FtConst.MimeType getMimeType() {
        return this.mimeType;
    }

    public FtConst.MediaType getMediaType() {
        return this.mediaType;
    }

    public String getServerIp() {
        return this.serverIp;
    }

    public RequestCallBack getRequestCallBack() {
        return this.requestCallBack;
    }

    public String getFilePath() {
        return this.filePath;
    }

    public String getFileName() {
        return this.fileName;
    }

    public int getMessageId() {
        return this.messageId;
    }

    public static class Upload extends RequestOption {
        private int end;
        private int start;

        public Upload(Builder builder) {
            super(builder.fileUri == null ? "" : builder.fileUri.toString(), builder.key, builder.mimeType, builder.mediaType, builder.url, builder.messageId, builder.requestCallback);
        }

        public static Builder newBuilder(Uri fileUri, String mimeKey, FtConst.MimeType mimeType, FtConst.MediaType mediaType, Message message, int messageId, String url) {
            return new Builder(fileUri, mimeKey, mimeType, mediaType, message, messageId, url);
        }

        public int getStart() {
            return this.start;
        }

        public int getEnd() {
            return this.end;
        }

        public static final class Builder {
            private Uri fileUri;
            private String key;
            private FtConst.MediaType mediaType;
            private Message message;
            private int messageId;
            private FtConst.MimeType mimeType;
            private RequestCallBack requestCallback;
            private String url;

            private Builder(Uri fileUri, String mimeKey, FtConst.MimeType mimeType, FtConst.MediaType mediaType, Message message, int messageId, String url) {
                this.fileUri = fileUri;
                this.key = mimeKey;
                this.mimeType = mimeType;
                this.mediaType = mediaType;
                this.message = message;
                this.messageId = messageId;
                this.url = url;
            }

            public Upload build() {
                return new Upload(this);
            }

            public Builder requestCallback(RequestCallBack requestCallBack) {
                this.requestCallback = requestCallBack;
                return this;
            }
        }
    }
}
