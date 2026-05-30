package cn.iocoder.yudao.module.social.service;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.module.social.dal.dataobject.SocialRoomDO;
import cn.iocoder.yudao.module.social.dal.dataobject.SocialRoomTemplateDO;
import cn.iocoder.yudao.module.social.dal.dataobject.SocialSpaceTemplateDO;
import cn.iocoder.yudao.module.social.dal.mysql.SocialRoomMapper;
import cn.iocoder.yudao.module.social.dal.mysql.SocialRoomTemplateMapper;
import cn.iocoder.yudao.module.social.dal.mysql.SocialSpaceTemplateMapper;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.Collections;
import java.util.List;

@Service
public class SocialAdminConfigService {

    @Resource
    private SocialRoomMapper roomMapper;
    @Resource
    private SocialRoomTemplateMapper roomTemplateMapper;
    @Resource
    private SocialSpaceTemplateMapper spaceTemplateMapper;

    public PageResult<SocialRoomDO> pageRooms(Integer pageNo, Integer pageSize) {
        return paginate(roomMapper.selectList(), pageNo, pageSize);
    }

    public Long createRoom(SocialRoomDO req) {
        roomMapper.insert(req);
        return req.getId();
    }

    public void updateRoom(SocialRoomDO req) {
        roomMapper.updateById(req);
    }

    public PageResult<SocialRoomTemplateDO> pageRoomTemplates(Integer pageNo, Integer pageSize) {
        return paginate(roomTemplateMapper.selectList(), pageNo, pageSize);
    }

    public Long createRoomTemplate(SocialRoomTemplateDO req) {
        roomTemplateMapper.insert(req);
        return req.getId();
    }

    public void updateRoomTemplate(SocialRoomTemplateDO req) {
        roomTemplateMapper.updateById(req);
    }

    public void deleteRoomTemplate(Long id) {
        roomTemplateMapper.deleteById(id);
    }

    public PageResult<SocialSpaceTemplateDO> pageSpaceTemplates(Integer pageNo, Integer pageSize) {
        return paginate(spaceTemplateMapper.selectList(), pageNo, pageSize);
    }

    public Long createSpaceTemplate(SocialSpaceTemplateDO req) {
        spaceTemplateMapper.insert(req);
        return req.getId();
    }

    public void updateSpaceTemplate(SocialSpaceTemplateDO req) {
        spaceTemplateMapper.updateById(req);
    }

    private <T> PageResult<T> paginate(List<T> all, Integer pageNo, Integer pageSize) {
        if (all == null || all.isEmpty()) {
            return new PageResult<>(Collections.emptyList(), 0L);
        }
        int safePageNo = pageNo == null || pageNo < 1 ? 1 : pageNo;
        int safePageSize = pageSize == null || pageSize < 1 ? 10 : pageSize;
        int start = (safePageNo - 1) * safePageSize;
        if (start >= all.size()) {
            return new PageResult<>(Collections.emptyList(), (long) all.size());
        }
        int end = Math.min(start + safePageSize, all.size());
        return new PageResult<>(all.subList(start, end), (long) all.size());
    }
}
