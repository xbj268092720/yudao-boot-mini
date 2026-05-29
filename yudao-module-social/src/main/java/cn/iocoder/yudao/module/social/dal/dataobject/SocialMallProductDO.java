package cn.iocoder.yudao.module.social.dal.dataobject;

import cn.iocoder.yudao.framework.tenant.core.db.TenantBaseDO;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import lombok.EqualsAndHashCode;

@TableName("social_mall_product")
@Data
@EqualsAndHashCode(callSuper = true)
public class SocialMallProductDO extends TenantBaseDO {

    @TableId(type = IdType.AUTO)
    private Long id;
    private String productType;
    private String productCode;
    private String productName;
    private String currencyType;
    private Long price;
    private Integer status;
}
