package cn.iocoder.yudao.module.social.room.api.dto;

import lombok.Data;

@Data
public class SocialSpaceTemplateDTO {

    private Long id;
    private String name;
    private String resourceId;
    private String resourceVersion;
    private String seatLayoutJson;
    private String cameraConfigJson;
    private Integer status;
}
