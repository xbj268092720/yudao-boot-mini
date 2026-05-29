package cn.iocoder.yudao.module.social.dal.mysql;

import cn.iocoder.yudao.framework.mybatis.core.mapper.BaseMapperX;
import cn.iocoder.yudao.framework.mybatis.core.query.LambdaQueryWrapperX;
import cn.iocoder.yudao.module.social.dal.dataobject.SocialActivityRewardDO;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface SocialActivityRewardMapper extends BaseMapperX<SocialActivityRewardDO> {

    default List<SocialActivityRewardDO> selectByUserId(Long userId, Integer limit) {
        return selectList(new LambdaQueryWrapperX<SocialActivityRewardDO>()
                .eq(SocialActivityRewardDO::getUserId, userId)
                .orderByDesc(SocialActivityRewardDO::getId)
                .last("LIMIT " + (limit == null || limit < 1 ? 20 : limit)));
    }
}
