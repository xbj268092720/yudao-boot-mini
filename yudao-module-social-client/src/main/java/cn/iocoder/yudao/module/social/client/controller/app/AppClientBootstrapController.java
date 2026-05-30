package cn.iocoder.yudao.module.social.client.controller.app;

import cn.iocoder.yudao.framework.common.pojo.CommonResult;
import cn.iocoder.yudao.module.social.client.controller.app.vo.AppClientBootstrapPingRespVO;
import cn.iocoder.yudao.module.social.client.application.bootstrap.ClientBootstrapAppService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;

import static cn.iocoder.yudao.framework.common.pojo.CommonResult.success;

@Tag(name = "用户 App Client - 启动")
@RestController
@RequestMapping("/app-api/client/bootstrap")
public class AppClientBootstrapController {

    @Resource
    private ClientBootstrapAppService clientBootstrapAppService;

    @GetMapping("/ping")
    @Operation(summary = "客户端启动探活")
    public CommonResult<AppClientBootstrapPingRespVO> getBootstrapPing(
            @RequestHeader(value = "X-Client-Platform", required = false) String clientPlatform,
            @RequestHeader(value = "X-Client-Version", required = false) String clientVersion,
            @RequestHeader(value = "X-Client-Build", required = false) String clientBuild) {
        return success(clientBootstrapAppService.buildBootstrapPing(clientPlatform, clientVersion, clientBuild));
    }
}
