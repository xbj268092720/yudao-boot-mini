package io.rong.imlib.filetransfer;

import android.net.Uri;
import android.os.SystemClock;
import android.util.Xml;
import com.dtf.voice.constant.SDKConstants;
import faceverify.a0;
import io.rong.common.fwlog.FwLog;
import io.rong.common.rlog.RLog;
import io.rong.imlib.IRongCoreEnum;
import io.rong.imlib.common.ExecutorFactory;
import io.rong.imlib.common.NetUtils;
import io.rong.imlib.common.ParserFactory;
import io.rong.imlib.filetransfer.FtConst;
import io.rong.imlib.filetransfer.download.BaseRequest;
import io.rong.imlib.filetransfer.download.MediaDownloadEngine;
import io.rong.imlib.filetransfer.upload.MediaUploadEngine;
import io.rong.imlib.filetransfer.upload.StcSliceUploadResult;
import io.rong.imlib.navigation.NavigationCacheHelper;
import io.rong.message.ContactNotificationMessage;
import java.io.BufferedInputStream;
import java.io.DataOutputStream;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.util.List;
import javax.xml.parsers.SAXParser;
import org.xmlpull.v1.XmlSerializer;

/* loaded from: classes2.dex */
public class MinioSliceCompleteRequest extends Request {
    private static final String Boundary = "526f6e67436c6f756498";
    private static final String TAG = ContactNotificationMessage.CONTACT_OPERATION_REQUEST;
    private List<StcSliceUploadResult> mList;
    private SliceRequestCallBack mSliceRequestCallBack;
    private String uploadId;

    @Override // io.rong.imlib.filetransfer.Request
    protected boolean enableEndBoundary() {
        return false;
    }

    @Override // io.rong.imlib.filetransfer.Request
    public String getBoundary() {
        return Boundary;
    }

    @Override // io.rong.imlib.filetransfer.Request
    public String getContentType() {
        return "application/xml";
    }

    @Override // io.rong.imlib.filetransfer.Request
    public String getFormData() {
        return "";
    }

    @Override // io.rong.imlib.filetransfer.Request
    public String getUploadPlatformTag() {
        return "minio";
    }

    @Override // io.rong.imlib.filetransfer.Request
    public String getUploadedUrl(String data) {
        return null;
    }

    public MinioSliceCompleteRequest(Configuration config, SliceRequestCallBack requestCallBack, List<StcSliceUploadResult> list) {
        super(config, requestCallBack);
        this.mSliceRequestCallBack = requestCallBack;
        this.mList = list;
        if (list == null || list.size() <= 0) {
            return;
        }
        this.uploadId = this.mList.get(0).getUploadId();
    }

    @Override // io.rong.imlib.filetransfer.Request
    public FtConst.MimeType getMimeType() {
        return this.mimeType;
    }

