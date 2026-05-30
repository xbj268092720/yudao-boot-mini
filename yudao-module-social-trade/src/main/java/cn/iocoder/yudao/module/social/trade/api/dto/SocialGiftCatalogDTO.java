package cn.iocoder.yudao.module.social.trade.api.dto;

import lombok.Data;

@Data
public class SocialGiftCatalogDTO {

    private Long id;
    private String name;
    private String giftCode;
    private Long priceCent;
    private String effectKey;
    private Integer status;
}
