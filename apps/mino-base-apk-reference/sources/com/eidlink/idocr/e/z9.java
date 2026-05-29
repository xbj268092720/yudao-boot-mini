package com.eidlink.idocr.e;

import androidx.media3.extractor.text.ttml.TtmlNode;
import java.security.BasicPermission;
import java.security.Permission;
import java.util.StringTokenizer;

/* compiled from: ProviderConfigurationPermission.java */
/* loaded from: classes.dex */
public class z9 extends BasicPermission {
    public final String V;
    public final int W;

    public z9(String str, String str2) {
        super(str, str2);
        this.V = str2;
        this.W = a(str2);
    }

    public final int a(String str) {
        StringTokenizer stringTokenizer = new StringTokenizer(nk.b(str), " ,");
        int i = 0;
        while (stringTokenizer.hasMoreTokens()) {
            String strNextToken = stringTokenizer.nextToken();
            if (strNextToken.equals("threadlocalecimplicitlyca")) {
                i |= 1;
            } else if (strNextToken.equals("ecimplicitlyca")) {
                i |= 2;
            } else if (strNextToken.equals("threadlocaldhdefaultparams")) {
                i |= 4;
            } else if (strNextToken.equals("dhdefaultparams")) {
                i |= 8;
            } else if (strNextToken.equals("acceptableeccurves")) {
                i |= 16;
            } else if (strNextToken.equals("additionalecparameters")) {
                i |= 32;
            } else if (strNextToken.equals(TtmlNode.COMBINE_ALL)) {
                i |= 63;
            }
        }
        if (i != 0) {
            return i;
        }
        throw new IllegalArgumentException("unknown permissions passed to mask");
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof z9)) {
            return false;
        }
        z9 z9Var = (z9) obj;
        return this.W == z9Var.W && getName().equals(z9Var.getName());
    }

    @Override // java.security.BasicPermission, java.security.Permission
    public String getActions() {
        return this.V;
    }

    public int hashCode() {
        return getName().hashCode() + this.W;
    }

    @Override // java.security.BasicPermission, java.security.Permission
    public boolean implies(Permission permission) {
        if (!(permission instanceof z9) || !getName().equals(permission.getName())) {
            return false;
        }
        int i = this.W;
        int i2 = ((z9) permission).W;
        return (i & i2) == i2;
    }
}
