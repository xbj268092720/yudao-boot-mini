package cn.iocoder.yudao.module.social.client.controller.app;

import cn.iocoder.yudao.framework.common.pojo.CommonResult;
import cn.iocoder.yudao.framework.tenant.core.aop.TenantIgnore;
import cn.iocoder.yudao.module.social.client.application.auth.ClientAuthAppService;
import cn.iocoder.yudao.module.social.client.controller.app.vo.AppClientAuthExchangeReqVO;
import cn.iocoder.yudao.module.social.client.controller.app.vo.AppClientAuthExchangeRespVO;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;
import javax.annotation.security.PermitAll;
import javax.validation.Valid;

import static cn.iocoder.yudao.framework.common.pojo.CommonResult.success;

@Tag(name = "用户 App Client - 认证")
@RestController
@RequestMapping("/app-api/client/auth")
@Validated
public class AppClientAuthController {

    @Resource
    private ClientAuthAppService clientAuthAppService;

    @PostMapping("/exchange")
    @PermitAll
    @TenantIgnore
    @Operation(summary = "客户端登录凭证换取应用会话")
    public CommonResult<AppClientAuthExchangeRespVO> exchange(@Valid @RequestBody AppClientAuthExchangeReqVO reqVO) {
        return success(clientAuthAppService.exchangeLogin(reqVO));
    }
}
