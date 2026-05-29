package com.alipay.alipaysecuritysdk.mpaas.rpc.service;

import com.alipay.alipaysecuritysdk.modules.x.x1;
import com.alipay.alipaysecuritysdk.mpaas.rpc.model.BehaviorPbRequestPB;
import com.alipay.alipaysecuritysdk.mpaas.rpc.model.BehaviorPbResultPB;

/* loaded from: classes.dex */
public interface BehaviorReportPbService {
    @x1("alipay.security.edge.behavior.report.pb")
    BehaviorPbResultPB upload(BehaviorPbRequestPB behaviorPbRequestPB);
}
