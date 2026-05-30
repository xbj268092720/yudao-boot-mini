package cn.iocoder.yudao.module.social.client.controller.app;

import cn.iocoder.yudao.framework.common.pojo.CommonResult;
import cn.iocoder.yudao.module.social.client.application.rtc.ClientRtcAppService;
import cn.iocoder.yudao.module.social.client.controller.app.vo.AppClientRtcJoinParamsRespVO;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;

import static cn.iocoder.yudao.framework.common.pojo.CommonResult.success;

@Tag(name = "用户 App Client - RTC")
@RestController
@RequestMapping("/app-api/client")
public class AppClientRtcController {

    @Resource
    private ClientRtcAppService clientRtcAppService;

    @GetMapping("/rtc/join-params")
    @Operation(summary = "客户端 RTC 入房参数")
    public CommonResult<AppClientRtcJoinParamsRespVO> joinParams(@RequestParam("roomId") Long roomId) {
        return success(clientRtcAppService.joinParams(roomId));
    }

    @GetMapping("/rooms/{roomId}/rtc/join-params")
    @Operation(summary = "客户端 RTC 入房参数（兼容房间路径）")
    public CommonResult<AppClientRtcJoinParamsRespVO> joinParamsCompat(@PathVariable("roomId") Long roomId) {
        return success(clientRtcAppService.joinParams(roomId));
    }
}
