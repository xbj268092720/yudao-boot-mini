package cn.iocoder.yudao.module.social.client.controller.app.vo;

import lombok.Data;

import java.util.List;

@Data
public class AppClientRoomSnapshotRespVO {

    private Long roomId;
    private String roomName;
    private String roomStatus;
    private Long ownerUserId;
    private Long hostUserId;
    private Long onlineCount;
    private Space space;
    private List<Member> members;
    private List<Seat> seats;
    private List<Message> latestMessages;
    private Long serverTime;
    private Long version;

    @Data
    public static class Space {
        private Long spaceTemplateId;
        private String resourceId;
        private String resourceVersion;
        private List<SeatLayoutItem> seatLayout;
    }

    @Data
    public static class SeatLayoutItem {
        private Integer seatNo;
        private String seatType;
        private Integer x;
        private Integer y;
    }

    @Data
    public static class Member {
        private Long userId;
        private String nickname;
        private String avatar;
        private String avatarCode;
        private String role;
        private String onlineStatus;
        private Long joinedAt;
    }

    @Data
    public static class Seat {
        private Integer seatNo;
        private String seatType;
        private String status;
        private Long userId;
        private String nickname;
        private Boolean muted;
        private Boolean locked;
        private Long updatedAt;
    }

    @Data
    public static class Message {
        private Long messageId;
        private Long roomId;
        private Long senderUserId;
        private String senderNickname;
        private String messageType;
        private String content;
        private Long createdAt;
    }
}
