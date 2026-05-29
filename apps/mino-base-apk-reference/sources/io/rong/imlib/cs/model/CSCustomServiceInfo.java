package io.rong.imlib.cs.model;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import io.rong.common.ParcelUtils;
import io.rong.common.rlog.RLog;
import io.rong.imlib.RongCoreClient;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes2.dex */
public class CSCustomServiceInfo implements Parcelable {
    public static final Parcelable.Creator<CSCustomServiceInfo> CREATOR = new Parcelable.Creator<CSCustomServiceInfo>() { // from class: io.rong.imlib.cs.model.CSCustomServiceInfo.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public CSCustomServiceInfo createFromParcel(Parcel source) {
            return new CSCustomServiceInfo(source);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public CSCustomServiceInfo[] newArray(int size) {
            return new CSCustomServiceInfo[size];
        }
    };
    private static final String TAG = "CSCustomServiceInfo";
    private String QQ;
    private String address;
    private String age;
    private String birthday;
    private String city;
    private String define;
    private String email;
    private String enterUrl;
    private String gender;
    private String grade;
    private List<String> listUrl;
    private String loginName;
    private String memo;
    private String mobileNo;
    private String name;
    private String nickName;
    private String page;
    private String portraitUrl;
    private String productId;
    private String profession;
    private String province;
    private String referrer;
    private String skillId;
    private String userId;
    private String weibo;
    private String weixin;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    CSCustomServiceInfo() {
        this.userId = "";
        this.nickName = "";
        this.loginName = "";
        this.name = "";
        this.grade = "";
        this.gender = "";
        this.birthday = "";
        this.age = "";
        this.profession = "";
        this.portraitUrl = "";
        this.province = "";
        this.city = "";
        this.memo = "";
        this.mobileNo = "";
        this.email = "";
        this.address = "";
        this.QQ = "";
        this.weibo = "";
        this.weixin = "";
        this.page = "";
        this.referrer = "";
        this.enterUrl = "";
        this.skillId = "";
        this.listUrl = new ArrayList();
        this.define = "";
        this.productId = "";
        if (RongCoreClient.getInstance() != null) {
            this.nickName = RongCoreClient.getInstance().getCurrentUserId();
        } else {
            RLog.e(TAG, "JSONException CSCustomServiceInfo: RongCoreClient.getInstance() is null");
        }
    }

    public static class Builder {
        private String QQ;
        private String address;
        private String age;
        private String birthday;
        private String city;
        private String email;
        private String gender;
        private String grade;
        private String loginName;
        private String memo;
        private String mobileNo;
        private String name;
        private String nickName;
        private String portraitUrl;
        private String profession;
        private String province;
        private String userId;
        private String weibo;
        private String weixin;
        private String page = "";
        private String referrer = "";
        private String enterUrl = "";
        private String skillId = "";
        private List<String> listUrl = new ArrayList();
        private String define = "";
        private String productId = "";

        public CSCustomServiceInfo build() {
            if (RongCoreClient.getInstance() == null) {
                return null;
            }
            CSCustomServiceInfo cSCustomServiceInfo = new CSCustomServiceInfo();
            String str = this.userId;
            if (str == null) {
                str = "";
            }
            cSCustomServiceInfo.userId = str;
            String currentUserId = this.nickName;
            if (currentUserId == null) {
                currentUserId = RongCoreClient.getInstance().getCurrentUserId();
            }
            cSCustomServiceInfo.nickName = currentUserId;
            String str2 = this.loginName;
            if (str2 == null) {
                str2 = "";
            }
            cSCustomServiceInfo.loginName = str2;
            String str3 = this.name;
            if (str3 == null) {
                str3 = "";
            }
            cSCustomServiceInfo.name = str3;
            String str4 = this.grade;
            if (str4 == null) {
                str4 = "";
            }
            cSCustomServiceInfo.grade = str4;
            String str5 = this.gender;
            if (str5 == null) {
                str5 = "";
            }
            cSCustomServiceInfo.gender = str5;
            String str6 = this.birthday;
            if (str6 == null) {
                str6 = "";
            }
            cSCustomServiceInfo.birthday = str6;
            String str7 = this.age;
            if (str7 == null) {
                str7 = "";
            }
            cSCustomServiceInfo.age = str7;
            String str8 = this.profession;
            if (str8 == null) {
                str8 = "";
            }
            cSCustomServiceInfo.profession = str8;
            String str9 = this.portraitUrl;
            if (str9 == null) {
                str9 = "";
            }
            cSCustomServiceInfo.portraitUrl = str9;
            String str10 = this.province;
            if (str10 == null) {
                str10 = "";
            }
            cSCustomServiceInfo.province = str10;
            String str11 = this.city;
            if (str11 == null) {
                str11 = "";
            }
            cSCustomServiceInfo.city = str11;
            String str12 = this.memo;
            if (str12 == null) {
                str12 = "";
            }
            cSCustomServiceInfo.memo = str12;
            String str13 = this.mobileNo;
            if (str13 == null) {
                str13 = "";
            }
            cSCustomServiceInfo.mobileNo = str13;
            String str14 = this.email;
            if (str14 == null) {
                str14 = "";
            }
            cSCustomServiceInfo.email = str14;
            String str15 = this.address;
            if (str15 == null) {
                str15 = "";
            }
            cSCustomServiceInfo.address = str15;
            String str16 = this.QQ;
            if (str16 == null) {
                str16 = "";
            }
            cSCustomServiceInfo.QQ = str16;
            String str17 = this.weibo;
            if (str17 == null) {
                str17 = "";
            }
            cSCustomServiceInfo.weibo = str17;
            String str18 = this.weixin;
            if (str18 == null) {
                str18 = "";
            }
            cSCustomServiceInfo.weixin = str18;
            String str19 = this.page;
            if (str19 == null) {
                str19 = "";
            }
            cSCustomServiceInfo.page = str19;
            String str20 = this.referrer;
            if (str20 == null) {
                str20 = "";
            }
            cSCustomServiceInfo.referrer = str20;
            String str21 = this.enterUrl;
            if (str21 == null) {
                str21 = "";
            }
            cSCustomServiceInfo.enterUrl = str21;
            String str22 = this.skillId;
            if (str22 == null) {
                str22 = "";
            }
            cSCustomServiceInfo.skillId = str22;
            cSCustomServiceInfo.listUrl = this.listUrl;
            String str23 = this.define;
            if (str23 == null) {
                str23 = "";
            }
            cSCustomServiceInfo.define = str23;
            String str24 = this.productId;
            cSCustomServiceInfo.productId = str24 != null ? str24 : "";
            return cSCustomServiceInfo;
        }

