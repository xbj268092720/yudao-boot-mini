package com.alibaba.sdk.android.oss.internal;

import android.os.ParcelFileDescriptor;
import android.text.TextUtils;
import com.alibaba.sdk.android.oss.ClientException;
import com.alibaba.sdk.android.oss.ServiceException;
import com.alibaba.sdk.android.oss.TaskCancelException;
import com.alibaba.sdk.android.oss.callback.OSSCompletedCallback;
import com.alibaba.sdk.android.oss.common.OSSLog;
import com.alibaba.sdk.android.oss.common.utils.BinaryUtil;
import com.alibaba.sdk.android.oss.common.utils.CRC64;
import com.alibaba.sdk.android.oss.common.utils.OSSSharedPreferences;
import com.alibaba.sdk.android.oss.common.utils.OSSUtils;
import com.alibaba.sdk.android.oss.model.AbortMultipartUploadRequest;
import com.alibaba.sdk.android.oss.model.CompleteMultipartUploadResult;
import com.alibaba.sdk.android.oss.model.InitiateMultipartUploadRequest;
import com.alibaba.sdk.android.oss.model.InitiateMultipartUploadResult;
import com.alibaba.sdk.android.oss.model.ListPartsRequest;
import com.alibaba.sdk.android.oss.model.ListPartsResult;
import com.alibaba.sdk.android.oss.model.PartETag;
import com.alibaba.sdk.android.oss.model.PartSummary;
import com.alibaba.sdk.android.oss.model.ResumableUploadRequest;
import com.alibaba.sdk.android.oss.model.ResumableUploadResult;
import com.alibaba.sdk.android.oss.model.UploadPartRequest;
import com.alibaba.sdk.android.oss.model.UploadPartResult;
import com.alibaba.sdk.android.oss.network.ExecutionContext;
import java.io.BufferedInputStream;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.InputStream;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.RandomAccessFile;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.zip.CheckedInputStream;

/* loaded from: classes.dex */
public class SequenceUploadTask extends BaseMultipartUploadTask<ResumableUploadRequest, ResumableUploadResult> implements Callable<ResumableUploadResult> {
    private List<Integer> mAlreadyUploadIndex;
    private File mCRC64RecordFile;
    private long mFirstPartSize;
    private File mRecordFile;
    private OSSSharedPreferences mSp;

