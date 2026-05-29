package io.rong.imlib.model;

import android.text.TextUtils;
import com.nirvana.tools.logger.cache.db.DBHelpTool;

/* loaded from: classes3.dex */
public enum UserProfileKeys {
    NAME("name"),
    PORTRAIT_URI("portraitUri"),
    UNIQUE_ID("uniqueId"),
    EMAIL("email"),
    BIRTHDAY("birthday"),
    GENDER("gender"),
    LOCATION("location"),
    ROLE("role"),
    LEVEL(DBHelpTool.RecordEntry.COLUMN_NAME_LEVEL);

    private final String value;

    UserProfileKeys(String value) {
        this.value = value;
    }

    public String getValue() {
        return this.value;
    }

    public boolean equalsWithString(String value) {
        return TextUtils.equals(getValue(), value);
    }
}
