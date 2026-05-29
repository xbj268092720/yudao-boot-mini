package io.rong.imlib.filetransfer.upload.uploader;

import android.net.Uri;
import java.io.File;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes2.dex */
public class VideoSliceHelper {
    private static final int FIRST_PROGRESS = 33;
    private static final long FIRST_UPLOAD_LIMIT = 10485760;
    private static final int SECOND_PROGRESS = 66;
    private static final long UPLOAD_LIMIT = 5242880;
    private boolean checkFirstProgress;
    private boolean checkSecondProgress;
    private int currentPartNumber = 2;
    private int currentProgress;
    private long currentSeekTo;
    private final String uploadId;
    private final Uri uploadPath;

    public VideoSliceHelper(Uri uploadPath, String uploadId) {
        this.uploadPath = uploadPath;
        this.uploadId = uploadId;
    }

    public UploadFileInfo checkProgressUpload(int progress) {
        if (progress >= 33 && !this.checkFirstProgress) {
            this.checkFirstProgress = true;
            long length = new File(this.uploadPath.toString()).length();
            if (length > FIRST_UPLOAD_LIMIT) {
                return createFirstUploadFileInfo(length, (progress * 5) / 10);
            }
            return null;
        }
        if (progress >= 66 && !this.checkSecondProgress) {
            this.checkSecondProgress = true;
            long length2 = new File(this.uploadPath.toString()).length();
            long j = this.currentSeekTo;
            if (j == 0 && length2 > FIRST_UPLOAD_LIMIT) {
                return createFirstUploadFileInfo(length2, (progress * 5) / 10);
            }
            if (j != 0 && length2 > 15728640) {
                return createUploadFileInfo(length2, (progress * 5) / 10);
            }
        }
        return null;
    }

    private UploadFileInfo createFirstUploadFileInfo(long length, int progress) {
        UploadFileInfo uploadFileInfo = new UploadFileInfo(this.uploadPath, this.uploadId, this.currentPartNumber, 5242880L, length, progress);
        this.currentSeekTo = length;
        this.currentPartNumber++;
        this.currentProgress = progress;
        return uploadFileInfo;
    }

    private UploadFileInfo createUploadFileInfo(long length, int progress) {
        UploadFileInfo uploadFileInfo = new UploadFileInfo(this.uploadPath, this.uploadId, this.currentPartNumber, this.currentSeekTo, length, progress - this.currentProgress);
        this.currentSeekTo = length;
        this.currentPartNumber++;
        this.currentProgress = progress;
        return uploadFileInfo;
    }

    public List<UploadFileInfo> checkCompletedUpload() {
        ArrayList arrayList = new ArrayList();
        long length = new File(this.uploadPath.toString()).length();
        if (this.currentSeekTo == 0) {
            arrayList.add(new UploadFileInfo(this.uploadPath, this.uploadId, 1, 0L, length, 55));
        } else {
            arrayList.add(createUploadFileInfo(length, 50));
            arrayList.add(new UploadFileInfo(this.uploadPath, this.uploadId, 1, 0L, 5242880L, 5));
        }
        return arrayList;
    }
}
