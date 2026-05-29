package com.dtf.face.utils;

import android.os.Build;
import baseverify.c;

/* loaded from: classes.dex */
public class EnvCheck {

    public enum EnvErrorType {
        ENV_SUCCESS,
        ENV_ERROR_LOW_OS,
        ENV_ERROR_UNSUPPORTED_CPU,
        ENV_ERROR_NO_PERMISSION_OF_CAMERA,
        ENV_ERROR_NO_FRONT_CAMERA
    }

    public static EnvErrorType check() {
        return !"arm64-v8a,armeabi-v7a,".contains(Build.CPU_ABI) ? EnvErrorType.ENV_ERROR_UNSUPPORTED_CPU : isLowOS() ? EnvErrorType.ENV_ERROR_LOW_OS : c.a(1) == -1 ? EnvErrorType.ENV_ERROR_NO_FRONT_CAMERA : EnvErrorType.ENV_SUCCESS;
    }

    private static boolean isLowOS() {
        String str = Build.VERSION.SDK;
        return str != null && Integer.parseInt(str) < 18;
    }
}
