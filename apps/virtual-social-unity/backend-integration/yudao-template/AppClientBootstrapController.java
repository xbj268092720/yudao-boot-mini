package com.yudao.module.app.controller.app.client;

import com.yudao.framework.common.pojo.CommonResult;
import com.yudao.module.app.controller.app.client.vo.AppClientBootstrapPingRespVO;
import com.yudao.module.app.service.client.ClientBootstrapAppService;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.annotation.Resource;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@Tag(name = "App Client Bootstrap")
@RestController
@RequestMapping("/app-api/client/bootstrap")
public class AppClientBootstrapController {

    @Resource
    private ClientBootstrapAppService clientBootstrapAppService;

    @GetMapping("/ping")
    public CommonResult<AppClientBootstrapPingRespVO> getBootstrapPing(
            @RequestHeader(value = "X-Client-Version", required = false) String clientVersion,
            @RequestHeader(value = "X-Client-Build", required = false) String clientBuild) {
        return CommonResult.success(clientBootstrapAppService.buildBootstrapPing(clientVersion, clientBuild));
    }
}
