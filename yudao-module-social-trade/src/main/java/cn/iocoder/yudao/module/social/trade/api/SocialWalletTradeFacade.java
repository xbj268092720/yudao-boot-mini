package cn.iocoder.yudao.module.social.trade.api;

import cn.iocoder.yudao.module.social.trade.api.dto.SocialWalletOverviewDTO;
import cn.iocoder.yudao.module.social.trade.api.dto.SocialWalletRecordDTO;

import java.util.List;

public interface SocialWalletTradeFacade {

    SocialWalletOverviewDTO overview(Long userId);

    List<SocialWalletRecordDTO> listRecords(Long userId, Integer limit);
}
