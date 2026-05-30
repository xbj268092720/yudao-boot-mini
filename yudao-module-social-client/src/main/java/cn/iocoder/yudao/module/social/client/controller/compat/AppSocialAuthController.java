package cn.iocoder.yudao.module.social.client.controller.compat;

import cn.iocoder.yudao.framework.common.pojo.CommonResult;
import cn.iocoder.yudao.framework.security.core.util.SecurityFrameworkUtils;
import cn.iocoder.yudao.framework.tenant.core.aop.TenantIgnore;
import cn.iocoder.yudao.module.social.auth.dto.SocialAuthLoginCommand;
import cn.iocoder.yudao.module.social.auth.dto.SocialAuthLoginResult;
import cn.iocoder.yudao.module.social.controller.app.vo.AppSocialAuthMockLoginReqVO;
import cn.iocoder.yudao.module.social.controller.app.vo.AppSocialAuthMockLoginRespVO;
import cn.iocoder.yudao.module.social.service.SocialAuthService;
import cn.iocoder.yudao.module.system.service.oauth2.OAuth2TokenService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import javax.annotation.security.PermitAll;
import javax.validation.Valid;

import static cn.iocoder.yudao.framework.common.pojo.CommonResult.success;

@Tag(name = "用户 App - 社交认证")
@RestController
@RequestMapping("/social/auth")
@Validated
public class AppSocialAuthController {

    @Resource
    private SocialAuthService socialAuthService;
    @Resource
    private OAuth2TokenService oauth2TokenService;

    @PostMapping("/mock-login")
    @PermitAll
    @TenantIgnore
    @Operation(summary = "Mock 登录")
    public CommonResult<AppSocialAuthMockLoginRespVO> mockLogin(@Valid @RequestBody AppSocialAuthMockLoginReqVO reqVO) {
        SocialAuthLoginCommand command = new SocialAuthLoginCommand();
        command.setDeviceId(reqVO.getDeviceId());
        command.setNickname(reqVO.getNickname());
        command.setAvatar(reqVO.getAvatar());
        command.setGender(reqVO.getGender());
        return success(toRespVO(socialAuthService.login(command)));
    }

    @PostMapping("/logout")
    @Operation(summary = "退出登录")
    public CommonResult<Boolean> logout() {
        Long userId = SecurityFrameworkUtils.getLoginUserId();
        Integer userType = SecurityFrameworkUtils.getLoginUser().getUserType();
        oauth2TokenService.removeAccessToken(userId, userType);
        return success(true);
    }

    private AppSocialAuthMockLoginRespVO toRespVO(SocialAuthLoginResult result) {
        AppSocialAuthMockLoginRespVO respVO = new AppSocialAuthMockLoginRespVO();
        respVO.setAccessToken(result.getAccessToken());
        respVO.setRefreshToken(result.getRefreshToken());
        respVO.setExpiresTime(result.getExpiresTime());
        AppSocialAuthMockLoginRespVO.User user = new AppSocialAuthMockLoginRespVO.User();
        user.setUserId(result.getUserId());
        user.setNickname(result.getNickname());
        user.setAvatar(result.getAvatar());
        user.setAvatarCode(result.getAvatarCode());
        user.setGender(result.getGender());
        respVO.setUser(user);
        return respVO;
    }
}
