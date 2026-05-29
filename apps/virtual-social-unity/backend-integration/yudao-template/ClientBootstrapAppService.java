package com.yudao.module.app.service.client;

import com.yudao.module.app.controller.app.client.vo.AppClientBootstrapPingRespVO;

public interface ClientBootstrapAppService {

    AppClientBootstrapPingRespVO buildBootstrapPing(String clientVersion, String clientBuild);
}
