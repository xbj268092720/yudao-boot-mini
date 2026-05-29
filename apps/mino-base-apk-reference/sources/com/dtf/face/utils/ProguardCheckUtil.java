package com.dtf.face.utils;

import com.dtf.face.ToygerConfig;

/* loaded from: classes.dex */
public class ProguardCheckUtil {
    public static final String preFix = "com.dtf";
    public static final String preFixFace = "com.dtf.face.";
    public static final String preFixToyger = "com.dtf.toyger.";

    public static String checkFaceClass() throws ClassNotFoundException {
        StringBuilder sb = new StringBuilder();
        try {
            Class.forName(sb.append(preFixToyger).append("base.").append("algorithm.").append("IToygerDelegate").toString());
            sb.setLength(0);
            Class.forName(sb.append(preFixToyger).append("base.").append("doc.").append("ToygerDocAlgorithmConfig").toString());
            sb.setLength(0);
            Class.forName(sb.append(preFixToyger).append("base.").append("ToygerLogger").toString());
            sb.setLength(0);
            Class.forName(sb.append(preFixToyger).append("base.").append("ToygerLog").toString());
            sb.setLength(0);
            Class.forName(sb.append(preFixToyger).append("base.").append("face.").append("FaceBlobManager").toString());
            return "";
        } catch (ClassNotFoundException e) {
            return e.getMessage();
        }
    }

    public static String checkJinlianClass() throws ClassNotFoundException {
        StringBuilder sb = new StringBuilder();
        try {
            Class.forName("com.eidlink.idocr.sdk.EidLinkSE");
            Class.forName("org.jmrtd.cbeff.BiometricDataBlock");
            Class.forName("org.ejbca.cvc.PublicKeyEC");
        } catch (ClassNotFoundException e) {
            sb.append(e.getMessage());
        }
        return sb.toString();
    }

    public static String checkOcrClass() throws ClassNotFoundException {
        try {
            StringBuilder sb = new StringBuilder(preFixFace);
            Class.forName(sb.append("verify.").append("IOcrResultCallback").toString());
            sb.setLength(0);
            Class.forName(sb.append(preFixFace).append("ocr.").append("verify.").append("DTFOcrFacade").toString());
            return "";
        } catch (Exception e) {
            return e.getMessage();
        }
    }

    public static String checkWishClass() {
        try {
            StringBuilder sb = new StringBuilder();
            Class.forName(sb.append(preFix).append(".wish").append(".api").append(".WishResponse").toString());
            sb.setLength(0);
            Class.forName(sb.append(preFix).append(".wish").append(".ui").append(".WishFragment").toString());
            sb.setLength(0);
            Class.forName(sb.append(preFix).append(".voice").append(".api").append(".IVoiceCallBack").toString());
            return "";
        } catch (Throwable th) {
            return th.getMessage();
        }
    }

    public static String getDtfClassFoundError() {
        StringBuilder sb = new StringBuilder(getClassFoundError());
        try {
            if (ToygerConfig.getInstance().isAntDigital()) {
                Class.forName("com.antdigital.livenessverify.network.mpass.biz.model.ZimInitGwRequest");
            } else {
                Class.forName("com.dtf.face.network.mpass.biz.model.ZimInitGwRequest");
            }
        } catch (Throwable th) {
            sb.append(th.getMessage());
        }
        return sb.toString();
    }

    public static String getInitClassCheckError() {
        try {
            StringBuilder sb = new StringBuilder();
            Class.forName(sb.append(preFixFace).append("api.").append("IDTCrashCallback").toString());
            sb.setLength(0);
            Class.forName(sb.append(preFixFace).append("network.").append("APICallback").toString());
            sb.setLength(0);
            Class.forName(sb.append(preFixFace).append("config.").append("DeviceSetting").toString());
            return "";
        } catch (Throwable th) {
            return th.getMessage();
        }
    }

    public static String getClassFoundError() {
        try {
            Class.forName("com.dtf.face.network.model.NetworkEnv");
            return "";
        } catch (Throwable th) {
            return th.getMessage();
        }
    }
}
