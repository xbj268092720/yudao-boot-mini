package org.jmrtd.lds;

import java.io.DataInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import org.jmrtd.cert.CVCPrincipal;

/* loaded from: classes3.dex */
public class CVCAFile extends AbstractLDSFile {
    public static final byte CAR_TAG = 66;
    public static final int LENGTH = 36;
    public static final long serialVersionUID = -1100904058684365703L;
    public String altCaReference;
    public String caReference;
    public short fid;

    public CVCAFile(InputStream inputStream) {
        this((short) 284, inputStream);
    }

    public boolean equals(Object obj) {
        if (obj == null || !CVCAFile.class.equals(obj.getClass())) {
            return false;
        }
        CVCAFile cVCAFile = (CVCAFile) obj;
        if (!this.caReference.equals(cVCAFile.caReference)) {
            return false;
        }
        String str = this.altCaReference;
        return (str == null && cVCAFile.altCaReference == null) || (str != null && str.equals(cVCAFile.altCaReference));
    }

    public CVCPrincipal getAltCAReference() {
        String str = this.altCaReference;
        if (str == null) {
            return null;
        }
        return new CVCPrincipal(str);
    }

    public CVCPrincipal getCAReference() {
        String str = this.caReference;
        if (str == null) {
            return null;
        }
        return new CVCPrincipal(str);
    }

    @Override // org.jmrtd.lds.AbstractLDSFile, org.jmrtd.lds.LDSElement
    public /* bridge */ /* synthetic */ byte[] getEncoded() {
        return super.getEncoded();
    }

    public short getFID() {
        return this.fid;
    }

    @Override // org.jmrtd.lds.LDSFile
    public int getLength() {
        return 36;
    }

    public int hashCode() {
        int iHashCode = this.caReference.hashCode() * 11;
        String str = this.altCaReference;
        return iHashCode + (str != null ? str.hashCode() * 13 : 0) + 5;
    }

    @Override // org.jmrtd.lds.AbstractLDSFile
    public void readObject(InputStream inputStream) throws IOException {
        DataInputStream dataInputStream = new DataInputStream(inputStream);
        int i = dataInputStream.read();
        if (i != 66) {
            throw new IllegalArgumentException("Wrong tag, expected " + Integer.toHexString(66) + ", found " + Integer.toHexString(i));
        }
        int i2 = dataInputStream.read();
        if (i2 > 16) {
            throw new IllegalArgumentException("Wrong length");
        }
        byte[] bArr = new byte[i2];
        dataInputStream.readFully(bArr);
        this.caReference = new String(bArr);
        int i3 = dataInputStream.read();
        if (i3 != 0 && i3 != -1) {
            if (i3 != 66) {
                throw new IllegalArgumentException("Wrong tag");
            }
            int i4 = dataInputStream.read();
            if (i4 > 16) {
                throw new IllegalArgumentException("Wrong length");
            }
            byte[] bArr2 = new byte[i4];
            dataInputStream.readFully(bArr2);
            this.altCaReference = new String(bArr2);
            i3 = dataInputStream.read();
        }
        while (i3 != -1) {
            if (i3 != 0) {
                throw new IllegalArgumentException("Bad file padding");
            }
            i3 = dataInputStream.read();
        }
    }

    public String toString() {
        return "CA reference: \"" + this.caReference + "\"" + (this.altCaReference != null ? ", Alternative CA reference: " + this.altCaReference : "");
    }

    public CVCAFile(short s, InputStream inputStream) throws IOException {
        this.caReference = null;
        this.altCaReference = null;
        this.fid = s;
        readObject(inputStream);
    }

    @Override // org.jmrtd.lds.AbstractLDSFile
    public void writeObject(OutputStream outputStream) throws IOException {
        byte[] bArr = new byte[36];
        bArr[0] = CAR_TAG;
        bArr[1] = (byte) this.caReference.length();
        System.arraycopy(this.caReference.getBytes(), 0, bArr, 2, bArr[1]);
        String str = this.altCaReference;
        if (str != null) {
            int i = bArr[1] + 2;
            bArr[i] = CAR_TAG;
            int i2 = i + 1;
            bArr[i2] = (byte) str.length();
            System.arraycopy(this.altCaReference.getBytes(), 0, bArr, i + 2, bArr[i2]);
        }
        outputStream.write(bArr);
    }

    public CVCAFile(String str, String str2) {
        this((short) 284, str, str2);
    }

    public CVCAFile(short s, String str, String str2) {
        this.caReference = null;
        this.altCaReference = null;
        if (str != null && str.length() <= 16 && (str2 == null || str2.length() <= 16)) {
            this.fid = s;
            this.caReference = str;
            this.altCaReference = str2;
            return;
        }
        throw new IllegalArgumentException();
    }

    public CVCAFile(short s, String str) {
        this(s, str, null);
    }
}
