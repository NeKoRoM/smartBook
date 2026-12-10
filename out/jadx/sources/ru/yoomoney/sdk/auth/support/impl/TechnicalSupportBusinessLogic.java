package ru.yoomoney.sdk.auth.support.impl;

import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Triple;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import ru.yoomoney.sdk.auth.support.TechnicalSupport;
import ru.yoomoney.sdk.march.Command;
import ru.yoomoney.sdk.march.TripleBuildersKt;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(m150670d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J9\u0010\u0003\u001a\"\u0012\u0004\u0012\u00020\u0005\u0012\u0010\u0012\u000e\u0012\u0002\b\u0003\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006\u0012\u0006\u0012\u0004\u0018\u00010\b0\u00042\u0006\u0010\t\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u0007H\u0096\u0002¨\u0006\u000b"}, m150671d2 = {"Lru/yoomoney/sdk/auth/support/impl/TechnicalSupportBusinessLogic;", "Lru/yoomoney/sdk/auth/support/TechnicalSupport$BusinessLogic;", "()V", "invoke", "Lkotlin/Triple;", "Lru/yoomoney/sdk/auth/support/TechnicalSupport$State;", "Lru/yoomoney/sdk/march/Command;", "Lru/yoomoney/sdk/auth/support/TechnicalSupport$Action;", "Lru/yoomoney/sdk/auth/support/TechnicalSupport$Effect;", "state", "action", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class TechnicalSupportBusinessLogic implements TechnicalSupport.BusinessLogic {
    @Override // ru.yoomoney.sdk.auth.support.TechnicalSupport.BusinessLogic, kotlin.jvm.functions.Function2
    @NotNull
    public Triple<TechnicalSupport.State, Command<?, TechnicalSupport.Action>, TechnicalSupport.Effect> invoke(@NotNull TechnicalSupport.State state, @NotNull TechnicalSupport.Action action) {
        Object obj;
        Intrinsics.m151744j(state, "state");
        Intrinsics.m151744j(action, "action");
        if (!Intrinsics.m151739e(state, TechnicalSupport.State.Content.INSTANCE)) {
            throw new NoWhenBranchMatchedException();
        }
        if (Intrinsics.m151739e(action, TechnicalSupport.Action.OpenPhone.INSTANCE)) {
            obj = TechnicalSupport.Effect.CallPhone.INSTANCE;
        } else if (Intrinsics.m151739e(action, TechnicalSupport.Action.OpenEmail.INSTANCE)) {
            obj = TechnicalSupport.Effect.SendEmail.INSTANCE;
        } else {
            if (!Intrinsics.m151739e(action, TechnicalSupport.Action.OpenContacts.INSTANCE)) {
                throw new NoWhenBranchMatchedException();
            }
            obj = TechnicalSupport.Effect.ShowContacts.INSTANCE;
        }
        return TripleBuildersKt.m167277b(state, obj);
    }
}
