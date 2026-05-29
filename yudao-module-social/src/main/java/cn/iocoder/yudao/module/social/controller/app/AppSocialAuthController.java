package cn.iocoder.yudao.module.social.controller.app;

import cn.iocoder.yudao.framework.common.pojo.CommonResult;
import cn.iocoder.yudao.framework.security.core.util.SecurityFrameworkUtils;
import cn.iocoder.yudao.framework.tenant.core.aop.TenantIgnore;
import cn.iocoder.yudao.module.social.controller.app.vo.AppSocialAuthMockLoginReqVO;
import cn.iocoder.yudao.module.social.controller.app.vo.AppSocialAuthMockLoginRespVO;
import cn.iocoder.yudao.module.social.service.SocialAuthService;
import cn.iocoder.yudao.module.system.service.oauth2.OAuth2TokenService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import javax.annotation.security.PermitAll;
import javax.annotation.Resource;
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
        return success(socialAuthService.mockLogin(reqVO));
    }

    @PostMapping("/logout")
    @Operation(summary = "退出登录")
    public CommonResult<Boolean> logout() {
        Long userId = SecurityFrameworkUtils.getLoginUserId();
        Integer userType = SecurityFrameworkUtils.getLoginUser().getUserType();
        oauth2TokenService.removeAccessToken(userId, userType);
        return success(true);
    }
}
