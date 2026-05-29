package com.alipay.alipaysecuritysdk.mpaas.rpc.model;

import java.io.Serializable;
import java.util.Map;

/* loaded from: classes.dex */
public class EdgeConfigRequest implements Serializable {
    public String apdid;
    public Map<String, String> deviceDataMap;
    public String os;
}
