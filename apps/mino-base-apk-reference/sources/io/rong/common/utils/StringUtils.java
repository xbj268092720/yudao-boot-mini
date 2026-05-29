package io.rong.common.utils;

import android.text.TextUtils;
import com.google.gson.JsonParser;
import java.util.regex.Pattern;

/* loaded from: classes2.dex */
public class StringUtils {
    private static Pattern wholeNumberPattern = Pattern.compile("[0-9]*");

    public static boolean isWholeNumber(String wholeNumber) {
        if (TextUtils.isEmpty(wholeNumber)) {
            return false;
        }
        return wholeNumberPattern.matcher(wholeNumber).matches();
    }

    public static String jsonToCSV(String str) {
        if (str != null && str.contains("\"")) {
            str = str.replaceAll("\"", "\"\"");
        }
        return "\"" + str + "\"";
    }

    public static boolean isStrictValidJson(String jsonStr) {
        if (jsonStr == null || jsonStr.trim().isEmpty()) {
            return false;
        }
        try {
            return JsonParser.parseString(jsonStr) != null;
        } catch (Exception unused) {
            return false;
        }
    }
}
