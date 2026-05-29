package com.dtf.face.config;

import com.alibaba.fastjson.annotation.JSONField;
import faceverify.g0;
import java.util.List;

/* loaded from: classes.dex */
public class SolutionConfig {
    public int currentConfigBizIndex = 0;

    @JSONField(name = "navi")
    public NavigatePage navi;

    @JSONField(name = "order")
    public List<String> order;

    public void fixValidConfig() {
        List<String> list = this.order;
        boolean z = true;
        if (list != null && list.size() > 0) {
            boolean z2 = true;
            for (int i = 0; i < this.order.size(); i++) {
                z2 = g0.BLOB_ELEM_TYPE_FACE.equals(this.order.get(i)) || g0.BLOB_ELEM_TYPE_DOC.equals(this.order.get(i));
                if (!z2) {
                    break;
                }
            }
            z = z2;
        }
        if (z) {
            return;
        }
        this.order.clear();
    }
}
