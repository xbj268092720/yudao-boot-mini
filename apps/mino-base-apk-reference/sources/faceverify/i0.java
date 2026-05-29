package faceverify;

import com.dtf.toyger.base.blob.RSAEncrypt;
import java.security.interfaces.RSAPublicKey;
import java2jni_do_not_delete_this.java2jni_do_not_delete_this_library_zkfv_1tj;

/* loaded from: classes2.dex */
public class i0 {
    public byte[] a;
    public byte[] b;
    public RSAPublicKey c;
    public boolean d;

    static {
        java2jni_do_not_delete_this_library_zkfv_1tj.loadLibrary();
    }

    public i0(String str, boolean z) {
        this.d = true;
        try {
            this.c = RSAEncrypt.loadPublicKeyByStr(str);
            byte[] bArrA = a(16);
            this.a = bArrA;
            this.b = RSAEncrypt.encrypt(this.c, bArrA);
            this.d = z;
        } catch (Exception unused) {
            throw new IllegalArgumentException("fail to init crypto manager");
        }
    }

    public static native String b(byte[] bArr);

    public final native byte[] a(int i);

    public native byte[] a(byte[] bArr);
}
