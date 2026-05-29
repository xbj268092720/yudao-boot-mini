package com.alipay.alipaysecuritysdk.mpaas.rpc.model;

import com.alipay.alipaysecuritysdk.modules.x.k3;
import com.alipay.alipaysecuritysdk.modules.x.n3;

/* loaded from: classes.dex */
public final class EntryStringString extends k3 {
    public static final String DEFAULT_KEY = "";
    public static final String DEFAULT_VALUE = "";
    public static final int TAG_KEY = 1;
    public static final int TAG_VALUE = 2;

    @n3(tag = 1, type = k3.b.STRING)
    public String key;

    @n3(tag = 2, type = k3.b.STRING)
    public String value;

    public EntryStringString(EntryStringString entryStringString) {
        super(entryStringString);
        if (entryStringString == null) {
            return;
        }
        this.key = entryStringString.key;
        this.value = entryStringString.value;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof EntryStringString)) {
            return false;
        }
        EntryStringString entryStringString = (EntryStringString) obj;
        return equals(this.key, entryStringString.key) && equals(this.value, entryStringString.value);
    }

    public EntryStringString fillTagValue(int i, Object obj) {
        if (i == 1) {
            this.key = (String) obj;
        } else if (i == 2) {
            this.value = (String) obj;
        }
        return this;
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i != 0) {
            return i;
        }
        String str = this.key;
        int iHashCode = (str != null ? str.hashCode() : 0) * 37;
        String str2 = this.value;
        int iHashCode2 = iHashCode + (str2 != null ? str2.hashCode() : 0);
        this.hashCode = iHashCode2;
        return iHashCode2;
    }

    public EntryStringString() {
    }
}
