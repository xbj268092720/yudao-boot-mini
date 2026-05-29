package cn.iocoder.yudao.module.social.dal.mysql;

import cn.iocoder.yudao.framework.mybatis.core.mapper.BaseMapperX;
import cn.iocoder.yudao.framework.mybatis.core.query.LambdaQueryWrapperX;
import cn.iocoder.yudao.module.social.dal.dataobject.SocialWalletRecordDO;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface SocialWalletRecordMapper extends BaseMapperX<SocialWalletRecordDO> {

    default List<SocialWalletRecordDO> selectByUserId(Long userId, Integer limit) {
        return selectList(new LambdaQueryWrapperX<SocialWalletRecordDO>()
                .eq(SocialWalletRecordDO::getUserId, userId)
                .orderByDesc(SocialWalletRecordDO::getId)
                .last("LIMIT " + (limit == null || limit < 1 ? 20 : limit)));
    }

    default SocialWalletRecordDO selectByUserIdAndIdempotencyKey(Long userId, String idempotencyKey) {
        return selectOne(new LambdaQueryWrapperX<SocialWalletRecordDO>()
                .eq(SocialWalletRecordDO::getUserId, userId)
                .eq(SocialWalletRecordDO::getIdempotencyKey, idempotencyKey));
    }
}
