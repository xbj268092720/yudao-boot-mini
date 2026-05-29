package com.eidlink.idocr.sdk.bean;

/* loaded from: classes.dex */
public class TravelIdentityBean {
    public String MachineReadCode;
    public String Nationality;
    public String PersonalNumber;
    public String address;
    public String beginTime;
    public String birthDate;
    public CheckMRTDBean checkMRTD;
    public String classify;
    public String countryCode;
    public String enName;
    public String endTime;
    public String idType;
    public String idnum;
    public String name;
    public String otherIdNum;
    public String otherName;
    public String picture;
    public String sex;
    public String signingOrganization;
    public String signingTimes;

    public static class CheckMRTDBean {
        public String result_chip;
        public String result_data;
        public String result_issuer;
        public String result_paper;

        public String getResult_chip() {
            return this.result_chip;
        }

        public String getResult_data() {
            return this.result_data;
        }

        public String getResult_issuer() {
            return this.result_issuer;
        }

        public String getResult_paper() {
            return this.result_paper;
        }

        public void setResult_chip(String str) {
            this.result_chip = str;
        }

        public void setResult_data(String str) {
            this.result_data = str;
        }

        public void setResult_issuer(String str) {
            this.result_issuer = str;
        }

        public void setResult_paper(String str) {
            this.result_paper = str;
        }

        public String toString() {
            return "CheckMRTDBean{result_issuer='" + this.result_issuer + "', result_paper='" + this.result_paper + "', result_data='" + this.result_data + "', result_chip='" + this.result_chip + "'}";
        }
    }

    public String getAddress() {
        return this.address;
    }

    public String getBeginTime() {
        return this.beginTime;
    }

    public String getBirthDate() {
        return this.birthDate;
    }

    public CheckMRTDBean getCheckMRTD() {
        return this.checkMRTD;
    }

    public String getClassify() {
        return this.classify;
    }

    public String getCountryCode() {
        return this.countryCode;
    }

    public String getEnName() {
        return this.enName;
    }

    public String getEndTime() {
        return this.endTime;
    }

    public String getIdType() {
        return this.idType;
    }

    public String getIdnum() {
        return this.idnum;
    }

    public String getMachineReadCode() {
        return this.MachineReadCode;
    }

    public String getName() {
        return this.name;
    }

    public String getNationality() {
        return this.Nationality;
    }

    public String getOtherIdNum() {
        return this.otherIdNum;
    }

    public String getOtherName() {
        return this.otherName;
    }

    public String getPersonalNumber() {
        return this.PersonalNumber;
    }

    public String getPicture() {
        return this.picture;
    }

    public String getSex() {
        return this.sex;
    }

    public String getSigningOrganization() {
        return this.signingOrganization;
    }

    public String getSigningTimes() {
        return this.signingTimes;
    }

    public void setAddress(String str) {
        this.address = str;
    }

    public void setBeginTime(String str) {
        this.beginTime = str;
    }

    public void setBirthDate(String str) {
        this.birthDate = str;
    }

    public void setCheckMRTD(CheckMRTDBean checkMRTDBean) {
        this.checkMRTD = checkMRTDBean;
    }

    public void setClassify(String str) {
        this.classify = str;
    }

    public void setCountryCode(String str) {
        this.countryCode = str;
    }

    public void setEnName(String str) {
        this.enName = str;
    }

    public void setEndTime(String str) {
        this.endTime = str;
    }

    public void setIdType(String str) {
        this.idType = str;
    }

    public void setIdnum(String str) {
        this.idnum = str;
    }

    public void setMachineReadCode(String str) {
        this.MachineReadCode = str;
    }

    public void setName(String str) {
        this.name = str;
    }

    public void setNationality(String str) {
        this.Nationality = str;
    }

    public void setOtherIdNum(String str) {
        this.otherIdNum = str;
    }

    public void setOtherName(String str) {
        this.otherName = str;
    }

    public void setPersonalNumber(String str) {
        this.PersonalNumber = str;
    }

    public void setPicture(String str) {
        this.picture = str;
    }

    public void setSex(String str) {
        this.sex = str;
    }

    public void setSigningOrganization(String str) {
        this.signingOrganization = str;
    }

    public void setSigningTimes(String str) {
        this.signingTimes = str;
    }

    public String toString() {
        return "TravelIdentityBean{classify='" + this.classify + "', idType='" + this.idType + "', idnum='" + this.idnum + "', enName='" + this.enName + "', name='" + this.name + "', sex='" + this.sex + "', countryCode='" + this.countryCode + "', Nationality='" + this.Nationality + "', birthDate='" + this.birthDate + "', beginTime='" + this.beginTime + "', endTime='" + this.endTime + "', signingOrganization='" + this.signingOrganization + "', PersonalNumber='" + this.PersonalNumber + "', address='" + this.address + "', signingTimes='" + this.signingTimes + "', otherIdNum='" + this.otherIdNum + "', otherName='" + this.otherName + "', MachineReadCode='" + this.MachineReadCode + "', checkMRTD=" + this.checkMRTD + ", picture='" + this.picture + "'}";
    }
}
