package com.eidlink.idocr.e;

import java.security.AccessController;
import java.security.PrivateKey;
import java.security.PrivilegedAction;
import java.security.Provider;
import java.util.HashMap;
import java.util.Map;
import org.eid_bc.bouncycastle.jcajce.provider.symmetric.util.ClassUtil;

/* compiled from: BouncyCastleProvider.java */
/* loaded from: classes.dex */
public final class ma extends Provider implements x9 {
    public static String V = "BouncyCastle Security Provider v1.59";
    public static final Map W;
    public static final String[] X;
    public static final String[] Y;
    public static final String[] Z;
    public static final String[] a0;
    public static final String[] b0;
    public static final String[] c0;
    public static final String[] d0;
    public static final String[] e0;

    /* compiled from: BouncyCastleProvider.java */
    public class a implements PrivilegedAction {
        public a() {
        }

        @Override // java.security.PrivilegedAction
        public Object run() {
            ma.this.c();
            return null;
        }
    }

    static {
        new na();
        W = new HashMap();
        X = new String[]{"PBEPBKDF1", "PBEPBKDF2", "PBEPKCS12", "TLSKDF", "SCRYPT"};
        Y = new String[]{"SipHash", "Poly1305"};
        Z = new String[]{"AES", "ARC4", "ARIA", "Blowfish", "Camellia", "CAST5", "CAST6", "ChaCha", "DES", "DESede", "GOST28147", "Grainv1", "Grain128", "HC128", "HC256", "IDEA", "Noekeon", "RC2", "RC5", "RC6", "Rijndael", "Salsa20", "SEED", "Serpent", "Shacal2", "Skipjack", "SM4", "TEA", "Twofish", "Threefish", "VMPC", "VMPCKSA3", "XTEA", "XSalsa20", "OpenSSLPBKDF", "DSTU7624", "GOST3412_2015"};
        a0 = new String[]{"X509", "IES"};
        b0 = new String[]{"DSA", "DH", "EC", com.alipay.sdk.m.p.d.a, "GOST", "ECGOST", "ElGamal", "DSTU4145", "GM"};
        c0 = new String[]{"GOST3411", "Keccak", "MD2", "MD4", "MD5", "SHA1", "RIPEMD128", "RIPEMD160", "RIPEMD256", "RIPEMD320", "SHA224", "SHA256", "SHA384", "SHA512", "SHA3", "Skein", "SM3", "Tiger", "Whirlpool", "Blake2b", "Blake2s", "DSTU7564"};
        d0 = new String[]{"BC", "BCFKS", "PKCS12"};
        e0 = new String[]{"DRBG"};
    }

    public ma() {
        super("BC", 1.59d, V);
        AccessController.doPrivileged(new a());
    }

    public final void b() {
        a(sg.e, new ij());
        a(sg.f, new cj());
        a(sg.g, new pj());
        a(sg.h, new qj());
        a(sg.c, new yi());
        a(sg.d, new xi());
        a(sg.a, new fj());
    }

