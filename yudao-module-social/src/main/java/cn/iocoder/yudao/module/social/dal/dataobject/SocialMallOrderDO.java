package cn.iocoder.yudao.module.social.dal.dataobject;

import cn.iocoder.yudao.framework.tenant.core.db.TenantBaseDO;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import lombok.EqualsAndHashCode;

@TableName("social_mall_order")
@Data
@EqualsAndHashCode(callSuper = true)
public class SocialMallOrderDO extends TenantBaseDO {

    @TableId(type = IdType.AUTO)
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
}
