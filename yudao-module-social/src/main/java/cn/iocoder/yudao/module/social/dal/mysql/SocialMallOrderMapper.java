package cn.iocoder.yudao.module.social.dal.mysql;

import cn.iocoder.yudao.framework.mybatis.core.mapper.BaseMapperX;
import cn.iocoder.yudao.framework.mybatis.core.query.LambdaQueryWrapperX;
import cn.iocoder.yudao.module.social.dal.dataobject.SocialMallOrderDO;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface SocialMallOrderMapper extends BaseMapperX<SocialMallOrderDO> {

    default SocialMallOrderDO selectByUserIdAndIdempotencyKey(Long userId, String idempotencyKey) {
        return selectOne(new LambdaQueryWrapperX<SocialMallOrderDO>()
                .eq(SocialMallOrderDO::getUserId, userId)
                .eq(SocialMallOrderDO::getIdempotencyKey, idempotencyKey));
    }

    default List<SocialMallOrderDO> selectRecent(Integer limit) {
        return selectList(new LambdaQueryWrapperX<SocialMallOrderDO>()
                .orderByDesc(SocialMallOrderDO::getId)
                .last("LIMIT " + (limit == null || limit < 1 ? 20 : limit)));
    }
}
