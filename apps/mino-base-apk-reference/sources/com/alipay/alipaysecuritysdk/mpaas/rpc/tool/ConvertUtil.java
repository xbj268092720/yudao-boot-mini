package com.alipay.alipaysecuritysdk.mpaas.rpc.tool;

import com.alipay.alipaysecuritysdk.api.service.model.BehaviorRequest;
import com.alipay.alipaysecuritysdk.api.service.model.BehaviorResult;
import com.alipay.alipaysecuritysdk.api.service.model.DeviceConfigRequest;
import com.alipay.alipaysecuritysdk.api.service.model.DeviceConfigResult;
import com.alipay.alipaysecuritysdk.api.service.model.DeviceRpcRequest;
import com.alipay.alipaysecuritysdk.api.service.model.DeviceRpcResponse;
import com.alipay.alipaysecuritysdk.mpaas.rpc.model.BehaviorPbRequestPB;
import com.alipay.alipaysecuritysdk.mpaas.rpc.model.BehaviorPbResultPB;
import com.alipay.alipaysecuritysdk.mpaas.rpc.model.EdgeConfigRequest;
import com.alipay.alipaysecuritysdk.mpaas.rpc.model.EdgeConfigResult;
import com.alipay.alipaysecuritysdk.mpaas.rpc.model.ReportRequest;
import com.alipay.alipaysecuritysdk.mpaas.rpc.model.ReportResult;
import java2jni_do_not_delete_this.java2jni_do_not_delete_this_library_APSE_1J;

/* loaded from: classes.dex */
public class ConvertUtil {
    static {
        java2jni_do_not_delete_this_library_APSE_1J.loadLibrary();
    }

    public static native BehaviorPbRequestPB convertBehaviorRequest(BehaviorRequest behaviorRequest);

    public static native BehaviorResult convertBehaviorResult(BehaviorPbResultPB behaviorPbResultPB);

    public static native ReportRequest convertConfigRequest(DeviceConfigRequest deviceConfigRequest);

    public static native EdgeConfigRequest convertConfigRequestNewRpc(DeviceConfigRequest deviceConfigRequest);

    public static native DeviceConfigResult convertConfigResult(ReportResult reportResult);

    public static native DeviceConfigResult convertConfigResultNewRpc(EdgeConfigResult edgeConfigResult);

    public static native DeviceRpcResponse convertFrom(ReportResult reportResult);

    public static native ReportRequest convertFrom(DeviceRpcRequest deviceRpcRequest);

    public static native ReportRequest convertSecInfoRequest(DeviceConfigRequest deviceConfigRequest);
}
