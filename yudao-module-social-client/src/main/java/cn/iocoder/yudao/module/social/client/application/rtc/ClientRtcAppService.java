package cn.iocoder.yudao.module.social.client.application.rtc;

import cn.iocoder.yudao.module.social.client.controller.app.vo.AppClientRtcJoinParamsRespVO;

public interface ClientRtcAppService {

    AppClientRtcJoinParamsRespVO joinParams(Long roomId);
}
