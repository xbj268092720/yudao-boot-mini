package org.ejbca.cvc;

import java.math.BigInteger;
import org.ejbca.cvc.util.StringConverter;

/* loaded from: classes3.dex */
public class ByteField extends AbstractDataField {
    public static final long serialVersionUID = 1;
    public byte[] data;
    public boolean showBitLength;

    public ByteField(CVCTagEnum cVCTagEnum) {
        super(cVCTagEnum);
        this.showBitLength = false;
    }

    public byte[] getData() {
        return this.data;
    }

    @Override // org.ejbca.cvc.AbstractDataField
    public byte[] getEncoded() {
        return this.data;
    }

    public boolean isShowBitLength() {
        return this.showBitLength;
    }

    public void setShowBitLength(boolean z) {
        this.showBitLength = z;
    }

    @Override // org.ejbca.cvc.AbstractDataField
    public String valueAsText() {
        String str;
        if (this.showBitLength) {
            byte[] bArr = this.data;
            str = "[" + (bArr != null ? new BigInteger(1, bArr).bitLength() : 0) + "]  ";
        } else {
            str = "";
        }
        return str + StringConverter.byteToHex(this.data);
    }

    public ByteField(CVCTagEnum cVCTagEnum, byte[] bArr) {
        this(cVCTagEnum, bArr, false);
    }

    public ByteField(CVCTagEnum cVCTagEnum, byte[] bArr, boolean z) {
        super(cVCTagEnum);
        this.data = bArr;
        this.showBitLength = z;
    }
}
