package faceverify;

import android.text.TextUtils;
import com.dtf.face.camera.ICamCallback;
import com.dtf.face.log.RecordConst;
import com.dtf.face.log.RecordService;
import io.rong.imlib.DataBuriedHelper;

/* loaded from: classes2.dex */
public class n implements ICamCallback<String> {
    public final /* synthetic */ boolean a;
    public final /* synthetic */ String b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ boolean e;
    public final /* synthetic */ o f;

    public n(o oVar, boolean z, String str, boolean z2, boolean z3, boolean z4) {
        this.f = oVar;
        this.a = z;
        this.b = str;
        this.c = z2;
        this.d = z3;
        this.e = z4;
    }

    @Override // com.dtf.face.camera.ICamCallback
    public void onResult(String str) {
        String str2 = str;
        if (TextUtils.isEmpty(str2)) {
            str2 = "NULL";
        }
        RecordService recordService = RecordService.getInstance();
        String[] strArr = new String[18];
        strArr[0] = "status";
        strArr[1] = this.a ? DataBuriedHelper.SUCCESS : "fail";
        strArr[2] = "whiteBalance";
        m mVar = this.f.a.b.b;
        strArr[3] = mVar.k;
        strArr[4] = "zoom";
        strArr[5] = mVar.m;
        strArr[6] = "deviceInfo";
        strArr[7] = str2;
        strArr[8] = RecordConst.LOG_ERR_MSG;
        strArr[9] = this.b;
        strArr[10] = "maxWaitTime";
        strArr[11] = String.valueOf(mVar.f);
        strArr[12] = "paramsSetPartiallyEnable";
        strArr[13] = String.valueOf(this.c);
        strArr[14] = "whiteBalanceIsEnable";
        strArr[15] = String.valueOf(this.d);
        strArr[16] = "zoomIsEnable";
        strArr[17] = String.valueOf(this.e);
        recordService.recordEvent(2, "Chameleon", strArr);
    }
}