        public Builder page(String page) {
            if (!TextUtils.isEmpty(page)) {
                this.page = page;
            }
            return this;
        }

        public Builder nickName(String nickName) {
            if (!TextUtils.isEmpty(nickName)) {
                this.nickName = nickName;
            }
            return this;
        }

        public Builder gender(String gender) {
            if (!TextUtils.isEmpty(gender)) {
                this.gender = gender;
            }
            return this;
        }

        public Builder mobileNo(String mobileNo) {
            if (!TextUtils.isEmpty(mobileNo)) {
                this.mobileNo = mobileNo;
            }
            return this;
        }

        public Builder memo(String memo) {
            if (!TextUtils.isEmpty(memo)) {
                this.memo = memo;
            }
            return this;
        }

        public Builder name(String name) {
            if (!TextUtils.isEmpty(name)) {
                this.name = name;
            }
            return this;
        }

        public Builder grade(String grade) {
            if (!TextUtils.isEmpty(grade)) {
                this.grade = grade;
            }
            return this;
        }

        public Builder skillId(String skillId) {
            if (!TextUtils.isEmpty(skillId)) {
                this.skillId = skillId;
            }
            return this;
        }

        public Builder userId(String userId) {
            if (!TextUtils.isEmpty(userId)) {
                this.userId = userId;
            }
            return this;
        }

        public Builder city(String city) {
            this.city = city;
            return this;
        }

        public Builder referrer(String referrer) {
            this.referrer = referrer;
            return this;
        }

        public Builder enterUrl(String enterUrl) {
            this.enterUrl = enterUrl;
            return this;
        }

        public Builder province(String province) {
            this.province = province;
            return this;
        }

        public Builder loginName(String loginName) {
            this.loginName = loginName;
            return this;
        }

        public Builder define(String define) {
            this.define = define;
            return this;
        }

        public Builder birthday(String birthday) {
            this.birthday = birthday;
            return this;
        }

        public Builder age(String age) {
            this.age = age;
            return this;
        }

        public Builder profession(String profession) {
            this.profession = profession;
            return this;
        }

        public Builder portraitUrl(String portraitUrl) {
            this.portraitUrl = portraitUrl;
            return this;
        }

        public Builder email(String email) {
            this.email = email;
            return this;
        }

        public Builder address(String address) {
            this.address = address;
            return this;
        }

        public Builder QQ(String QQ) {
            this.QQ = QQ;
            return this;
        }

        public Builder weibo(String weibo) {
            this.weibo = weibo;
            return this;
        }

        public Builder weixin(String weixin) {
            this.weixin = weixin;
            return this;
        }

        public Builder listUrl(List<String> listUrl) {
            if (listUrl != null && !listUrl.isEmpty()) {
                this.listUrl.addAll(listUrl);
            }
            return this;
        }

        public Builder productId(String productId) {
            this.productId = productId;
            return this;
        }
    }

