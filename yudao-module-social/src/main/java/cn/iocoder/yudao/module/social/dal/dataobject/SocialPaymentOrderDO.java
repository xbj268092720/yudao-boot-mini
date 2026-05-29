package cn.iocoder.yudao.module.social.dal.dataobject;

import cn.iocoder.yudao.framework.tenant.core.db.TenantBaseDO;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.time.LocalDateTime;

@TableName("social_payment_order")
@Data
@EqualsAndHashCode(callSuper = true)
public class SocialPaymentOrderDO extends TenantBaseDO {

    @TableId(type = IdType.AUTO)
    private Long id;

    private String orderNo;

    private Long userId;

    private String currencyType;

    private Long amount;

    private String provider;

    private String status;

    private String idempotencyKey;

    private String providerOrderId;

    private LocalDateTime paidAt;

    private String failReason;
}
