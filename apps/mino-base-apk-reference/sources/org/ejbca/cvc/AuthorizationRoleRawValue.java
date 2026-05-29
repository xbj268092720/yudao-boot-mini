package org.ejbca.cvc;

/* loaded from: classes3.dex */
public class AuthorizationRoleRawValue implements AuthorizationRole {
    public static final String EXCEPTION_MSG = "Authorization Role object does not know its type/OID yet. This is a bug.";
    public final byte value;

    public AuthorizationRoleRawValue(byte b) {
        this.value = b;
    }

    @Override // org.ejbca.cvc.AuthorizationRole
    public byte getValue() {
        return this.value;
    }

    public boolean isAccreditationBodyDV() {
        throw new IllegalStateException(EXCEPTION_MSG);
    }

    public boolean isAuthenticationTerminal() {
        throw new IllegalStateException(EXCEPTION_MSG);
    }

    @Override // org.ejbca.cvc.AuthorizationRole
    public boolean isCVCA() {
        throw new IllegalStateException(EXCEPTION_MSG);
    }

    public boolean isCertificationServiceProviderDV() {
        throw new IllegalStateException(EXCEPTION_MSG);
    }

    public boolean isDV() {
        throw new IllegalStateException(EXCEPTION_MSG);
    }

    public boolean isDomesticDV() {
        throw new IllegalStateException(EXCEPTION_MSG);
    }

    public boolean isForeignDV() {
        throw new IllegalStateException(EXCEPTION_MSG);
    }

    public boolean isIS() {
        throw new IllegalStateException(EXCEPTION_MSG);
    }

    public boolean isSignatureTerminal() {
        throw new IllegalStateException(EXCEPTION_MSG);
    }

    @Override // org.ejbca.cvc.AuthorizationRole
    public String name() {
        throw new IllegalStateException(EXCEPTION_MSG);
    }
}
