package com.alipay.alipaysecuritysdk.mpaas.rpc.model;

import com.alipay.alipaysecuritysdk.modules.x.k3;
import com.alipay.alipaysecuritysdk.modules.x.n3;
import java.util.Collections;
import java.util.List;

/* loaded from: classes.dex */
public final class MapStringString extends k3 {
    public static final List<EntryStringString> DEFAULT_ENTRIES = Collections.emptyList();
    public static final int TAG_ENTRIES = 1;

    @n3(label = k3.c.REPEATED, tag = 1)
    public List<EntryStringString> entries;

    public MapStringString(MapStringString mapStringString) {
        super(mapStringString);
        if (mapStringString == null) {
            return;
        }
        this.entries = k3.copyOf(mapStringString.entries);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof MapStringString) {
            return equals((List<?>) this.entries, (List<?>) ((MapStringString) obj).entries);
        }
        return false;
    }

    public MapStringString fillTagValue(int i, Object obj) {
        if (i == 1) {
            this.entries = k3.immutableCopyOf((List) obj);
        }
        return this;
    }

    public int hashCode() {
        int iHashCode = this.hashCode;
        if (iHashCode == 0) {
            List<EntryStringString> list = this.entries;
            iHashCode = list != null ? list.hashCode() : 1;
            this.hashCode = iHashCode;
        }
        return iHashCode;
    }

    public MapStringString() {
    }
}
