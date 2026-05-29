package io.rong.imlib.model;

import android.content.Context;
import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import io.rong.common.ParcelUtils;
import io.rong.imlib.common.NetUtils;
import io.rong.imlib.filetransfer.sse.SSEManager;

@Deprecated
/* loaded from: classes3.dex */
public final class UserData implements Parcelable {
    public static final Parcelable.Creator<UserData> CREATOR = new Parcelable.Creator<UserData>() { // from class: io.rong.imlib.model.UserData.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public UserData createFromParcel(Parcel source) {
            return new UserData(source);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public UserData[] newArray(int size) {
            return new UserData[size];
        }
    };
    private AccountInfo accountInfo;
    private String appVersion;
    private ClientInfo clientInfo;
    private ContactInfo contactInfo;
    private String extra;
    private PersonalInfo personalInfo;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public UserData(Context context) {
        this.clientInfo = new ClientInfo(context);
    }

    public UserData(Parcel in) {
        setPersonalInfo((PersonalInfo) ParcelUtils.readFromParcel(in, PersonalInfo.class));
        setAccountInfo((AccountInfo) ParcelUtils.readFromParcel(in, AccountInfo.class));
        setContactInfo((ContactInfo) ParcelUtils.readFromParcel(in, ContactInfo.class));
        this.clientInfo = (ClientInfo) ParcelUtils.readFromParcel(in, ClientInfo.class);
        setAppVersion(ParcelUtils.readFromParcel(in));
        setExtra(ParcelUtils.readFromParcel(in));
    }

    public PersonalInfo getPersonalInfo() {
        return this.personalInfo;
    }

    public void setPersonalInfo(PersonalInfo personalInfo) {
        this.personalInfo = personalInfo;
    }

    public AccountInfo getAccountInfo() {
        return this.accountInfo;
    }

    public void setAccountInfo(AccountInfo accountInfo) {
        this.accountInfo = accountInfo;
    }

    public ContactInfo getContactInfo() {
        return this.contactInfo;
    }

    public void setContactInfo(ContactInfo contactInfo) {
        this.contactInfo = contactInfo;
    }

    public String getAppVersion() {
        return this.appVersion;
    }

    public void setAppVersion(String appVersion) {
        this.appVersion = appVersion;
    }

    public ClientInfo getClientInfo() {
        return this.clientInfo;
    }

    public String getExtra() {
        return this.extra;
    }

    public void setExtra(String extra) {
        this.extra = extra;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        ParcelUtils.writeToParcel(dest, this.personalInfo);
        ParcelUtils.writeToParcel(dest, this.accountInfo);
        ParcelUtils.writeToParcel(dest, this.contactInfo);
        ParcelUtils.writeToParcel(dest, this.clientInfo);
        ParcelUtils.writeToParcel(dest, this.appVersion);
        ParcelUtils.writeToParcel(dest, this.extra);
    }

