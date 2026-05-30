package cn.iocoder.yudao.module.social.client.application.rtc;

import cn.iocoder.yudao.framework.security.core.util.SecurityFrameworkUtils;
import cn.iocoder.yudao.module.social.client.controller.app.vo.AppClientRtcJoinParamsRespVO;
import cn.iocoder.yudao.module.social.interaction.api.SocialFeatureToggleFacade;
import cn.iocoder.yudao.module.social.room.api.SocialRoomFacade;
import cn.iocoder.yudao.module.social.room.api.dto.SocialRoomDTO;
import cn.iocoder.yudao.module.social.user.api.SocialUserProfileFacade;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;

import static cn.iocoder.yudao.framework.common.exception.util.ServiceExceptionUtil.exception;
import static cn.iocoder.yudao.module.social.enums.ErrorCodeConstants.SOCIAL_RTC_PARAMS_UNAVAILABLE;

@Service
public class ClientRtcAppServiceImpl implements ClientRtcAppService {

    @Resource
    private SocialRoomFacade socialRoomFacade;
    @Resource
    private SocialUserProfileFacade socialUserProfileFacade;
    @Resource
    private SocialFeatureToggleFacade socialFeatureToggleFacade;

    @Override
    public AppClientRtcJoinParamsRespVO joinParams(Long roomId) {
        Long userId = SecurityFrameworkUtils.getLoginUserId();
        socialRoomFacade.assertUserInRoom(userId, roomId);
        SocialRoomDTO room = socialRoomFacade.getRoom(roomId);
        if (room.getStatus() == null || room.getStatus() != 1) {
            throw exception(SOCIAL_RTC_PARAMS_UNAVAILABLE);
        }

        boolean realEnabled = socialFeatureToggleFacade.isRtcRealEnabled();
        AppClientRtcJoinParamsRespVO respVO = new AppClientRtcJoinParamsRespVO();
        respVO.setAppId(realEnabled ? "zego-real-app-id" : "mock-app-id");
        respVO.setRoomId("social-room-" + roomId);
        respVO.setUserId(String.valueOf(userId));
        respVO.setUserName(socialUserProfileFacade.resolveNickname(userId));
        respVO.setToken(realEnabled ? "real-token-placeholder" : "mock-token");
        respVO.setMock(!realEnabled);
        respVO.setVendor("ZEGO");
        respVO.setChannel(realEnabled ? "REAL" : "MOCK");
        respVO.setExpireAt(System.currentTimeMillis() + 3_600_000L);
        return respVO;
    }
}
