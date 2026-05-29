package cn.iocoder.yudao.module.social.service;

import cn.iocoder.yudao.module.social.dal.dataobject.SocialPaymentOrderDO;
import cn.iocoder.yudao.module.social.dal.mysql.SocialPaymentOrderMapper;
import lombok.AllArgsConstructor;
import lombok.Data;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.annotation.Resource;
import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

import static cn.iocoder.yudao.framework.common.exception.util.ServiceExceptionUtil.exception;
import static cn.iocoder.yudao.module.social.enums.ErrorCodeConstants.*;

@Service
public class SocialPaymentMockService {

    @Resource
    private SocialPaymentOrderMapper paymentOrderMapper;
    @Resource
    private SocialWalletService walletService;
    @Resource
    private SocialFeatureToggleService featureToggleService;
    @Resource
    private SocialRiskControlService riskControlService;
    @Resource
    private SocialActivityService activityService;

    @Transactional(rollbackFor = Exception.class)
    public CreateOrderResult createOrder(Long userId, String currencyType, Long amount, String idempotencyKey) {
        if (!featureToggleService.isPaymentMockEnabled()) {
            throw exception(SOCIAL_PAYMENT_MOCK_DISABLED);
        }
        if (amount == null || amount <= 0) {
            throw exception(SOCIAL_PAYMENT_AMOUNT_INVALID);
        }
        if (!riskControlService.allowPayment(userId, amount)) {
            throw exception(SOCIAL_GIFT_RATE_LIMITED);
        }
        SocialPaymentOrderDO existing = paymentOrderMapper.selectByUserIdAndIdempotencyKey(userId, idempotencyKey);
        if (existing != null) {
            return new CreateOrderResult(existing.getOrderNo(), existing.getStatus(), existing.getProvider(), existing.getAmount(), existing.getCurrencyType());
        }

        SocialPaymentOrderDO order = new SocialPaymentOrderDO();
        order.setOrderNo("MOCK" + System.currentTimeMillis() + Math.abs(UUID.randomUUID().hashCode() % 10000));
        order.setUserId(userId);
        order.setCurrencyType(currencyType == null ? "DIAMOND" : currencyType.toUpperCase());
        order.setAmount(amount);
        order.setProvider("mock");
        order.setStatus("PENDING");
        order.setIdempotencyKey(idempotencyKey);
        paymentOrderMapper.insert(order);
        return new CreateOrderResult(order.getOrderNo(), order.getStatus(), order.getProvider(), order.getAmount(), order.getCurrencyType());
    }

    @Transactional(rollbackFor = Exception.class)
    public CallbackResult callback(String orderNo, String providerOrderId, String status, String failReason) {
        if (!featureToggleService.isPaymentMockEnabled()) {
            throw exception(SOCIAL_PAYMENT_MOCK_DISABLED);
        }
        SocialPaymentOrderDO order = paymentOrderMapper.selectByOrderNo(orderNo);
        if (order == null) {
            throw exception(SOCIAL_PAYMENT_ORDER_NOT_FOUND);
        }
        if (order.getProviderOrderId() != null && providerOrderId != null && !providerOrderId.equals(order.getProviderOrderId())) {
            throw exception(SOCIAL_IDEMPOTENCY_CONFLICT);
        }
        if (providerOrderId != null) {
            SocialPaymentOrderDO duplicated = paymentOrderMapper.selectByProviderOrderId(providerOrderId);
            if (duplicated != null && !duplicated.getId().equals(order.getId())) {
                throw exception(SOCIAL_ORDER_DUPLICATED);
            }
        }

        String normalized = status == null ? "SUCCESS" : status.toUpperCase();
        if (!"PENDING".equals(order.getStatus())) {
            return new CallbackResult(order.getOrderNo(), order.getStatus(), order.getProviderOrderId(), false);
        }

        order.setProviderOrderId(providerOrderId);
        if ("SUCCESS".equals(normalized)) {
            order.setStatus("SUCCESS");
            order.setPaidAt(LocalDateTime.now());
            walletService.credit(order.getUserId(), order.getCurrencyType(), order.getAmount(),
                    "PAYMENT_RECHARGE", order.getOrderNo(), order.getIdempotencyKey(), "mock payment success");
            activityService.grantRechargeReward(order.getUserId(), order.getOrderNo(), 10L);
        } else if ("FAILED".equals(normalized)) {
            order.setStatus("FAILED");
            order.setFailReason(failReason == null ? "mock failed" : failReason);
        } else {
            order.setStatus("CLOSED");
            order.setFailReason(failReason == null ? "mock closed" : failReason);
        }
        paymentOrderMapper.updateById(order);
        return new CallbackResult(order.getOrderNo(), order.getStatus(), order.getProviderOrderId(), true);
    }

    public List<SocialPaymentOrderDO> listRecent(Integer limit) {
        return paymentOrderMapper.selectRecent(limit);
    }

    public SocialPaymentOrderDO getUserOrder(Long userId, String orderNo) {
        SocialPaymentOrderDO order = paymentOrderMapper.selectByUserIdAndOrderNo(userId, orderNo);
        if (order == null) {
            throw exception(SOCIAL_PAYMENT_ORDER_NOT_FOUND);
        }
        return order;
    }

    @Data
    @AllArgsConstructor
    public static class CreateOrderResult {
        private String orderNo;
        private String status;
        private String provider;
        private Long amount;
        private String currencyType;
    }

    @Data
    @AllArgsConstructor
    public static class CallbackResult {
        private String orderNo;
        private String status;
        private String providerOrderId;
        private boolean updated;
    }
}
