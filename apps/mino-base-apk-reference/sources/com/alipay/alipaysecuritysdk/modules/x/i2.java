package com.alipay.alipaysecuritysdk.modules.x;

import androidx.media3.extractor.text.ttml.TtmlNode;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

/* compiled from: HttpUrlRequest.java */
/* loaded from: classes.dex */
public class i2 {
    public String b;
    public byte[] c;
    public boolean a = false;
    public ArrayList<c2> d = new ArrayList<>();
    public Map<String, String> e = new HashMap();

    public i2(String str) {
        this.b = str;
    }

    public void a(String str, String str2) {
        if (this.e == null) {
            this.e = new HashMap();
        }
        this.e.put(str, str2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || i2.class != obj.getClass()) {
            return false;
        }
        i2 i2Var = (i2) obj;
        byte[] bArr = this.c;
        if (bArr == null) {
            if (i2Var.c != null) {
                return false;
            }
        } else if (!bArr.equals(i2Var.c)) {
            return false;
        }
        String str = this.b;
        if (str == null) {
            if (i2Var.b != null) {
                return false;
            }
        } else if (!str.equals(i2Var.b)) {
            return false;
        }
        return true;
    }

    public int hashCode() {
        Map<String, String> map = this.e;
        int iHashCode = ((map == null || !map.containsKey(TtmlNode.ATTR_ID)) ? 1 : this.e.get(TtmlNode.ATTR_ID).hashCode() + 31) * 31;
        String str = this.b;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public String toString() {
        return String.format("Url : %s,HttpHeader: %s", this.b, this.d);
    }
}
