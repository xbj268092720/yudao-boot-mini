package com.dtf.face.network;

import android.content.Context;
import java.util.Map;

/* loaded from: classes.dex */
public class BizRequestProxy implements IDTNetWokProxy {
    private static BizRequestProxy S_PROXY;
    private IDTNetWokProxy aliyunRequest;
    private IDTNetWokProxy bizRequest;
    private IDTNetWokProxy dtRequest;
    private boolean isAntDigital = true;

    private BizRequestProxy() {
    }

    public static BizRequestProxy getInstance() {
        if (S_PROXY == null) {
            synchronized (BizRequestProxy.class) {
                if (S_PROXY == null) {
                    S_PROXY = new BizRequestProxy();
                }
            }
        }
        return S_PROXY;
    }

    @Override // com.dtf.face.network.IDTNetWokProxy
    public boolean checkSMSCode(Map<String, Object> map, APICallback<Map<String, Object>> aPICallback) {
        IDTNetWokProxy iDTNetWokProxy = this.bizRequest;
        if (iDTNetWokProxy != null && iDTNetWokProxy.checkSMSCode(map, aPICallback)) {
            return true;
        }
        IDTNetWokProxy request = getRequest();
        return request != null && request.checkSMSCode(map, aPICallback);
    }

    public IDTNetWokProxy getRequest() {
        return this.isAntDigital ? this.dtRequest : this.aliyunRequest;
    }

    @Override // com.dtf.face.network.IDTNetWokProxy
    public void initNetwork(Context context, Map<String, Object> map) {
        IDTNetWokProxy iDTNetWokProxy = this.bizRequest;
        if (iDTNetWokProxy != null) {
            iDTNetWokProxy.initNetwork(context, map);
        }
        if (this.isAntDigital) {
            IDTNetWokProxy iDTNetWokProxy2 = this.dtRequest;
            if (iDTNetWokProxy2 != null) {
                iDTNetWokProxy2.initNetwork(context, map);
                return;
            }
            return;
        }
        IDTNetWokProxy iDTNetWokProxy3 = this.aliyunRequest;
        if (iDTNetWokProxy3 != null) {
            iDTNetWokProxy3.initNetwork(context, map);
        }
    }

    public boolean isAliyunReady() {
        return this.aliyunRequest != null;
    }

    public boolean isDTReady() {
        return this.dtRequest != null;
    }

    @Override // com.dtf.face.network.IDTNetWokProxy
    public boolean requestSMSVerifyCode(Map<String, Object> map, APICallback<Map<String, Object>> aPICallback) {
        IDTNetWokProxy iDTNetWokProxy = this.bizRequest;
        if (iDTNetWokProxy != null && iDTNetWokProxy.requestSMSVerifyCode(map, aPICallback)) {
            return true;
        }
        IDTNetWokProxy request = getRequest();
        return request != null && request.requestSMSVerifyCode(map, aPICallback);
    }

    public BizRequestProxy setAliyunRequest(IDTNetWokProxy iDTNetWokProxy) {
        this.isAntDigital = false;
        if (isAliyunReady()) {
            return this;
        }
        this.aliyunRequest = iDTNetWokProxy;
        return this;
    }

    public BizRequestProxy setBizRequest(IDTNetWokProxy iDTNetWokProxy) {
        this.bizRequest = iDTNetWokProxy;
        return this;
    }

    public BizRequestProxy setDtRequest(IDTNetWokProxy iDTNetWokProxy) {
        this.isAntDigital = true;
        if (isDTReady()) {
            return this;
        }
        this.dtRequest = iDTNetWokProxy;
        return this;
    }

    @Override // com.dtf.face.network.IDTNetWokProxy
    public boolean zimFileUpload(Map<String, Object> map, APICallback<Map<String, Object>> aPICallback) {
        IDTNetWokProxy iDTNetWokProxy = this.bizRequest;
        if (iDTNetWokProxy != null && iDTNetWokProxy.zimFileUpload(map, aPICallback)) {
            return true;
        }
        IDTNetWokProxy request = getRequest();
        return request != null && request.zimFileUpload(map, aPICallback);
    }

    @Override // com.dtf.face.network.IDTNetWokProxy
    public boolean zimInit(Map<String, Object> map, APICallback<Map<String, Object>> aPICallback) {
        IDTNetWokProxy iDTNetWokProxy = this.bizRequest;
        if (iDTNetWokProxy != null && iDTNetWokProxy.zimInit(map, aPICallback)) {
            return true;
        }
        IDTNetWokProxy request = getRequest();
        return request != null && request.zimInit(map, aPICallback);
    }

    @Override // com.dtf.face.network.IDTNetWokProxy
    public boolean zimNfcVerify(Map<String, Object> map, APICallback<Map<String, Object>> aPICallback) {
        IDTNetWokProxy iDTNetWokProxy = this.bizRequest;
        if (iDTNetWokProxy != null && iDTNetWokProxy.zimNfcVerify(map, aPICallback)) {
            return true;
        }
        IDTNetWokProxy request = getRequest();
        return request != null && request.zimNfcVerify(map, aPICallback);
    }

    @Override // com.dtf.face.network.IDTNetWokProxy
    public boolean zimOCRConfirm(Map<String, Object> map, APICallback<Map<String, Object>> aPICallback) {
        IDTNetWokProxy iDTNetWokProxy = this.bizRequest;
        if (iDTNetWokProxy != null && iDTNetWokProxy.zimOCRConfirm(map, aPICallback)) {
            return true;
        }
        IDTNetWokProxy request = getRequest();
        return request != null && request.zimOCRConfirm(map, aPICallback);
    }

    @Override // com.dtf.face.network.IDTNetWokProxy
    public boolean zimOCRIdentify(Map<String, Object> map, APICallback<Map<String, Object>> aPICallback) {
        IDTNetWokProxy iDTNetWokProxy = this.bizRequest;
        if (iDTNetWokProxy != null && iDTNetWokProxy.zimOCRIdentify(map, aPICallback)) {
            return true;
        }
        IDTNetWokProxy request = getRequest();
        return request != null && request.zimOCRIdentify(map, aPICallback);
    }

    @Override // com.dtf.face.network.IDTNetWokProxy
    public boolean zimUploadLog(Map<String, Object> map, APICallback<Map<String, Object>> aPICallback) {
        IDTNetWokProxy request = getRequest();
        if (request != null && request.zimUploadLog(map, aPICallback)) {
            return true;
        }
        IDTNetWokProxy iDTNetWokProxy = this.bizRequest;
        if (iDTNetWokProxy == null) {
            return false;
        }
        iDTNetWokProxy.zimUploadLog(map, aPICallback);
        return false;
    }

    @Override // com.dtf.face.network.IDTNetWokProxy
    public boolean zimValidate(Map<String, Object> map, APICallback<Map<String, Object>> aPICallback) {
        IDTNetWokProxy iDTNetWokProxy = this.bizRequest;
        if (iDTNetWokProxy != null && iDTNetWokProxy.zimValidate(map, aPICallback)) {
            return true;
        }
        IDTNetWokProxy request = getRequest();
        return request != null && request.zimValidate(map, aPICallback);
    }
}