    @Override // io.rong.imlib.filetransfer.Request
    public void sendRequest() throws Throwable {
        RLog.d(a0.KEY_UPLOAD_CONFIG, "completeRequest auth start");
        int iDoAuth = this.mSliceRequestCallBack.doAuth(this);
        if (iDoAuth != 0) {
            this.mSliceRequestCallBack.onError(this, iDoAuth);
            return;
        }
        RLog.d(a0.KEY_UPLOAD_CONFIG, "completeRequest auth finish");
        try {
            if (this.method.equals(BaseRequest.METHOD_POST)) {
                FwLog.write(4, 0, FwLog.LogTag.L_MEDIA_UPLOAD_T.getTag(), "id|type", this.uploadId, getUploadPlatformTag());
                this.conn = NetUtils.createURLConnection(this.serverIp);
                this.conn.setDoOutput(true);
                this.conn.setDoInput(true);
                this.conn.setUseCaches(false);
                this.conn.setRequestMethod(this.method);
                this.conn.setConnectTimeout(SDKConstants.RECORD_MAX_DURATION);
                this.conn.setReadTimeout(SDKConstants.RECORD_MAX_DURATION);
                headers(this.conn);
                this.conn.setRequestProperty("Content-Type", getContentType());
                if (MediaUploadEngine.getInstance().getInterceptor() != null) {
                    final Thread threadCurrentThread = Thread.currentThread();
                    MediaUploadEngine.getInstance().getInterceptor().onUploadConnect(this.conn, this, new MediaDownloadEngine.HttpDownloadInterceptor.Callback() { // from class: io.rong.imlib.filetransfer.MinioSliceCompleteRequest.1
                        @Override // io.rong.imlib.filetransfer.download.MediaDownloadEngine.HttpDownloadInterceptor.Callback
                        public void onComplete(HttpURLConnection t) throws Throwable {
                            if (t == null) {
                                MinioSliceCompleteRequest.this.mSliceRequestCallBack.onError(MinioSliceCompleteRequest.this, IRongCoreEnum.CoreErrorCode.RC_REQUEST_INTERCEPTOR_NULL_EXCEPTION.getValue());
                                return;
                            }
                            MinioSliceCompleteRequest.this.conn = t;
                            if (Thread.currentThread().equals(threadCurrentThread)) {
                                MinioSliceCompleteRequest.this.send();
                            } else {
                                MediaUploadEngine.getInstance().execute(new Runnable() { // from class: io.rong.imlib.filetransfer.MinioSliceCompleteRequest.1.1
                                    @Override // java.lang.Runnable
                                    public void run() throws Throwable {
                                        MinioSliceCompleteRequest.this.send();
                                    }
                                });
                            }
                        }
                    });
                } else {
                    send();
                }
            }
        } catch (Exception e) {
            this.mSliceRequestCallBack.onError(this, IRongCoreEnum.CoreErrorCode.RC_NET_UNAVAILABLE.getValue());
            FwLog.write(3, 0, FwLog.LogTag.L_MEDIA_S.getTag(), "stacks", FwLog.stackToString(e));
            disconnect(this.conn);
        }
    }

