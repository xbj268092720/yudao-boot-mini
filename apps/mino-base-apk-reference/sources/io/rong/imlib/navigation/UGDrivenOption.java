package io.rong.imlib.navigation;

/* loaded from: classes3.dex */
public enum UGDrivenOption {
    None(0),
    ActiveFetch(1),
    DefaultChannel(2);

    private int value;

    UGDrivenOption(int value) {
        this.value = value;
    }

    public static UGDrivenOption valueOf(int value) {
        for (UGDrivenOption uGDrivenOption : values()) {
            if (value == uGDrivenOption.getValue()) {
                return uGDrivenOption;
            }
        }
        return None;
    }

    public int getValue() {
        return this.value;
    }
}
