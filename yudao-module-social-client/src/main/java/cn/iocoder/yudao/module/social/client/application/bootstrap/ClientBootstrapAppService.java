package cn.iocoder.yudao.module.social.client.application.bootstrap;

import cn.iocoder.yudao.module.social.client.controller.app.vo.AppClientBootstrapPingRespVO;

public interface ClientBootstrapAppService {

    AppClientBootstrapPingRespVO buildBootstrapPing(String clientPlatform, String clientVersion, String clientBuild);
}
