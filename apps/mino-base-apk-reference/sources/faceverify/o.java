package faceverify;

import android.os.Handler;
import android.text.TextUtils;
import androidx.exifinterface.media.ExifInterface;
import com.dtf.face.camera.CameraSurfaceView;
import com.dtf.face.camera.ICamCallback;
import com.dtf.face.log.RecordService;
import com.dtf.face.utils.ClientConfigUtil;
import java.util.HashMap;

/* loaded from: classes2.dex */
public class o implements ICamCallback<String> {
    public final /* synthetic */ p a;

    public o(p pVar) {
        this.a = pVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x00bf  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0169  */
    @Override // com.dtf.face.camera.ICamCallback
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onResult(String str) {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        n nVar;
        CameraSurfaceView cameraSurfaceView;
        boolean z6;
        String str2 = str;
        boolean zChameleonParamsSetPartiallyEnable = ClientConfigUtil.chameleonParamsSetPartiallyEnable();
        try {
            if (TextUtils.isEmpty(this.a.b.b.l)) {
                z6 = false;
            } else {
                p pVar = this.a;
                pVar.b.b.e = pVar.a.getWhiteBalance();
                p pVar2 = this.a;
                pVar2.a.setWhiteBalance(pVar2.b.b.l);
                z6 = true;
            }
            try {
                p pVar3 = this.a;
                m mVar = pVar3.b.b;
                if (mVar.n > -1) {
                    mVar.d = pVar3.a.getZoom();
                    p pVar4 = this.a;
                    pVar4.a.setZoom(pVar4.b.b.n);
                    z2 = true;
                } else {
                    z2 = false;
                }
                try {
                    p pVar5 = this.a;
                    m mVar2 = pVar5.b.b;
                    CameraSurfaceView cameraSurfaceView2 = mVar2.a;
                    boolean z7 = (z6 && z2) || ((z6 || z2) && zChameleonParamsSetPartiallyEnable);
                    if (cameraSurfaceView2 == null || !z7) {
                        z3 = false;
                    } else {
                        mVar2.a(pVar5.a);
                        m mVar3 = this.a.b.b;
                        Handler handler = mVar3.b;
                        if (handler != null) {
                            handler.postDelayed(mVar3.j, mVar3.f);
                        }
                        z3 = true;
                    }
                    z4 = z2;
                    z5 = z6;
                } catch (Throwable th) {
                    th = th;
                    Throwable th2 = th;
                    z = z6;
                    th = th2;
                    str2 = str2 + RecordService.getStackTraceString(th);
                    this.a.b.b.a((HashMap<String, String>) null, "1");
                    z3 = false;
                    z4 = z2;
                    z5 = z;
                    if (!z5) {
                    }
                    String str3 = str2;
                    m mVar4 = this.a.b.b;
                    nVar = new n(this, z3, str3, zChameleonParamsSetPartiallyEnable, z5, z4);
                    mVar4.getClass();
                    if (TextUtils.isEmpty("")) {
                        nVar.onResult("");
                    }
                    m.b(this.a.b.b, z3);
                    this.a.b.a.onResult(Boolean.valueOf(z3));
                }
            } catch (Throwable th3) {
                th = th3;
                z2 = false;
            }
        } catch (Throwable th4) {
            th = th4;
            z = false;
            z2 = false;
        }
        if (!z5) {
            String str4 = str2 + "whiteBalanceModeSelected=" + this.a.b.b.l + " zoomSelected=" + this.a.b.b.n;
            String str5 = TextUtils.isEmpty(this.a.b.b.l) ? "2" : this.a.b.b.n < 0 ? ExifInterface.GPS_MEASUREMENT_3D : "";
            m mVar5 = this.a.b.b;
            if (mVar5.r == null) {
                mVar5.a((HashMap<String, String>) null, str5);
            }
            str2 = str4 + "whiteBalanceModeSelected=" + this.a.b.b.l + " zoomSelected=" + this.a.b.b.n;
        }
        String str32 = str2;
        m mVar42 = this.a.b.b;
        nVar = new n(this, z3, str32, zChameleonParamsSetPartiallyEnable, z5, z4);
        mVar42.getClass();
        if (TextUtils.isEmpty("") || (cameraSurfaceView = mVar42.a) == null) {
            nVar.onResult("");
        } else {
            cameraSurfaceView.getDeviceInfo(nVar);
        }
        m.b(this.a.b.b, z3);
        this.a.b.a.onResult(Boolean.valueOf(z3));
    }
}
