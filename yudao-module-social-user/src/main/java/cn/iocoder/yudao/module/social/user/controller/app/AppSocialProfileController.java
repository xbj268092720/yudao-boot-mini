package cn.iocoder.yudao.module.social.user.controller.app;

import cn.iocoder.yudao.framework.common.pojo.CommonResult;
import cn.iocoder.yudao.framework.security.core.util.SecurityFrameworkUtils;
import cn.iocoder.yudao.module.social.dal.dataobject.SocialUserProfileDO;
import cn.iocoder.yudao.module.social.service.SocialProfileService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.Data;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import javax.validation.Valid;

import static cn.iocoder.yudao.framework.common.pojo.CommonResult.success;

@Tag(name = "用户 App - 社交资料")
@RestController
@RequestMapping("/social/profile")
@Validated
public class AppSocialProfileController {

    @Resource
    private SocialProfileService socialProfileService;

    @GetMapping("/get")
    @Operation(summary = "获取我的资料")
    public CommonResult<SocialUserProfileDO> getProfile() {
        return success(socialProfileService.getProfile(SecurityFrameworkUtils.getLoginUserId()));
    }

    @PutMapping("/update")
    @Operation(summary = "更新我的资料")
    public CommonResult<Boolean> updateProfile(@Valid @RequestBody UpdateReq req) {
        socialProfileService.updateProfile(SecurityFrameworkUtils.getLoginUserId(), req.nickname, req.avatar, req.avatarCode, req.gender);
        return success(true);
    }

    @Data
    public static class UpdateReq {
        private String nickname;
        private String avatar;
        private String avatarCode;
        private Integer gender;
    }
}
