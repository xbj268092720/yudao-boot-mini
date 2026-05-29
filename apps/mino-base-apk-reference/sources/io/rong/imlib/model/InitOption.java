package io.rong.imlib.model;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes3.dex */
public class InitOption implements Parcelable {
    public static final Parcelable.Creator<InitOption> CREATOR = new Parcelable.Creator<InitOption>() { // from class: io.rong.imlib.model.InitOption.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public InitOption createFromParcel(Parcel in) {
            return new InitOption(in);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public InitOption[] newArray(int size) {
            return new InitOption[size];
        }
    };
    private AreaCode areaCode;
    private String cloudControlServer;
    private boolean enablePush;
    private boolean enableSyncEmptyTopConversation;
    private String env;
    private String fileServer;
    private HeartbeatLevel heartbeatLevel;
    private boolean isBackupCorruptedDb;
    private Boolean isMainProcess;
    private String logServer;
    private String naviServer;
    private String statisticServer;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public void setEnv(String env) {
    }

    public InitOption(Parcel in) {
        this.enablePush = true;
        Boolean boolValueOf = null;
        this.isMainProcess = null;
        this.isBackupCorruptedDb = false;
        this.enableSyncEmptyTopConversation = false;
        this.enablePush = in.readByte() != 0;
        byte b = in.readByte();
        if (b != 0) {
            boolValueOf = Boolean.valueOf(b == 1);
        }
        this.isMainProcess = boolValueOf;
        this.naviServer = in.readString();
        this.fileServer = in.readString();
        this.cloudControlServer = in.readString();
        this.statisticServer = in.readString();
        this.logServer = in.readString();
        this.areaCode = AreaCode.valueOf(in.readInt());
        this.env = in.readString();
        this.heartbeatLevel = HeartbeatLevel.valueOf(in.readInt());
        this.enableSyncEmptyTopConversation = in.readByte() != 0;
        this.isBackupCorruptedDb = in.readByte() != 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeByte(this.enablePush ? (byte) 1 : (byte) 0);
        Boolean bool = this.isMainProcess;
        parcel.writeByte((byte) (bool == null ? 0 : bool.booleanValue() ? 1 : 2));
        parcel.writeString(this.naviServer);
        parcel.writeString(this.fileServer);
        parcel.writeString(this.cloudControlServer);
        parcel.writeString(this.statisticServer);
        parcel.writeString(this.logServer);
        parcel.writeInt(this.areaCode.getValue());
        parcel.writeString(this.env);
        parcel.writeInt(this.heartbeatLevel.getValue());
        parcel.writeByte(this.enableSyncEmptyTopConversation ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.isBackupCorruptedDb ? (byte) 1 : (byte) 0);
    }

    public boolean isEnablePush() {
        return this.enablePush;
    }

    public void setEnablePush(boolean enablePush) {
        this.enablePush = enablePush;
    }

    public Boolean isMainProcess() {
        return this.isMainProcess;
    }

    public void setMainProcess(Boolean mainProcess) {
        this.isMainProcess = mainProcess;
    }

    public boolean isBackupCorruptedDb() {
        return this.isBackupCorruptedDb;
    }

    public void setBackupCorruptedDb(boolean backupCorruptedDb) {
        this.isBackupCorruptedDb = backupCorruptedDb;
    }

    public String getNaviServer() {
        return this.naviServer;
    }

    public void setNaviServer(String naviServer) {
        this.naviServer = naviServer;
    }

    public String getFileServer() {
        return this.fileServer;
    }

    public void setFileServer(String fileServer) {
        this.fileServer = fileServer;
    }

    public String getCloudControlServer() {
        return this.cloudControlServer;
    }

    public void setCloudControlServer(String cloudControlServer) {
        this.cloudControlServer = cloudControlServer;
    }

    public String getStatisticServer() {
        return this.statisticServer;
    }

    public void setStatisticServer(String statisticServer) {
        this.statisticServer = statisticServer;
    }

    public String getLogServer() {
        return this.logServer;
    }

    public void setLogServer(String logServer) {
        this.logServer = logServer;
    }

    public AreaCode getAreaCode() {
        return this.areaCode;
    }

    public void setAreaCode(AreaCode areaCode) {
        this.areaCode = areaCode;
    }

    public String getEnv() {
        return this.env;
    }

    public HeartbeatLevel getHeartbeatLevel() {
        return this.heartbeatLevel;
    }

    public void setHeartbeatLevel(HeartbeatLevel heartbeatLevel) {
        this.heartbeatLevel = heartbeatLevel;
    }

    public boolean isEnableSyncEmptyTopConversation() {
        return this.enableSyncEmptyTopConversation;
    }

    public void enableSyncEmptyTopConversation(boolean enable) {
        this.enableSyncEmptyTopConversation = enable;
    }