    public SequenceUploadTask(ResumableUploadRequest resumableUploadRequest, OSSCompletedCallback<ResumableUploadRequest, ResumableUploadResult> oSSCompletedCallback, ExecutionContext executionContext, InternalRequestOperation internalRequestOperation) {
        super(internalRequestOperation, resumableUploadRequest, oSSCompletedCallback, executionContext);
        this.mAlreadyUploadIndex = new ArrayList();
        this.mSp = OSSSharedPreferences.instance(this.mContext.getApplicationContext());
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x0148  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0164  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x018a A[Catch: ClientException -> 0x01f5, ServiceException -> 0x01f7, TryCatch #6 {ClientException -> 0x01f5, ServiceException -> 0x01f7, blocks: (B:48:0x0171, B:49:0x0184, B:51:0x018a, B:53:0x01a6, B:55:0x01ac, B:57:0x01ba, B:58:0x01cf, B:60:0x01ec), top: B:93:0x0171 }] */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0244  */
    @Override // com.alibaba.sdk.android.oss.internal.BaseMultipartUploadTask
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    protected void initMultipartUploadId() throws ExecutionException, ServiceException, InterruptedException, ClientException, IOException {
        String strCalculateMd5Str;
        Map map;
        int nextPartNumberMarker;
        boolean zIsTruncated;
        List<PartSummary> parts;
        int i;
        if (!OSSUtils.isEmptyString(((ResumableUploadRequest) this.mRequest).getRecordDirectory())) {
            if (this.mUploadUri != null) {
                ParcelFileDescriptor parcelFileDescriptorOpenFileDescriptor = this.mContext.getApplicationContext().getContentResolver().openFileDescriptor(this.mUploadUri, "r");
                try {
                    strCalculateMd5Str = BinaryUtil.calculateMd5Str(parcelFileDescriptorOpenFileDescriptor.getFileDescriptor());
                } finally {
                    if (parcelFileDescriptorOpenFileDescriptor != null) {
                        parcelFileDescriptorOpenFileDescriptor.close();
                    }
                }
            } else {
                strCalculateMd5Str = BinaryUtil.calculateMd5Str(this.mUploadFilePath);
            }
            File file = new File(((ResumableUploadRequest) this.mRequest).getRecordDirectory() + File.separator + BinaryUtil.calculateMd5Str((strCalculateMd5Str + ((ResumableUploadRequest) this.mRequest).getBucketName() + ((ResumableUploadRequest) this.mRequest).getObjectKey() + String.valueOf(((ResumableUploadRequest) this.mRequest).getPartSize()) + (this.mCheckCRC64 ? "-crc64" : "") + "-sequence").getBytes()));
            this.mRecordFile = file;
            if (file.exists()) {
                BufferedReader bufferedReader = new BufferedReader(new FileReader(this.mRecordFile));
                this.mUploadId = bufferedReader.readLine();
                bufferedReader.close();
                OSSLog.logDebug("sequence [initUploadId] - Found record file, uploadid: " + this.mUploadId);
            }
            if (!OSSUtils.isEmptyString(this.mUploadId)) {
                if (this.mCheckCRC64) {
                    File file2 = new File(((ResumableUploadRequest) this.mRequest).getRecordDirectory() + File.separator + this.mUploadId);
                    if (file2.exists()) {
                        ObjectInputStream objectInputStream = new ObjectInputStream(new FileInputStream(file2));
                        try {
                            try {
                                map = (Map) objectInputStream.readObject();
                            } finally {
                                objectInputStream.close();
                                file2.delete();
                            }
                        } catch (ClassNotFoundException e) {
                            e = e;
                            map = null;
                        }
                        try {
                            file2.delete();
                        } catch (ClassNotFoundException e2) {
                            e = e2;
                            OSSLog.logThrowable2Local(e);
                            nextPartNumberMarker = 0;
                            do {
                                ListPartsRequest listPartsRequest = new ListPartsRequest(((ResumableUploadRequest) this.mRequest).getBucketName(), ((ResumableUploadRequest) this.mRequest).getObjectKey(), this.mUploadId);
                                if (nextPartNumberMarker > 0) {
                                }
                                OSSAsyncTask<ListPartsResult> oSSAsyncTaskListParts = this.mApiOperation.listParts(listPartsRequest, null);
                                try {
                                    ListPartsResult listPartsResult = (ListPartsResult) oSSAsyncTaskListParts.getResult();
                                    zIsTruncated = listPartsResult.isTruncated();
                                    nextPartNumberMarker = listPartsResult.getNextPartNumberMarker();
                                    parts = listPartsResult.getParts();
                                    while (i < parts.size()) {
                                    }
                                } catch (ClientException e3) {
                                    throw e3;
                                } catch (ServiceException e4) {
                                    if (e4.getStatusCode() == 404) {
                                        this.mUploadId = null;
                                        zIsTruncated = false;
                                    } else {
                                        throw e4;
                                    }
                                }
                                oSSAsyncTaskListParts.waitUntilFinished();
                            } while (zIsTruncated);
                            if (!this.mRecordFile.exists()) {
                                throw new ClientException("Can't create file at path: " + this.mRecordFile.getAbsolutePath() + "\nPlease make sure the directory exist!");
                            }
                            if (OSSUtils.isEmptyString(this.mUploadId)) {
                            }
                            ((ResumableUploadRequest) this.mRequest).setUploadId(this.mUploadId);
                        }
                    } else {
                        map = null;
                    }
                    nextPartNumberMarker = 0;
                    do {
                        ListPartsRequest listPartsRequest2 = new ListPartsRequest(((ResumableUploadRequest) this.mRequest).getBucketName(), ((ResumableUploadRequest) this.mRequest).getObjectKey(), this.mUploadId);
                        if (nextPartNumberMarker > 0) {
                            listPartsRequest2.setPartNumberMarker(Integer.valueOf(nextPartNumberMarker));
                        }
                        OSSAsyncTask<ListPartsResult> oSSAsyncTaskListParts2 = this.mApiOperation.listParts(listPartsRequest2, null);
                        ListPartsResult listPartsResult2 = (ListPartsResult) oSSAsyncTaskListParts2.getResult();
                        zIsTruncated = listPartsResult2.isTruncated();
                        nextPartNumberMarker = listPartsResult2.getNextPartNumberMarker();
                        parts = listPartsResult2.getParts();
                        for (i = 0; i < parts.size(); i++) {
                            PartSummary partSummary = parts.get(i);
                            PartETag partETag = new PartETag(partSummary.getPartNumber(), partSummary.getETag());
                            partETag.setPartSize(partSummary.getSize());
                            if (map != null && map.size() > 0 && map.containsKey(Integer.valueOf(partETag.getPartNumber()))) {
                                partETag.setCRC64(((Long) map.get(Integer.valueOf(partETag.getPartNumber()))).longValue());
                            }
                            this.mPartETags.add(partETag);
                            this.mUploadedLength += partSummary.getSize();
                            this.mAlreadyUploadIndex.add(Integer.valueOf(partSummary.getPartNumber()));
                            if (i == 0) {
                                this.mFirstPartSize = partSummary.getSize();
                            }
                        }
                        oSSAsyncTaskListParts2.waitUntilFinished();
                    } while (zIsTruncated);
                }
            }
            if (!this.mRecordFile.exists() && !this.mRecordFile.createNewFile()) {
                throw new ClientException("Can't create file at path: " + this.mRecordFile.getAbsolutePath() + "\nPlease make sure the directory exist!");
            }
        }
        if (OSSUtils.isEmptyString(this.mUploadId)) {
            InitiateMultipartUploadRequest initiateMultipartUploadRequest = new InitiateMultipartUploadRequest(((ResumableUploadRequest) this.mRequest).getBucketName(), ((ResumableUploadRequest) this.mRequest).getObjectKey(), ((ResumableUploadRequest) this.mRequest).getMetadata());
            initiateMultipartUploadRequest.isSequential = true;
            this.mUploadId = ((InitiateMultipartUploadResult) this.mApiOperation.initMultipartUpload(initiateMultipartUploadRequest, null).getResult()).getUploadId();
            if (this.mRecordFile != null) {
                BufferedWriter bufferedWriter = new BufferedWriter(new FileWriter(this.mRecordFile));
                bufferedWriter.write(this.mUploadId);
                bufferedWriter.close();
            }
        }
        ((ResumableUploadRequest) this.mRequest).setUploadId(this.mUploadId);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.alibaba.sdk.android.oss.internal.BaseMultipartUploadTask
    public ResumableUploadResult doMultipartUpload() throws Throwable {
        long j = this.mUploadedLength;
        checkCancel();
        int i = this.mPartAttr[0];
        int i2 = this.mPartAttr[1];
        if (this.mPartETags.size() > 0 && this.mAlreadyUploadIndex.size() > 0) {
            if (this.mUploadedLength > this.mFileLength) {
                throw new ClientException("The uploading file is inconsistent with before");
            }
            if (this.mFirstPartSize != i) {
                throw new ClientException("The part size setting is inconsistent with before");
            }
            long jLongValue = this.mUploadedLength;
            if (!TextUtils.isEmpty(this.mSp.getStringValue(this.mUploadId))) {
                jLongValue = Long.valueOf(this.mSp.getStringValue(this.mUploadId)).longValue();
            }
            long j2 = jLongValue;
            if (this.mProgressCallback != null) {
                this.mProgressCallback.onProgress(this.mRequest, j2, this.mFileLength);
            }
            this.mSp.removeKey(this.mUploadId);
        }
        for (int i3 = 0; i3 < i2; i3++) {
            if (this.mAlreadyUploadIndex.size() == 0 || !this.mAlreadyUploadIndex.contains(Integer.valueOf(i3 + 1))) {
                if (i3 == i2 - 1) {
                    i = (int) (this.mFileLength - j);
                }
                OSSLog.logDebug("upload part readByte : " + i);
                j += i;
                uploadPart(i3, i, i2);
                if (this.mUploadException != null) {
                    break;
                }
            }
        }
        checkException();
        CompleteMultipartUploadResult completeMultipartUploadResult = completeMultipartUploadResult();
        ResumableUploadResult resumableUploadResult = completeMultipartUploadResult != null ? new ResumableUploadResult(completeMultipartUploadResult) : null;
        File file = this.mRecordFile;
        if (file != null) {
            file.delete();
        }
        File file2 = this.mCRC64RecordFile;
        if (file2 != null) {
            file2.delete();
        }
        return resumableUploadResult;
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x01cb A[Catch: IOException -> 0x01c2, TRY_LEAVE, TryCatch #13 {IOException -> 0x01c2, blocks: (B:94:0x01be, B:98:0x01c6, B:100:0x01cb), top: B:109:0x01be }] */
    /* JADX WARN: Removed duplicated region for block: B:109:0x01be A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:119:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:121:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:124:? A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00c2 A[Catch: ServiceException -> 0x0116, Exception -> 0x011a, all -> 0x01b9, TryCatch #2 {ServiceException -> 0x0116, blocks: (B:31:0x0092, B:33:0x00c2, B:34:0x00cd, B:36:0x00e6, B:44:0x0101, B:45:0x0115), top: B:104:0x0092 }] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00e6 A[Catch: ServiceException -> 0x0116, Exception -> 0x011a, all -> 0x01b9, TRY_LEAVE, TryCatch #2 {ServiceException -> 0x0116, blocks: (B:31:0x0092, B:33:0x00c2, B:34:0x00cd, B:36:0x00e6, B:44:0x0101, B:45:0x0115), top: B:104:0x0092 }] */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0101 A[Catch: ServiceException -> 0x0116, Exception -> 0x011a, all -> 0x01b9, TRY_ENTER, TryCatch #2 {ServiceException -> 0x0116, blocks: (B:31:0x0092, B:33:0x00c2, B:34:0x00cd, B:36:0x00e6, B:44:0x0101, B:45:0x0115), top: B:104:0x0092 }] */
    /* JADX WARN: Removed duplicated region for block: B:64:0x013e A[Catch: IOException -> 0x0142, TRY_ENTER, TryCatch #14 {IOException -> 0x0142, blocks: (B:38:0x00f2, B:40:0x00f7, B:42:0x00fc, B:64:0x013e, B:68:0x0146, B:70:0x014b, B:85:0x01ab, B:87:0x01b0, B:89:0x01b5), top: B:111:0x0006 }] */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0146 A[Catch: IOException -> 0x0142, TryCatch #14 {IOException -> 0x0142, blocks: (B:38:0x00f2, B:40:0x00f7, B:42:0x00fc, B:64:0x013e, B:68:0x0146, B:70:0x014b, B:85:0x01ab, B:87:0x01b0, B:89:0x01b5), top: B:111:0x0006 }] */
    /* JADX WARN: Removed duplicated region for block: B:70:0x014b A[Catch: IOException -> 0x0142, TRY_LEAVE, TryCatch #14 {IOException -> 0x0142, blocks: (B:38:0x00f2, B:40:0x00f7, B:42:0x00fc, B:64:0x013e, B:68:0x0146, B:70:0x014b, B:85:0x01ab, B:87:0x01b0, B:89:0x01b5), top: B:111:0x0006 }] */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0162 A[Catch: all -> 0x01b9, TryCatch #15 {all -> 0x01b9, blocks: (B:30:0x007a, B:31:0x0092, B:33:0x00c2, B:34:0x00cd, B:36:0x00e6, B:44:0x0101, B:45:0x0115, B:77:0x015a, B:79:0x0162, B:80:0x0166, B:82:0x0180, B:83:0x019e), top: B:107:0x007a }] */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0166 A[Catch: all -> 0x01b9, TryCatch #15 {all -> 0x01b9, blocks: (B:30:0x007a, B:31:0x0092, B:33:0x00c2, B:34:0x00cd, B:36:0x00e6, B:44:0x0101, B:45:0x0115, B:77:0x015a, B:79:0x0162, B:80:0x0166, B:82:0x0180, B:83:0x019e), top: B:107:0x007a }] */
    /* JADX WARN: Removed duplicated region for block: B:85:0x01ab A[Catch: IOException -> 0x0142, TRY_ENTER, TryCatch #14 {IOException -> 0x0142, blocks: (B:38:0x00f2, B:40:0x00f7, B:42:0x00fc, B:64:0x013e, B:68:0x0146, B:70:0x014b, B:85:0x01ab, B:87:0x01b0, B:89:0x01b5), top: B:111:0x0006 }] */
    /* JADX WARN: Removed duplicated region for block: B:87:0x01b0 A[Catch: IOException -> 0x0142, TryCatch #14 {IOException -> 0x0142, blocks: (B:38:0x00f2, B:40:0x00f7, B:42:0x00fc, B:64:0x013e, B:68:0x0146, B:70:0x014b, B:85:0x01ab, B:87:0x01b0, B:89:0x01b5), top: B:111:0x0006 }] */
    /* JADX WARN: Removed duplicated region for block: B:89:0x01b5 A[Catch: IOException -> 0x0142, TRY_LEAVE, TryCatch #14 {IOException -> 0x0142, blocks: (B:38:0x00f2, B:40:0x00f7, B:42:0x00fc, B:64:0x013e, B:68:0x0146, B:70:0x014b, B:85:0x01ab, B:87:0x01b0, B:89:0x01b5), top: B:111:0x0006 }] */
    /* JADX WARN: Removed duplicated region for block: B:98:0x01c6 A[Catch: IOException -> 0x01c2, TryCatch #13 {IOException -> 0x01c2, blocks: (B:94:0x01be, B:98:0x01c6, B:100:0x01cb), top: B:109:0x01be }] */
    @Override // com.alibaba.sdk.android.oss.internal.BaseMultipartUploadTask
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void uploadPart(int i, int i2, int i3) throws Throwable {
        Throwable th;
        InputStream inputStream;
        BufferedInputStream bufferedInputStream;
        RandomAccessFile randomAccessFile;
        UploadPartRequest uploadPartRequest;
        RandomAccessFile randomAccessFile2 = null;
        uploadPartRequest = null;
        randomAccessFile2 = null;
        randomAccessFile2 = null;
        uploadPartRequest = null;
        uploadPartRequest = null;
        UploadPartRequest uploadPartRequest2 = null;
        randomAccessFile2 = null;
        try {
            try {
            } catch (IOException e) {
                OSSLog.logThrowable2Local(e);
                return;
            }
        } catch (ServiceException e2) {
            e = e2;
            randomAccessFile = null;
            inputStream = null;
            bufferedInputStream = null;
        } catch (Exception e3) {
            e = e3;
            inputStream = null;
            bufferedInputStream = null;
        } catch (Throwable th2) {
            th = th2;
            inputStream = null;
            bufferedInputStream = null;
        }
        if (this.mContext.getCancellationHandler().isCancelled()) {
            return;
        }
        this.mRunPartTaskCount++;
        preUploadPart(i, i2, i3);
        long partSize = i * ((ResumableUploadRequest) this.mRequest).getPartSize();
        byte[] bArr = new byte[i2];
        if (this.mUploadUri != null) {
            InputStream inputStreamOpenInputStream = this.mContext.getApplicationContext().getContentResolver().openInputStream(this.mUploadUri);
            try {
                BufferedInputStream bufferedInputStream2 = new BufferedInputStream(inputStreamOpenInputStream);
                try {
                    bufferedInputStream2.skip(partSize);
                    bufferedInputStream2.read(bArr, 0, i2);
                    randomAccessFile = null;
                    bufferedInputStream = bufferedInputStream2;
                    inputStream = inputStreamOpenInputStream;
                    try {
                        try {
                            try {
                                uploadPartRequest = new UploadPartRequest(((ResumableUploadRequest) this.mRequest).getBucketName(), ((ResumableUploadRequest) this.mRequest).getObjectKey(), this.mUploadId, i + 1);
                                try {
                                    uploadPartRequest.setPartContent(bArr);
                                    uploadPartRequest.setMd5Digest(BinaryUtil.calculateBase64Md5(bArr));
                                    uploadPartRequest.setCRC64(((ResumableUploadRequest) this.mRequest).getCRC64());
                                    UploadPartResult uploadPartResultSyncUploadPart = this.mApiOperation.syncUploadPart(uploadPartRequest);
                                    PartETag partETag = new PartETag(uploadPartRequest.getPartNumber(), uploadPartResultSyncUploadPart.getETag());
                                    long j = i2;
                                    partETag.setPartSize(j);
                                    if (this.mCheckCRC64) {
                                        partETag.setCRC64(uploadPartResultSyncUploadPart.getClientCRC().longValue());
                                    }
                                    this.mPartETags.add(partETag);
                                    this.mUploadedLength += j;
                                    uploadPartFinish(partETag);
                                    if (!this.mContext.getCancellationHandler().isCancelled()) {
                                        TaskCancelException taskCancelException = new TaskCancelException("sequence upload task cancel");
                                        throw new ClientException(taskCancelException.getMessage(), taskCancelException, true);
                                    }
                                    onProgressCallback(this.mRequest, this.mUploadedLength, this.mFileLength);
                                    if (randomAccessFile != null) {
                                        randomAccessFile.close();
                                    }
                                    if (inputStream != null) {
                                        inputStream.close();
                                    }
                                    if (bufferedInputStream != null) {
                                        bufferedInputStream.close();
                                        return;
                                    }
                                    return;
                                } catch (ServiceException e4) {
                                    e = e4;
                                    uploadPartRequest2 = uploadPartRequest;
                                    if (e.getStatusCode() != 409) {
                                        processException(e);
                                    } else {
                                        PartETag partETag2 = new PartETag(uploadPartRequest2.getPartNumber(), e.getPartEtag());
                                        partETag2.setPartSize(uploadPartRequest2.getPartContent().length);
                                        if (this.mCheckCRC64) {
                                            partETag2.setCRC64(new CheckedInputStream(new ByteArrayInputStream(uploadPartRequest2.getPartContent()), new CRC64()).getChecksum().getValue());
                                        }
                                        this.mPartETags.add(partETag2);
                                        this.mUploadedLength += i2;
                                    }
                                    if (randomAccessFile != null) {
                                        randomAccessFile.close();
                                    }
                                    if (inputStream != null) {
                                        inputStream.close();
                                    }
                                    if (bufferedInputStream != null) {
                                        bufferedInputStream.close();
                                        return;
                                    }
                                    return;
                                }
                            } catch (ServiceException e5) {
                                e = e5;
                            }
                        } catch (Exception e6) {
                            e = e6;
                            randomAccessFile2 = randomAccessFile;
                            try {
                                processException(e);
                                if (randomAccessFile2 != null) {
                                    randomAccessFile2.close();
                                }
                                if (inputStream != null) {
                                    inputStream.close();
                                }
                                if (bufferedInputStream != null) {
                                    bufferedInputStream.close();
                                    return;
                                }
                                return;
                            } catch (Throwable th3) {
                                th = th3;
                            }
                        }
                    } catch (Throwable th4) {
                        th = th4;
                        randomAccessFile2 = randomAccessFile;
                    }
                } catch (ServiceException e7) {
                    e = e7;
                    randomAccessFile = null;
                    bufferedInputStream = bufferedInputStream2;
                    inputStream = inputStreamOpenInputStream;
                    if (e.getStatusCode() != 409) {
                    }
                    if (randomAccessFile != null) {
                    }
                    if (inputStream != null) {
                    }
                    if (bufferedInputStream != null) {
                    }
                } catch (Exception e8) {
                    e = e8;
                    bufferedInputStream = bufferedInputStream2;
                    inputStream = inputStreamOpenInputStream;
                    processException(e);
                    if (randomAccessFile2 != null) {
                    }
                    if (inputStream != null) {
                    }
                    if (bufferedInputStream != null) {
                    }
                } catch (Throwable th5) {
                    th = th5;
                    bufferedInputStream = bufferedInputStream2;
                    inputStream = inputStreamOpenInputStream;
                    if (randomAccessFile2 != null) {
                    }
                    if (inputStream != null) {
                    }
                    if (bufferedInputStream != null) {
                    }
                }
            } catch (ServiceException e9) {
                e = e9;
                randomAccessFile = null;
                bufferedInputStream = null;
            } catch (Exception e10) {
                e = e10;
                bufferedInputStream = null;
            } catch (Throwable th6) {
                th = th6;
                bufferedInputStream = null;
            }
        } else {
            RandomAccessFile randomAccessFile3 = new RandomAccessFile(this.mUploadFile, "r");
            try {
                randomAccessFile3.seek(partSize);
                randomAccessFile3.readFully(bArr, 0, i2);
                inputStream = null;
                bufferedInputStream = null;
                randomAccessFile = randomAccessFile3;
                uploadPartRequest = new UploadPartRequest(((ResumableUploadRequest) this.mRequest).getBucketName(), ((ResumableUploadRequest) this.mRequest).getObjectKey(), this.mUploadId, i + 1);
                uploadPartRequest.setPartContent(bArr);
                uploadPartRequest.setMd5Digest(BinaryUtil.calculateBase64Md5(bArr));
                uploadPartRequest.setCRC64(((ResumableUploadRequest) this.mRequest).getCRC64());
                UploadPartResult uploadPartResultSyncUploadPart2 = this.mApiOperation.syncUploadPart(uploadPartRequest);
                PartETag partETag3 = new PartETag(uploadPartRequest.getPartNumber(), uploadPartResultSyncUploadPart2.getETag());
                long j2 = i2;
                partETag3.setPartSize(j2);
                if (this.mCheckCRC64) {
                }
                this.mPartETags.add(partETag3);
                this.mUploadedLength += j2;
                uploadPartFinish(partETag3);
                if (!this.mContext.getCancellationHandler().isCancelled()) {
                }
            } catch (ServiceException e11) {
                e = e11;
                inputStream = null;
                bufferedInputStream = null;
                randomAccessFile = randomAccessFile3;
                if (e.getStatusCode() != 409) {
                }
                if (randomAccessFile != null) {
                }
                if (inputStream != null) {
                }
                if (bufferedInputStream != null) {
                }
            } catch (Exception e12) {
                e = e12;
                inputStream = null;
                bufferedInputStream = null;
                randomAccessFile2 = randomAccessFile3;
                processException(e);
                if (randomAccessFile2 != null) {
                }
                if (inputStream != null) {
                }
                if (bufferedInputStream != null) {
                }
            } catch (Throwable th7) {
                th = th7;
                inputStream = null;
                bufferedInputStream = null;
                randomAccessFile2 = randomAccessFile3;
            }
        }
        if (randomAccessFile2 != null) {
            try {
                randomAccessFile2.close();
            } catch (IOException e13) {
                OSSLog.logThrowable2Local(e13);
                throw th;
            }
        }
        if (inputStream != null) {
            inputStream.close();
        }
        if (bufferedInputStream != null) {
            throw th;
        }
        bufferedInputStream.close();
        throw th;
    }

    @Override // com.alibaba.sdk.android.oss.internal.BaseMultipartUploadTask
    protected void checkException() throws Throwable {
        ObjectOutputStream objectOutputStream;
        if (this.mContext.getCancellationHandler().isCancelled()) {
            if (((ResumableUploadRequest) this.mRequest).deleteUploadOnCancelling().booleanValue()) {
                abortThisUpload();
                File file = this.mRecordFile;
                if (file != null) {
                    file.delete();
                }
            } else if (this.mPartETags != null && this.mPartETags.size() > 0 && this.mCheckCRC64 && ((ResumableUploadRequest) this.mRequest).getRecordDirectory() != null) {
                HashMap map = new HashMap();
                for (PartETag partETag : this.mPartETags) {
                    map.put(Integer.valueOf(partETag.getPartNumber()), Long.valueOf(partETag.getCRC64()));
                }
                ObjectOutputStream objectOutputStream2 = null;
                try {
                    try {
                        File file2 = new File(((ResumableUploadRequest) this.mRequest).getRecordDirectory() + File.separator + this.mUploadId);
                        this.mCRC64RecordFile = file2;
                        if (!file2.exists()) {
                            this.mCRC64RecordFile.createNewFile();
                        }
                        objectOutputStream = new ObjectOutputStream(new FileOutputStream(this.mCRC64RecordFile));
                    } catch (IOException e) {
                        e = e;
                    }
                } catch (Throwable th) {
                    th = th;
                }
                try {
                    objectOutputStream.writeObject(map);
                    objectOutputStream.close();
                } catch (IOException e2) {
                    e = e2;
                    objectOutputStream2 = objectOutputStream;
                    OSSLog.logThrowable2Local(e);
                    if (objectOutputStream2 != null) {
                        objectOutputStream2.close();
                    }
                    super.checkException();
                } catch (Throwable th2) {
                    th = th2;
                    objectOutputStream2 = objectOutputStream;
                    if (objectOutputStream2 != null) {
                        objectOutputStream2.close();
                    }
                    throw th;
                }
            }
        }
        super.checkException();
    }

    @Override // com.alibaba.sdk.android.oss.internal.BaseMultipartUploadTask
    protected void abortThisUpload() throws ExecutionException, InterruptedException {
        if (this.mUploadId != null) {
            this.mApiOperation.abortMultipartUpload(new AbortMultipartUploadRequest(((ResumableUploadRequest) this.mRequest).getBucketName(), ((ResumableUploadRequest) this.mRequest).getObjectKey(), this.mUploadId), null).waitUntilFinished();
        }
    }

    @Override // com.alibaba.sdk.android.oss.internal.BaseMultipartUploadTask
    protected void processException(Exception exc) {
        if (this.mUploadException == null || !exc.getMessage().equals(this.mUploadException.getMessage())) {
            this.mUploadException = exc;
        }
        OSSLog.logThrowable2Local(exc);
        if (!this.mContext.getCancellationHandler().isCancelled() || this.mIsCancel) {
            return;
        }
        this.mIsCancel = true;
    }

    @Override // com.alibaba.sdk.android.oss.internal.BaseMultipartUploadTask
    protected void uploadPartFinish(PartETag partETag) throws Exception {
        if (!this.mContext.getCancellationHandler().isCancelled() || this.mSp.contains(this.mUploadId)) {
            return;
        }
        this.mSp.setStringValue(this.mUploadId, String.valueOf(this.mUploadedLength));
        onProgressCallback(this.mRequest, this.mUploadedLength, this.mFileLength);
    }
}
