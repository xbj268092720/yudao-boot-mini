package cn.iocoder.yudao.module.social.dal.mysql;

import cn.iocoder.yudao.framework.mybatis.core.mapper.BaseMapperX;
import cn.iocoder.yudao.framework.mybatis.core.query.LambdaQueryWrapperX;
import cn.iocoder.yudao.module.social.dal.dataobject.SocialPaymentOrderDO;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface SocialPaymentOrderMapper extends BaseMapperX<SocialPaymentOrderDO> {

    default SocialPaymentOrderDO selectByUserIdAndIdempotencyKey(Long userId, String idempotencyKey) {
        return selectOne(new LambdaQueryWrapperX<SocialPaymentOrderDO>()
                .eq(SocialPaymentOrderDO::getUserId, userId)
                .eq(SocialPaymentOrderDO::getIdempotencyKey, idempotencyKey));
    }

    default SocialPaymentOrderDO selectByOrderNo(String orderNo) {
        return selectOne(SocialPaymentOrderDO::getOrderNo, orderNo);
    }

    default SocialPaymentOrderDO selectByUserIdAndOrderNo(Long userId, String orderNo) {
        return selectOne(new LambdaQueryWrapperX<SocialPaymentOrderDO>()
                .eq(SocialPaymentOrderDO::getUserId, userId)
                .eq(SocialPaymentOrderDO::getOrderNo, orderNo));
    }

    default SocialPaymentOrderDO selectByProviderOrderId(String providerOrderId) {
        return selectOne(SocialPaymentOrderDO::getProviderOrderId, providerOrderId);
    }

    default List<SocialPaymentOrderDO> selectRecent(Integer limit) {
        return selectList(new LambdaQueryWrapperX<SocialPaymentOrderDO>()
                .orderByDesc(SocialPaymentOrderDO::getId)
                .last("LIMIT " + (limit == null || limit < 1 ? 20 : limit)));
    }
}
