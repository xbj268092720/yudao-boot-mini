package cn.iocoder.yudao.module.social.trade.api.dto;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class SocialWalletRecordDTO {

    private Long id;
    private Long userId;
    private String currencyType;
    private String recordType;
    private Long amount;
    private Long balanceAfter;
    private String bizType;
    private String bizId;
    private String idempotencyKey;
    private String remark;
    private LocalDateTime createTime;
}
