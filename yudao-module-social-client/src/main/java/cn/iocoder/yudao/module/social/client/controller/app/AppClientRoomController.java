package cn.iocoder.yudao.module.social.client.controller.app;

import cn.iocoder.yudao.framework.common.pojo.CommonResult;
import cn.iocoder.yudao.module.social.client.application.room.ClientRoomAppService;
import cn.iocoder.yudao.module.social.client.controller.app.vo.AppClientRoomListItemRespVO;
import cn.iocoder.yudao.module.social.client.controller.app.vo.AppClientRoomSnapshotRespVO;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;
import java.util.List;

import static cn.iocoder.yudao.framework.common.pojo.CommonResult.success;

@Tag(name = "用户 App Client - 房间")
@RestController
@RequestMapping("/app-api/client/rooms")
public class AppClientRoomController {

    @Resource
    private ClientRoomAppService clientRoomAppService;

    @GetMapping("")
    @Operation(summary = "客户端房间列表")
    public CommonResult<List<AppClientRoomListItemRespVO>> listRooms() {
        return success(clientRoomAppService.listRooms());
    }

    @PostMapping("/{roomId}/enter")
    @Operation(summary = "客户端进入房间")
    public CommonResult<AppClientRoomSnapshotRespVO> enterRoom(@PathVariable("roomId") Long roomId) {
        return success(clientRoomAppService.enterRoom(roomId));
    }

    @GetMapping("/{roomId}/snapshot")
    @Operation(summary = "客户端房间快照")
    public CommonResult<AppClientRoomSnapshotRespVO> snapshot(@PathVariable("roomId") Long roomId) {
        return success(clientRoomAppService.snapshot(roomId));
    }
}
