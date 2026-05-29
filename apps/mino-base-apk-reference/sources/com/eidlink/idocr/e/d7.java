package com.eidlink.idocr.e;

import com.google.common.base.Ascii;
import com.google.common.primitives.SignedBytes;
import com.google.common.primitives.UnsignedBytes;
import net.sf.scuba.smartcards.ISO7816;
import net.sf.scuba.smartcards.ISOFileInfo;
import org.jmrtd.lds.CVCAFile;

/* compiled from: MD2Digest.java */
/* loaded from: classes.dex */
public class d7 implements l6, kk {
    public static final byte[] g = {41, 46, 67, -55, -94, ISO7816.INS_LOAD_KEY_FILE, 124, 1, 61, 54, 84, ISOFileInfo.A1, -20, -16, 6, 19, ISOFileInfo.FCP_BYTE, -89, 5, -13, ISO7816.INS_GET_RESPONSE, -57, 115, ISOFileInfo.SECURITY_ATTR_COMPACT, -104, -109, 43, -39, -68, 76, -126, ISO7816.INS_GET_DATA, 30, -101, 87, 60, -3, -44, ISO7816.INS_CREATE_FILE, Ascii.SYN, 103, CVCAFile.CAR_TAG, ISOFileInfo.FCI_BYTE, Ascii.CAN, ISOFileInfo.LCS_BYTE, Ascii.ETB, -27, Ascii.DC2, -66, 78, -60, ISO7816.INS_UPDATE_BINARY, ISO7816.INS_PUT_DATA, -98, -34, 73, ISOFileInfo.A0, -5, -11, ISOFileInfo.CHANNEL_SECURITY, -69, 47, -18, 122, -87, 104, 121, -111, Ascii.NAK, -78, 7, 63, -108, ISO7816.INS_ENVELOPE, 16, -119, 11, ISO7816.INS_MSE, 95, 33, Byte.MIN_VALUE, Ascii.DEL, 93, -102, 90, -112, ISO7816.INS_INCREASE, 39, 53, 62, -52, -25, -65, -9, -105, 3, -1, Ascii.EM, ISO7816.INS_DECREASE, ISO7816.INS_READ_RECORD2, 72, ISOFileInfo.A5, -75, -47, -41, 94, -110, ISO7816.INS_PSO, -84, 86, -86, -58, 79, -72, 56, ISO7816.INS_WRITE_RECORD, -106, -92, 125, ISO7816.INS_READ_RECORD_STAMPED, 118, -4, 107, ISO7816.INS_APPEND_RECORD, -100, 116, 4, -15, 69, -99, ISO7816.INS_MANAGE_CHANNEL, 89, ISOFileInfo.FMD_BYTE, 113, ISOFileInfo.FCI_EXT, 32, -122, 91, -49, 101, -26, 45, -88, 2, Ascii.ESC, 96, 37, -83, -82, ISO7816.INS_READ_BINARY, -71, -10, 28, 70, 97, 105, ISO7816.INS_DECREASE_STAMPED, SignedBytes.MAX_POWER_OF_TWO, 126, 15, 85, 71, -93, 35, -35, 81, -81, 58, -61, 92, -7, -50, -70, -59, -22, 38, ISO7816.INS_UNBLOCK_CHV, 83, 13, 110, ISOFileInfo.PROP_INFO, 40, -124, 9, -45, -33, -51, -12, 65, ISOFileInfo.DATA_BYTES2, 77, 82, 106, ISO7816.INS_UPDATE_RECORD, 55, -56, 108, -63, ISOFileInfo.AB, -6, ISO7816.INS_CHANGE_CHV, -31, 123, 8, 12, -67, ISO7816.INS_READ_BINARY2, 74, 120, -120, -107, ISOFileInfo.SECURITY_ATTR_EXP, -29, 99, -24, 109, -23, -53, -43, -2, 59, 0, 29, 57, -14, -17, -73, 14, 102, 88, ISO7816.INS_WRITE_BINARY, ISO7816.INS_DELETE_FILE, -90, 119, 114, -8, -21, 117, 75, 10, 49, ISO7816.INS_REHABILITATE_CHV, 80, ISO7816.INS_READ_BINARY_STAMPED, -113, -19, Ascii.US, Ascii.SUB, -37, -103, ISOFileInfo.ENV_TEMP_EF, 51, -97, 17, ISOFileInfo.FILE_IDENTIFIER, Ascii.DC4};
    public byte[] a;
    public int b;
    public byte[] c;
    public int d;
    public byte[] e;
    public int f;

