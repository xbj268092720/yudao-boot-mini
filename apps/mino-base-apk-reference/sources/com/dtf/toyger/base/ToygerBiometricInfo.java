package com.dtf.toyger.base;

import com.alibaba.fastjson.annotation.JSONField;
import com.dtf.toyger.base.ToygerAttr;
import com.dtf.toyger.base.algorithm.TGFrame;
import java.util.Map;

/* loaded from: classes.dex */
public abstract class ToygerBiometricInfo<Attr extends ToygerAttr> {

    @JSONField(name = "attr")
    public Attr attr;

    @JSONField(name = "encryptFrame")
    public TGFrame encryptFrame;

    @JSONField(name = "extras")
    public Map<String, String> extras;

    @JSONField(name = "frame")
    public TGFrame frame;

    @JSONField(name = "jpegFrame")
    public TGFrame jpegFrame;
}
