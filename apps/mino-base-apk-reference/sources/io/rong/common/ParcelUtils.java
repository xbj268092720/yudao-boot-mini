package io.rong.common;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* loaded from: classes2.dex */
public class ParcelUtils {
    public static void writeToParcel(Parcel out, byte obj) {
        out.writeByte(obj);
    }

    public static void writeToParcel(Parcel out, String obj) {
        out.writeString(obj);
    }

    public static void writeToParcel(Parcel out, Long obj) {
        out.writeLong(obj != null ? obj.longValue() : 0L);
    }

    public static void writeToParcel(Parcel out, Integer obj) {
        out.writeInt(obj != null ? obj.intValue() : 0);
    }

    public static void writeToParcel(Parcel out, Float obj) {
        out.writeFloat(obj != null ? obj.floatValue() : 0.0f);
    }

    public static void writeToParcel(Parcel out, Double obj) {
        out.writeDouble(obj != null ? obj.doubleValue() : 0.0d);
    }

    public static void writeToParcel(Parcel out, Map obj) {
        out.writeMap(obj);
    }

    public static void writeToParcel(Parcel out, Date obj) {
        out.writeLong(obj != null ? obj.getTime() : 0L);
    }

    public static Float readFloatFromParcel(Parcel in) {
        return Float.valueOf(in.readFloat());
    }

    public static Double readDoubleFromParcel(Parcel in) {
        return Double.valueOf(in.readDouble());
    }

    public static Date readDateFromParcel(Parcel in) {
        long j = in.readLong();
        if (j != 0) {
            return new Date(j);
        }
        return null;
    }

    public static Integer readIntFromParcel(Parcel in) {
        return Integer.valueOf(in.readInt());
    }

    public static Long readLongFromParcel(Parcel in) {
        return Long.valueOf(in.readLong());
    }

    public static String readFromParcel(Parcel in) {
        return in.readString();
    }

    public static Map readMapFromParcel(Parcel in) {
        return in.readHashMap(HashMap.class.getClassLoader());
    }

    public static <T extends Parcelable> T readFromParcel(Parcel parcel, Class<T> cls) {
        return (T) parcel.readParcelable(cls.getClassLoader());
    }

    public static <T extends Parcelable> void writeToParcel(Parcel out, T model) {
        out.writeParcelable(model, 0);
    }

    public static <T extends List<?>> void writeToParcel(Parcel out, T model) {
        out.writeList(model);
    }

    public static <T> ArrayList<T> readListFromParcel(Parcel in, Class<T> cls) {
        return in.readArrayList(cls.getClassLoader());
    }

    public static void writeListToParcel(Parcel out, List<?> collection) {
        out.writeList(collection);
    }

    public static <T extends Parcelable> T bytesToParcelable(byte[] bArr, Class<T> cls) {
        if (bArr == null || bArr.length == 0) {
            return null;
        }
        Parcel parcelObtain = Parcel.obtain();
        parcelObtain.unmarshall(bArr, 0, bArr.length);
        parcelObtain.setDataPosition(0);
        T t = (T) readFromParcel(parcelObtain, cls);
        parcelObtain.recycle();
        return t;
    }

    public static byte[] parcelableToByte(Parcelable model) {
        if (model == null) {
            return null;
        }
        Parcel parcelObtain = Parcel.obtain();
        writeToParcel(parcelObtain, model);
        return parcelObtain.marshall();
    }

    public static <T extends Parcelable> List<T> bytesToParcelableList(byte[] data, Class<T> cls) {
        if (data == null || data.length == 0) {
            return null;
        }
        Parcel parcelObtain = Parcel.obtain();
        parcelObtain.unmarshall(data, 0, data.length);
        parcelObtain.setDataPosition(0);
        ArrayList listFromParcel = readListFromParcel(parcelObtain, cls);
        parcelObtain.recycle();
        return listFromParcel;
    }

    public static byte[] parcelableListToByte(List<? extends Parcelable> list) {
        if (list == null) {
            return null;
        }
        Parcel parcelObtain = Parcel.obtain();
        writeListToParcel(parcelObtain, list);
        return parcelObtain.marshall();
    }
}
