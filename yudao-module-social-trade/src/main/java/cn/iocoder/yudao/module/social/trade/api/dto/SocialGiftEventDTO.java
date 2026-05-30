package cn.iocoder.yudao.module.social.trade.api.dto;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class SocialGiftEventDTO {

    private Long id;
    private Long roomId;
    private Long senderUserId;
    private String senderNickname;
    private Long receiverUserId;
    private String receiverNickname;
    private String giftCode;
    private String giftName;
    private Integer giftCount;
    private String assetStatus;
    private LocalDateTime createTime;
}
