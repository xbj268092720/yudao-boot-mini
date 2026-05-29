package com.eidlink.idocr.e;

import com.google.common.base.Ascii;
import com.tencent.mm.opensdk.constants.ConstantsAPI;
import net.sf.scuba.smartcards.ISO7816;
import net.sf.scuba.smartcards.ISOFileInfo;

/* compiled from: GCFBBlockCipher.java */
/* loaded from: classes.dex */
public class i8 extends u6 {
    public static final byte[] f = {105, 0, 114, ISO7816.INS_MSE, ISOFileInfo.FMD_BYTE, -55, 4, 35, ISOFileInfo.ENV_TEMP_EF, 58, -37, -106, 70, -23, ISO7816.INS_PSO, -60, Ascii.CAN, -2, -84, -108, 0, -19, 7, Ascii.DC2, ISO7816.INS_GET_RESPONSE, -122, ISO7816.INS_UPDATE_RECORD, ISO7816.INS_ENVELOPE, -17, 76, -87, 43};
    public final f8 b;
    public k9 c;
    public long d;
    public boolean e;

    public i8(e6 e6Var) {
        super(e6Var);
        this.d = 0L;
        this.b = new f8(e6Var, e6Var.b() * 8);
    }

    @Override // com.eidlink.idocr.e.e6
    public int a(byte[] bArr, int i, byte[] bArr2, int i2) {
        a(bArr, i, this.b.b(), bArr2, i2);
        return this.b.b();
    }

    @Override // com.eidlink.idocr.e.e6
    public int b() {
        return this.b.b();
    }

    @Override // com.eidlink.idocr.e.e6
    public String getAlgorithmName() {
        String algorithmName = this.b.getAlgorithmName();
        return algorithmName.substring(0, algorithmName.indexOf(47)) + "/G" + algorithmName.substring(algorithmName.indexOf(47) + 1);
    }

    @Override // com.eidlink.idocr.e.e6
    public void init(boolean z, h6 h6Var) {
        this.d = 0L;
        this.b.init(z, h6Var);
        this.e = z;
        if (h6Var instanceof l9) {
            h6Var = ((l9) h6Var).b();
        }
        if (h6Var instanceof m9) {
            h6Var = ((m9) h6Var).a();
        }
        if (h6Var instanceof n9) {
            h6Var = ((n9) h6Var).a();
        }
        this.c = (k9) h6Var;
    }

    @Override // com.eidlink.idocr.e.u6
    public byte a(byte b) {
        long j = this.d;
        if (j > 0 && j % ConstantsAPI.AppSupportContentFlag.MMAPP_SUPPORT_XLS == 0) {
            e6 e6VarC = this.b.c();
            e6VarC.init(false, this.c);
            byte[] bArr = new byte[32];
            byte[] bArr2 = f;
            e6VarC.a(bArr2, 0, bArr, 0);
            e6VarC.a(bArr2, 8, bArr, 8);
            e6VarC.a(bArr2, 16, bArr, 16);
            e6VarC.a(bArr2, 24, bArr, 24);
            k9 k9Var = new k9(bArr);
            this.c = k9Var;
            e6VarC.init(true, k9Var);
            byte[] bArrD = this.b.d();
            e6VarC.a(bArrD, 0, bArrD, 0);
            this.b.init(this.e, new l9(this.c, bArrD));
        }
        this.d++;
        return this.b.a(b);
    }

    @Override // com.eidlink.idocr.e.e6
    public void a() {
        this.d = 0L;
        this.b.a();
    }
}
