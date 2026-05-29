package com.eidlink.idocr.e;

import androidx.exifinterface.media.ExifInterface;
import com.alipay.alipaysecuritysdk.common.model.DynamicModel;
import com.dtf.toyger.base.face.ToygerFaceService;
import java.util.Hashtable;

/* compiled from: BCStyle.java */
/* loaded from: classes.dex */
public class i5 extends h5 {
    public static final h1 A;
    public static final h1 B;
    public static final h1 C;
    public static final h1 D;
    public static final h1 E;
    public static final h1 F;
    public static final h1 G;
    public static final h1 H;
    public static final h1 I;
    public static final h1 J;
    public static final Hashtable K;
    public static final Hashtable L;
    public static final g5 M;
    public static final h1 c;
    public static final h1 d;
    public static final h1 e;
    public static final h1 f;
    public static final h1 g;
    public static final h1 h;
    public static final h1 i;
    public static final h1 j;
    public static final h1 k;
    public static final h1 l;
    public static final h1 m;
    public static final h1 n;
    public static final h1 o;
    public static final h1 p;
    public static final h1 q;
    public static final h1 r;
    public static final h1 s;
    public static final h1 t;
    public static final h1 u;
    public static final h1 v;
    public static final h1 w;
    public static final h1 x;
    public static final h1 y;
    public static final h1 z;
    public final Hashtable b = h5.a(K);
    public final Hashtable a = h5.a(L);