    public static class PersonalInfo implements Parcelable {
        public static final Parcelable.Creator<PersonalInfo> CREATOR = new Parcelable.Creator<PersonalInfo>() { // from class: io.rong.imlib.model.UserData.PersonalInfo.1
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public PersonalInfo createFromParcel(Parcel source) {
                return new PersonalInfo(source);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public PersonalInfo[] newArray(int size) {
                return new PersonalInfo[size];
            }
        };
        String age;
        String birthday;
        String comment;
        String job;
        String portraitUri;
        String realName;
        String sex;

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public PersonalInfo() {
        }

        public PersonalInfo(Parcel in) {
            setRealName(ParcelUtils.readFromParcel(in));
            setSex(ParcelUtils.readFromParcel(in));
            setBirthday(ParcelUtils.readFromParcel(in));
            setAge(ParcelUtils.readFromParcel(in));
            setJob(ParcelUtils.readFromParcel(in));
            setPortraitUri(ParcelUtils.readFromParcel(in));
            setComment(ParcelUtils.readFromParcel(in));
        }

        public String getRealName() {
            return this.realName;
        }

        public void setRealName(String realName) {
            this.realName = realName;
        }

        public String getSex() {
            return this.sex;
        }

        public void setSex(String sex) {
            this.sex = sex;
        }

        public String getBirthday() {
            return this.birthday;
        }

        public void setBirthday(String birthday) {
            this.birthday = birthday;
        }

        public String getAge() {
            return this.age;
        }

        public void setAge(String age) {
            this.age = age;
        }

        public String getJob() {
            return this.job;
        }

        public void setJob(String job) {
            this.job = job;
        }

        public String getPortraitUri() {
            return this.portraitUri;
        }

        public void setPortraitUri(String portraitUri) {
            this.portraitUri = portraitUri;
        }

        public String getComment() {
            return this.comment;
        }

        public void setComment(String comment) {
            this.comment = comment;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel dest, int flags) {
            ParcelUtils.writeToParcel(dest, this.realName);
            ParcelUtils.writeToParcel(dest, this.sex);
            ParcelUtils.writeToParcel(dest, this.birthday);
            ParcelUtils.writeToParcel(dest, this.age);
            ParcelUtils.writeToParcel(dest, this.job);
            ParcelUtils.writeToParcel(dest, this.portraitUri);
            ParcelUtils.writeToParcel(dest, this.comment);
        }
    }

    public static class AccountInfo implements Parcelable {
        public static final Parcelable.Creator<AccountInfo> CREATOR = new Parcelable.Creator<AccountInfo>() { // from class: io.rong.imlib.model.UserData.AccountInfo.1
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public AccountInfo createFromParcel(Parcel source) {
                return new AccountInfo(source);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public AccountInfo[] newArray(int size) {
                return new AccountInfo[size];
            }
        };
        String appUserId;
        String nickName;
        String userName;

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public AccountInfo() {
        }

        public AccountInfo(Parcel in) {
            setAppUserId(ParcelUtils.readFromParcel(in));
            setUserName(ParcelUtils.readFromParcel(in));
            setNickName(ParcelUtils.readFromParcel(in));
        }

        public String getUserName() {
            return this.userName;
        }

        public void setUserName(String userName) {
            this.userName = userName;
        }

        public String getNickName() {
            return this.nickName;
        }

        public void setNickName(String nickName) {
            this.nickName = nickName;
        }

        public String getAppUserId() {
            return this.appUserId;
        }

        public void setAppUserId(String appUserId) {
            this.appUserId = appUserId;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel dest, int flags) {
            ParcelUtils.writeToParcel(dest, this.appUserId);
            ParcelUtils.writeToParcel(dest, this.userName);
            ParcelUtils.writeToParcel(dest, this.nickName);
        }
    }

    public static class ContactInfo implements Parcelable {
        public static final Parcelable.Creator<ContactInfo> CREATOR = new Parcelable.Creator<ContactInfo>() { // from class: io.rong.imlib.model.UserData.ContactInfo.1
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public ContactInfo createFromParcel(Parcel source) {
                return new ContactInfo(source);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public ContactInfo[] newArray(int size) {
                return new ContactInfo[size];
            }
        };
        String address;
        String email;
        String qq;
        String tel;
        String weibo;
        String weixin;

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public ContactInfo() {
        }

        public ContactInfo(Parcel in) {
            setTel(ParcelUtils.readFromParcel(in));
            setEmail(ParcelUtils.readFromParcel(in));
            setAddress(ParcelUtils.readFromParcel(in));
            setQQ(ParcelUtils.readFromParcel(in));
            setWeibo(ParcelUtils.readFromParcel(in));
            setWeixin(ParcelUtils.readFromParcel(in));
        }

        public String getTel() {
            return this.tel;
        }

        public void setTel(String tel) {
            this.tel = tel;
        }

        public String getEmail() {
            return this.email;
        }

        public void setEmail(String email) {
            this.email = email;
        }

        public String getAddress() {
            return this.address;
        }

        public void setAddress(String address) {
            this.address = address;
        }

        public String getQQ() {
            return this.qq;
        }

        public void setQQ(String qq) {
            this.qq = qq;
        }

        public String getWeibo() {
            return this.weibo;
        }

        public void setWeibo(String weibo) {
            this.weibo = weibo;
        }

        public String getWeixin() {
            return this.weixin;
        }

        public void setWeixin(String weixin) {
            this.weixin = weixin;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel dest, int flags) {
            ParcelUtils.writeToParcel(dest, this.tel);
            ParcelUtils.writeToParcel(dest, this.email);
            ParcelUtils.writeToParcel(dest, this.address);
            ParcelUtils.writeToParcel(dest, this.qq);
            ParcelUtils.writeToParcel(dest, this.weibo);
            ParcelUtils.writeToParcel(dest, this.weixin);
        }
    }

