package cn.iocoder.yudao.module.social.trade.controller.app;

import cn.iocoder.yudao.framework.common.pojo.CommonResult;
import cn.iocoder.yudao.framework.security.core.util.SecurityFrameworkUtils;
import cn.iocoder.yudao.module.social.trade.api.SocialWalletTradeFacade;
import cn.iocoder.yudao.module.social.trade.api.dto.SocialWalletOverviewDTO;
import cn.iocoder.yudao.module.social.trade.api.dto.SocialWalletRecordDTO;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;
import java.util.List;

import static cn.iocoder.yudao.framework.common.pojo.CommonResult.success;

@Tag(name = "用户 App - 钱包")
@RestController
@RequestMapping("/social/wallet")
public class AppSocialWalletController {

    @Resource
    private SocialWalletTradeFacade socialWalletTradeFacade;

    @GetMapping("/overview")
    @Operation(summary = "钱包概览")
    public CommonResult<SocialWalletOverviewDTO> overview() {
        return success(socialWalletTradeFacade.overview(SecurityFrameworkUtils.getLoginUserId()));
    }

    @GetMapping("/records")
    @Operation(summary = "钱包流水")
    public CommonResult<List<SocialWalletRecordDTO>> records(@RequestParam(value = "limit", defaultValue = "20") Integer limit) {
        return success(socialWalletTradeFacade.listRecords(SecurityFrameworkUtils.getLoginUserId(), limit));
    }
}
