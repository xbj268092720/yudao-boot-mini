package com.alipay.alipaysecuritysdk.mpaas.rpc.service;

import com.alipay.alipaysecuritysdk.modules.x.x1;
import com.alipay.alipaysecuritysdk.mpaas.rpc.model.ReportRequest;
import com.alipay.alipaysecuritysdk.mpaas.rpc.model.ReportResult;

/* loaded from: classes.dex */
public interface DeviceDataReportService extends DataReportService {
    @Override // com.alipay.alipaysecuritysdk.mpaas.rpc.service.DataReportService
    @x1("alipay.security.deviceFingerPrint.staticData.report.v2")
    ReportResult reportStaticData(ReportRequest reportRequest);
}
