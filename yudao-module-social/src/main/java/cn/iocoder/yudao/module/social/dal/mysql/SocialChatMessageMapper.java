package cn.iocoder.yudao.module.social.dal.mysql;

import cn.iocoder.yudao.framework.mybatis.core.mapper.BaseMapperX;
import cn.iocoder.yudao.framework.mybatis.core.query.LambdaQueryWrapperX;
import cn.iocoder.yudao.module.social.dal.dataobject.SocialChatMessageDO;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface SocialChatMessageMapper extends BaseMapperX<SocialChatMessageDO> {

    default List<SocialChatMessageDO> selectLatestByRoomId(Long roomId, int size) {
        return selectList(new LambdaQueryWrapperX<SocialChatMessageDO>()
                .eq(SocialChatMessageDO::getRoomId, roomId)
                .orderByDesc(SocialChatMessageDO::getId)
                .last("LIMIT " + size));
    }
}
