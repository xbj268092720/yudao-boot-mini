package com.mobile.auth.gatewayauth.manager;

import com.mobile.auth.gatewayauth.Constant;
import com.mobile.auth.gatewayauth.ExceptionProcessor;
import com.mobile.auth.gatewayauth.model.VendorConfig;
import com.mobile.auth.gatewayauth.network.DispatchInfoItem;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes2.dex */
public class e {
    private SystemManager a;
    private a b;
    private a c;
    private a d;
    private a e;
    private d f;
    private volatile boolean g = false;

    public e(SystemManager systemManager, d dVar) {
        this.a = systemManager;
        this.f = dVar;
        this.b = new com.mobile.auth.q.d(this.a.e(), this.f);
        this.c = new com.mobile.auth.s.a(this.a.e(), this.f);
        this.d = new com.mobile.auth.r.a(this.a.e(), this.f);
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0034  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public a a(String str) {
        char c;
        try {
            switch (str.hashCode()) {
                case -1350608857:
                    if (!str.equals(Constant.VENDOR_CTCC)) {
                        c = 65535;
                        break;
                    } else {
                        c = 2;
                        break;
                    }
                case 95009260:
                    if (str.equals(Constant.VENDOR_CUCC)) {
                        c = 1;
                        break;
                    }
                    break;
                case 880255494:
                    if (str.equals(Constant.VENDOR_NTCM)) {
                        c = 3;
                        break;
                    }
                    break;
                case 880617272:
                    if (str.equals(Constant.VENDOR_CMCC)) {
                        c = 0;
                        break;
                    }
                    break;
                default:
                    c = 65535;
                    break;
            }
            if (c == 0) {
                return this.b;
            }
            if (c == 1) {
                return this.c;
            }
            if (c == 2) {
                return this.d;
            }
            if (c != 3) {
                return null;
            }
            return this.e;
        } catch (Throwable th) {
            try {
                ExceptionProcessor.processException(th);
                return null;
            } catch (Throwable th2) {
                ExceptionProcessor.processException(th2);
                return null;
            }
        }
    }

    public void a(boolean z) {
        try {
            this.g = z;
        } catch (Throwable th) {
            try {
                ExceptionProcessor.processException(th);
            } catch (Throwable th2) {
                ExceptionProcessor.processException(th2);
            }
        }
    }

    public boolean a() {
        try {
            return this.g;
        } catch (Throwable th) {
            try {
                ExceptionProcessor.processException(th);
                return false;
            } catch (Throwable th2) {
                ExceptionProcessor.processException(th2);
                return false;
            }
        }
    }

    public boolean a(VendorSdkInfoManager vendorSdkInfoManager, boolean z, boolean z2) {
        int i;
        com.mobile.auth.r.a aVar;
        com.mobile.auth.r.a aVar2;
        String channelCode;
        com.mobile.auth.s.a aVar3;
        com.mobile.auth.s.a aVar4;
        String channelCode2;
        try {
            VendorConfig vendorConfigA = vendorSdkInfoManager.a(1);
            VendorConfig vendorConfigA2 = vendorSdkInfoManager.a(2);
            VendorConfig vendorConfigA3 = vendorSdkInfoManager.a(3);
            if (vendorConfigA != null) {
                if (vendorSdkInfoManager.d() != null) {
                    this.b.c();
                    if (Constant.VENDOR_CMCC_TYPE1.equals(vendorSdkInfoManager.d().getSupplierSdkType())) {
                        this.g = false;
                        ((com.mobile.auth.q.d) this.b).a(vendorSdkInfoManager.d().getChannelCode());
                        ((com.mobile.auth.q.d) this.b).b(false);
                        if (vendorSdkInfoManager.d().getAppId().equals(((com.mobile.auth.q.d) this.b).d())) {
                            vendorSdkInfoManager.a((DispatchInfoItem) null);
                        } else {
                            this.b.a(vendorSdkInfoManager.d().getAppId(), vendorSdkInfoManager.d().getAppSecret());
                        }
                        com.mobile.auth.gatewayauth.utils.d.a().f(false);
                    } else if (Constant.VENDOR_CMCC_BJYD.equals(vendorSdkInfoManager.d().getSupplierSdkType())) {
                        this.b.c();
                        com.mobile.auth.q.d dVar = new com.mobile.auth.q.d(this.a.e(), this.f);
                        this.b = dVar;
                        dVar.a(vendorSdkInfoManager.d().getAppId(), vendorSdkInfoManager.d().getAppSecret());
                        ((com.mobile.auth.q.d) this.b).a(vendorSdkInfoManager.d().getChannelCode());
                        ((com.mobile.auth.q.d) this.b).b(true);
                    } else if (Constant.VENDOR_CMCC_NTYD.equals(vendorSdkInfoManager.d().getSupplierSdkType())) {
                        if (this.e == null) {
                            this.e = new com.mobile.auth.t.a(this.a.e(), this.f);
                        }
                        this.e.a(vendorSdkInfoManager.d().getAppId(), vendorSdkInfoManager.d().getAppSecret());
                        ((com.mobile.auth.t.a) this.e).a(vendorSdkInfoManager.d().getChannelCode());
                        this.g = true;
                        com.mobile.auth.gatewayauth.utils.d.a().f(true);
                    }
                } else {
                    this.b.a(vendorConfigA.getVendorAccessId(), vendorConfigA.getVendorAccessSecret());
                    ((com.mobile.auth.q.d) this.b).b(false);
                    ((com.mobile.auth.q.d) this.b).a("");
                    this.g = false;
                }
                i = 1;
            } else {
                i = 0;
            }
            if (vendorConfigA2 != null) {
                if (vendorSdkInfoManager.e() != null) {
                    if (Constant.VENDOR_CUCC_TYPE1.equals(vendorSdkInfoManager.e().getSupplierSdkType())) {
                        ((com.mobile.auth.s.a) this.c).a(vendorSdkInfoManager.e().getChannelCode());
                        if (vendorSdkInfoManager.e().getAppId().equals(vendorConfigA2.getVendorAccessId())) {
                            vendorSdkInfoManager.b((DispatchInfoItem) null);
                            i++;
                        } else {
                            this.c.a(vendorSdkInfoManager.e().getAppId(), vendorSdkInfoManager.e().getAppSecret());
                            aVar4 = (com.mobile.auth.s.a) this.c;
                            channelCode2 = vendorSdkInfoManager.e().getChannelCode();
                        }
                    } else if (Constant.VENDOR_CUCC_TYPE2.equals(vendorSdkInfoManager.e().getSupplierSdkType())) {
                        this.c.a(vendorSdkInfoManager.e().getAppId(), vendorSdkInfoManager.e().getAppSecret());
                        aVar4 = (com.mobile.auth.s.a) this.c;
                        channelCode2 = vendorSdkInfoManager.e().getChannelCode();
                    } else {
                        this.c.a(vendorConfigA2.getVendorAccessId(), vendorConfigA2.getVendorAccessSecret());
                        aVar3 = (com.mobile.auth.s.a) this.c;
                    }
                    aVar4.a(channelCode2);
                    i++;
                } else {
                    this.c.a(vendorConfigA2.getVendorAccessId(), vendorConfigA2.getVendorAccessSecret());
                    aVar3 = (com.mobile.auth.s.a) this.c;
                }
                aVar3.a("");
                i++;
            }
            if (vendorConfigA3 != null) {
                if (vendorSdkInfoManager.f() != null) {
                    if (Constant.VENDOR_CTCC_TYPE1.equals(vendorSdkInfoManager.f().getSupplierSdkType())) {
                        ((com.mobile.auth.r.a) this.d).a(vendorSdkInfoManager.f().getChannelCode());
                        if (vendorSdkInfoManager.f().getAppId().equals(vendorConfigA3.getVendorAccessId())) {
                            vendorSdkInfoManager.c(null);
                            i++;
                        } else {
                            this.d.a(vendorSdkInfoManager.f().getAppId(), vendorSdkInfoManager.f().getAppSecret());
                            aVar2 = (com.mobile.auth.r.a) this.d;
                            channelCode = vendorSdkInfoManager.f().getChannelCode();
                        }
                    } else if (Constant.VENDOR_CTCC_TYPE2.equals(vendorSdkInfoManager.f().getSupplierSdkType())) {
                        this.d.a(vendorSdkInfoManager.f().getAppId(), vendorSdkInfoManager.f().getAppSecret());
                        aVar2 = (com.mobile.auth.r.a) this.d;
                        channelCode = vendorSdkInfoManager.f().getChannelCode();
                    } else {
                        this.d.a(vendorConfigA3.getVendorAccessId(), vendorConfigA3.getVendorAccessSecret());
                        aVar = (com.mobile.auth.r.a) this.d;
                    }
                    aVar2.a(channelCode);
                    i++;
                } else {
                    this.d.a(vendorConfigA3.getVendorAccessId(), vendorConfigA3.getVendorAccessSecret());
                    aVar = (com.mobile.auth.r.a) this.d;
                }
                aVar.a("");
                i++;
            }
            if (z) {
                if (z2) {
                    com.mobile.auth.gatewayauth.utils.d.a().b(true);
                    com.mobile.auth.gatewayauth.utils.d.a().c(false);
                } else {
                    com.mobile.auth.gatewayauth.utils.d.a().e(true);
                    com.mobile.auth.gatewayauth.utils.d.a().d(false);
                }
            }
            return i >= 3;
        } catch (Throwable th) {
            try {
                ExceptionProcessor.processException(th);
                return false;
            } catch (Throwable th2) {
                ExceptionProcessor.processException(th2);
                return false;
            }
        }
    }

    public List<a> b() {
        try {
            ArrayList arrayList = new ArrayList();
            arrayList.add(this.b);
            arrayList.add(this.c);
            arrayList.add(this.d);
            arrayList.add(this.e);
            return arrayList;
        } catch (Throwable th) {
            try {
                ExceptionProcessor.processException(th);
                return null;
            } catch (Throwable th2) {
                ExceptionProcessor.processException(th2);
                return null;
            }
        }
    }
}
