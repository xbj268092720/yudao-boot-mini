package com.eidlink.idocr.e;

import com.eidlink.idocr.sdk.listener.EidLinkReadCardCallBack;
import net.sf.scuba.smartcards.APDUEvent;
import net.sf.scuba.smartcards.CardService;
import net.sf.scuba.smartcards.CardServiceException;
import net.sf.scuba.smartcards.CommandAPDU;
import net.sf.scuba.smartcards.ResponseAPDU;

/* compiled from: EIDReadCardService.java */
/* loaded from: classes.dex */
public class t extends CardService {
    public EidLinkReadCardCallBack a;
    public int b = 0;

    public t(EidLinkReadCardCallBack eidLinkReadCardCallBack) {
        this.a = eidLinkReadCardCallBack;
    }

    @Override // net.sf.scuba.smartcards.CardService
    public void close() {
    }

    @Override // net.sf.scuba.smartcards.CardService
    public byte[] getATR() {
        return new byte[0];
    }

    @Override // net.sf.scuba.smartcards.CardService
    public boolean isConnectionLost(Exception exc) {
        return false;
    }

    @Override // net.sf.scuba.smartcards.CardService
    public boolean isOpen() {
        return true;
    }

    @Override // net.sf.scuba.smartcards.CardService
    public void open() {
    }

    @Override // net.sf.scuba.smartcards.CardService
    public ResponseAPDU transmit(CommandAPDU commandAPDU) throws CardServiceException {
        try {
            b0.a("TYDeviceApiService transmit  in :" + v.a(commandAPDU.getBytes()), b0.c);
            byte[] bArrTransmit = this.a.transmit(commandAPDU.getBytes());
            b0.a("TYDeviceApiService transmit out 1 :" + v.a(bArrTransmit), b0.c);
            if (v.a(bArrTransmit).contains("900000")) {
                byte[] bArr = new byte[bArrTransmit.length - 1];
                System.arraycopy(bArrTransmit, 0, bArr, 0, bArrTransmit.length - 1);
                bArrTransmit = bArr;
            }
            b0.a("TYDeviceApiService transmit out 2 :" + v.a(bArrTransmit), b0.c);
            if (bArrTransmit == null || bArrTransmit.length < 2) {
                throw new CardServiceException("Failed response");
            }
            ResponseAPDU responseAPDU = new ResponseAPDU(bArrTransmit);
            int i = this.b + 1;
            this.b = i;
            notifyExchangedAPDU(new APDUEvent(this, "eidlink", i, commandAPDU, responseAPDU));
            b0.a("  TYDeviceApiService transmit  end ", b0.c);
            return responseAPDU;
        } catch (Exception e) {
            b0.a(e);
            throw new CardServiceException(e.getMessage());
        }
    }
}