    public static class ClientInfo implements Parcelable {
        public static final Parcelable.Creator<ClientInfo> CREATOR = new Parcelable.Creator<ClientInfo>() { // from class: io.rong.imlib.model.UserData.ClientInfo.1
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public ClientInfo createFromParcel(Parcel source) {
                return new ClientInfo(source);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public ClientInfo[] newArray(int size) {
                return new ClientInfo[size];
            }
        };
        private static final String TAG = "ClientInfo";
        String carrier;
        String device;
        String mobilePhoneManufacturers;
        String network;
        String os;
        String systemVersion;

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public ClientInfo() {
            this.os = SSEManager.PLATFORM_VALUE;
        }

        public ClientInfo(Context context) {
            this.os = SSEManager.PLATFORM_VALUE;
            this.network = NetUtils.getActiveNetworkInfoTypeName(context);
            this.mobilePhoneManufacturers = Build.MANUFACTURER;
            this.device = Build.MODEL;
            this.systemVersion = String.valueOf(Build.VERSION.SDK_INT);
        }

        public ClientInfo(Parcel in) {
            this.os = SSEManager.PLATFORM_VALUE;
            setNetwork(ParcelUtils.readFromParcel(in));
            setCarrier(ParcelUtils.readFromParcel(in));
            setSystemVersion(ParcelUtils.readFromParcel(in));
            setOs(ParcelUtils.readFromParcel(in));
            setDevice(ParcelUtils.readFromParcel(in));
            setMobilePhoneManufacturers(ParcelUtils.readFromParcel(in));
        }

        public String getNetwork() {
            return this.network;
        }

        public void setNetwork(String network) {
            this.network = network;
        }

        public String getCarrier() {
            return this.carrier;
        }

        public void setCarrier(String carrier) {
            this.carrier = carrier;
        }

        public String getSystemVersion() {
            return this.systemVersion;
        }

        public void setSystemVersion(String systemVersion) {
            this.systemVersion = systemVersion;
        }

        public String getOs() {
            return this.os;
        }

        public void setOs(String os) {
            this.os = os;
        }

        public String getDevice() {
            return this.device;
        }

        public void setDevice(String device) {
            this.device = device;
        }

        public String getMobilePhoneManufacturers() {
            return this.mobilePhoneManufacturers;
        }

        public void setMobilePhoneManufacturers(String mobilePhoneManufacturers) {
            this.mobilePhoneManufacturers = mobilePhoneManufacturers;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel dest, int flags) {
            ParcelUtils.writeToParcel(dest, this.network);
            ParcelUtils.writeToParcel(dest, this.carrier);
            ParcelUtils.writeToParcel(dest, this.systemVersion);
            ParcelUtils.writeToParcel(dest, this.os);
            ParcelUtils.writeToParcel(dest, this.device);
            ParcelUtils.writeToParcel(dest, this.mobilePhoneManufacturers);
        }
    }
}
