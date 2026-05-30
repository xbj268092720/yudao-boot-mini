package cn.iocoder.yudao.module.social.client.application.auth;

import cn.iocoder.yudao.module.social.client.controller.app.vo.AppClientAuthExchangeReqVO;
import cn.iocoder.yudao.module.social.client.controller.app.vo.AppClientAuthExchangeRespVO;

public interface ClientAuthAppService {

    AppClientAuthExchangeRespVO exchangeLogin(AppClientAuthExchangeReqVO reqVO);
}
