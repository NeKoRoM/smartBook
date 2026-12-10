package com.arkivanov.essenty.statekeeper;

import kotlin.Metadata;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m150670d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u001b\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m150671d2 = {"Lcom/arkivanov/essenty/statekeeper/SerializableContainer;", "savedState", "Lcom/arkivanov/essenty/statekeeper/StateKeeperDispatcher;", "a", "(Lcom/arkivanov/essenty/statekeeper/SerializableContainer;)Lcom/arkivanov/essenty/statekeeper/StateKeeperDispatcher;", "state-keeper_release"}, m150672k = 2, m150673mv = {1, 9, 0}, m150675xi = 48)
public final class StateKeeperDispatcherKt {
    /* JADX INFO: renamed from: a */
    public static final StateKeeperDispatcher m55187a(SerializableContainer serializableContainer) {
        return new DefaultStateKeeperDispatcher(serializableContainer);
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ StateKeeperDispatcher m55188b(SerializableContainer serializableContainer, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            serializableContainer = null;
        }
        return m55187a(serializableContainer);
    }
}
