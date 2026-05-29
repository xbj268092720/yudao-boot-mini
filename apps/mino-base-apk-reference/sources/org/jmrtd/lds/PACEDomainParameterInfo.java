package org.jmrtd.lds;

import com.eidlink.idocr.e.e1;
import com.eidlink.idocr.e.h1;
import com.eidlink.idocr.e.i1;
import com.eidlink.idocr.e.l3;
import com.eidlink.idocr.e.l5;
import com.eidlink.idocr.e.m1;
import com.eidlink.idocr.e.n1;
import com.eidlink.idocr.e.oa;
import com.eidlink.idocr.e.u5;
import com.eidlink.idocr.e.v2;
import com.eidlink.idocr.e.v5;
import com.eidlink.idocr.e.x5;
import com.eidlink.idocr.e.y0;
import com.eidlink.idocr.e.z0;
import java.math.BigInteger;
import java.security.spec.AlgorithmParameterSpec;
import java.security.spec.ECFieldFp;
import java.security.spec.ECParameterSpec;
import java.security.spec.ECPoint;
import java.security.spec.EllipticCurve;
import java.util.ArrayList;
import java.util.logging.Level;
import java.util.logging.Logger;
import org.jmrtd.Util;

/* loaded from: classes3.dex */
public class PACEDomainParameterInfo extends SecurityInfo {
    public static final String ID_DH_PUBLIC_NUMBER = "1.2.840.10046.2.1";
    public static final String ID_EC_PUBLIC_KEY = "1.2.840.10045.2.1";
    public static final String ID_PRIME_FIELD = "1.2.840.10045.1.1";
    public static final Logger LOGGER = Logger.getLogger("org.jmrtd");
    public static final long serialVersionUID = -5851251908152594728L;
    public transient l5 domainParameter;
    public String oid;
    public BigInteger parameterId;

    public PACEDomainParameterInfo(String str, l5 l5Var) {
        this(str, l5Var, null);
    }

    public static boolean checkRequiredIdentifier(String str) {
        return SecurityInfo.ID_PACE_DH_GM.equals(str) || SecurityInfo.ID_PACE_ECDH_GM.equals(str) || SecurityInfo.ID_PACE_DH_IM.equals(str) || SecurityInfo.ID_PACE_ECDH_IM.equals(str) || SecurityInfo.ID_PACE_ECDH_CAM.equals(str);
    }

