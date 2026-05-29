package io.rong.imlib.filetransfer;

import android.net.Uri;
import android.os.SystemClock;
import android.util.Xml;
import com.dtf.voice.constant.SDKConstants;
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
public class StcSliceCompleteRequest extends Request {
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
        return "SS3";
    }

    @Override // io.rong.imlib.filetransfer.Request
    public String getUploadedUrl(String data) {
        return null;
    }

    public StcSliceCompleteRequest(Configuration config, SliceRequestCallBack requestCallBack, List<StcSliceUploadResult> list) {
        super(config, requestCallBack);
        this.mSliceRequestCallBack = requestCallBack;
        this.mList = list;
        if (list == null || list.isEmpty()) {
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
        String str = TAG;
        RLog.d(str, "completeRequest auth start");
        int iDoAuth = this.requestCallBack.doAuth(this);
        if (iDoAuth != 0) {
            this.requestCallBack.onError(this, iDoAuth);
            return;
        }
        RLog.d(str, "completeRequest auth finish");
        try {
            if (this.method.equals(BaseRequest.METHOD_POST)) {
                FwLog.write(4, 0, FwLog.LogTag.L_MEDIA_UPLOAD_T.getTag(), "id|type", this.uploadId, getUploadPlatformTag());
                this.conn = NetUtils.createURLConnection(this.serverIp);
                this.conn.setDoOutput(true);
                this.conn.setDoInput(true);
                this.conn.setUseCaches(false);
                this.conn.setRequestMethod(this.method);
                this.conn.setConnectTimeout(SDKConstants.RECORD_MAX_DURATION);
                headers(this.conn);
                this.conn.setRequestProperty("Content-Type", getContentType());
                if (MediaUploadEngine.getInstance().getInterceptor() != null) {
                    final Thread threadCurrentThread = Thread.currentThread();
                    MediaUploadEngine.getInstance().getInterceptor().onUploadConnect(this.conn, this, new MediaDownloadEngine.HttpDownloadInterceptor.Callback() { // from class: io.rong.imlib.filetransfer.StcSliceCompleteRequest.1
                        @Override // io.rong.imlib.filetransfer.download.MediaDownloadEngine.HttpDownloadInterceptor.Callback
                        public void onComplete(HttpURLConnection t) throws Throwable {
                            if (t == null) {
                                StcSliceCompleteRequest.this.mSliceRequestCallBack.onError(StcSliceCompleteRequest.this, IRongCoreEnum.CoreErrorCode.RC_REQUEST_INTERCEPTOR_NULL_EXCEPTION.getValue());
                                return;
                            }
                            StcSliceCompleteRequest.this.conn = t;
                            if (Thread.currentThread().equals(threadCurrentThread)) {
                                StcSliceCompleteRequest.this.send();
                            } else {
                                MediaUploadEngine.getInstance().execute(new Runnable() { // from class: io.rong.imlib.filetransfer.StcSliceCompleteRequest.1.1
                                    @Override // java.lang.Runnable
                                    public void run() throws Throwable {
                                        StcSliceCompleteRequest.this.send();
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
            this.requestCallBack.onError(this, IRongCoreEnum.CoreErrorCode.RC_NET_UNAVAILABLE.getValue());
            FwLog.write(3, 0, FwLog.LogTag.L_MEDIA_S.getTag(), "stacks", FwLog.stackToString(e));
            disconnect(this.conn);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v12, types: [int] */
    public void send() throws Throwable {
        DataOutputStream dataOutputStream;
        int responseCode;
        String str;
        BufferedInputStream bufferedInputStream;
        String str2;
        if (MediaUploadEngine.getInstance().existsTask(this.tag)) {
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            InputStream inputStream = null;
            bufferedInputStream = null;
            BufferedInputStream bufferedInputStream2 = null;
            inputStream = null;
            try {
                try {
                    this.conn.connect();
                    dataOutputStream = new DataOutputStream(this.conn.getOutputStream());
                    try {
                        setXml(this.mList, dataOutputStream);
                        responseCode = this.conn.getResponseCode();
                        str = TAG;
                        RLog.d(str, "upload  end finish,responseCode:" + responseCode);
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
                FwLog.write(4, 0, FwLog.LogTag.L_MEDIA_UPLOAD_R.getTag(), "id|type|code", this.uploadId, getUploadPlatformTag(), Integer.valueOf(responseCode));
                final long jElapsedRealtime2 = SystemClock.elapsedRealtime() - jElapsedRealtime;
                final String host = Uri.parse(this.serverIp).getHost();
                if (responseCode < 200 || responseCode >= 300) {
                    RLog.e(str, "completeRequest responseCode error:" + responseCode);
                    String tag = FwLog.LogTag.L_MEDIA_STATISTICS_S.getTag();
                    String uploadPlatformTag = getUploadPlatformTag();
                    FwLog.write(-1, 0, tag, "id|code|type|host", this.uploadId, Integer.valueOf(responseCode), uploadPlatformTag, host);
                    this.requestCallBack.onError(this, responseCode);
                    str2 = uploadPlatformTag;
                } else {
                    final ?? r4 = responseCode;
                    ExecutorFactory.getInstance().PriorityExecutor().execute(new Runnable() { // from class: io.rong.imlib.filetransfer.StcSliceCompleteRequest.2
                        @Override // java.lang.Runnable
                        public void run() {
                            FwLog.write(-1, 0, FwLog.LogTag.L_MEDIA_STATISTICS_S.getTag(), "id|code|type|size|duration|host|ip", StcSliceCompleteRequest.this.uploadId, Integer.valueOf(r4), StcSliceCompleteRequest.this.getUploadPlatformTag(), Long.valueOf(StcSliceCompleteRequest.this.fileLength), Long.valueOf(jElapsedRealtime2), host, NavigationCacheHelper.queryRequestIP(host));
                        }
                    });
                    RLog.d(str, "completeRequest request finish");
                    this.requestCallBack.onComplete(getUrl(bufferedInputStream));
                    str2 = r4;
                }
                closeInputStream(bufferedInputStream);
                inputStream = str2;
            } catch (Exception e3) {
                e = e3;
                bufferedInputStream2 = bufferedInputStream;
                this.mSliceRequestCallBack.onError(this, IRongCoreEnum.CoreErrorCode.RC_NET_UNAVAILABLE.getValue());
                FwLog.write(3, 0, FwLog.LogTag.L_MEDIA_S.getTag(), "stacks", FwLog.stackToString(e));
                closeInputStream(bufferedInputStream2);
                inputStream = bufferedInputStream2;
                closeOutputStream(dataOutputStream);
                disconnect(this.conn);
            } catch (Throwable th3) {
                th = th3;
                inputStream = bufferedInputStream;
                closeInputStream(inputStream);
                closeOutputStream(dataOutputStream);
                disconnect(this.conn);
                throw th;
            }
            closeOutputStream(dataOutputStream);
            disconnect(this.conn);
        }
    }

    @Override // io.rong.imlib.filetransfer.Request
    protected void headers(HttpURLConnection conn) {
        conn.setRequestProperty("Authorization", this.stcAuthorization);
        conn.setRequestProperty("x-amz-content-sha256", this.stcContentSha256);
        conn.setRequestProperty("x-amz-date", this.stcDate);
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
