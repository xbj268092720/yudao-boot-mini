package cn.iocoder.yudao.module.social.trade.api;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.module.social.trade.api.dto.SocialGiftCatalogDTO;
import cn.iocoder.yudao.module.social.trade.api.dto.SocialGiftCatalogUpsertRequest;
import cn.iocoder.yudao.module.social.trade.api.dto.SocialGiftEventDTO;
import cn.iocoder.yudao.module.social.trade.api.dto.SocialGiftSendCommand;

import java.util.List;

public interface SocialGiftTradeFacade {

    List<SocialGiftCatalogDTO> listOnlineGifts();

    Long sendGift(SocialGiftSendCommand command);

    PageResult<SocialGiftCatalogDTO> pageGifts(Integer pageNo, Integer pageSize, String name, Integer status);

    Long createGift(SocialGiftCatalogUpsertRequest request);

    void updateGift(SocialGiftCatalogUpsertRequest request);

    PageResult<SocialGiftEventDTO> pageGiftRecords(Integer pageNo, Integer pageSize);
}