    static {
        h1 h1VarL = new h1("2.5.4.6").l();
        c = h1VarL;
        h1 h1VarL2 = new h1("2.5.4.10").l();
        d = h1VarL2;
        h1 h1VarL3 = new h1("2.5.4.11").l();
        e = h1VarL3;
        h1 h1VarL4 = new h1("2.5.4.12").l();
        f = h1VarL4;
        h1 h1VarL5 = new h1("2.5.4.3").l();
        g = h1VarL5;
        h1 h1VarL6 = new h1("2.5.4.5").l();
        h = h1VarL6;
        h1 h1VarL7 = new h1("2.5.4.9").l();
        i = h1VarL7;
        h1 h1VarL8 = new h1("2.5.4.7").l();
        j = h1VarL8;
        h1 h1VarL9 = new h1("2.5.4.8").l();
        k = h1VarL9;
        h1 h1VarL10 = new h1("2.5.4.4").l();
        l = h1VarL10;
        h1 h1VarL11 = new h1("2.5.4.42").l();
        m = h1VarL11;
        h1 h1VarL12 = new h1("2.5.4.43").l();
        n = h1VarL12;
        h1 h1VarL13 = new h1("2.5.4.44").l();
        o = h1VarL13;
        h1 h1VarL14 = new h1("2.5.4.45").l();
        p = h1VarL14;
        h1 h1VarL15 = new h1("2.5.4.15").l();
        q = h1VarL15;
        h1 h1VarL16 = new h1("2.5.4.17").l();
        r = h1VarL16;
        h1 h1VarL17 = new h1("2.5.4.46").l();
        s = h1VarL17;
        h1 h1VarL18 = new h1("2.5.4.65").l();
        t = h1VarL18;
        h1 h1VarL19 = new h1("1.3.6.1.5.5.7.9.1").l();
        u = h1VarL19;
        h1 h1VarL20 = new h1("1.3.6.1.5.5.7.9.2").l();
        v = h1VarL20;
        h1 h1VarL21 = new h1("1.3.6.1.5.5.7.9.3").l();
        w = h1VarL21;
        h1 h1VarL22 = new h1("1.3.6.1.5.5.7.9.4").l();
        x = h1VarL22;
        h1 h1VarL23 = new h1("1.3.6.1.5.5.7.9.5").l();
        y = h1VarL23;
        h1 h1VarL24 = new h1("1.3.36.8.3.14").l();
        z = h1VarL24;
        h1 h1VarL25 = new h1("2.5.4.16").l();
        A = h1VarL25;
        new h1("2.5.4.54").l();
        h1 h1Var = s5.g;
        B = h1Var;
        h1 h1Var2 = s5.h;
        C = h1Var2;
        h1 h1Var3 = s5.i;
        D = h1Var3;
        h1 h1Var4 = u4.q;
        E = h1Var4;
        h1 h1Var5 = u4.r;
        F = h1Var5;
        h1 h1Var6 = u4.s;
        G = h1Var6;
        H = h1Var4;
        h1 h1Var7 = new h1("0.9.2342.19200300.100.1.25");
        I = h1Var7;
        h1 h1Var8 = new h1("0.9.2342.19200300.100.1.1");
        J = h1Var8;
        Hashtable hashtable = new Hashtable();
        K = hashtable;
        Hashtable hashtable2 = new Hashtable();
        L = hashtable2;
        hashtable.put(h1VarL, "C");
        hashtable.put(h1VarL2, "O");
        hashtable.put(h1VarL4, ExifInterface.GPS_DIRECTION_TRUE);
        hashtable.put(h1VarL3, "OU");
        hashtable.put(h1VarL5, "CN");
        hashtable.put(h1VarL8, "L");
        hashtable.put(h1VarL9, "ST");
        hashtable.put(h1VarL6, "SERIALNUMBER");
        hashtable.put(h1Var4, ExifInterface.LONGITUDE_EAST);
        hashtable.put(h1Var7, "DC");
        hashtable.put(h1Var8, "UID");
        hashtable.put(h1VarL7, "STREET");
        hashtable.put(h1VarL10, "SURNAME");
        hashtable.put(h1VarL11, "GIVENNAME");
        hashtable.put(h1VarL12, "INITIALS");
        hashtable.put(h1VarL13, "GENERATION");
        hashtable.put(h1Var6, "unstructuredAddress");
        hashtable.put(h1Var5, "unstructuredName");
        hashtable.put(h1VarL14, "UniqueIdentifier");
        hashtable.put(h1VarL17, "DN");
        hashtable.put(h1VarL18, "Pseudonym");
        hashtable.put(h1VarL25, "PostalAddress");
        hashtable.put(h1VarL24, "NameAtBirth");
        hashtable.put(h1VarL22, "CountryOfCitizenship");
        hashtable.put(h1VarL23, "CountryOfResidence");
        hashtable.put(h1VarL21, "Gender");
        hashtable.put(h1VarL20, "PlaceOfBirth");
        hashtable.put(h1VarL19, "DateOfBirth");
        hashtable.put(h1VarL16, "PostalCode");
        hashtable.put(h1VarL15, "BusinessCategory");
        hashtable.put(h1Var, "TelephoneNumber");
        hashtable.put(h1Var2, "Name");
        hashtable.put(h1Var3, "organizationIdentifier");
        hashtable2.put(DynamicModel.KEY_ABBR_DYNAMIC_CMD, h1VarL);
        hashtable2.put(DynamicModel.KEY_ABBR_DYNAMIC_OS, h1VarL2);
        hashtable2.put(DynamicModel.KEY_ABBR_DYNAMIC_TRACE, h1VarL4);
        hashtable2.put("ou", h1VarL3);
        hashtable2.put("cn", h1VarL5);
        hashtable2.put("l", h1VarL8);
        hashtable2.put("st", h1VarL9);
        hashtable2.put("sn", h1VarL6);
        hashtable2.put("serialnumber", h1VarL6);
        hashtable2.put("street", h1VarL7);
        hashtable2.put("emailaddress", h1Var4);
        hashtable2.put("dc", h1Var7);
        hashtable2.put(DynamicModel.KEY_ABBR_DYNAMIC_EXPIRE, h1Var4);
        hashtable2.put(ToygerFaceService.KEY_TOYGER_UID, h1Var8);
        hashtable2.put("surname", h1VarL10);
        hashtable2.put("givenname", h1VarL11);
        hashtable2.put("initials", h1VarL12);
        hashtable2.put("generation", h1VarL13);
        hashtable2.put("unstructuredaddress", h1Var6);
        hashtable2.put("unstructuredname", h1Var5);
        hashtable2.put("uniqueidentifier", h1VarL14);
        hashtable2.put("dn", h1VarL17);
        hashtable2.put("pseudonym", h1VarL18);
        hashtable2.put("postaladdress", h1VarL25);
        hashtable2.put("nameofbirth", h1VarL24);
        hashtable2.put("countryofcitizenship", h1VarL22);
        hashtable2.put("countryofresidence", h1VarL23);
        hashtable2.put("gender", h1VarL21);
        hashtable2.put("placeofbirth", h1VarL20);
        hashtable2.put("dateofbirth", h1VarL19);
        hashtable2.put("postalcode", h1VarL16);
        hashtable2.put("businesscategory", h1VarL15);
        hashtable2.put("telephonenumber", h1Var);
        hashtable2.put("name", h1Var2);
        hashtable2.put("organizationidentifier", h1Var3);
        M = new i5();
    }

    @Override // com.eidlink.idocr.e.g5
    public d5[] a(String str) {
        return j5.a(str, this);
    }

    @Override // com.eidlink.idocr.e.h5
    public y0 b(h1 h1Var, String str) {
        return (h1Var.equals(E) || h1Var.equals(I)) ? new s2(str) : h1Var.equals(u) ? new c1(str) : (h1Var.equals(c) || h1Var.equals(h) || h1Var.equals(s) || h1Var.equals(B)) ? new y2(str) : super.b(h1Var, str);
    }

    @Override // com.eidlink.idocr.e.g5
    public String a(e5 e5Var) {
        StringBuffer stringBuffer = new StringBuffer();
        boolean z2 = true;
        for (d5 d5Var : e5Var.f()) {
            if (z2) {
                z2 = false;
            } else {
                stringBuffer.append(',');
            }
            j5.a(stringBuffer, d5Var, this.b);
        }
        return stringBuffer.toString();
    }

    @Override // com.eidlink.idocr.e.g5
    public h1 b(String str) {
        return j5.a(str, this.a);
    }
}
