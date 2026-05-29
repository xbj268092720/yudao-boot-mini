package com.ypx.imagepicker.bean;

import androidx.collection.ArraySet;
import androidx.media3.common.MimeTypes;
import com.dtf.face.ToygerConst;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.EnumSet;
import java.util.Set;

/* loaded from: classes2.dex */
public enum MimeType {
    JPEG("image/jpeg", arraySetOf("jpg", "jpeg")),
    PNG(MimeTypes.IMAGE_PNG, arraySetOf("png")),
    GIF("image/gif", arraySetOf("gif")),
    BMP("image/x-ms-bmp", arraySetOf("bmp", "x-ms-bmp")),
    WEBP(MimeTypes.IMAGE_WEBP, arraySetOf("webp")),
    MPEG(MimeTypes.VIDEO_MPEG, arraySetOf("mpeg", "mpg")),
    MP4(MimeTypes.VIDEO_MP4, arraySetOf(ToygerConst.TOYGER_VERIFY_FILE_EXT_MP4)),
    QUICKTIME("video/quicktime", arraySetOf("mov", "quicktime")),
    THREEGPP(MimeTypes.VIDEO_H263, arraySetOf("3gp", "3gpp")),
    THREEGPP2("video/3gpp2", arraySetOf("3g2", "3gpp2")),
    MKV(MimeTypes.VIDEO_MATROSKA, arraySetOf("mkv", "x-matroska")),
    WEBM(MimeTypes.VIDEO_WEBM, arraySetOf("webm")),
    TS("video/mp2ts", arraySetOf("ts", "mp2ts")),
    AVI("video/avi", arraySetOf("avi"));

    private final Set<String> mExtensions;
    private final String mMimeTypeName;

    MimeType(String str, Set set) {
        this.mMimeTypeName = str;
        this.mExtensions = set;
    }

    public Set<String> getExtensions() {
        return this.mExtensions;
    }

    public String getSuffix() {
        return (String) new ArrayList(this.mExtensions).get(0);
    }

    public static Set<MimeType> ofAll() {
        return EnumSet.allOf(MimeType.class);
    }

    public static Set<MimeType> of(MimeType mimeType, MimeType... mimeTypeArr) {
        return EnumSet.of(mimeType, mimeTypeArr);
    }

    public static Set<MimeType> ofImage() {
        return EnumSet.of(JPEG, PNG, GIF, BMP, WEBP);
    }

    public static Set<MimeType> ofVideo() {
        return EnumSet.of(MPEG, MP4, QUICKTIME, THREEGPP, THREEGPP2, MKV, WEBM, TS, AVI);
    }

    public static boolean isImage(String str) {
        if (str == null) {
            return false;
        }
        return str.startsWith("image");
    }

    public static boolean isVideo(String str) {
        if (str == null) {
            return false;
        }
        return str.startsWith("video");
    }

    public static boolean isGif(String str) {
        if (str == null) {
            return false;
        }
        return str.equals(GIF.toString());
    }

    private static Set<String> arraySetOf(String... strArr) {
        return new ArraySet(Arrays.asList(strArr));
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.mMimeTypeName;
    }

    public static ArrayList<String> getMimeTypeList(Set<MimeType> set) {
        if (set == null) {
            return new ArrayList<>();
        }
        ArrayList<String> arrayList = new ArrayList<>();
        for (MimeType mimeType : set) {
            Set<String> set2 = mimeType.mExtensions;
            if (set2 != null) {
                for (String str : set2) {
                    if (isImage(String.valueOf(mimeType))) {
                        arrayList.add("image/" + str);
                    } else if (isVideo(String.valueOf(mimeType))) {
                        arrayList.add("video/" + str);
                    }
                }
            }
        }
        return arrayList;
    }
}
