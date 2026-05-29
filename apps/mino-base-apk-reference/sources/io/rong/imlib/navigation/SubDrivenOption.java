package io.rong.imlib.navigation;

import io.rong.imlib.model.SubscribeEvent;

/* loaded from: classes3.dex */
public enum SubDrivenOption {
    None(0),
    ONLINE(1),
    USER_PROFILE(2),
    FRIEND_ONLINE(4),
    FRIEND_USER_PROFILE(8);

    private int value;

    SubDrivenOption(int value) {
        this.value = value;
    }

    public static SubDrivenOption valueOf(int value) {
        for (SubDrivenOption subDrivenOption : values()) {
            if (value == subDrivenOption.getValue()) {
                return subDrivenOption;
            }
        }
        return None;
    }

    public static SubDrivenOption valueOf(SubscribeEvent.SubscribeType type) {
        if (type == null) {
            return None;
        }
        int i = AnonymousClass1.$SwitchMap$io$rong$imlib$model$SubscribeEvent$SubscribeType[type.ordinal()];
        if (i == 1) {
            return ONLINE;
        }
        if (i == 2) {
            return USER_PROFILE;
        }
        if (i == 3) {
            return FRIEND_ONLINE;
        }
        if (i == 4) {
            return FRIEND_USER_PROFILE;
        }
        return None;
    }

    /* renamed from: io.rong.imlib.navigation.SubDrivenOption$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$io$rong$imlib$model$SubscribeEvent$SubscribeType;

        static {
            int[] iArr = new int[SubscribeEvent.SubscribeType.values().length];
            $SwitchMap$io$rong$imlib$model$SubscribeEvent$SubscribeType = iArr;
            try {
                iArr[SubscribeEvent.SubscribeType.ONLINE_STATUS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$io$rong$imlib$model$SubscribeEvent$SubscribeType[SubscribeEvent.SubscribeType.USER_PROFILE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$io$rong$imlib$model$SubscribeEvent$SubscribeType[SubscribeEvent.SubscribeType.FRIEND_ONLINE_STATUS.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$io$rong$imlib$model$SubscribeEvent$SubscribeType[SubscribeEvent.SubscribeType.FRIEND_USER_PROFILE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    public int getValue() {
        return this.value;
    }
}
