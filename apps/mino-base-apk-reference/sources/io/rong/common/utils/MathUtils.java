package io.rong.common.utils;

/* loaded from: classes2.dex */
public class MathUtils {
    private static final double THRESHOLD = 1.0E-6d;

    public static boolean compare(double x, double y) {
        return Math.abs(x - y) < THRESHOLD;
    }
}
