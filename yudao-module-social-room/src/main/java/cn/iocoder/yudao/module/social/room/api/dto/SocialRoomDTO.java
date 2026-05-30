package cn.iocoder.yudao.module.social.room.api.dto;

import lombok.Data;

@Data
public class SocialRoomDTO {

    private Long id;
    private String roomName;
    private String coverUrl;
    private Long ownerUserId;
    private Long hostUserId;
    private Long roomTemplateId;
    private Long spaceTemplateId;
    private Integer status;
    private Integer recommendWeight;
}
