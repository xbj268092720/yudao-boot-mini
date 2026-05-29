package com.dtf.face.ocr;

/* loaded from: classes.dex */
public class OCRConst {
    public static final String BACK_NOT_COMPLETED = "back_not_completed";
    public static final String FRONT_NOT_COMPLETED = "front_not_completed";
    public static final String OCR_CERT_NAME_EMPTY = "ocr_cert_name_empty";
    public static final String OCR_CERT_NAME_INVALID = "ocr_cert_name_invalid";
    public static final String OCR_CERT_NO_EMPTY = "ocr_cert_no_invalid_empty";
    public static final String OCR_CERT_NO_INVALID = "ocr_cert_no_invalid";
    public static final String OCR_INFO_VALID = "ocr_info_valid";
    public static final String RECOGNIZED_SUCCESS = "1000";
    public static final String SOURCE_CAMERA = "camera";
    public static final String SOURCE_PHOTO = "photo";

    public enum OCRStage {
        DTFOCRVerifyFront("DTFOCRVerifyFront"),
        DTFOCRVerifyBack("DTFOCRVerifyBack"),
        DTFOCRVerifyTransition("DTFOCRVerifyTransition");

        private final String name;

        OCRStage(String str) {
            this.name = str;
        }

        @Override // java.lang.Enum
        public String toString() {
            return this.name;
        }
    }
}
