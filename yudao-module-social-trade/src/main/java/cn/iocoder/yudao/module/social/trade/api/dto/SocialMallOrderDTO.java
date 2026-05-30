package cn.iocoder.yudao.module.social.trade.api.dto;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class SocialMallOrderDTO {

    private Long id;
    private String orderNo;
    private Long userId;
    private Long productId;
    private String productCode;
    private String productName;
    private String currencyType;
    private Long amount;
    private Integer quantity;
    private String status;
    private String idempotencyKey;
    private LocalDateTime createTime;
}
