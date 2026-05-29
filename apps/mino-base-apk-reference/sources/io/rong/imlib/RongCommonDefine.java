package io.rong.imlib;

/* loaded from: classes2.dex */
public interface RongCommonDefine {

    public enum GetMessageDirection {
        BEHIND(0),
        FRONT(1);

        int value;

        GetMessageDirection(int v) {
            this.value = v;
        }

        int getValue() {
            return this.value;
        }
    }
}
