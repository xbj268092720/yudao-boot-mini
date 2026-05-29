package com.eidlink.idocr.sdk;

import android.content.Context;
import android.content.Intent;
import android.nfc.Tag;
import com.eidlink.idocr.sdk.listener.EidLinkReadCardCallBack;
import com.eidlink.idocr.sdk.listener.EidLogCallBack;
import com.eidlink.idocr.sdk.listener.OnCardPlaceListener;
import com.eidlink.idocr.sdk.listener.OnEidOpenListener;
import com.eidlink.idocr.sdk.listener.OnGetEidStatusListener;
import com.eidlink.idocr.sdk.listener.OnGetResultListener;

/* loaded from: classes.dex */
public interface EidLinkSE {
    void eidAuth(String str, OnGetResultListener onGetResultListener);

    void eidAuth(String str, String str2, OnGetResultListener onGetResultListener);

    void eidGetAppeidcode(OnGetResultListener onGetResultListener);

    void eidIsOpen(Context context, OnGetEidStatusListener onGetEidStatusListener);

    void eidIsOpen(Context context, boolean z, OnGetEidStatusListener onGetEidStatusListener);

    void eidSign(String str, OnGetResultListener onGetResultListener);

    void eidSign(String str, String str2, OnGetResultListener onGetResultListener);

    void eidToOpen(OnEidOpenListener onEidOpenListener);

    void enableCustomSn(boolean z);

    void enableHttpReadTravel(boolean z);

    void getCardPlace(int i, OnCardPlaceListener onCardPlaceListener);

    void getEidLog(EidLogCallBack eidLogCallBack);

    void readCardBT(int i, EidLinkReadCardCallBack eidLinkReadCardCallBack, String str, OnGetResultListener onGetResultListener);

    void readIDCard(int i, Intent intent, OnGetResultListener onGetResultListener);

    void readIDCard(int i, Tag tag, OnGetResultListener onGetResultListener);

    void readIDCard(int i, EidLinkReadCardCallBack eidLinkReadCardCallBack, OnGetResultListener onGetResultListener);

    void readIDCard(Intent intent, OnGetResultListener onGetResultListener);

    void readIDCard(Tag tag, OnGetResultListener onGetResultListener);

    void readIDCard_private(String str, int i, EidLinkReadCardCallBack eidLinkReadCardCallBack, OnGetResultListener onGetResultListener);

    void readTravel(Tag tag, String str, String str2, String str3, boolean z, OnGetResultListener onGetResultListener);

    void readTravel(EidLinkReadCardCallBack eidLinkReadCardCallBack, String str, String str2, String str3, boolean z, OnGetResultListener onGetResultListener);

    void readTravel(String str, String str2, String str3, boolean z, EidLinkReadCardCallBack eidLinkReadCardCallBack, OnGetResultListener onGetResultListener);

    void readWalletEC(String str, OnGetResultListener onGetResultListener);

    void readWalletEC(String str, String str2, OnGetResultListener onGetResultListener);

    void readWalletEC(String str, String str2, String str3, OnGetResultListener onGetResultListener);

    void release();

    void setCustomSnValue(String str);

    boolean setDeviceType(int i);

    void setGetDataFromSdk(boolean z);

    void setHttpReadTravelPort(int i);

    void setNeedAddress(boolean z);

    void setReadCount(int i);

    void setReadLength(int i);

    void setReadPicture(boolean z);

    void setReadType(int i);

    void setUseNewVersion(boolean z);

    String sm4Encrypt(String str);

    void stopReadingCard();
}