    @Deprecated
    public static l5 toAlgorithmIdentifier(ECParameterSpec eCParameterSpec) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new e1(BigInteger.ONE));
        h1 h1Var = new h1(ID_PRIME_FIELD);
        EllipticCurve curve = eCParameterSpec.getCurve();
        arrayList.add(new l3(new y0[]{h1Var, new e1(((ECFieldFp) curve.getField()).getP())}));
        arrayList.add(new l3(new y0[]{new v2(Util.i2os(curve.getA())), new v2(Util.i2os(curve.getB()))}));
        arrayList.add(new v2(Util.ecPoint2OS(eCParameterSpec.getGenerator())));
        arrayList.add(new e1(eCParameterSpec.getOrder()));
        arrayList.add(new e1(eCParameterSpec.getCofactor()));
        y0[] y0VarArr = new y0[arrayList.size()];
        arrayList.toArray(y0VarArr);
        return new l5(new h1(ID_EC_PUBLIC_KEY), new l3(y0VarArr));
    }

    @Deprecated
    public static ECParameterSpec toECParameterSpec(l5 l5Var) {
        y0 y0VarG = l5Var.g();
        if (!(y0VarG instanceof n1)) {
            throw new IllegalArgumentException("Was expecting an ASN.1 sequence");
        }
        try {
            v5 v5VarA = v5.a(y0VarG);
            if (v5VarA.g()) {
                h1 h1Var = (h1) v5VarA.f();
                x5 x5VarA = u5.a(h1Var);
                return Util.toECNamedCurveSpec(new oa(u5.b(h1Var), x5VarA.f(), x5VarA.g(), x5VarA.i(), x5VarA.h(), x5VarA.j()));
            }
        } catch (Exception e) {
            LOGGER.log(Level.WARNING, "Exception", (Throwable) e);
        }
        n1 n1Var = (n1) y0VarG;
        if (n1Var.k() < 5) {
            throw new IllegalArgumentException("Was expecting an ASN.1 sequence of length 5 or longer");
        }
        try {
            ((e1) n1Var.a(0)).k();
            n1 n1Var2 = (n1) n1Var.a(1);
            ((h1) n1Var2.a(0)).k();
            BigInteger bigIntegerJ = ((e1) n1Var2.a(1)).j();
            n1 n1Var3 = (n1) n1Var.a(2);
            i1 i1Var = (i1) n1Var3.a(0);
            i1 i1Var2 = (i1) n1Var3.a(1);
            BigInteger bigIntegerOs2i = Util.os2i(i1Var.j());
            BigInteger bigIntegerOs2i2 = Util.os2i(i1Var2.j());
            ECPoint eCPointOs2ECPoint = Util.os2ECPoint(((i1) n1Var.a(3)).j());
            BigInteger affineX = eCPointOs2ECPoint.getAffineX();
            eCPointOs2ECPoint.getAffineY().pow(2).mod(bigIntegerJ);
            affineX.pow(3).add(bigIntegerOs2i.multiply(affineX)).add(bigIntegerOs2i2).mod(bigIntegerJ);
            EllipticCurve ellipticCurve = new EllipticCurve(new ECFieldFp(bigIntegerJ), bigIntegerOs2i, bigIntegerOs2i2);
            BigInteger bigIntegerJ2 = ((e1) n1Var.a(4)).j();
            return n1Var.k() <= 5 ? new ECParameterSpec(ellipticCurve, eCPointOs2ECPoint, bigIntegerJ2, 1) : new ECParameterSpec(ellipticCurve, eCPointOs2ECPoint, bigIntegerJ2, ((e1) n1Var.a(5)).k().intValue());
        } catch (Exception e2) {
            LOGGER.log(Level.WARNING, "Exception", (Throwable) e2);
            throw new IllegalArgumentException("Could not get EC parameters from explicit parameters");
        }
    }

    public static String toProtocolOIDString(String str) {
        return SecurityInfo.ID_PACE_DH_GM.equals(str) ? "id-PACE-DH-GM" : SecurityInfo.ID_PACE_ECDH_GM.equals(str) ? "id-PACE-ECDH-GM" : SecurityInfo.ID_PACE_DH_IM.equals(str) ? "id-PACE-DH-IM" : SecurityInfo.ID_PACE_ECDH_IM.equals(str) ? "id-PACE-ECDH-IM" : SecurityInfo.ID_PACE_ECDH_CAM.equals(str) ? "id-PACE-ECDH-CAM" : str;
    }

    public boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        if (PACEDomainParameterInfo.class.equals(obj.getClass())) {
            return getDERObject().equals(((PACEDomainParameterInfo) obj).getDERObject());
        }
        return false;
    }

    @Override // org.jmrtd.lds.SecurityInfo
    @Deprecated
    public m1 getDERObject() {
        z0 z0Var = new z0();
        z0Var.a(new h1(this.oid));
        z0Var.a(this.domainParameter);
        BigInteger bigInteger = this.parameterId;
        if (bigInteger != null) {
            z0Var.a(new e1(bigInteger));
        }
        return new l3(z0Var);
    }

    @Override // org.jmrtd.lds.SecurityInfo
    public String getObjectIdentifier() {
        return this.oid;
    }

    public BigInteger getParameterId() {
        return this.parameterId;
    }

    public AlgorithmParameterSpec getParameters() {
        if (ID_DH_PUBLIC_NUMBER.equals(this.oid)) {
            throw new IllegalStateException("DH PACEDomainParameterInfo not yet implemented");
        }
        if (ID_EC_PUBLIC_KEY.equals(this.oid)) {
            return toECParameterSpec(this.domainParameter);
        }
        throw new IllegalStateException("Unsupported PACEDomainParameterInfo type " + this.oid);
    }

    @Override // org.jmrtd.lds.SecurityInfo
    public String getProtocolOIDString() {
        return toProtocolOIDString(this.oid);
    }

    public int hashCode() {
        int iHashCode = (this.oid.hashCode() * 7) + 111111111 + (this.domainParameter.hashCode() * 5);
        BigInteger bigInteger = this.parameterId;
        return iHashCode + ((bigInteger == null ? 333 : bigInteger.hashCode()) * 3);
    }

    public String toString() {
        return "PACEDomainParameterInfo[protocol: " + toProtocolOIDString(this.oid) + ", domainParameter: [algorithm: " + this.domainParameter.f().k() + ", parameters: " + this.domainParameter.g() + (this.parameterId == null ? "" : ", parameterId: " + this.parameterId) + "]";
    }

    public PACEDomainParameterInfo(String str, l5 l5Var, BigInteger bigInteger) {
        if (!checkRequiredIdentifier(str)) {
            throw new IllegalArgumentException("Invalid protocol id: " + str);
        }
        this.oid = str;
        this.domainParameter = l5Var;
        this.parameterId = bigInteger;
    }

    public static l5 toAlgorithmIdentifier(String str, y0 y0Var) {
        if (!SecurityInfo.ID_PACE_DH_GM.equals(str) && !SecurityInfo.ID_PACE_DH_IM.equals(str)) {
            if (!SecurityInfo.ID_PACE_ECDH_GM.equals(str) && !SecurityInfo.ID_PACE_ECDH_IM.equals(str) && !SecurityInfo.ID_PACE_ECDH_CAM.equals(str)) {
                throw new IllegalArgumentException("Cannot infer algorithm OID from protocol OID: " + str);
            }
            return new l5(new h1(ID_EC_PUBLIC_KEY), y0Var);
        }
        return new l5(new h1(ID_DH_PUBLIC_NUMBER), y0Var);
    }
}
