package com.alipay.alipaysecuritysdk.api.service;

import java.util.Map;

/* loaded from: classes.dex */
public interface MdapService extends ThirdPartyService {
    <T> boolean uploadEvent(String str, String str2, int i, Map<String, T> map);

    boolean uploadMdap(String str, String str2, String str3, String str4, Map<String, String> map, String... strArr);
}
