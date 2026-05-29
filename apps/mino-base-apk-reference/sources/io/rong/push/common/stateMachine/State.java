package io.rong.push.common.stateMachine;

import android.os.Message;

/* loaded from: classes3.dex */
public class State implements IState {
    @Override // io.rong.push.common.stateMachine.IState
    public void enter() {
    }

    @Override // io.rong.push.common.stateMachine.IState
    public void exit() {
    }

    @Override // io.rong.push.common.stateMachine.IState
    public boolean processMessage(Message msg) {
        return false;
    }

    protected State() {
    }

    @Override // io.rong.push.common.stateMachine.IState
    public String getName() {
        String name = getClass().getName();
        return name.substring(name.lastIndexOf(36) + 1);
    }
}
