package cn.iocoder.yudao.module.social.enums;

import cn.iocoder.yudao.framework.common.exception.ErrorCode;

public interface ErrorCodeConstants {

    ErrorCode SOCIAL_AUTH_REQUIRED = new ErrorCode(1_100_000_000, "登录已失效，请重新登录");
    ErrorCode SOCIAL_ROOM_NOT_FOUND = new ErrorCode(1_100_000_001, "房间不存在");
    ErrorCode SOCIAL_ROOM_NOT_ONLINE = new ErrorCode(1_100_000_002, "房间不可进入");
    ErrorCode SOCIAL_ROOM_ALREADY_ENTERED = new ErrorCode(1_100_000_003, "用户已在该房间");
    ErrorCode SOCIAL_USER_ALREADY_IN_OTHER_ROOM = new ErrorCode(1_100_000_004, "用户已在其他房间");
    ErrorCode SOCIAL_USER_ALREADY_IN_ROOM = SOCIAL_USER_ALREADY_IN_OTHER_ROOM;
    ErrorCode SOCIAL_SEAT_NOT_FOUND = new ErrorCode(1_100_000_005, "麦位不存在");
    ErrorCode SOCIAL_SEAT_OCCUPIED = new ErrorCode(1_100_000_006, "麦位已被占用");
    ErrorCode SOCIAL_USER_ALREADY_ON_SEAT = new ErrorCode(1_100_000_007, "用户已在麦位上");
    ErrorCode SOCIAL_CHAT_CONTENT_INVALID = new ErrorCode(1_100_000_008, "聊天内容长度必须在 1 到 500 字");
    ErrorCode SOCIAL_USER_NOT_IN_ROOM = new ErrorCode(1_100_000_009, "用户不在房间中");
    ErrorCode SOCIAL_USER_NOT_ON_SEAT = new ErrorCode(1_100_000_010, "用户不在麦位上");
    ErrorCode SOCIAL_HOST_SEAT_FORBIDDEN = new ErrorCode(1_100_000_011, "无权上主持位");
    ErrorCode SOCIAL_USER_TYPE_INVALID = new ErrorCode(1_100_000_012, "用户类型不正确");
    ErrorCode SOCIAL_RTC_PARAMS_UNAVAILABLE = new ErrorCode(1_100_000_013, "RTC 参数暂不可用");
    ErrorCode SOCIAL_GIFT_FEATURE_DISABLED = new ErrorCode(1_100_000_014, "礼物能力未开启");
    ErrorCode SOCIAL_CHAT_RATE_LIMITED = new ErrorCode(1_100_000_015, "发言过快，请稍后再试");
    ErrorCode SOCIAL_GIFT_RATE_LIMITED = new ErrorCode(1_100_000_016, "送礼过于频繁，请稍后再试");
    ErrorCode SOCIAL_ROOM_OPERATION_DISABLED = new ErrorCode(1_100_000_017, "房间干预能力未开启");
    ErrorCode SOCIAL_WALLET_FEATURE_DISABLED = new ErrorCode(1_100_000_018, "钱包能力未开启");
    ErrorCode SOCIAL_PAYMENT_MOCK_DISABLED = new ErrorCode(1_100_000_019, "Mock 支付能力未开启");
    ErrorCode SOCIAL_PAYMENT_ORDER_NOT_FOUND = new ErrorCode(1_100_000_020, "支付订单不存在");
    ErrorCode SOCIAL_PAYMENT_AMOUNT_INVALID = new ErrorCode(1_100_000_021, "充值金额必须大于 0");
    ErrorCode SOCIAL_BALANCE_NOT_ENOUGH = new ErrorCode(1_100_000_022, "余额不足");
    ErrorCode SOCIAL_ORDER_DUPLICATED = new ErrorCode(1_100_000_023, "订单重复");
    ErrorCode SOCIAL_IDEMPOTENCY_CONFLICT = new ErrorCode(1_100_000_024, "幂等冲突");
}

