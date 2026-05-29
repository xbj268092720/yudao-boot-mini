package com.eidlink.idocr.e;

import android.nfc.Tag;
import android.text.TextUtils;
import android.util.Base64;
import androidx.media3.exoplayer.upstream.CmcdConfiguration;
import com.alipay.alipaysecuritysdk.face.APSceneRisk;
import com.eidlink.idocr.sdk.bean.BusinessDataBean;
import com.eidlink.idocr.sdk.bean.BusinessDataRequest;
import com.eidlink.idocr.sdk.bean.EidlinkResult;
import com.eidlink.idocr.sdk.bean.TravelFirstRequest;
import com.eidlink.idocr.sdk.bean.TravelIdentityBean;
import com.eidlink.idocr.sdk.listener.EidLinkReadCardCallBack;
import com.eidlink.idocr.sdk.listener.OnHttpTravelListener;
import com.eidlink.idocr.sdk.listener.OnTravelFirstListener;
import com.eidlink.jni.EIDReadCardJNI;
import java.io.IOException;
import java.io.InputStream;
import java.io.UnsupportedEncodingException;
import java.net.InetAddress;
import java.security.PublicKey;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Map;
import java.util.Random;
import java.util.Set;
import net.sf.scuba.smartcards.CardFileInputStream;
import net.sf.scuba.smartcards.CardService;
import net.sf.scuba.smartcards.CardServiceException;
import org.jmrtd.BACKey;
import org.jmrtd.PassportService;
import org.jmrtd.lds.SODFile;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: ReadTravelManager.java */
/* loaded from: classes.dex */
public class j extends l {
    public static j d = null;
    public static boolean e = false;
    public static String f = null;
    public static PassportService g = null;
    public static String h = "";
    public static String i = "";
    public static String j = "";
    public static String k = "";
    public static String l = "";
    public static String m = "";
    public static String n = "";
    public static String o = "";
    public static String p = "";
    public static String q = "";
    public static String r = "";
    public static String s = "";
    public static String t = "";
    public static String u = "";
    public static String v = "";
    public static String w = "";
    public static String x = "";
    public static boolean y = true;
    public TravelFirstRequest a;
    public String b;
    public String c;

    /* compiled from: ReadTravelManager.java */
    public class a implements Runnable {
        public final /* synthetic */ EidLinkReadCardCallBack a;
        public final /* synthetic */ String b;
        public final /* synthetic */ String c;
        public final /* synthetic */ String d;
        public final /* synthetic */ boolean e;

        /* compiled from: ReadTravelManager.java */
        /* renamed from: com.eidlink.idocr.e.j$a$a, reason: collision with other inner class name */
        public class C0049a implements OnTravelFirstListener {
            public C0049a() {
            }

            @Override // com.eidlink.idocr.sdk.listener.OnTravelFirstListener
            public void onReadTravelSuccess(TravelFirstRequest travelFirstRequest) {
                j.this.a = travelFirstRequest;
                a aVar = a.this;
                j.this.b(aVar.b, aVar.c, aVar.d);
            }

            @Override // com.eidlink.idocr.sdk.listener.OnTravelFirstListener
            public void onTravelFailed(String str) {
                j.this.a = null;
                b0.a("---------------首条失数据失败------------------ret=" + str, b0.d);
                try {
                    if (str.startsWith("F")) {
                        str = str.replace("F", "-");
                    } else if (str.startsWith("f")) {
                        str = str.replace("f", "-");
                    }
                    j.this.onFailed(Integer.parseInt(str));
                } catch (Exception e) {
                    e.printStackTrace();
                    j.this.onFailed(-93001);
                }
            }
        }

