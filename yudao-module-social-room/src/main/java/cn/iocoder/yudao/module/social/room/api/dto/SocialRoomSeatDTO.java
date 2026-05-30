package cn.iocoder.yudao.module.social.room.api.dto;

import lombok.Data;

@Data
public class SocialRoomSeatDTO {

    private String changeType;
    private Long roomId;
    private Integer seatNo;
    private String seatType;
    private String status;
    private Long userId;
    private Boolean muted;
    private Long actorUserId;
    private Long updatedAt;
}
