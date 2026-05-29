package com.alipay.alipaysecuritysdk.modules.x;

import com.alipay.alipaysecuritysdk.common.exception.APSecException;
import java.util.Map;

/* compiled from: IDeviceColorServiceHandler.java */
/* loaded from: classes.dex */
public interface e0 {
    String getColorLabel(int i, String str, Map<String, String> map) throws APSecException;

    void updateColorLabel(String str, String str2);
}
