package io.rong.imlib.model;

import android.os.Parcel;
import android.os.Parcelable;
import io.rong.imlib.filetransfer.download.IDownloadInfo;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* loaded from: classes3.dex */
public class DownloadInfo implements Parcelable {
    public static final Parcelable.Creator<DownloadInfo> CREATOR = new Parcelable.Creator<DownloadInfo>() { // from class: io.rong.imlib.model.DownloadInfo.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public DownloadInfo createFromParcel(Parcel in) {
            return new DownloadInfo(in);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public DownloadInfo[] newArray(int size) {
            return new DownloadInfo[size];
        }
    };
    private String filePath;
    private String infoPath;
    private boolean isDownLoading;
    private long length;
    private List<SliceInfo> sliceInfoList;
    private List<String> sliceInfoPathList;
    private String tag;
    private String url;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    protected DownloadInfo(Parcel in) {
        this.sliceInfoList = new ArrayList();
        this.sliceInfoPathList = new ArrayList();
        this.tag = in.readString();
        this.filePath = in.readString();
        this.infoPath = in.readString();
        this.url = in.readString();
        this.length = in.readLong();
        this.isDownLoading = in.readByte() != 0;
        this.sliceInfoList = in.createTypedArrayList(SliceInfo.CREATOR);
        this.sliceInfoPathList = in.createStringArrayList();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.tag);
        parcel.writeString(this.filePath);
        parcel.writeString(this.infoPath);
        parcel.writeString(this.url);
        parcel.writeLong(this.length);
        parcel.writeByte(this.isDownLoading ? (byte) 1 : (byte) 0);
        parcel.writeTypedList(this.sliceInfoList);
        parcel.writeStringList(this.sliceInfoPathList);
    }

    public List<String> getSliceInfoPathList() {
        return this.sliceInfoPathList;
    }

    public void addSliceInfo(SliceInfo info) {
        this.sliceInfoList.add(info);
    }

    public void addSliceInfoPath(String infoPath) {
        this.sliceInfoPathList.add(infoPath);
    }

    public List<SliceInfo> getSliceInfoList() {
        return this.sliceInfoList;
    }

    public DownloadInfo() {
        this.sliceInfoList = new ArrayList();
        this.sliceInfoPathList = new ArrayList();
    }

    public DownloadInfo(String filePath, String url, String tag) {
        this.sliceInfoList = new ArrayList();
        this.sliceInfoPathList = new ArrayList();
        this.filePath = filePath;
        this.url = url;
        this.tag = tag;
    }

    public String getInfoPath() {
        return this.infoPath;
    }

    public void setInfoPath(String infoPath) {
        this.infoPath = infoPath;
    }

    public void setTag(String tag) {
        this.tag = tag;
    }

    public String getTag() {
        return this.tag;
    }

    public long getLength() {
        return this.length;
    }

    public void setLength(long length) {
        this.length = length;
    }

    public boolean isFinished() {
        Iterator<SliceInfo> it = this.sliceInfoList.iterator();
        while (it.hasNext()) {
            if (!it.next().isFinish()) {
                return false;
            }
        }
        return true;
    }

    public long currentFileLength() {
        Iterator<SliceInfo> it = this.sliceInfoList.iterator();
        int currentLength = 0;
        while (it.hasNext()) {
            currentLength = (int) (currentLength + it.next().getCurrentLength());
        }
        return currentLength;
    }

    public int currentProgress() {
        return (int) ((currentFileLength() * 100) / this.length);
    }

    public String getFilePath() {
        return this.filePath;
    }

    public void setFilePath(String filePath) {
        this.filePath = filePath;
    }

    public String getUrl() {
        return this.url;
    }

    public void setUrl(String url) {
        this.url = url;
    }

    public boolean isDownLoading() {
        return this.isDownLoading;
    }

    public void setDownLoading(boolean downLoading) {
        this.isDownLoading = downLoading;
    }

    public static class SliceInfo implements Parcelable, IDownloadInfo {
        public static final Parcelable.Creator<SliceInfo> CREATOR = new Parcelable.Creator<SliceInfo>() { // from class: io.rong.imlib.model.DownloadInfo.SliceInfo.1
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public SliceInfo createFromParcel(Parcel in) {
                return new SliceInfo(in);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public SliceInfo[] newArray(int size) {
                return new SliceInfo[size];
            }
        };
        private long currentLength;
        private long endRange;
        private Map<String, String> header;
        private String infoPath;
        private long maxLength;
        private int partNumber;
        private int proportion;
        private String slicePath;
        private long startRange;
        private String tag;
        private String url;

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        protected SliceInfo(Parcel in) {
            this.header = new HashMap();
            this.partNumber = in.readInt();
            this.proportion = in.readInt();
            this.maxLength = in.readLong();
            this.currentLength = in.readLong();
            this.startRange = in.readLong();
            this.endRange = in.readLong();
            this.slicePath = in.readString();
            this.infoPath = in.readString();
            this.header = in.readHashMap(HashMap.class.getClassLoader());
        }

        public SliceInfo() {
            this.header = new HashMap();
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel dest, int flags) {
            dest.writeInt(this.partNumber);
            dest.writeInt(this.proportion);
            dest.writeLong(this.maxLength);
            dest.writeLong(this.currentLength);
            dest.writeLong(this.startRange);
            dest.writeLong(this.endRange);
            dest.writeString(this.slicePath);
            dest.writeString(this.infoPath);
            dest.writeMap(this.header);
        }

        public void setPartNumber(int partNumber) {
            this.partNumber = partNumber;
        }

        public void setProportion(int proportion) {
            this.proportion = proportion;
        }

        public void setSlicePath(String slicePath) {
            this.slicePath = slicePath;
        }

        public void setInfoPath(String infoPath) {
            this.infoPath = infoPath;
        }

        public void setUrl(String url) {
            this.url = url;
        }

        public void setTag(String tag) {
            this.tag = tag;
        }

        public boolean isFinish() {
            return this.currentLength >= this.maxLength;
        }

        public int getPartNumber() {
            return this.partNumber;
        }

        public String getSlicePath() {
            return this.slicePath;
        }

        public long getStartRange() {
            return this.startRange;
        }

        public long getEndRange() {
            return this.endRange;
        }

        public void setStartRange(long startRange) {
            this.startRange = startRange;
        }

        public void setEndRange(long endRange) {
            this.endRange = endRange;
        }

        public long getMaxLength() {
            return this.maxLength;
        }

        @Override // io.rong.imlib.filetransfer.download.IDownloadInfo
        public long getCurrentLength() {
            return this.currentLength;
        }

        public void setMaxLength(long maxLength) {
            this.maxLength = maxLength;
        }

        public void setCurrentLength(long currentLength) {
            this.currentLength = currentLength;
        }

        public String getInfoPath() {
            return this.infoPath;
        }

        public int getCurrentProportion() {
            return (int) ((this.proportion * this.currentLength) / this.maxLength);
        }

        public long getCurrentRange() {
            return this.startRange + this.currentLength;
        }

        public int getProportion() {
            return this.proportion;
        }

        @Override // io.rong.imlib.filetransfer.download.IDownloadInfo
        public String getSavePath() {
            return getSlicePath();
        }

        @Override // io.rong.imlib.filetransfer.download.IDownloadInfo
        public String getDownloadUrl() {
            return this.url;
        }

        @Override // io.rong.imlib.filetransfer.download.IDownloadInfo
        public long getFileLength() {
            return this.maxLength;
        }

        @Override // io.rong.imlib.filetransfer.download.IDownloadInfo
        public String getTag() {
            return this.tag;
        }

        @Override // io.rong.imlib.filetransfer.download.IDownloadInfo
        public Map<String, String> getHeader() {
            return this.header;
        }

        public void setHeader(Map<String, String> header) {
            if (header != null) {
                this.header.putAll(header);
            }
        }
    }
}