    public String toString() {
        return "InitOption{enablePush=" + this.enablePush + ", isMainProcess=" + this.isMainProcess + ", isBackupCorruptedDb=" + this.isBackupCorruptedDb + ", naviServer=" + this.naviServer + ", fileServer=" + this.fileServer + ", statisticServer=" + this.statisticServer + ", cloudControlServer=" + this.cloudControlServer + ", logServer=" + this.logServer + ", areaCode=" + this.areaCode + ", env=" + this.env + ", heartbeatLevel=" + this.heartbeatLevel + ", enableSyncEmptyTopConversation=" + this.enableSyncEmptyTopConversation + '}';
    }

    private InitOption() {
        this.enablePush = true;
        this.isMainProcess = null;
        this.isBackupCorruptedDb = false;
        this.enableSyncEmptyTopConversation = false;
        this.areaCode = AreaCode.BJ;
        this.heartbeatLevel = HeartbeatLevel.NORMAL;
    }

    public static class Builder {
        private final InitOption mInitOption = new InitOption();

        public Builder enablePush(boolean enablePush) {
            this.mInitOption.setEnablePush(enablePush);
            return this;
        }

        public Builder setMainProcess(Boolean isMainProcess) {
            this.mInitOption.setMainProcess(isMainProcess);
            return this;
        }

        public Builder setIsBackupCorruptedDb(boolean isBackupCorruptedDb) {
            this.mInitOption.isBackupCorruptedDb = isBackupCorruptedDb;
            return this;
        }

        public Builder setNaviServer(String naviServer) {
            this.mInitOption.setNaviServer(naviServer);
            return this;
        }

        public Builder setFileServer(String fileServer) {
            this.mInitOption.setFileServer(fileServer);
            return this;
        }

        public Builder setCloudControlServer(String cloudControlServer) {
            this.mInitOption.setCloudControlServer(cloudControlServer);
            return this;
        }

        public Builder setStatisticServer(String statisticServer) {
            this.mInitOption.setStatisticServer(statisticServer);
            return this;
        }

        public Builder setLogServer(String logServer) {
            this.mInitOption.setLogServer(logServer);
            return this;
        }

        public Builder setAreaCode(AreaCode areaCode) {
            this.mInitOption.setAreaCode(areaCode);
            return this;
        }

        public Builder setEnv(String env) {
            this.mInitOption.setEnv(env);
            return this;
        }

        public Builder setHeartbeatLevel(HeartbeatLevel heartbeatLevel) {
            this.mInitOption.setHeartbeatLevel(heartbeatLevel);
            return this;
        }

        public Builder enableSyncEmptyTopConversation(boolean enable) {
            this.mInitOption.enableSyncEmptyTopConversation(enable);
            return this;
        }

        public InitOption build() {
            return this.mInitOption;
        }
    }

    /* JADX WARN: Enum visitor error
    jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'SG_A' uses external variables
    	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:451)
    	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByField(EnumVisitor.java:372)
    	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByWrappedInsn(EnumVisitor.java:337)
    	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:322)
    	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:262)
    	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInvoke(EnumVisitor.java:293)
    	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:266)
    	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:151)
    	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:100)
     */
    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    public static final class AreaCode {
        private static final /* synthetic */ AreaCode[] $VALUES;
        public static final AreaCode OM;
        public static final AreaCode SA;

        @Deprecated
        public static final AreaCode SG_A;
        public static final AreaCode SG_B;
        private int value;
        public static final AreaCode BJ = new AreaCode("BJ", 0, 1);
        public static final AreaCode SG = new AreaCode("SG", 1, 2);
        public static final AreaCode NA = new AreaCode("NA", 2, 3);

        private static /* synthetic */ AreaCode[] $values() {
            return new AreaCode[]{BJ, SG, NA, SG_B, SG_A, SA, OM};
        }

        public static AreaCode valueOf(String name) {
            return (AreaCode) Enum.valueOf(AreaCode.class, name);
        }

        public static AreaCode[] values() {
            return (AreaCode[]) $VALUES.clone();
        }

        static {
            AreaCode areaCode = new AreaCode("SG_B", 3, 4);
            SG_B = areaCode;
            SG_A = new AreaCode("SG_A", 4, areaCode.getValue());
            SA = new AreaCode("SA", 5, 5);
            OM = new AreaCode("OM", 6, 6);
            $VALUES = $values();
        }

        private AreaCode(String $enum$name, int $enum$ordinal, int value) {
            this.value = value;
        }

        public static AreaCode valueOf(int value) {
            for (AreaCode areaCode : values()) {
                if (areaCode.getValue() == value) {
                    return areaCode;
                }
            }
            return BJ;
        }

        public int getValue() {
            return this.value;
        }
    }

    public enum HeartbeatLevel {
        URGENT(2),
        PRIORITY(3),
        IMMEDIATE(4),
        PRESSING(5),
        NORMAL(6);

        private int value;

        HeartbeatLevel(int value) {
            this.value = value;
        }

        public static HeartbeatLevel valueOf(int value) {
            for (HeartbeatLevel heartbeatLevel : values()) {
                if (heartbeatLevel.getValue() == value) {
                    return heartbeatLevel;
                }
            }
            return NORMAL;
        }

        public int getValue() {
            return this.value;
        }
    }
}