    public CSCustomServiceInfo(Parcel in) {
        this.userId = "";
        this.nickName = "";
        this.loginName = "";
        this.name = "";
        this.grade = "";
        this.gender = "";
        this.birthday = "";
        this.age = "";
        this.profession = "";
        this.portraitUrl = "";
        this.province = "";
        this.city = "";
        this.memo = "";
        this.mobileNo = "";
        this.email = "";
        this.address = "";
        this.QQ = "";
        this.weibo = "";
        this.weixin = "";
        this.page = "";
        this.referrer = "";
        this.enterUrl = "";
        this.skillId = "";
        this.listUrl = new ArrayList();
        this.define = "";
        this.productId = "";
        this.userId = ParcelUtils.readFromParcel(in);
        this.nickName = ParcelUtils.readFromParcel(in);
        this.loginName = ParcelUtils.readFromParcel(in);
        this.name = ParcelUtils.readFromParcel(in);
        this.grade = ParcelUtils.readFromParcel(in);
        this.gender = ParcelUtils.readFromParcel(in);
        this.birthday = ParcelUtils.readFromParcel(in);
        this.age = ParcelUtils.readFromParcel(in);
        this.profession = ParcelUtils.readFromParcel(in);
        this.portraitUrl = ParcelUtils.readFromParcel(in);
        this.province = ParcelUtils.readFromParcel(in);
        this.city = ParcelUtils.readFromParcel(in);
        this.memo = ParcelUtils.readFromParcel(in);
        this.mobileNo = ParcelUtils.readFromParcel(in);
        this.email = ParcelUtils.readFromParcel(in);
        this.address = ParcelUtils.readFromParcel(in);
        this.QQ = ParcelUtils.readFromParcel(in);
        this.weibo = ParcelUtils.readFromParcel(in);
        this.weixin = ParcelUtils.readFromParcel(in);
        this.page = ParcelUtils.readFromParcel(in);
        this.referrer = ParcelUtils.readFromParcel(in);
        this.enterUrl = ParcelUtils.readFromParcel(in);
        this.skillId = ParcelUtils.readFromParcel(in);
        this.listUrl = ParcelUtils.readListFromParcel(in, String.class);
        this.define = ParcelUtils.readFromParcel(in);
        this.productId = ParcelUtils.readFromParcel(in);
    }

    public String getUserId() {
        return this.userId;
    }

    public String getNickName() {
        return this.nickName;
    }

    public String getLoginName() {
        return this.loginName;
    }

    public String getName() {
        return this.name;
    }

    public String getGrade() {
        return this.grade;
    }

    public String getGender() {
        return this.gender;
    }

    public String getBirthday() {
        return this.birthday;
    }

    public String getAge() {
        return this.age;
    }

    public String getProfession() {
        return this.profession;
    }

    public String getPortraitUrl() {
        return this.portraitUrl;
    }

    public String getProvince() {
        return this.province;
    }

    public String getCity() {
        return this.city;
    }

    public String getMemo() {
        return this.memo;
    }

    public String getMobileNo() {
        return this.mobileNo;
    }

    public String getEmail() {
        return this.email;
    }

    public String getAddress() {
        return this.address;
    }

    public String getQQ() {
        return this.QQ;
    }

    public String getWeibo() {
        return this.weibo;
    }

    public String getWeixin() {
        return this.weixin;
    }

    public String getPage() {
        return this.page;
    }

    public String getReferrer() {
        return this.referrer;
    }

    public String getEnterUrl() {
        return this.enterUrl;
    }

    public String getSkillId() {
        return this.skillId;
    }

    public String getDefine() {
        return this.define;
    }

    public List<String> getListUrl() {
        return this.listUrl;
    }

    public String getProductId() {
        return this.productId;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        ParcelUtils.writeToParcel(dest, this.userId);
        ParcelUtils.writeToParcel(dest, this.nickName);
        ParcelUtils.writeToParcel(dest, this.loginName);
        ParcelUtils.writeToParcel(dest, this.name);
        ParcelUtils.writeToParcel(dest, this.grade);
        ParcelUtils.writeToParcel(dest, this.gender);
        ParcelUtils.writeToParcel(dest, this.birthday);
        ParcelUtils.writeToParcel(dest, this.age);
        ParcelUtils.writeToParcel(dest, this.profession);
        ParcelUtils.writeToParcel(dest, this.portraitUrl);
        ParcelUtils.writeToParcel(dest, this.province);
        ParcelUtils.writeToParcel(dest, this.city);
        ParcelUtils.writeToParcel(dest, this.memo);
        ParcelUtils.writeToParcel(dest, this.mobileNo);
        ParcelUtils.writeToParcel(dest, this.email);
        ParcelUtils.writeToParcel(dest, this.address);
        ParcelUtils.writeToParcel(dest, this.QQ);
        ParcelUtils.writeToParcel(dest, this.weibo);
        ParcelUtils.writeToParcel(dest, this.weixin);
        ParcelUtils.writeToParcel(dest, this.page);
        ParcelUtils.writeToParcel(dest, this.referrer);
        ParcelUtils.writeToParcel(dest, this.enterUrl);
        ParcelUtils.writeToParcel(dest, this.skillId);
        ParcelUtils.writeToParcel(dest, this.listUrl);
        ParcelUtils.writeToParcel(dest, this.define);
        ParcelUtils.writeToParcel(dest, this.productId);
    }
}
