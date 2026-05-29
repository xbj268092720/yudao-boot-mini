package cn.iocoder.yudao.module.social.dal.mysql;

import cn.iocoder.yudao.framework.mybatis.core.mapper.BaseMapperX;
import cn.iocoder.yudao.framework.mybatis.core.query.LambdaQueryWrapperX;
import cn.iocoder.yudao.module.social.dal.dataobject.SocialRelationshipDO;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface SocialRelationshipMapper extends BaseMapperX<SocialRelationshipDO> {

    default SocialRelationshipDO selectByPair(Long userId, Long targetUserId) {
        return selectOne(new LambdaQueryWrapperX<SocialRelationshipDO>()
                .eq(SocialRelationshipDO::getUserId, userId)
                .eq(SocialRelationshipDO::getTargetUserId, targetUserId));
    }

    default List<SocialRelationshipDO> selectByUserId(Long userId) {
        return selectList(new LambdaQueryWrapperX<SocialRelationshipDO>()
                .eq(SocialRelationshipDO::getUserId, userId)
                .orderByDesc(SocialRelationshipDO::getId));
    }
}
