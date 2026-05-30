package cn.iocoder.yudao.module.social.ops.api.dto;

import lombok.Data;

@Data
public class SocialPaymentCreateOrderResponse {

    private String orderNo;
    private String status;
    private String provider;
    private Long amount;
    private String currencyType;
}
