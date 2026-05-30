package cn.iocoder.yudao.module.social.ops.api.dto;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class SocialPaymentOrderDTO {

    private Long id;
    private String orderNo;
    private Long userId;
    private String currencyType;
    private Long amount;
    private String provider;
    private String status;
    private String idempotencyKey;
    private String providerOrderId;
    private LocalDateTime paidAt;
    private String failReason;
    private LocalDateTime createTime;
}