    public final void c() {
        a("org.eid_bc.bouncycastle.jcajce.provider.digest.", c0);
        a("org.eid_bc.bouncycastle.jcajce.provider.symmetric.", X);
        a("org.eid_bc.bouncycastle.jcajce.provider.symmetric.", Y);
        a("org.eid_bc.bouncycastle.jcajce.provider.symmetric.", Z);
        a("org.eid_bc.bouncycastle.jcajce.provider.asymmetric.", a0);
        a("org.eid_bc.bouncycastle.jcajce.provider.asymmetric.", b0);
        a("org.eid_bc.bouncycastle.jcajce.provider.keystore.", d0);
        a("org.eid_bc.bouncycastle.jcajce.provider.drbg.", e0);
        b();
        put("X509Store.CERTIFICATE/COLLECTION", "org.eid_bc.bouncycastle.jce.provider.X509StoreCertCollection");
        put("X509Store.ATTRIBUTECERTIFICATE/COLLECTION", "org.eid_bc.bouncycastle.jce.provider.X509StoreAttrCertCollection");
        put("X509Store.CRL/COLLECTION", "org.eid_bc.bouncycastle.jce.provider.X509StoreCRLCollection");
        put("X509Store.CERTIFICATEPAIR/COLLECTION", "org.eid_bc.bouncycastle.jce.provider.X509StoreCertPairCollection");
        put("X509Store.CERTIFICATE/LDAP", "org.eid_bc.bouncycastle.jce.provider.X509StoreLDAPCerts");
        put("X509Store.CRL/LDAP", "org.eid_bc.bouncycastle.jce.provider.X509StoreLDAPCRLs");
        put("X509Store.ATTRIBUTECERTIFICATE/LDAP", "org.eid_bc.bouncycastle.jce.provider.X509StoreLDAPAttrCerts");
        put("X509Store.CERTIFICATEPAIR/LDAP", "org.eid_bc.bouncycastle.jce.provider.X509StoreLDAPCertPairs");
        put("X509StreamParser.CERTIFICATE", "org.eid_bc.bouncycastle.jce.provider.X509CertParser");
        put("X509StreamParser.ATTRIBUTECERTIFICATE", "org.eid_bc.bouncycastle.jce.provider.X509AttrCertParser");
        put("X509StreamParser.CRL", "org.eid_bc.bouncycastle.jce.provider.X509CRLParser");
        put("X509StreamParser.CERTIFICATEPAIR", "org.eid_bc.bouncycastle.jce.provider.X509CertPairParser");
        put("Cipher.BROKENPBEWITHMD5ANDDES", "org.eid_bc.bouncycastle.jce.provider.BrokenJCEBlockCipher$BrokePBEWithMD5AndDES");
        put("Cipher.BROKENPBEWITHSHA1ANDDES", "org.eid_bc.bouncycastle.jce.provider.BrokenJCEBlockCipher$BrokePBEWithSHA1AndDES");
        put("Cipher.OLDPBEWITHSHAANDTWOFISH-CBC", "org.eid_bc.bouncycastle.jce.provider.BrokenJCEBlockCipher$OldPBEWithSHAAndTwofish");
        put("CertPathValidator.RFC3281", "org.eid_bc.bouncycastle.jce.provider.PKIXAttrCertPathValidatorSpi");
        put("CertPathBuilder.RFC3281", "org.eid_bc.bouncycastle.jce.provider.PKIXAttrCertPathBuilderSpi");
        put("CertPathValidator.RFC3280", "org.eid_bc.bouncycastle.jce.provider.PKIXCertPathValidatorSpi");
        put("CertPathBuilder.RFC3280", "org.eid_bc.bouncycastle.jce.provider.PKIXCertPathBuilderSpi");
        put("CertPathValidator.PKIX", "org.eid_bc.bouncycastle.jce.provider.PKIXCertPathValidatorSpi");
        put("CertPathBuilder.PKIX", "org.eid_bc.bouncycastle.jce.provider.PKIXCertPathBuilderSpi");
        put("CertStore.Collection", "org.eid_bc.bouncycastle.jce.provider.CertStoreCollectionSpi");
        put("CertStore.LDAP", "org.eid_bc.bouncycastle.jce.provider.X509LDAPCertStoreSpi");
        put("CertStore.Multi", "org.eid_bc.bouncycastle.jce.provider.MultiCertStoreSpi");
        put("Alg.Alias.CertStore.X509LDAP", "LDAP");
    }

    public final void a(String str, String[] strArr) {
        for (int i = 0; i != strArr.length; i++) {
            Class clsLoadClass = ClassUtil.loadClass(ma.class, str + strArr[i] + "$Mappings");
            if (clsLoadClass != null) {
                try {
                    ((aa) clsLoadClass.newInstance()).configure(this);
                } catch (Exception e) {
                    throw new InternalError("cannot create instance of " + str + strArr[i] + "$Mappings : " + e);
                }
            }
        }
    }

    @Override // com.eidlink.idocr.e.x9
    public void a(String str, String str2) {
        if (!containsKey(str)) {
            put(str, str2);
            return;
        }
        throw new IllegalStateException("duplicate provider key (" + str + ") found");
    }

    @Override // com.eidlink.idocr.e.x9
    public void a(String str, h1 h1Var, String str2) {
        a(str + "." + h1Var, str2);
        a(str + ".OID." + h1Var, str2);
    }

    public void a(h1 h1Var, ba baVar) {
        Map map = W;
        synchronized (map) {
            map.put(h1Var, baVar);
        }
    }

    public static ba a(h1 h1Var) {
        ba baVar;
        Map map = W;
        synchronized (map) {
            baVar = (ba) map.get(h1Var);
        }
        return baVar;
    }

    public static PrivateKey a(v4 v4Var) {
        ba baVarA = a(v4Var.f().f());
        if (baVarA == null) {
            return null;
        }
        return baVarA.a(v4Var);
    }
}
