package cn.iocoder.yudao.module.social.client.controller.app.vo;

import lombok.Data;

@Data
public class AppClientRoomListItemRespVO {

    private Long roomId;
    private String roomName;
    private String coverUrl;
    private Long ownerUserId;
    private String ownerNickname;
    private Long hostUserId;
    private String roomStatus;
    private Long onlineCount;
    private String spaceResourceId;
}
