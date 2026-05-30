package cn.iocoder.yudao.module.social.trade.api.dto;

import lombok.Data;

@Data
public class SocialMallProductUpsertRequest {

    private Long id;
    private String productType;
    private String productCode;
    private String productName;
    private String currencyType;
    private Long price;
    private Integer status;
}
