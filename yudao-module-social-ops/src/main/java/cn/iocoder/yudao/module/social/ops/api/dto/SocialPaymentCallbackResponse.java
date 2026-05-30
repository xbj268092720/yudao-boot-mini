package cn.iocoder.yudao.module.social.ops.api.dto;

import lombok.Data;

@Data
public class SocialPaymentCallbackResponse {

    private String orderNo;
    private String status;
    private String providerOrderId;
    private boolean updated;
}
