package com.eidlink.idocr.e;

/* compiled from: X500NameTokenizer.java */
/* loaded from: classes.dex */
public class k5 {
    public String a;
    public int b;
    public char c;
    public StringBuffer d;

    public k5(String str) {
        this(str, ',');
    }

    public boolean a() {
        return this.b != this.a.length();
    }

    public String b() {
        if (this.b == this.a.length()) {
            return null;
        }
        int i = this.b + 1;
        this.d.setLength(0);
        boolean z = false;
        boolean z2 = false;
        while (i != this.a.length()) {
            char cCharAt = this.a.charAt(i);
            if (cCharAt == '\"') {
                if (!z) {
                    z2 = !z2;
                }
                this.d.append(cCharAt);
            } else if (z || z2) {
                this.d.append(cCharAt);
            } else {
                if (cCharAt == '\\') {
                    this.d.append(cCharAt);
                    z = true;
                } else {
                    if (cCharAt == this.c) {
                        break;
                    }
                    this.d.append(cCharAt);
                }
                i++;
            }
            z = false;
            i++;
        }
        this.b = i;
        return this.d.toString();
    }

    public k5(String str, char c) {
        this.d = new StringBuffer();
        this.a = str;
        this.b = -1;
        this.c = c;
    }
}