        public a(EidLinkReadCardCallBack eidLinkReadCardCallBack, String str, String str2, String str3, boolean z) {
            this.a = eidLinkReadCardCallBack;
            this.b = str;
            this.c = str2;
            this.d = str3;
            this.e = z;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                s.T = null;
                s.J = this.a;
                s.H = false;
                s.w = System.currentTimeMillis();
                if (this.a == null) {
                    j.this.onFailed(-13008);
                }
                if (!s.d()) {
                    j.this.onFailed(s.p);
                    return;
                }
                if (j.this.a(this.b, this.c, this.d)) {
                    j.this.onStart();
                    j.y = false;
                    j.e = this.e;
                    s.m = a0.f();
                    j.f = r0.b((this.b + this.c + this.d).getBytes());
                    if (TextUtils.isEmpty(s.L)) {
                        try {
                            s.L = InetAddress.getByName(s.K).getHostAddress();
                            s.p = 0;
                        } catch (Exception e) {
                            s.p = -13009;
                            b0.a(e);
                            s.L = null;
                            j.this.onFailed(s.p);
                            return;
                        }
                    }
                    if (s.B) {
                        j.this.a(new C0049a());
                    } else {
                        j.this.b(this.b, this.c, this.d);
                    }
                }
            } catch (Exception e2) {
                j.this.onFailed(-93001);
                b0.a(e2);
            }
        }
    }

    /* compiled from: ReadTravelManager.java */
    public class b implements Runnable {
        public final /* synthetic */ Tag a;
        public final /* synthetic */ String b;
        public final /* synthetic */ String c;
        public final /* synthetic */ String d;

        /* compiled from: ReadTravelManager.java */
        public class a implements OnTravelFirstListener {
            public a() {
            }

            @Override // com.eidlink.idocr.sdk.listener.OnTravelFirstListener
            public void onReadTravelSuccess(TravelFirstRequest travelFirstRequest) {
                j.this.a = travelFirstRequest;
                b bVar = b.this;
                j.this.b(bVar.b, bVar.c, bVar.d);
            }

            @Override // com.eidlink.idocr.sdk.listener.OnTravelFirstListener
            public void onTravelFailed(String str) {
                j.this.a = null;
                b0.a("---------------首条失数据失败------------------ret=" + str, b0.d);
                try {
                    if (str.startsWith("F")) {
                        str = str.replace("F", "-");
                    } else if (str.startsWith("f")) {
                        str = str.replace("f", "-");
                    }
                    j.this.onFailed(Integer.parseInt(str));
                } catch (Exception e) {
                    e.printStackTrace();
                    j.this.onFailed(-93001);
                }
            }
        }

        public b(Tag tag, String str, String str2, String str3) {
            this.a = tag;
            this.b = str;
            this.c = str2;
            this.d = str3;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                b0.a("---------------开始读卡------------------", b0.d);
                if (!s.d()) {
                    j.this.onFailed(s.p);
                    return;
                }
                if (this.a == null) {
                    j.this.onFailed(-13008);
                    return;
                }
                if (j.this.a(this.b, this.c, this.d) && p.c == null) {
                    if (!p.getInstance().b(this.a)) {
                        j.this.onFailed(-93002);
                        return;
                    }
                    if (TextUtils.isEmpty(s.L)) {
                        try {
                            s.L = InetAddress.getByName(s.K).getHostAddress();
                            s.p = 0;
                        } catch (Exception e) {
                            s.p = -13009;
                            b0.a(e);
                            s.L = null;
                            j.this.onFailed(s.p);
                            return;
                        }
                    }
                    j.this.onStart();
                    int iA = p.getInstance().a(r.NFC_ISO_DEP, this.a);
                    if (iA != 0) {
                        j.this.onFailed(iA);
                        return;
                    }
                    s.m = a0.f();
                    j.f = r0.b(String.valueOf(this.b + this.c + this.d).getBytes());
                    if (s.B) {
                        j.this.a(new a());
                    } else {
                        j.this.b(this.b, this.c, this.d);
                    }
                }
            } catch (Exception unused) {
                j.this.onFailed(-93001);
            }
        }
    }

    /* compiled from: ReadTravelManager.java */
    public class d implements OnHttpTravelListener {
        public final /* synthetic */ long a;

        public d(long j) {
            this.a = j;
        }

        @Override // com.eidlink.idocr.sdk.listener.OnHttpTravelListener
        public void onReadTravelSuccess(TravelIdentityBean travelIdentityBean) {
            b0.a("旅行证件读取 网络传输总耗时: " + (System.currentTimeMillis() - this.a) + "ms", b0.c);
            q.c().b(999, "1");
            b0.a("---------------读卡成功------------------", b0.d);
            b0.a(" businessData_reqid:" + s.m, b0.c);
            if (travelIdentityBean != null) {
                j.this.onTravelSuccess(new EidlinkResult(s.m, travelIdentityBean));
            } else {
                j.this.onTravelSuccess(new EidlinkResult(s.m));
            }
        }

        @Override // com.eidlink.idocr.sdk.listener.OnHttpTravelListener
        public void onTravelFailed(String str) {
            b0.a("---------------读卡失败------------------ret=" + str, b0.d);
            try {
                if (str.startsWith("F")) {
                    str = str.replace("F", "-");
                } else if (str.startsWith("f")) {
                    str = str.replace("f", "-");
                }
                j.this.a(Integer.parseInt(str));
            } catch (Exception e) {
                e.printStackTrace();
                j.this.a(-93001);
            }
        }
    }

    public static j getInstance() {
        if (d == null) {
            synchronized (j.class) {
                if (d == null) {
                    d = new j();
                }
            }
        }
        return d;
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x008c, code lost:
    
        if (com.eidlink.idocr.e.s.B == false) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x009b, code lost:
    
        if (com.eidlink.idocr.e.s.B != false) goto L26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x009d, code lost:
    
        a(r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x00a1, code lost:
    
        onFailed(r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x00a4, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:?, code lost:
    
        return;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(String str, String str2, String str3) {
        int iA = -93001;
        try {
            b0.a(y ? "travel_nfc模式" : "travel_回调模式", b0.d);
            CardService cardService = y ? CardService.getInstance(p.c) : new t(s.J);
            b0.a("idnum" + str, b0.d);
            b0.a("dirth" + str2, b0.d);
            b0.a("date" + str3, b0.d);
            PassportService passportService = new PassportService(cardService, 256, 239, true, false);
            g = passportService;
            passportService.open();
            g.sendSelectApplet(false);
            g.doBAC(new BACKey(str, str2, str3));
            a();
        } catch (CardServiceException e2) {
            try {
                iA = a(e2);
            } catch (Exception unused) {
            }
            if (iA == 0) {
            }
        } catch (Exception unused2) {
        }
    }

    public void a(Tag tag, String str, String str2, String str3, boolean z) {
        s.T = null;
        s.E = true;
        s.H = false;
        s.w = System.currentTimeMillis();
        y = true;
        e = z;
        a(tag, str, str2, str3);
    }

    public void a(EidLinkReadCardCallBack eidLinkReadCardCallBack, String str, String str2, String str3, boolean z) {
        b0.a("readTravel 调用到了 callback" + eidLinkReadCardCallBack, b0.d);
        new Thread(new a(eidLinkReadCardCallBack, str, str2, str3, z)).start();
    }

    /* compiled from: ReadTravelManager.java */
    public class c implements com.eidlink.idocr.e.b {
        public final /* synthetic */ OnTravelFirstListener a;

        public c(j jVar, OnTravelFirstListener onTravelFirstListener) {
            this.a = onTravelFirstListener;
        }

        @Override // com.eidlink.idocr.e.b
        public void a(String str, String str2) {
            b0.a("firstData_onSuccess" + str2, b0.c);
            try {
                JSONObject jSONObject = new JSONObject(str2);
                TravelFirstRequest travelFirstRequest = new TravelFirstRequest();
                travelFirstRequest.setResult(jSONObject.optString(com.alipay.sdk.m.y.o.c));
                travelFirstRequest.setResult_detail(jSONObject.optString("result_detail"));
                travelFirstRequest.setToken(jSONObject.optString("token"));
                if (travelFirstRequest.getResult().equals("00")) {
                    this.a.onReadTravelSuccess(travelFirstRequest);
                } else {
                    this.a.onTravelFailed(travelFirstRequest.getResult_detail());
                }
            } catch (Exception e) {
                e.printStackTrace();
                this.a.onTravelFailed("-93001");
            }
        }

        @Override // com.eidlink.idocr.e.b
        public void a(String str) {
            this.a.onTravelFailed(str);
        }
    }

    public final byte[] b() {
        byte[] bArr = new byte[8];
        new Random().nextBytes(bArr);
        return bArr;
    }

    public final void b(int i2) {
        int iA;
        try {
            b0.a("ExceptionTCP发送错误码", b0.c);
            onFailed(i2);
            if (q.c().b() == 0) {
                try {
                    iA = n.a().a(s.Q, s.m, s.l + v.a(32 - s.l.length()), System.currentTimeMillis(), 0, f);
                } catch (Exception unused) {
                    iA = 0;
                }
                if (iA == 0) {
                    b0.a(com.alipay.sdk.m.y.o.c + q.c().a(i2, "1"), b0.c);
                }
            }
        } catch (Exception unused2) {
        }
    }

    public final void a(Tag tag, String str, String str2, String str3) {
        new Thread(new b(tag, str, str2, str3)).start();
    }

    /* compiled from: ReadTravelManager.java */
    public class e implements com.eidlink.idocr.e.b {
        public final /* synthetic */ OnHttpTravelListener a;

        public e(j jVar, OnHttpTravelListener onHttpTravelListener) {
            this.a = onHttpTravelListener;
        }

        @Override // com.eidlink.idocr.e.b
        public void a(String str, String str2) throws JSONException {
            BusinessDataRequest businessDataRequest;
            b0.a(" businessData_onSuccess:" + str2, b0.c);
            TravelIdentityBean travelIdentityBean = null;
            try {
                JSONObject jSONObject = new JSONObject(str2);
                businessDataRequest = new BusinessDataRequest();
                try {
                    businessDataRequest.setResult(jSONObject.optString(com.alipay.sdk.m.y.o.c));
                    businessDataRequest.setResult_detail(jSONObject.optString("result_detail"));
                    businessDataRequest.setReqid(jSONObject.optString("reqid"));
                    if (!TextUtils.isEmpty(jSONObject.optString("picture1"))) {
                        businessDataRequest.setPicture1(jSONObject.optString("picture1"));
                    }
                    if (!TextUtils.isEmpty(jSONObject.optString("picture2"))) {
                        businessDataRequest.setPicture2(jSONObject.optString("picture2"));
                    }
                    if (!TextUtils.isEmpty(jSONObject.optString("resultInfo"))) {
                        businessDataRequest.setResultInfo(jSONObject.optString("resultInfo"));
                    }
                } catch (JSONException unused) {
                }
            } catch (JSONException unused2) {
                businessDataRequest = null;
            }
            b0.a(" businessData_data:" + businessDataRequest, b0.c);
            if (!businessDataRequest.getResult().equals("00")) {
                this.a.onTravelFailed(businessDataRequest.getResult_detail());
                return;
            }
            try {
                String strC = v.c(v.a(EIDReadCardJNI.getInstance().SM4DecryptJNI(businessDataRequest.getReqid(), 0)));
                if (s.h && !TextUtils.isEmpty(strC) && strC.length() > 30) {
                    if (s.Q.length() == 7) {
                        s.i = strC.substring(25, 27);
                    } else {
                        s.i = strC.substring(38, 40);
                    }
                    b0.a("tag_address" + s.i, b0.c);
                }
                b0.a(" businessData_reqid:" + strC, b0.c);
                if (TextUtils.isEmpty(businessDataRequest.getResultInfo())) {
                    if (s.Q.length() == 7) {
                        s.m = strC.substring(7);
                    } else if (s.Q.length() == 20) {
                        s.m = strC.substring(20);
                    }
                    this.a.onReadTravelSuccess(null);
                    return;
                }
                String strC2 = v.c(v.a(EIDReadCardJNI.getInstance().SM4DecryptJNI(businessDataRequest.getResultInfo(), 0)));
                b0.a(" businessData_resultData:" + strC2, b0.c);
                try {
                    JSONObject jSONObject2 = new JSONObject(strC2);
                    TravelIdentityBean travelIdentityBean2 = new TravelIdentityBean();
                    try {
                        travelIdentityBean2.setClassify(jSONObject2.optString("classify"));
                        travelIdentityBean2.setIdType(jSONObject2.optString("idType"));
                        travelIdentityBean2.setIdnum(jSONObject2.optString("idnum"));
                        travelIdentityBean2.setEnName(jSONObject2.optString("enName"));
                        travelIdentityBean2.setName(jSONObject2.optString("name"));
                        travelIdentityBean2.setSex(jSONObject2.optString("sex"));
                        travelIdentityBean2.setCountryCode(jSONObject2.optString("countryCode"));
                        travelIdentityBean2.setNationality(jSONObject2.optString("Nationality"));
                        travelIdentityBean2.setBirthDate(jSONObject2.optString("birthDate"));
                        travelIdentityBean2.setBeginTime(jSONObject2.optString("beginTime"));
                        travelIdentityBean2.setEndTime(jSONObject2.optString("endTime"));
                        travelIdentityBean2.setSigningOrganization(jSONObject2.optString("signingOrganization"));
                        travelIdentityBean2.setPersonalNumber(jSONObject2.optString("PersonalNumber"));
                        travelIdentityBean2.setAddress(jSONObject2.optString("address"));
                        travelIdentityBean2.setSigningTimes(jSONObject2.optString("signingTimes"));
                        travelIdentityBean2.setOtherIdNum(jSONObject2.optString("otherIdNum"));
                        travelIdentityBean2.setOtherName(jSONObject2.optString("otherName"));
                        travelIdentityBean2.setMachineReadCode(jSONObject2.optString("MachineReadCode"));
                        travelIdentityBean2.setSigningTimes(jSONObject2.optString("signingTimes"));
                        TravelIdentityBean.CheckMRTDBean checkMRTDBean = new TravelIdentityBean.CheckMRTDBean();
                        JSONObject jSONObject3 = jSONObject2.getJSONObject("checkMRTD");
                        checkMRTDBean.setResult_issuer(jSONObject3.optString("result_issuer"));
                        checkMRTDBean.setResult_paper(jSONObject3.optString("result_paper"));
                        checkMRTDBean.setResult_data(jSONObject3.optString("result_data"));
                        checkMRTDBean.setResult_chip(jSONObject3.optString("result_chip"));
                        travelIdentityBean2.setCheckMRTD(checkMRTDBean);
                    } catch (JSONException unused3) {
                    }
                    travelIdentityBean = travelIdentityBean2;
                } catch (JSONException unused4) {
                }
                String picture1 = businessDataRequest.getPicture1();
                if (!TextUtils.isEmpty(picture1)) {
                    businessDataRequest.setPicture1(Base64.encodeToString(EIDReadCardJNI.getInstance().SM4DecryptJNI(picture1, 0), 2) + businessDataRequest.getPicture2());
                }
                travelIdentityBean.setPicture(businessDataRequest.getPicture1());
                if (s.Q.length() == 7) {
                    s.m = strC.substring(7);
                } else if (s.Q.length() == 20) {
                    s.m = strC.substring(20);
                }
                this.a.onReadTravelSuccess(travelIdentityBean);
            } catch (Exception unused5) {
            }
        }

        @Override // com.eidlink.idocr.e.b
        public void a(String str) {
            this.a.onTravelFailed(str);
        }
    }

    public final boolean a(String str, String str2, String str3) {
        if (!TextUtils.isEmpty(str.trim()) && !TextUtils.isEmpty(str2.trim()) && !TextUtils.isEmpty(str3.trim())) {
            if (str2.length() == 6 && str3.length() == 6 && str.length() <= 20 && d0.a(str2) && d0.a(str3) && d0.b(str)) {
                return true;
            }
            onFailed(-13009);
            return false;
        }
        onFailed(-13008);
        return false;
    }

    public final void a(OnTravelFirstListener onTravelFirstListener) {
        this.b = s.l + v.a(32 - s.l.length());
        String str = s.Q + s.m + this.b;
        b0.a("travelId:" + str, b0.c);
        n.a().a(str, f, new c(this, onTravelFirstListener));
    }

    public final int a(CardServiceException cardServiceException) {
        byte[] nfcApdu = cardServiceException.getNfcApdu();
        if (nfcApdu == null || nfcApdu.length == 0) {
            return -93001;
        }
        String strA = tj.a(nfcApdu);
        if (cardServiceException.getType() == 0) {
            if (strA.startsWith("02")) {
                return -93006;
            }
            return strA.startsWith("6986") ? -93005 : -1;
        }
        if (cardServiceException.getType() == 1) {
            return -93005;
        }
        return cardServiceException.getType() == 2 ? -53001 : -1;
    }

    /* JADX WARN: Code restructure failed: missing block: B:49:0x01af, code lost:
    
        if (com.eidlink.idocr.e.s.B == false) goto L59;
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x01be, code lost:
    
        if (com.eidlink.idocr.e.s.B != false) goto L58;
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x01c0, code lost:
    
        a(r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x01c4, code lost:
    
        onFailed(r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x01c7, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:84:?, code lost:
    
        return;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a() {
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        int iA = -93001;
        try {
            CardFileInputStream inputStream = g.getInputStream((short) 285);
            SODFile sODFile = new SODFile(inputStream);
            b0.a("  SODFile sodFile  " + sODFile.toString(), b0.c);
            Map<Integer, byte[]> dataGroupHashes = sODFile.getDataGroupHashes();
            Set<Integer> setKeySet = dataGroupHashes.keySet();
            if (setKeySet != null) {
                ArrayList<Integer> arrayList = new ArrayList();
                arrayList.addAll(setKeySet);
                Collections.sort(arrayList);
                b0.a("SODFile sodFile  " + arrayList.toString(), b0.c);
                if (arrayList.contains(11)) {
                    int i2 = 0;
                    while (true) {
                        if (i2 >= arrayList.size()) {
                            break;
                        }
                        if (((Integer) arrayList.get(i2)).intValue() == 11) {
                            arrayList.remove(i2);
                            break;
                        }
                        i2++;
                    }
                    arrayList.add(0, 11);
                }
                if (arrayList.contains(15)) {
                    int i3 = 0;
                    while (true) {
                        if (i3 >= arrayList.size()) {
                            break;
                        }
                        if (((Integer) arrayList.get(i3)).intValue() == 15) {
                            arrayList.remove(i3);
                            break;
                        }
                        i3++;
                    }
                    arrayList.add(0, 15);
                }
                b0.a("SODFile sodFile  " + arrayList.toString(), b0.c);
                for (Integer num : arrayList) {
                    b0.a("  SODFile key  " + num + "  value " + v.a(dataGroupHashes.get(num)), b0.c);
                    if (!num.equals(2) || e) {
                        a(num.intValue(), jSONObject, jSONObject2);
                        if (arrayList.contains(15) && ((num.intValue() == 1 && !e) || num.intValue() == 2)) {
                            byte[] bArrB = b();
                            byte[] bArrA = a(g, bArrB, (PublicKey) null);
                            b0.a("  addStr  15 sign   " + bArrA, b0.c);
                            String strA = v.a(bArrB);
                            String strA2 = v.a(bArrA);
                            JSONObject jSONObject3 = new JSONObject();
                            jSONObject3.put("challenge", strA);
                            jSONObject3.put(APSceneRisk.KEY_SIGN, strA2);
                            jSONObject.put("check_sign", jSONObject3);
                        }
                    }
                }
            }
            b0.a(" sod json  all  " + jSONObject.toString(), b0.c);
            s.D = jSONObject2;
            a(jSONObject);
            if (inputStream != null) {
                inputStream.close();
            }
        } catch (CardServiceException e2) {
            try {
                iA = a(e2);
            } catch (Exception unused) {
            }
            if (iA == 0) {
            }
        } catch (Exception unused2) {
        }
    }

    public final void a(int i2, JSONObject jSONObject, JSONObject jSONObject2) throws JSONException, IOException {
        switch (i2) {
            case 1:
                String strA = a(g, PassportService.EF_DG1);
                h = strA;
                jSONObject.put("dg1_str", strA);
                if (!TextUtils.isEmpty(h)) {
                    jSONObject2.put("dg1_str", "1");
                } else {
                    jSONObject2.put("dg1_str", "0");
                }
                if (TextUtils.isEmpty(h)) {
                    if (s.B) {
                        a(-93001);
                        break;
                    } else {
                        onFailed(-93001);
                        break;
                    }
                }
                break;
            case 2:
                if (e) {
                    String strA2 = a(g, PassportService.EF_DG2);
                    i = strA2;
                    jSONObject.put("dg2_str", strA2);
                    if (!TextUtils.isEmpty(i)) {
                        jSONObject2.put("dg2_str", "1");
                    } else {
                        jSONObject2.put("dg2_str", "0");
                    }
                    if (TextUtils.isEmpty(i)) {
                        if (s.B) {
                            a(-93001);
                            break;
                        } else {
                            onFailed(-93001);
                            break;
                        }
                    }
                }
                break;
            case 3:
                String strA3 = a(g, PassportService.EF_DG3);
                j = strA3;
                jSONObject.put("dg3_str", strA3);
                if (!TextUtils.isEmpty(j)) {
                    jSONObject2.put("dg3_str", "1");
                    break;
                } else {
                    jSONObject2.put("dg3_str", "0");
                    break;
                }
            case 4:
                String strA4 = a(g, PassportService.EF_DG4);
                k = strA4;
                jSONObject.put("dg4_str", strA4);
                if (!TextUtils.isEmpty(k)) {
                    jSONObject2.put("dg4_str", "1");
                    break;
                } else {
                    jSONObject2.put("dg4_str", "0");
                    break;
                }
            case 5:
                String strA5 = a(g, PassportService.EF_DG5);
                l = strA5;
                jSONObject.put("dg5_str", strA5);
                if (!TextUtils.isEmpty(l)) {
                    jSONObject2.put("dg5_str", "1");
                    break;
                } else {
                    jSONObject2.put("dg5_str", "0");
                    break;
                }
            case 6:
                String strA6 = a(g, PassportService.EF_DG6);
                m = strA6;
                jSONObject.put("dg6_str", strA6);
                if (!TextUtils.isEmpty(m)) {
                    jSONObject2.put("dg6_str", "1");
                    break;
                } else {
                    jSONObject2.put("dg6_str", "0");
                    break;
                }
            case 7:
                String strA7 = a(g, PassportService.EF_DG7);
                n = strA7;
                jSONObject.put("dg7_str", strA7);
                if (!TextUtils.isEmpty(n)) {
                    jSONObject2.put("dg7_str", "1");
                    break;
                } else {
                    jSONObject2.put("dg7_str", "0");
                    break;
                }
            case 8:
                String strA8 = a(g, PassportService.EF_DG8);
                o = strA8;
                jSONObject.put("dg8_str", strA8);
                if (!TextUtils.isEmpty(o)) {
                    jSONObject2.put("dg8_str", "1");
                    break;
                } else {
                    jSONObject2.put("dg8_str", "0");
                    break;
                }
            case 9:
                String strA9 = a(g, PassportService.EF_DG9);
                p = strA9;
                jSONObject.put("dg9_str", strA9);
                if (!TextUtils.isEmpty(p)) {
                    jSONObject2.put("dg9_str", "1");
                    break;
                } else {
                    jSONObject2.put("dg9_str", "0");
                    break;
                }
            case 10:
                String strA10 = a(g, PassportService.EF_DG10);
                q = strA10;
                jSONObject.put("dg10_str", strA10);
                if (!TextUtils.isEmpty(q)) {
                    jSONObject2.put("dg10_str", "1");
                    break;
                } else {
                    jSONObject2.put("dg10_str", "0");
                    break;
                }
            case 11:
                String strA11 = a(g, PassportService.EF_DG11);
                r = strA11;
                jSONObject.put("dg11_str", strA11);
                if (!TextUtils.isEmpty(r)) {
                    jSONObject2.put("dg11_str", "1");
                    break;
                } else {
                    jSONObject2.put("dg11_str", "0");
                    break;
                }
            case 12:
                String strA12 = a(g, PassportService.EF_DG12);
                s = strA12;
                jSONObject.put("dg12_str", strA12);
                if (!TextUtils.isEmpty(s)) {
                    jSONObject2.put("dg12_str", "1");
                    break;
                } else {
                    jSONObject2.put("dg12_str", "0");
                    break;
                }
            case 13:
                String strA13 = a(g, PassportService.EF_DG13);
                t = strA13;
                jSONObject.put("dg13_str", strA13);
                if (!TextUtils.isEmpty(t)) {
                    jSONObject2.put("dg13_str", "1");
                    break;
                } else {
                    jSONObject2.put("dg13_str", "0");
                    break;
                }
            case 14:
                String strA14 = a(g, PassportService.EF_DG14);
                u = strA14;
                jSONObject.put("dg14_str", strA14);
                if (!TextUtils.isEmpty(u)) {
                    jSONObject2.put("dg14_str", "1");
                    break;
                } else {
                    jSONObject2.put("dg14_str", "0");
                    break;
                }
            case 15:
                String strA15 = a(g, PassportService.EF_DG15);
                v = strA15;
                jSONObject.put("dg15_str", strA15);
                if (!TextUtils.isEmpty(v)) {
                    jSONObject2.put("dg15_str", "1");
                    break;
                } else {
                    jSONObject2.put("dg15_str", "0");
                    break;
                }
            case 16:
                String strA16 = a(g, PassportService.EF_DG16);
                w = strA16;
                jSONObject.put("dg16_str", strA16);
                if (!TextUtils.isEmpty(w)) {
                    jSONObject2.put("dg16_str", "1");
                    break;
                } else {
                    jSONObject2.put("dg16_str", "0");
                    break;
                }
        }
    }

    public final void a(JSONObject jSONObject) throws JSONException, IOException {
        String strA = a(g, (short) 285);
        x = strA;
        jSONObject.put("sod_str", strA);
        jSONObject.put(CmcdConfiguration.KEY_CONTENT_ID, s.Q);
        jSONObject.put("biz_time", System.currentTimeMillis());
        jSONObject.put("reqID", s.Q + s.m + (s.l + v.a(32 - s.l.length())));
        b0.a(" ~~~~~~~~~~~~ 读卡成功 json  ~~~~~~~ " + jSONObject.toString(), b0.c);
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (!s.B) {
            int iA = a(jSONObject.toString(), jSONObject);
            b0.a("旅行证件读取 网络传输总耗时: " + (System.currentTimeMillis() - jCurrentTimeMillis) + "ms", b0.c);
            b0.a("~~~~~~~~~~~~~~TCP发送成功~~~~~~~~~~ " + iA + "   treqID  " + s.u, b0.c);
            b0.a("result:" + q.c().a(iA, "1"), b0.c);
            if (iA > 0) {
                b0.a("---------------读卡成功------------------", b0.d);
                onSuccess(new EidlinkResult(s.u));
                return;
            } else {
                b0.a("---------------读卡失败------------------ret=" + iA, b0.d);
                b(iA);
                return;
            }
        }
        a(jSONObject, new d(jCurrentTimeMillis));
    }

    public final int a(String str, JSONObject jSONObject) throws JSONException, UnsupportedEncodingException {
        String strSubstring;
        b0.a(" tcpConn 16进制原串  length  " + str.length(), b0.c);
        String strD = v.d(str);
        int length = strD.length() / 2000;
        b0.a(" tcpConn 16进制原串    " + strD, b0.c);
        b0.a(" tcpConn length    " + strD.length() + "   num  " + length, b0.c);
        try {
            int iB = q.c().b();
            if (iB != 0) {
                return iB;
            }
            int iA = n.a().a(s.Q, s.m, s.l + v.a(32 - s.l.length()), System.currentTimeMillis(), length, f);
            if (iA != 0) {
                return iA;
            }
            jSONObject.put("reqID", s.Q + s.m + (s.l + v.a(32 - s.l.length())));
            String strD2 = v.d(jSONObject.toString());
            for (int i2 = 0; i2 < length + 1; i2++) {
                if (i2 == length) {
                    strSubstring = strD2.substring(i2 * 2000);
                } else {
                    strSubstring = strD2.substring(i2 * 2000, (i2 + 1) * 2000);
                }
                b0.a("  tcpConn   encryptStr 原文 :" + strSubstring, b0.c);
                String strEncryptJNI = EIDReadCardJNI.getInstance().encryptJNI(strSubstring, 1, s.R);
                if (strEncryptJNI.length() < 10) {
                    return Integer.parseInt(strEncryptJNI);
                }
                b0.a(" tcpConn encryptStr " + i2 + " 输入 " + strEncryptJNI, b0.c);
                String strC = q.c().c(v.a(strEncryptJNI));
                b0.a(" tcpConn encryptStr 输出  " + strC, b0.c);
                if (!"000000".equals(strC)) {
                    if (strC.equals("22003") || strC.equals("20002")) {
                        strC = "-" + strC;
                    }
                    b0.a(" 错误码  resultStr  datas1 " + strC, b0.c);
                    return Integer.parseInt(strC.replaceAll("F", "-"));
                }
            }
            b0.a(" 循环完成    reCode   " + iA, b0.c);
            s.u = s.m;
            return 999;
        } catch (Exception e2) {
            b0.a(e2);
            return -1;
        }
    }

    public final void a(JSONObject jSONObject, OnHttpTravelListener onHttpTravelListener) throws JSONException {
        this.c = v.d(jSONObject.toString());
        TravelFirstRequest travelFirstRequest = this.a;
        if (travelFirstRequest == null) {
            onHttpTravelListener.onTravelFailed("-93001");
            return;
        }
        if (travelFirstRequest.getResult().equals("00")) {
            String result_detail = this.a.getResult_detail();
            String token = this.a.getToken();
            e0.a(s.k, e0.c, this.a.getToken());
            if (TextUtils.isEmpty(result_detail) || !result_detail.startsWith("000000")) {
                return;
            }
            n.a().a(result_detail);
            try {
                b0.a(" businessData_reqid:" + s.Q + s.m + this.b, b0.c);
                jSONObject.put("reqID", s.Q + s.m + this.b);
                this.c = v.d(jSONObject.toString());
            } catch (Exception unused) {
            }
            String strEncryptJNI = EIDReadCardJNI.getInstance().encryptJNI(this.c, 1, s.R);
            b0.a("encryptStr  " + strEncryptJNI, b0.c);
            b0.a("encryptStr  length  " + strEncryptJNI.length(), b0.c);
            BusinessDataBean businessDataBean = new BusinessDataBean();
            businessDataBean.setBusiness_data(strEncryptJNI);
            businessDataBean.setBiz_time(f0.a(System.currentTimeMillis()));
            businessDataBean.setFlag("01");
            businessDataBean.setToken(token);
            businessDataBean.setVersion("");
            b0.a("businessData  data  " + businessDataBean.toString(), b0.c);
            com.eidlink.idocr.e.e.a(businessDataBean, new e(this, onHttpTravelListener));
            return;
        }
        onHttpTravelListener.onTravelFailed(this.a.getResult_detail());
    }

    public byte[] a(PassportService passportService, byte[] bArr, PublicKey publicKey) throws Throwable {
        CardFileInputStream inputStream;
        InputStream inputStream2 = null;
        try {
            try {
                try {
                    inputStream = passportService.getInputStream(PassportService.EF_DG15);
                } catch (Throwable th) {
                    th = th;
                    if (inputStream2 != null) {
                        inputStream2.close();
                    }
                    throw th;
                }
            } catch (CardServiceException e2) {
                e = e2;
                inputStream = null;
            } catch (Exception e3) {
                e = e3;
            }
            try {
                byte[] response = passportService.doAA(publicKey, "", "", bArr).getResponse();
                if (inputStream != null) {
                    inputStream.close();
                }
                return response;
            } catch (CardServiceException e4) {
                e = e4;
                b0.a(e);
                if (inputStream != null) {
                    inputStream.close();
                }
                return null;
            } catch (Exception e5) {
                e = e5;
                b0.a(e);
                throw e;
            }
        } catch (Throwable th2) {
            th = th2;
            inputStream2 = 271;
        }
    }

    public final String a(PassportService passportService, short s2) throws IOException {
        try {
            CardFileInputStream inputStream = passportService.getInputStream(s2);
            String strA = v.a(inputStream);
            if (inputStream == null) {
                return "";
            }
            inputStream.close();
            return strA;
        } catch (CardServiceException e2) {
            b0.a(e2);
            return "";
        }
    }

    public final void a(int i2) {
        try {
            b0.a("ExceptionHTTP发送错误码", b0.c);
            onFailed(i2);
            q.c().b(i2, "1");
        } catch (Exception unused) {
        }
    }
}
