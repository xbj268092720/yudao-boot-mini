package io.rong.common.utils;

import android.util.Base64;
import com.alibaba.sdk.android.oss.signer.SignParameters;
import io.rong.common.rlog.RLog;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.UUID;

/* loaded from: classes2.dex */
public class SessionUtils {
    private static String sessionId;

    public static synchronized String getSessionId() {
        String strReplace;
        String str = sessionId;
        if (str != null) {
            return str;
        }
        UUID uuidRandomUUID = UUID.randomUUID();
        String string = uuidRandomUUID.toString();
        try {
            MessageDigest messageDigest = MessageDigest.getInstance("MD5");
            messageDigest.update(uuidRandomUUID.toString().getBytes());
            String str2 = new String(Base64.encode(messageDigest.digest(), 0));
            try {
                strReplace = str2.replace("=", "").replace("+", "-").replace("/", "_").replace(SignParameters.NEW_LINE, "");
            } catch (NoSuchAlgorithmException unused) {
                string = str2;
                RLog.e("SessionUtils", "NoSuchAlgorithmException");
                strReplace = string;
                sessionId = strReplace;
                return strReplace;
            }
        } catch (NoSuchAlgorithmException unused2) {
        }
        sessionId = strReplace;
        return strReplace;
    }
}
