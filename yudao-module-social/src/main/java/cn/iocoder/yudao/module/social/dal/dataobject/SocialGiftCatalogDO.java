package cn.iocoder.yudao.module.social.dal.dataobject;

import cn.iocoder.yudao.framework.tenant.core.db.TenantBaseDO;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import lombok.EqualsAndHashCode;

@TableName("social_gift_catalog")
@Data
@EqualsAndHashCode(callSuper = true)
public class SocialGiftCatalogDO extends TenantBaseDO {

    @TableId(type = IdType.AUTO)
    private Long id;
    private String name;
    private String giftCode;
    private Long priceCent;
    private String effectKey;
    private Integer status;
}

