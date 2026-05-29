package cn.iocoder.yudao.module.social.service;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

@Service
public class SocialFeatureToggleService {

    @Value("${social.rtc.real-enabled:false}")
    private boolean rtcRealEnabled;

    @Value("${social.gift.enabled:false}")
    private boolean giftEnabled;

    @Value("${social.chat.audit-enabled:false}")
    private boolean chatAuditEnabled;

    @Value("${social.room.operation-enabled:false}")
    private boolean roomOperationEnabled;

    public boolean isRtcRealEnabled() {
        return rtcRealEnabled;
    }

    public boolean isGiftEnabled() {
        return giftEnabled;
    }

    public boolean isChatAuditEnabled() {
        return chatAuditEnabled;
    }

    public boolean isRoomOperationEnabled() {
        return roomOperationEnabled;
    }


    @Value("${social.payment.mock-enabled:true}")
    private boolean paymentMockEnabled;

    @Value("${social.wallet.enabled:false}")
    private boolean walletEnabled;

    public boolean isPaymentMockEnabled() {
        return paymentMockEnabled;
    }

    public boolean isWalletEnabled() {
        return walletEnabled;
    }
}

