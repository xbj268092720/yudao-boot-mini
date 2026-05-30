package cn.iocoder.yudao.module.social.trade.application;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.module.social.dal.dataobject.SocialGiftCatalogDO;
import cn.iocoder.yudao.module.social.dal.dataobject.SocialGiftEventDO;
import cn.iocoder.yudao.module.social.dal.mysql.SocialGiftEventMapper;
import cn.iocoder.yudao.module.social.service.SocialGiftCatalogService;
import cn.iocoder.yudao.module.social.service.SocialGiftService;
import cn.iocoder.yudao.module.social.service.SocialRoomEventService;
import cn.iocoder.yudao.module.social.trade.api.SocialGiftTradeFacade;
import cn.iocoder.yudao.module.social.trade.api.dto.SocialGiftCatalogDTO;
import cn.iocoder.yudao.module.social.trade.api.dto.SocialGiftCatalogUpsertRequest;
import cn.iocoder.yudao.module.social.trade.api.dto.SocialGiftEventDTO;
import cn.iocoder.yudao.module.social.trade.api.dto.SocialGiftSendCommand;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class SocialGiftTradeFacadeImpl implements SocialGiftTradeFacade {

    @Resource
    private SocialGiftCatalogService socialGiftCatalogService;
    @Resource
    private SocialGiftService socialGiftService;
    @Resource
    private SocialRoomEventService socialRoomEventService;
    @Resource
    private SocialGiftEventMapper socialGiftEventMapper;

    @Override
    public List<SocialGiftCatalogDTO> listOnlineGifts() {
        return socialGiftCatalogService.listOnline().stream().map(this::toGiftCatalogDto).collect(Collectors.toList());
    }

    @Override
    public Long sendGift(SocialGiftSendCommand command) {
        SocialGiftService.GiftSendResult result = socialGiftService.sendGift(command.getUserId(), command.getRoomId(),
                command.getReceiverUserId(), command.getGiftCode(), command.getGiftName(), command.getGiftCount());
        socialRoomEventService.broadcastGift(command.getRoomId(), new SocialRoomEventService.GiftBroadcast(
                result.getEventId(),
                result.getRoomId(),
                result.getSenderUserId(),
                result.getSenderNickname(),
                result.getReceiverUserId(),
                result.getReceiverNickname(),
                result.getGiftCode(),
                result.getGiftName(),
                result.getGiftCount(),
                result.getCreatedAt()));
        return result.getEventId();
    }

    @Override
    public PageResult<SocialGiftCatalogDTO> pageGifts(Integer pageNo, Integer pageSize, String name, Integer status) {
        PageResult<SocialGiftCatalogDO> result = socialGiftCatalogService.page(pageNo, pageSize, name, status);
        return new PageResult<>(result.getList().stream().map(this::toGiftCatalogDto).collect(Collectors.toList()), result.getTotal());
    }

    @Override
    public Long createGift(SocialGiftCatalogUpsertRequest request) {
        SocialGiftCatalogDO data = new SocialGiftCatalogDO();
        data.setName(request.getName());
        data.setGiftCode(request.getGiftCode());
        data.setPriceCent(request.getPriceCent());
        data.setEffectKey(request.getEffectKey());
        data.setStatus(request.getStatus());
        return socialGiftCatalogService.create(data);
    }

    @Override
    public void updateGift(SocialGiftCatalogUpsertRequest request) {
        SocialGiftCatalogDO data = new SocialGiftCatalogDO();
        data.setId(request.getId());
        data.setName(request.getName());
        data.setGiftCode(request.getGiftCode());
        data.setPriceCent(request.getPriceCent());
        data.setEffectKey(request.getEffectKey());
        data.setStatus(request.getStatus());
        socialGiftCatalogService.update(data);
    }

    @Override
    public PageResult<SocialGiftEventDTO> pageGiftRecords(Integer pageNo, Integer pageSize) {
        List<SocialGiftEventDO> all = socialGiftEventMapper.selectList();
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
        return new PageResult<>(all.subList(start, end).stream().map(this::toGiftEventDto).collect(Collectors.toList()), (long) all.size());
    }

    private SocialGiftCatalogDTO toGiftCatalogDto(SocialGiftCatalogDO data) {
        SocialGiftCatalogDTO dto = new SocialGiftCatalogDTO();
        dto.setId(data.getId());
        dto.setName(data.getName());
        dto.setGiftCode(data.getGiftCode());
        dto.setPriceCent(data.getPriceCent());
        dto.setEffectKey(data.getEffectKey());
        dto.setStatus(data.getStatus());
        return dto;
    }

    private SocialGiftEventDTO toGiftEventDto(SocialGiftEventDO data) {
        SocialGiftEventDTO dto = new SocialGiftEventDTO();
        dto.setId(data.getId());
        dto.setRoomId(data.getRoomId());
        dto.setSenderUserId(data.getSenderUserId());
        dto.setSenderNickname(data.getSenderNickname());
        dto.setReceiverUserId(data.getReceiverUserId());
        dto.setReceiverNickname(data.getReceiverNickname());
        dto.setGiftCode(data.getGiftCode());
        dto.setGiftName(data.getGiftName());
        dto.setGiftCount(data.getGiftCount());
        dto.setAssetStatus(data.getAssetStatus());
        dto.setCreateTime(data.getCreateTime());
        return dto;
    }
}