    @Override // io.rong.imlib.filetransfer.Request
    protected void headers(HttpURLConnection conn) {
        conn.setRequestProperty("Authorization", this.minioAuthorization);
        conn.setRequestProperty("x-amz-content-sha256", this.minioContentSha256);
        conn.setRequestProperty("x-amz-date", this.minioDate);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v7, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r5v9, types: [long] */
    public void send() throws Throwable {
        DataOutputStream dataOutputStream;
        final int responseCode;
        BufferedInputStream bufferedInputStream;
        BufferedInputStream bufferedInputStream2;
        if (MediaUploadEngine.getInstance().existsTask(this.tag)) {
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            BufferedInputStream bufferedInputStream3 = null;
            bufferedInputStream = null;
            BufferedInputStream bufferedInputStream4 = null;
            bufferedInputStream3 = null;
            try {
                try {
                    this.conn.connect();
                    dataOutputStream = new DataOutputStream(this.conn.getOutputStream());
                    try {
                        setXml(this.mList, dataOutputStream);
                        responseCode = this.conn.getResponseCode();
                        RLog.d(a0.KEY_UPLOAD_CONFIG, "upload  end finish,responseCode:" + responseCode);
                        bufferedInputStream = new BufferedInputStream(this.conn.getInputStream());
                    } catch (Exception e) {
                        e = e;
                    }
                } catch (Throwable th) {
                    th = th;
                }
            } catch (Exception e2) {
                e = e2;
                dataOutputStream = null;
            } catch (Throwable th2) {
                th = th2;
                dataOutputStream = null;
            }
            try {
                ?? r5 = "id|type|code";
                FwLog.write(4, 0, FwLog.LogTag.L_MEDIA_UPLOAD_R.getTag(), "id|type|code", this.uploadId, getUploadPlatformTag(), Integer.valueOf(responseCode));
                long jElapsedRealtime2 = SystemClock.elapsedRealtime() - jElapsedRealtime;
                final String host = Uri.parse(this.serverIp).getHost();
                if (responseCode < 200 || responseCode >= 300) {
                    RLog.e(a0.KEY_UPLOAD_CONFIG, "completeRequest responseCode error:" + responseCode);
                    FwLog.write(-1, 0, FwLog.LogTag.L_MEDIA_STATISTICS_S.getTag(), "id|code|type|host", this.uploadId, Integer.valueOf(responseCode), getUploadPlatformTag(), host);
                    this.mSliceRequestCallBack.onError(this, responseCode);
                    bufferedInputStream2 = r5;
                } else {
                    final ?? r52 = jElapsedRealtime2;
                    ExecutorFactory.getInstance().PriorityExecutor().execute(new Runnable() { // from class: io.rong.imlib.filetransfer.MinioSliceCompleteRequest.2
                        @Override // java.lang.Runnable
                        public void run() {
                            FwLog.write(-1, 0, FwLog.LogTag.L_MEDIA_STATISTICS_S.getTag(), "id|code|type|size|duration|host|ip", MinioSliceCompleteRequest.this.uploadId, Integer.valueOf(responseCode), MinioSliceCompleteRequest.this.getUploadPlatformTag(), Long.valueOf(MinioSliceCompleteRequest.this.fileLength), Long.valueOf(r52), host, NavigationCacheHelper.queryRequestIP(host));
                        }
                    });
                    RLog.d(a0.KEY_UPLOAD_CONFIG, "completeRequest request finish");
                    this.mSliceRequestCallBack.onComplete(getUrl(bufferedInputStream));
                    bufferedInputStream2 = r52;
                }
                closeInputStream(bufferedInputStream);
                bufferedInputStream3 = bufferedInputStream2;
            } catch (Exception e3) {
                e = e3;
                bufferedInputStream4 = bufferedInputStream;
                this.mSliceRequestCallBack.onError(this, IRongCoreEnum.CoreErrorCode.RC_NET_UNAVAILABLE.getValue());
                FwLog.write(3, 0, FwLog.LogTag.L_MEDIA_S.getTag(), "stacks", FwLog.stackToString(e));
                closeInputStream(bufferedInputStream4);
                bufferedInputStream3 = bufferedInputStream4;
                closeOutputStream(dataOutputStream);
                disconnect(this.conn);
            } catch (Throwable th3) {
                th = th3;
                bufferedInputStream3 = bufferedInputStream;
                closeInputStream(bufferedInputStream3);
                closeOutputStream(dataOutputStream);
                disconnect(this.conn);
                throw th;
            }
            closeOutputStream(dataOutputStream);
            disconnect(this.conn);
        }
    }

    private void setXml(List<StcSliceUploadResult> list, OutputStream out) throws Exception {
        XmlSerializer xmlSerializerNewSerializer = Xml.newSerializer();
        xmlSerializerNewSerializer.setOutput(out, "utf-8");
        xmlSerializerNewSerializer.startDocument("utf-8", true);
        xmlSerializerNewSerializer.startTag(null, "CompleteMultipartUpload");
        xmlSerializerNewSerializer.attribute(null, "xmlns", "http://s3.amazonaws.com/doc/2006-03-01/");
        for (StcSliceUploadResult stcSliceUploadResult : list) {
            xmlSerializerNewSerializer.startTag(null, "Part");
            xmlSerializerNewSerializer.startTag(null, "ETag");
            xmlSerializerNewSerializer.text(stcSliceUploadResult.getETag());
            xmlSerializerNewSerializer.endTag(null, "ETag");
            xmlSerializerNewSerializer.startTag(null, "PartNumber");
            xmlSerializerNewSerializer.text(String.valueOf(stcSliceUploadResult.getPartNumber()));
            xmlSerializerNewSerializer.endTag(null, "PartNumber");
            xmlSerializerNewSerializer.endTag(null, "Part");
        }
        xmlSerializerNewSerializer.endTag(null, "CompleteMultipartUpload");
        xmlSerializerNewSerializer.endDocument();
        out.flush();
    }

    private String getUrl(InputStream data) throws Exception {
        SAXParser sAXParserNewSAXParser = ParserFactory.newSAXParser();
        SliceEndUploadResultParser sliceEndUploadResultParser = new SliceEndUploadResultParser();
        sAXParserNewSAXParser.parse(data, sliceEndUploadResultParser);
        return sliceEndUploadResultParser.getUrl();
    }

    public String getUploadId() {
        return this.uploadId;
    }
}
