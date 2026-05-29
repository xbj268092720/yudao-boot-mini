package net.sf.scuba.smartcards;

/* loaded from: classes3.dex */
public class CardServiceException extends Exception {
    public static final int SW_NONE = -1;
    public static final long serialVersionUID = 4489156194716970879L;
    public byte[] nfcApdu;
    public final int sw;
    public int type;

    public CardServiceException(String str) {
        this(str, -1);
    }

    public static String statusWordToString(short s) {
        StringBuilder sb;
        int i;
        switch (s) {
            case -28672:
                return "NO ERROR";
            case 25218:
                return "END OF FILE";
            case 25223:
                return "LESS DATA RESPONDED THAN REQUESTED";
            case 26368:
                return "WRONG LENGTH";
            case 27033:
                return "APPLET SELECT FAILED";
            case 27073:
                return "KEY USAGE ERROR";
            case 27270:
                return "INCORRECT P1P2";
            case 27272:
                return "KEY NOT FOUND";
            case 27392:
                return "WRONG P1P2";
            case 27904:
                return "INS NOT SUPPORTED";
            case 28160:
                return "CLA NOT SUPPORTED";
            case 28416:
                return "UNKNOWN";
            case 28671:
                return "CARD TERMINATED";
            default:
                switch (s) {
                    case 26753:
                        return "LOGICAL CHANNEL NOT SUPPORTED";
                    case 26754:
                        return "SECURE MESSAGING NOT SUPPORTED";
                    case 26755:
                        return "LAST COMMAND EXPECTED";
                    default:
                        switch (s) {
                            case 27010:
                                return "SECURITY STATUS NOT SATISFIED";
                            case 27011:
                                return "FILE INVALID";
                            case 27012:
                                return "DATA INVALID";
                            case 27013:
                                return "CONDITIONS NOT SATISFIED";
                            case 27014:
                                return "COMMAND NOT ALLOWED";
                            case 27015:
                                return "EXPECTED SM DATA OBJECTS MISSING";
                            case 27016:
                                return "SM DATA OBJECTS INCORRECT";
                            default:
                                switch (s) {
                                    case 27264:
                                        return "WRONG DATA or FILEHEADER INCONSISTENT";
                                    case 27265:
                                        return "FUNC NOT SUPPORTED";
                                    case 27266:
                                        return "FILE NOT FOUND";
                                    case 27267:
                                        return "RECORD NOT FOUND";
                                    case 27268:
                                        return "OUT OF MEMORY or FILE FULL";
                                    default:
                                        int i2 = 65280 & s;
                                        if (i2 == 24832) {
                                            sb = new StringBuilder("BYTES REMAINING ");
                                        } else {
                                            if (i2 != 27648) {
                                                if ((65520 & s) != 25536) {
                                                    return "Unknown";
                                                }
                                                sb = new StringBuilder("NON VOLATILE MEMORY CHANGED COUNT ");
                                                i = s & 15;
                                                return sb.append(Integer.toString(i)).toString();
                                            }
                                            sb = new StringBuilder("CORRECT LENGTH ");
                                        }
                                        i = s & 255;
                                        return sb.append(Integer.toString(i)).toString();
                                }
                        }
                }
        }
    }

    @Override // java.lang.Throwable
    public String getMessage() {
        return this.sw == -1 ? super.getMessage() : super.getMessage() + " (SW = 0x" + Integer.toHexString(this.sw).toUpperCase() + ": " + statusWordToString((short) this.sw) + ")";
    }

    public byte[] getNfcApdu() {
        return this.nfcApdu;
    }

    public int getSW() {
        return this.sw;
    }

    public int getType() {
        return this.type;
    }

    public String geteIDMessage() {
        StringBuilder sb = new StringBuilder();
        try {
            sb.append("sw : " + Integer.toHexString(this.sw).toUpperCase());
            sb.append("             sw message : " + statusWordToString((short) this.sw));
        } catch (Exception unused) {
        }
        return sb.toString();
    }

    public void setNfcApdu(byte[] bArr) {
        this.nfcApdu = bArr;
    }

    public void setType(int i) {
        this.type = i;
    }

    public CardServiceException(String str, byte[] bArr) {
        this(str, -1);
        this.nfcApdu = bArr;
    }

    public static int getSW(Throwable th) {
        if (th instanceof CardServiceException) {
            return ((CardServiceException) th).getSW();
        }
        return -1;
    }

    public CardServiceException(String str, int i) {
        super(str);
        this.type = -1;
        this.sw = i;
    }

    public CardServiceException(String str, Throwable th) {
        this(str, th, getSW(th));
    }

    public CardServiceException(String str, Throwable th, int i) {
        super(str, th);
        this.type = -1;
        this.sw = i;
    }
}
