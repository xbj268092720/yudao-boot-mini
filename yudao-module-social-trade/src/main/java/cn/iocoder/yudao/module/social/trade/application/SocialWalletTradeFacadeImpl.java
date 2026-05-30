package cn.iocoder.yudao.module.social.trade.application;

import cn.iocoder.yudao.framework.common.exception.util.ServiceExceptionUtil;
import cn.iocoder.yudao.module.social.dal.dataobject.SocialWalletAccountDO;
import cn.iocoder.yudao.module.social.dal.dataobject.SocialWalletRecordDO;
import cn.iocoder.yudao.module.social.service.SocialFeatureToggleService;
import cn.iocoder.yudao.module.social.service.SocialWalletService;
import cn.iocoder.yudao.module.social.trade.api.SocialWalletTradeFacade;
import cn.iocoder.yudao.module.social.trade.api.dto.SocialWalletOverviewDTO;
import cn.iocoder.yudao.module.social.trade.api.dto.SocialWalletRecordDTO;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.List;
import java.util.stream.Collectors;

import static cn.iocoder.yudao.module.social.enums.ErrorCodeConstants.SOCIAL_WALLET_FEATURE_DISABLED;

@Service
public class SocialWalletTradeFacadeImpl implements SocialWalletTradeFacade {

    @Resource
    private SocialWalletService socialWalletService;
    @Resource
    private SocialFeatureToggleService socialFeatureToggleService;

    @Override
    public SocialWalletOverviewDTO overview(Long userId) {
        ensureEnabled();
        SocialWalletAccountDO account = socialWalletService.getOrCreateAccount(userId);
        SocialWalletOverviewDTO dto = new SocialWalletOverviewDTO();
        dto.setCandyBalance(account.getCandyBalance());
        dto.setDiamondBalance(account.getDiamondBalance());
        dto.setVersion(account.getVersion());
        return dto;
    }

    @Override
    public List<SocialWalletRecordDTO> listRecords(Long userId, Integer limit) {
        ensureEnabled();
        return socialWalletService.listRecords(userId, limit).stream().map(this::toRecordDto).collect(Collectors.toList());
    }

    private void ensureEnabled() {
        if (!socialFeatureToggleService.isWalletEnabled()) {
            throw ServiceExceptionUtil.exception(SOCIAL_WALLET_FEATURE_DISABLED);
        }
    }

    private SocialWalletRecordDTO toRecordDto(SocialWalletRecordDO data) {
        SocialWalletRecordDTO dto = new SocialWalletRecordDTO();
        dto.setId(data.getId());
        dto.setUserId(data.getUserId());
        dto.setCurrencyType(data.getCurrencyType());
        dto.setRecordType(data.getRecordType());
        dto.setAmount(data.getAmount());
        dto.setBalanceAfter(data.getBalanceAfter());
        dto.setBizType(data.getBizType());
        dto.setBizId(data.getBizId());
        dto.setIdempotencyKey(data.getIdempotencyKey());
        dto.setRemark(data.getRemark());
        dto.setCreateTime(data.getCreateTime());
        return dto;
    }
}
