package org.jmrtd.protocol;

import com.alibaba.fastjson.asm.Opcodes;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.math.BigInteger;
import java.util.logging.Level;
import java.util.logging.Logger;
import net.sf.scuba.smartcards.APDUWrapper;
import net.sf.scuba.smartcards.CardService;
import net.sf.scuba.smartcards.CardServiceException;
import net.sf.scuba.smartcards.CommandAPDU;
import net.sf.scuba.smartcards.ResponseAPDU;
import net.sf.scuba.tlv.TLVUtil;
import org.jmrtd.APDULevelEACCACapable;
import org.jmrtd.Util;

/* loaded from: classes3.dex */
public class EACCAAPDUSender implements APDULevelEACCACapable {
    public static final byte INS_BSI_GENERAL_AUTHENTICATE = -122;
    public static final Logger LOGGER = Logger.getLogger("org.jmrtd.protocol");
    public SecureMessagingAPDUSender secureMessagingSender;

    public EACCAAPDUSender(CardService cardService) {
        this.secureMessagingSender = new SecureMessagingAPDUSender(cardService);
    }

    @Override // org.jmrtd.APDULevelEACCACapable
    public synchronized byte[] sendGeneralAuthenticate(APDUWrapper aPDUWrapper, byte[] bArr, boolean z) {
        ResponseAPDU responseAPDUTransmit;
        responseAPDUTransmit = this.secureMessagingSender.transmit(aPDUWrapper, new CommandAPDU(z ? 0 : 16, -122, 0, 0, TLVUtil.wrapDO(124, bArr), 256));
        short sw = (short) responseAPDUTransmit.getSW();
        if (sw != -28672) {
            throw new CardServiceException("Sending general authenticate failed", sw);
        }
        return TLVUtil.unwrapDO(124, responseAPDUTransmit.getData());
    }

    @Override // org.jmrtd.APDULevelEACCACapable
    public synchronized byte[] sendInternalAuthenticate(APDUWrapper aPDUWrapper, byte[] bArr) {
        if (bArr != null) {
            if (bArr.length == 8) {
            }
        }
        throw new IllegalArgumentException("rndIFD wrong length");
        return this.secureMessagingSender.transmit(aPDUWrapper, new CommandAPDU(0, -120, 0, 0, bArr, 256)).getData();
    }

    @Override // org.jmrtd.APDULevelEACCACapable
    public synchronized void sendMSEKAT(APDUWrapper aPDUWrapper, byte[] bArr, byte[] bArr2) {
        byte[] bArr3 = new byte[bArr.length + (bArr2 != null ? bArr2.length : 0)];
        System.arraycopy(bArr, 0, bArr3, 0, bArr.length);
        if (bArr2 != null) {
            System.arraycopy(bArr2, 0, bArr3, bArr.length, bArr2.length);
        }
        short sw = (short) this.secureMessagingSender.transmit(aPDUWrapper, new CommandAPDU(0, 34, 65, Opcodes.IF_ACMPNE, bArr3)).getSW();
        if (sw != -28672) {
            throw new CardServiceException("Sending MSE KAT failed", sw);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x004a A[Catch: all -> 0x0078, TryCatch #0 {, blocks: (B:5:0x0007, B:7:0x000f, B:8:0x0022, B:12:0x0036, B:22:0x0070, B:23:0x0077, B:16:0x0065, B:11:0x002d, B:13:0x004a), top: B:27:0x0007, inners: #1 }] */
    @Override // org.jmrtd.APDULevelEACCACapable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public synchronized void sendMSESetATIntAuth(APDUWrapper aPDUWrapper, String str, BigInteger bigInteger) {
        ResponseAPDU responseAPDUTransmit;
        if (bigInteger != null) {
            if (bigInteger.compareTo(BigInteger.ZERO) >= 0) {
                byte[] oIDBytes = Util.toOIDBytes(str);
                byte[] bArrWrapDO = TLVUtil.wrapDO(132, Util.i2os(bigInteger));
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                try {
                    byteArrayOutputStream.write(oIDBytes);
                    byteArrayOutputStream.write(bArrWrapDO);
                    byteArrayOutputStream.close();
                } catch (IOException e) {
                    LOGGER.log(Level.WARNING, "Exception", (Throwable) e);
                }
                responseAPDUTransmit = this.secureMessagingSender.transmit(aPDUWrapper, new CommandAPDU(0, 34, 65, 164, byteArrayOutputStream.toByteArray()));
            } else {
                responseAPDUTransmit = this.secureMessagingSender.transmit(aPDUWrapper, new CommandAPDU(0, 34, 65, 164, Util.toOIDBytes(str)));
            }
            short sw = responseAPDUTransmit == null ? (short) -1 : (short) responseAPDUTransmit.getSW();
            if (sw != -28672) {
                throw new CardServiceException("Sending MSE AT failed", sw);
            }
        }
    }
}
