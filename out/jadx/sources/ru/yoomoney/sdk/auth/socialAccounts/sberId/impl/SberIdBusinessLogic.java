package ru.yoomoney.sdk.auth.socialAccounts.sberId.impl;

import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Triple;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import ru.yoomoney.sdk.auth.socialAccounts.sberId.SberId;
import ru.yoomoney.sdk.march.Command;
import ru.yoomoney.sdk.march.TripleBuildersKt;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(m150670d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J8\u0010\u0003\u001a\"\u0012\u0004\u0012\u00020\u0005\u0012\u0010\u0012\u000e\u0012\u0002\b\u0003\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006\u0012\u0006\u0012\u0004\u0018\u00010\b0\u00042\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u0007H\u0002J8\u0010\f\u001a\"\u0012\u0004\u0012\u00020\u0005\u0012\u0010\u0012\u000e\u0012\u0002\b\u0003\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006\u0012\u0006\u0012\u0004\u0018\u00010\b0\u00042\u0006\u0010\t\u001a\u00020\r2\u0006\u0010\u000b\u001a\u00020\u0007H\u0002J8\u0010\u000e\u001a\"\u0012\u0004\u0012\u00020\u0005\u0012\u0010\u0012\u000e\u0012\u0002\b\u0003\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006\u0012\u0006\u0012\u0004\u0018\u00010\b0\u00042\u0006\u0010\t\u001a\u00020\u000f2\u0006\u0010\u000b\u001a\u00020\u0007H\u0002J9\u0010\u0010\u001a\"\u0012\u0004\u0012\u00020\u0005\u0012\u0010\u0012\u000e\u0012\u0002\b\u0003\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006\u0012\u0006\u0012\u0004\u0018\u00010\b0\u00042\u0006\u0010\t\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\u0007H\u0096\u0002¨\u0006\u0011"}, m150671d2 = {"Lru/yoomoney/sdk/auth/socialAccounts/sberId/impl/SberIdBusinessLogic;", "Lru/yoomoney/sdk/auth/socialAccounts/sberId/SberId$BusinessLogic;", "()V", "handleEmptyState", "Lkotlin/Triple;", "Lru/yoomoney/sdk/auth/socialAccounts/sberId/SberId$State;", "Lru/yoomoney/sdk/march/Command;", "Lru/yoomoney/sdk/auth/socialAccounts/sberId/SberId$Action;", "Lru/yoomoney/sdk/auth/socialAccounts/sberId/SberId$Effect;", "state", "Lru/yoomoney/sdk/auth/socialAccounts/sberId/SberId$State$Empty;", "action", "handleOpenSberDialogState", "Lru/yoomoney/sdk/auth/socialAccounts/sberId/SberId$State$OpenSberDialog;", "handleWaitingState", "Lru/yoomoney/sdk/auth/socialAccounts/sberId/SberId$State$Waiting;", "invoke", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class SberIdBusinessLogic implements SberId.BusinessLogic {
    private final Triple<SberId.State, Command<?, SberId.Action>, SberId.Effect> handleEmptyState(SberId.State.Empty state, SberId.Action action) {
        Object obj;
        if (action instanceof SberId.Action.Open) {
            return TripleBuildersKt.m167277b(state, SberId.Effect.Open.INSTANCE);
        }
        if (action instanceof SberId.Action.ShowDialog) {
            obj = SberId.State.OpenSberDialog.INSTANCE;
        } else if (action instanceof SberId.Action.WaitForDeeplink) {
            obj = SberId.State.Waiting.INSTANCE;
        } else {
            obj = state;
            if (action instanceof SberId.Action.DeeplinkReceived) {
                return TripleBuildersKt.m167277b(state, new SberId.Effect.FinishWithData(((SberId.Action.DeeplinkReceived) action).getData()));
            }
        }
        return TripleBuildersKt.m167276a(obj);
    }

    private final Triple<SberId.State, Command<?, SberId.Action>, SberId.Effect> handleOpenSberDialogState(SberId.State.OpenSberDialog state, SberId.Action action) {
        Object obj;
        Object obj2;
        if (action instanceof SberId.Action.Cancel) {
            obj = SberId.Effect.Finish.INSTANCE;
            obj2 = state;
        } else {
            if (!(action instanceof SberId.Action.Open)) {
                return TripleBuildersKt.m167276a(state);
            }
            SberId.State.Empty empty = SberId.State.Empty.INSTANCE;
            obj = SberId.Effect.Open.INSTANCE;
            obj2 = empty;
        }
        return TripleBuildersKt.m167277b(obj2, obj);
    }

    private final Triple<SberId.State, Command<?, SberId.Action>, SberId.Effect> handleWaitingState(SberId.State.Waiting state, SberId.Action action) {
        Object obj;
        Object obj2;
        if (action instanceof SberId.Action.Open) {
            SberId.State.Empty empty = SberId.State.Empty.INSTANCE;
            obj = SberId.Effect.Open.INSTANCE;
            obj2 = empty;
        } else {
            if (!(action instanceof SberId.Action.Cancel)) {
                return action instanceof SberId.Action.DeeplinkReceived ? TripleBuildersKt.m167277b(state, new SberId.Effect.FinishWithData(((SberId.Action.DeeplinkReceived) action).getData())) : TripleBuildersKt.m167276a(state);
            }
            obj = SberId.Effect.Finish.INSTANCE;
            obj2 = state;
        }
        return TripleBuildersKt.m167277b(obj2, obj);
    }

    @Override // ru.yoomoney.sdk.auth.socialAccounts.sberId.SberId.BusinessLogic, kotlin.jvm.functions.Function2
    @NotNull
    public Triple<SberId.State, Command<?, SberId.Action>, SberId.Effect> invoke(@NotNull SberId.State state, @NotNull SberId.Action action) {
        Intrinsics.m151744j(state, "state");
        Intrinsics.m151744j(action, "action");
        if (state instanceof SberId.State.Empty) {
            return handleEmptyState((SberId.State.Empty) state, action);
        }
        if (state instanceof SberId.State.OpenSberDialog) {
            return handleOpenSberDialogState((SberId.State.OpenSberDialog) state, action);
        }
        if (state instanceof SberId.State.Waiting) {
            return handleWaitingState((SberId.State.Waiting) state, action);
        }
        throw new NoWhenBranchMatchedException();
    }
}
