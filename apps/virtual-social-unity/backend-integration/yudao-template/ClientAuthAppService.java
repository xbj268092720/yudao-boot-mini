package com.yudao.module.app.service.client;

import com.yudao.module.app.controller.app.client.vo.AppClientAuthExchangeReqVO;
import com.yudao.module.app.controller.app.client.vo.AppClientAuthExchangeRespVO;

public interface ClientAuthAppService {

    AppClientAuthExchangeRespVO exchangeLogin(AppClientAuthExchangeReqVO reqVO);
}
