package cn.iocoder.yudao.module.social.controller.app;

import cn.iocoder.yudao.framework.common.pojo.CommonResult;
import cn.iocoder.yudao.framework.security.core.util.SecurityFrameworkUtils;
import cn.iocoder.yudao.module.social.dal.dataobject.SocialWalletAccountDO;
import cn.iocoder.yudao.module.social.dal.dataobject.SocialWalletRecordDO;
import cn.iocoder.yudao.module.social.service.SocialFeatureToggleService;
import cn.iocoder.yudao.module.social.service.SocialWalletService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.AllArgsConstructor;
import lombok.Data;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;
import java.util.List;

import static cn.iocoder.yudao.framework.common.exception.util.ServiceExceptionUtil.exception;
import static cn.iocoder.yudao.framework.common.pojo.CommonResult.success;
import static cn.iocoder.yudao.module.social.enums.ErrorCodeConstants.SOCIAL_WALLET_FEATURE_DISABLED;

@Tag(name = "用户 App - 钱包")
@RestController
@RequestMapping("/social/wallet")
public class AppSocialWalletController {

    @Resource
    private SocialWalletService walletService;
    @Resource
    private SocialFeatureToggleService featureToggleService;

    @GetMapping("/overview")
    @Operation(summary = "钱包概览")
    public CommonResult<WalletOverviewRespVO> overview() {
        ensureEnabled();
        Long userId = SecurityFrameworkUtils.getLoginUserId();
        SocialWalletAccountDO account = walletService.getOrCreateAccount(userId);
        return success(new WalletOverviewRespVO(account.getCandyBalance(), account.getDiamondBalance(), account.getVersion()));
    }

    @GetMapping("/records")
    @Operation(summary = "钱包流水")
    public CommonResult<List<SocialWalletRecordDO>> records(@RequestParam(value = "limit", defaultValue = "20") Integer limit) {
        ensureEnabled();
        Long userId = SecurityFrameworkUtils.getLoginUserId();
        return success(walletService.listRecords(userId, limit));
    }

    private void ensureEnabled() {
        if (!featureToggleService.isWalletEnabled()) {
            throw exception(SOCIAL_WALLET_FEATURE_DISABLED);
        }
    }

    @Data
    @AllArgsConstructor
    public static class WalletOverviewRespVO {
        private Long candyBalance;
        private Long diamondBalance;
        private Long version;
    }
}
