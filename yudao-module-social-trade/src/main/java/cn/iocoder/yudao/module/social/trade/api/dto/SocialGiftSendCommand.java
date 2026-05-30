package cn.iocoder.yudao.module.social.trade.api.dto;

import lombok.Data;

@Data
public class SocialGiftSendCommand {

    private Long userId;
    private Long roomId;
    private Long receiverUserId;
    private String giftCode;
    private String giftName;
    private Integer giftCount;
}
