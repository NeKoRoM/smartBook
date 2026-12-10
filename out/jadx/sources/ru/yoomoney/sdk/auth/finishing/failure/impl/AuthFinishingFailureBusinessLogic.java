package ru.yoomoney.sdk.auth.finishing.failure.impl;

import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Triple;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import ru.yoomoney.sdk.auth.api.model.ErrorContactTechnicalSupport;
import ru.yoomoney.sdk.auth.finishing.failure.AuthFinishingFailure;
import ru.yoomoney.sdk.march.Command;
import ru.yoomoney.sdk.march.TripleBuildersKt;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(m150670d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J9\u0010\u0003\u001a\"\u0012\u0004\u0012\u00020\u0005\u0012\u0010\u0012\u000e\u0012\u0002\b\u0003\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006\u0012\u0006\u0012\u0004\u0018\u00010\b0\u00042\u0006\u0010\t\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u0007H\u0096\u0002¨\u0006\u000b"}, m150671d2 = {"Lru/yoomoney/sdk/auth/finishing/failure/impl/AuthFinishingFailureBusinessLogic;", "Lru/yoomoney/sdk/auth/finishing/failure/AuthFinishingFailure$BusinessLogic;", "()V", "invoke", "Lkotlin/Triple;", "Lru/yoomoney/sdk/auth/finishing/failure/AuthFinishingFailure$State;", "Lru/yoomoney/sdk/march/Command;", "Lru/yoomoney/sdk/auth/finishing/failure/AuthFinishingFailure$Action;", "Lru/yoomoney/sdk/auth/finishing/failure/AuthFinishingFailure$Effect;", "state", "action", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class AuthFinishingFailureBusinessLogic implements AuthFinishingFailure.BusinessLogic {
    @Override // ru.yoomoney.sdk.auth.finishing.failure.AuthFinishingFailure.BusinessLogic, kotlin.jvm.functions.Function2
    @NotNull
    public Triple<AuthFinishingFailure.State, Command<?, AuthFinishingFailure.Action>, AuthFinishingFailure.Effect> invoke(@NotNull AuthFinishingFailure.State state, @NotNull AuthFinishingFailure.Action action) {
        Object obj;
        Intrinsics.m151744j(state, "state");
        Intrinsics.m151744j(action, "action");
        if (!Intrinsics.m151739e(state, AuthFinishingFailure.State.Init.INSTANCE)) {
            if (!(state instanceof AuthFinishingFailure.State.Content)) {
                throw new NoWhenBranchMatchedException();
            }
            if (Intrinsics.m151739e(action, AuthFinishingFailure.Action.Confirm.INSTANCE)) {
                obj = AuthFinishingFailure.Effect.Finish.INSTANCE;
            } else if (Intrinsics.m151739e(action, AuthFinishingFailure.Action.OpenContacts.INSTANCE)) {
                obj = AuthFinishingFailure.Effect.ShowContactsDialog.INSTANCE;
            } else if (Intrinsics.m151739e(action, AuthFinishingFailure.Action.OpenPhone.INSTANCE)) {
                obj = AuthFinishingFailure.Effect.CallPhone.INSTANCE;
            } else if (Intrinsics.m151739e(action, AuthFinishingFailure.Action.OpenEmail.INSTANCE)) {
                obj = AuthFinishingFailure.Effect.SendEmail.INSTANCE;
            }
            return TripleBuildersKt.m167277b(state, obj);
        }
        if (action instanceof AuthFinishingFailure.Action.Load) {
            state = new AuthFinishingFailure.State.Content(((AuthFinishingFailure.Action.Load) action).getProcessError() instanceof ErrorContactTechnicalSupport);
        }
        return TripleBuildersKt.m167276a(state);
    }
}
