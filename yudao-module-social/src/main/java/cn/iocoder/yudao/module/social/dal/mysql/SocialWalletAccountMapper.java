package cn.iocoder.yudao.module.social.dal.mysql;

import cn.iocoder.yudao.framework.mybatis.core.mapper.BaseMapperX;
import cn.iocoder.yudao.module.social.dal.dataobject.SocialWalletAccountDO;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface SocialWalletAccountMapper extends BaseMapperX<SocialWalletAccountDO> {

    default SocialWalletAccountDO selectByUserId(Long userId) {
        return selectOne(SocialWalletAccountDO::getUserId, userId);
    }
}
