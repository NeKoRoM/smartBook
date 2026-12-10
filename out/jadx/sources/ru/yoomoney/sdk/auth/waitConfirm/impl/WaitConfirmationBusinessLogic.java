package ru.yoomoney.sdk.auth.waitConfirm.impl;

import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Triple;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import ru.yoomoney.sdk.auth.waitConfirm.WaitConfirmation;
import ru.yoomoney.sdk.march.Command;
import ru.yoomoney.sdk.march.TripleBuildersKt;

/* JADX INFO: loaded from: classes12.dex */
@Metadata(m150670d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J9\u0010\u0003\u001a\"\u0012\u0004\u0012\u00020\u0005\u0012\u0010\u0012\u000e\u0012\u0002\b\u0003\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006\u0012\u0006\u0012\u0004\u0018\u00010\b0\u00042\u0006\u0010\t\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u0007H\u0096\u0002¨\u0006\u000b"}, m150671d2 = {"Lru/yoomoney/sdk/auth/waitConfirm/impl/WaitConfirmationBusinessLogic;", "Lru/yoomoney/sdk/auth/waitConfirm/WaitConfirmation$BusinessLogic;", "()V", "invoke", "Lkotlin/Triple;", "Lru/yoomoney/sdk/auth/waitConfirm/WaitConfirmation$State;", "Lru/yoomoney/sdk/march/Command;", "Lru/yoomoney/sdk/auth/waitConfirm/WaitConfirmation$Action;", "Lru/yoomoney/sdk/auth/waitConfirm/WaitConfirmation$Effect;", "state", "action", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class WaitConfirmationBusinessLogic implements WaitConfirmation.BusinessLogic {
    @Override // ru.yoomoney.sdk.auth.waitConfirm.WaitConfirmation.BusinessLogic, kotlin.jvm.functions.Function2
    @NotNull
    public Triple<WaitConfirmation.State, Command<?, WaitConfirmation.Action>, WaitConfirmation.Effect> invoke(@NotNull WaitConfirmation.State state, @NotNull WaitConfirmation.Action action) {
        Intrinsics.m151744j(state, "state");
        Intrinsics.m151744j(action, "action");
        if (state instanceof WaitConfirmation.State.Content) {
            if (!(action instanceof WaitConfirmation.Action.StopTimer)) {
                throw new NoWhenBranchMatchedException();
            }
            state = WaitConfirmation.State.Close.INSTANCE;
        }
        return TripleBuildersKt.m167276a(state);
    }
}
