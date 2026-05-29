package com.ypx.imagepicker.utils;

import android.content.Context;
import com.ypx.imagepicker.R;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;

/* loaded from: classes2.dex */
public class PDateUtil {
    public static String getStrTime(Context context, long j) {
        if (j == 0) {
            return "";
        }
        if (String.valueOf(j).length() <= 10) {
            j *= 1000;
        }
        Date date = new Date(j);
        if (isToday(date)) {
            return context.getString(R.string.picker_str_today);
        }
        if (isThisWeek(date)) {
            return context.getString(R.string.picker_str_this_week);
        }
        if (isThisMonth(date)) {
            return context.getString(R.string.picker_str_this_months);
        }
        return new SimpleDateFormat(context.getString(R.string.picker_str_time_format)).format(date);
    }

    private static boolean isThisWeek(Date date) {
        Calendar calendar = Calendar.getInstance();
        int i = calendar.get(3);
        calendar.setTime(date);
        return calendar.get(3) == i;
    }

    private static boolean isToday(Date date) {
        return isThisTime(date, "yyyy-MM-dd");
    }

    private static boolean isThisMonth(Date date) {
        return isThisTime(date, "yyyy-MM");
    }

    private static boolean isThisTime(Date date, String str) {
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat(str);
        return simpleDateFormat.format(date).equals(simpleDateFormat.format(new Date()));
    }

    public static String getVideoDuration(long j) {
        if (j < 1000) {
            return "00:01";
        }
        return new SimpleDateFormat("mm:ss").format(new Date(j));
    }

    public static String formatTime(Context context, Long l) {
        Integer num = 1000;
        Integer numValueOf = Integer.valueOf(Integer.valueOf(Integer.valueOf(num.intValue() * 60).intValue() * 60).intValue() * 24);
        Long lValueOf = Long.valueOf(l.longValue() / numValueOf.intValue());
        Long lValueOf2 = Long.valueOf((l.longValue() - (lValueOf.longValue() * numValueOf.intValue())) / r2.intValue());
        Long lValueOf3 = Long.valueOf(((l.longValue() - (lValueOf.longValue() * numValueOf.intValue())) - (lValueOf2.longValue() * r2.intValue())) / r1.intValue());
        Long lValueOf4 = Long.valueOf((((l.longValue() - (lValueOf.longValue() * numValueOf.intValue())) - (lValueOf2.longValue() * r2.intValue())) - (lValueOf3.longValue() * r1.intValue())) / num.intValue());
        long jLongValue = (((l.longValue() - (lValueOf.longValue() * numValueOf.intValue())) - (lValueOf2.longValue() * r2.intValue())) - (lValueOf3.longValue() * r1.intValue())) - (lValueOf4.longValue() * num.intValue());
        StringBuilder sb = new StringBuilder();
        if (lValueOf.longValue() > 0) {
            sb.append(lValueOf).append(context.getString(R.string.picker_str_day));
        }
        if (lValueOf2.longValue() > 0) {
            sb.append(lValueOf2).append(context.getString(R.string.picker_str_hour));
        }
        if (lValueOf3.longValue() > 0) {
            sb.append(lValueOf3).append(context.getString(R.string.picker_str_minute));
        }
        if (lValueOf4.longValue() > 0) {
            sb.append(lValueOf4).append(context.getString(R.string.picker_str_second));
        }
        if (jLongValue > 0) {
            sb.append(jLongValue).append(context.getString(R.string.picker_str_milli));
        }
        return sb.toString();
    }
}
