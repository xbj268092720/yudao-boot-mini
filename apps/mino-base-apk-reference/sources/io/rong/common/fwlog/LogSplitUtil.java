package io.rong.common.fwlog;

import android.text.TextUtils;
import java.util.Arrays;

/* loaded from: classes2.dex */
public class LogSplitUtil {
    private static final int MAX_CONTENT_SIZE = 850;
    public static final String SUFFIX_SPLIT = "-X";

    public static void write(int level, String tag, String keys, Object... values) {
        int i;
        boolean z;
        String str;
        String str2;
        int i2;
        int i3;
        String str3;
        Object[] objArr = values;
        int length = keys.length();
        int length2 = objArr.length;
        int i4 = 0;
        while (true) {
            String string = "null";
            if (i4 >= length2) {
                break;
            }
            Object obj = objArr[i4];
            if (obj != null) {
                string = obj.toString();
            }
            length += string.length();
            i4++;
        }
        int i5 = MAX_CONTENT_SIZE;
        int i6 = 1;
        if (length <= MAX_CONTENT_SIZE) {
            FwLog.write(level, 1, tag, keys, objArr);
            return;
        }
        String strSubstring = tag.substring(tag.lastIndexOf("-"));
        String strSubstring2 = tag.substring(0, tag.lastIndexOf("-"));
        String[] strArrSplit = keys.split("\\|");
        String str4 = strSubstring;
        int length3 = 0;
        int i7 = 0;
        int i8 = 0;
        int i9 = 0;
        String str5 = "";
        while (i8 < strArrSplit.length) {
            int i10 = str5.contains("|") ? i6 : i7;
            String str6 = str5 + strArrSplit[i8] + "|";
            int length4 = length3 + str6.length();
            Object obj2 = objArr[i8];
            String string2 = obj2 != null ? obj2.toString() : "null";
            if (string2.length() < i5) {
                int length5 = length4 + string2.length();
                if (length5 > i5) {
                    i = i8;
                    merge(level, strSubstring2, str4, i9, i8, str6, values);
                    i9 = i + 1;
                    str5 = strArrSplit[i] + "|";
                    length3 = strArrSplit[i].length() + string2.length() + 1;
                    str4 = SUFFIX_SPLIT;
                    i7 = i10;
                    z = false;
                } else {
                    String str7 = string2;
                    i = i8;
                    int i11 = i6;
                    if (i != strArrSplit.length - i11) {
                        i2 = length5;
                        i3 = i9;
                        str3 = str4;
                        z = false;
                    } else if (i9 == i) {
                        z = false;
                        FwLog.write((!SUFFIX_SPLIT.equals(str4) || level > i11) ? level : 2, 1, strSubstring2 + str4, strArrSplit[i], str7);
                        i2 = length5;
                        i3 = i9;
                        str3 = str4;
                    } else {
                        z = false;
                        i2 = length5;
                        i3 = i9;
                        str3 = str4;
                        merge(level, strSubstring2, str4, i9, i, str6, values);
                    }
                    str4 = str3;
                    length3 = i2;
                    i9 = i3;
                    i7 = i10;
                    str5 = str6;
                }
            } else {
                i = i8;
                int i12 = i9;
                String str8 = str4;
                z = false;
                String str9 = string2;
                if (i10 == 0) {
                    split(level, strSubstring2, str8, strArrSplit[i], str9);
                } else {
                    if (i > i12) {
                        str = str9;
                        merge(level, strSubstring2, str8, i12, i, str6, values);
                        str2 = SUFFIX_SPLIT;
                    } else {
                        str = str9;
                        str2 = str8;
                    }
                    split(level, strSubstring2, str2, strArrSplit[i], str);
                }
                i9 = i + 1;
                str4 = SUFFIX_SPLIT;
                str5 = "";
                length3 = 0;
                i7 = 0;
            }
            i8 = i + 1;
            objArr = values;
            i5 = MAX_CONTENT_SIZE;
            i6 = 1;
        }
    }

    private static void merge(int level, String tag, String suffix, int start, int end, String splitKeys, Object... values) {
        if (start >= end) {
            return;
        }
        int i = end - start;
        Object[] objArr = new Object[i];
        for (int i2 = 0; i2 < i; i2++) {
            objArr[i2] = values[start + i2];
        }
        String strSubstring = splitKeys.substring(0, splitKeys.length() - 1);
        String strSubstring2 = strSubstring.substring(0, strSubstring.lastIndexOf("|"));
        if (SUFFIX_SPLIT.equals(suffix) && level <= 1) {
            level = 2;
        }
        FwLog.write(level, 1, tag + suffix, strSubstring2, objArr);
    }

    private static void split(int level, String tag, String suffix, String key, String value) {
        while (!TextUtils.isEmpty(value)) {
            FwLog.write((!SUFFIX_SPLIT.equals(suffix) || level > 1) ? level : 2, 1, tag + suffix, key, value.length() > MAX_CONTENT_SIZE ? new String(Arrays.copyOf(value.getBytes(), MAX_CONTENT_SIZE)) : value);
            if (value.length() < MAX_CONTENT_SIZE) {
                return;
            }
            value = value.substring(MAX_CONTENT_SIZE);
            suffix = SUFFIX_SPLIT;
        }
    }
}
