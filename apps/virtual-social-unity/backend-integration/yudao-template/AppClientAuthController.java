package com.yudao.module.app.controller.app.client;

import com.yudao.framework.common.pojo.CommonResult;
import com.yudao.module.app.controller.app.client.vo.AppClientAuthExchangeReqVO;
import com.yudao.module.app.controller.app.client.vo.AppClientAuthExchangeRespVO;
import com.yudao.module.app.service.client.ClientAuthAppService;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.annotation.Resource;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@Tag(name = "App Client Auth")
@RestController
@RequestMapping("/app-api/client/auth")
public class AppClientAuthController {

    @Resource
    private ClientAuthAppService clientAuthAppService;

    @PostMapping("/exchange")
    public CommonResult<AppClientAuthExchangeRespVO> postAuthExchange(
            @Valid @RequestBody AppClientAuthExchangeReqVO reqVO) {
        return CommonResult.success(clientAuthAppService.exchangeLogin(reqVO));
    }
}