    public d7() {
        this.a = new byte[48];
        this.c = new byte[16];
        this.e = new byte[16];
        a();
    }

    public final void a(d7 d7Var) {
        byte[] bArr = d7Var.a;
        System.arraycopy(bArr, 0, this.a, 0, bArr.length);
        this.b = d7Var.b;
        byte[] bArr2 = d7Var.c;
        System.arraycopy(bArr2, 0, this.c, 0, bArr2.length);
        this.d = d7Var.d;
        byte[] bArr3 = d7Var.e;
        System.arraycopy(bArr3, 0, this.e, 0, bArr3.length);
        this.f = d7Var.f;
    }

    @Override // com.eidlink.idocr.e.k6
    public int b() {
        return 16;
    }

    public void b(byte[] bArr) {
        byte b = this.e[15];
        for (int i = 0; i < 16; i++) {
            byte[] bArr2 = this.e;
            b = (byte) (g[(b ^ bArr[i]) & 255] ^ bArr2[i]);
            bArr2[i] = b;
        }
    }

    @Override // com.eidlink.idocr.e.l6
    public int c() {
        return 16;
    }

    @Override // com.eidlink.idocr.e.kk
    public kk d() {
        return new d7(this);
    }

    @Override // com.eidlink.idocr.e.k6
    public int doFinal(byte[] bArr, int i) {
        int length = this.c.length;
        int i2 = this.d;
        byte b = (byte) (length - i2);
        while (true) {
            byte[] bArr2 = this.c;
            if (i2 >= bArr2.length) {
                b(bArr2);
                a(this.c);
                a(this.e);
                System.arraycopy(this.a, this.b, bArr, i, 16);
                a();
                return 16;
            }
            bArr2[i2] = b;
            i2++;
        }
    }

    @Override // com.eidlink.idocr.e.k6
    public String getAlgorithmName() {
        return "MD2";
    }

    @Override // com.eidlink.idocr.e.k6
    public void a() {
        this.b = 0;
        int i = 0;
        while (true) {
            byte[] bArr = this.a;
            if (i == bArr.length) {
                break;
            }
            bArr[i] = 0;
            i++;
        }
        this.d = 0;
        int i2 = 0;
        while (true) {
            byte[] bArr2 = this.c;
            if (i2 == bArr2.length) {
                break;
            }
            bArr2[i2] = 0;
            i2++;
        }
        this.f = 0;
        int i3 = 0;
        while (true) {
            byte[] bArr3 = this.e;
            if (i3 == bArr3.length) {
                return;
            }
            bArr3[i3] = 0;
            i3++;
        }
    }

    public d7(d7 d7Var) {
        this.a = new byte[48];
        this.c = new byte[16];
        this.e = new byte[16];
        a(d7Var);
    }

    @Override // com.eidlink.idocr.e.k6
    public void a(byte b) {
        byte[] bArr = this.c;
        int i = this.d;
        int i2 = i + 1;
        this.d = i2;
        bArr[i] = b;
        if (i2 == 16) {
            b(bArr);
            a(this.c);
            this.d = 0;
        }
    }

    @Override // com.eidlink.idocr.e.k6
    public void a(byte[] bArr, int i, int i2) {
        while (this.d != 0 && i2 > 0) {
            a(bArr[i]);
            i++;
            i2--;
        }
        while (i2 > 16) {
            System.arraycopy(bArr, i, this.c, 0, 16);
            b(this.c);
            a(this.c);
            i2 -= 16;
            i += 16;
        }
        while (i2 > 0) {
            a(bArr[i]);
            i++;
            i2--;
        }
    }

    public void a(byte[] bArr) {
        for (int i = 0; i < 16; i++) {
            byte[] bArr2 = this.a;
            bArr2[i + 16] = bArr[i];
            bArr2[i + 32] = (byte) (bArr[i] ^ bArr2[i]);
        }
        int i2 = 0;
        for (int i3 = 0; i3 < 18; i3++) {
            for (int i4 = 0; i4 < 48; i4++) {
                byte[] bArr3 = this.a;
                byte b = (byte) (g[i2] ^ bArr3[i4]);
                bArr3[i4] = b;
                i2 = b & UnsignedBytes.MAX_VALUE;
            }
            i2 = (i2 + i3) % 256;
        }
    }

    @Override // com.eidlink.idocr.e.kk
    public void a(kk kkVar) {
        a((d7) kkVar);
    }
}
