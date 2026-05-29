package io.rong.imlib.cs.model;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes2.dex */
public class CSEvaluateItem implements Parcelable {
    public static final Parcelable.Creator<CSEvaluateItem> CREATOR = new Parcelable.Creator<CSEvaluateItem>() { // from class: io.rong.imlib.cs.model.CSEvaluateItem.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public CSEvaluateItem createFromParcel(Parcel source) {
            return new CSEvaluateItem(source);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public CSEvaluateItem[] newArray(int size) {
            return new CSEvaluateItem[size];
        }
    };
    private String companyId;
    private String configId;
    private long createTime;
    private String groupId;
    private String groupName;
    private String inputLanguage;
    private boolean isInputMust;
    private boolean isQuestionFlag;
    private boolean isTagMust;
    private String labelId;
    private List<String> labelNameList;
    private int operateType;
    private int score;
    private String scoreExplain;
    private int settingMode;
    private long updateTime;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public void setConfigId(String configId) {
        this.configId = configId;
    }

    public String getConfigId() {
        return this.configId;
    }

    public void setCompanyId(String companyId) {
        this.companyId = companyId;
    }

    public String getCompanyId() {
        return this.companyId;
    }

    public void setGroupId(String groupId) {
        this.groupId = groupId;
    }

    public String getGroupId() {
        return this.groupId;
    }

    public void setGroupName(String groupName) {
        this.groupName = groupName;
    }

    public String getGroupName() {
        return this.groupName;
    }

    public void setLabelId(String labelId) {
        this.labelId = labelId;
    }

    public String getLabelId() {
        return this.labelId;
    }

    public void setLabelNameList(List<String> labelNameList) {
        this.labelNameList = labelNameList;
    }

    public List<String> getLabelNameList() {
        return this.labelNameList;
    }

    public void setQuestionFlag(boolean questionFlag) {
        this.isQuestionFlag = questionFlag;
    }

    public boolean getQuestionFlag() {
        return this.isQuestionFlag;
    }

    public void setScore(int score) {
        this.score = score;
    }

    public int getScore() {
        return this.score;
    }

    public void setScoreExplain(String scoreExplain) {
        this.scoreExplain = scoreExplain;
    }

    public String getScoreExplain() {
        return this.scoreExplain;
    }

    public void setTagMust(boolean tagMust) {
        this.isTagMust = tagMust;
    }

    public boolean getTagMust() {
        return this.isTagMust;
    }

    public void setInputMust(boolean inputMust) {
        this.isInputMust = inputMust;
    }

    public boolean getInputMust() {
        return this.isInputMust;
    }

    public void setInputLanguage(String inputLanguage) {
        this.inputLanguage = inputLanguage;
    }

    public String getInputLanguage() {
        return this.inputLanguage;
    }

    public void setCreateTime(long createTime) {
        this.createTime = createTime;
    }

    public long getCreateTime() {
        return this.createTime;
    }

    public void setSettingMode(int settingMode) {
        this.settingMode = settingMode;
    }

    public int getSettingMode() {
        return this.settingMode;
    }

    public void setUpdateTime(long updateTime) {
        this.updateTime = updateTime;
    }

    public long getUpdateTime() {
        return this.updateTime;
    }

    public void setOperateType(int operateType) {
        this.operateType = operateType;
    }

    public int getOperateType() {
        return this.operateType;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.configId);
        parcel.writeString(this.companyId);
        parcel.writeString(this.groupId);
        parcel.writeString(this.groupName);
        parcel.writeString(this.labelId);
        parcel.writeStringList(this.labelNameList);
        parcel.writeByte(this.isQuestionFlag ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.score);
        parcel.writeString(this.scoreExplain);
        parcel.writeByte(this.isTagMust ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.isInputMust ? (byte) 1 : (byte) 0);
        parcel.writeString(this.inputLanguage);
        parcel.writeLong(this.createTime);
        parcel.writeInt(this.settingMode);
        parcel.writeLong(this.updateTime);
        parcel.writeInt(this.operateType);
    }

    public CSEvaluateItem() {
        this.labelNameList = new ArrayList();
    }

    protected CSEvaluateItem(Parcel in) {
        this.labelNameList = new ArrayList();
        this.configId = in.readString();
        this.companyId = in.readString();
        this.groupId = in.readString();
        this.groupName = in.readString();
        this.labelId = in.readString();
        this.labelNameList = in.createStringArrayList();
        this.isQuestionFlag = in.readByte() != 0;
        this.score = in.readInt();
        this.scoreExplain = in.readString();
        this.isTagMust = in.readByte() != 0;
        this.isInputMust = in.readByte() != 0;
        this.inputLanguage = in.readString();
        this.createTime = in.readLong();
        this.settingMode = in.readInt();
        this.updateTime = in.readLong();
        this.operateType = in.readInt();
    }
}
