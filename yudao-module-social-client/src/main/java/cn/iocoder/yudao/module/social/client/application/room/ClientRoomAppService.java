package cn.iocoder.yudao.module.social.client.application.room;

import cn.iocoder.yudao.module.social.client.controller.app.vo.AppClientRoomListItemRespVO;
import cn.iocoder.yudao.module.social.client.controller.app.vo.AppClientRoomSnapshotRespVO;

import java.util.List;

public interface ClientRoomAppService {

    List<AppClientRoomListItemRespVO> listRooms();

    AppClientRoomSnapshotRespVO enterRoom(Long roomId);

    AppClientRoomSnapshotRespVO snapshot(Long roomId);
}
