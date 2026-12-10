package ru.yoomoney.sdk.auth.password.finish.impl;

import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Triple;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import ru.yoomoney.sdk.auth.password.finish.PasswordFinish;
import ru.yoomoney.sdk.march.Command;
import ru.yoomoney.sdk.march.TripleBuildersKt;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(m150670d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006J9\u0010\u0007\u001a\"\u0012\u0004\u0012\u00020\t\u0012\u0010\u0012\u000e\u0012\u0002\b\u0003\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n\u0012\u0006\u0012\u0004\u0018\u00010\f0\b2\u0006\u0010\r\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\u000bH\u0096\u0002R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000f"}, m150671d2 = {"Lru/yoomoney/sdk/auth/password/finish/impl/PasswordFinishBusinessLogic;", "Lru/yoomoney/sdk/auth/password/finish/PasswordFinish$BusinessLogic;", "businessLogicEventsSender", "Lru/yoomoney/sdk/auth/password/finish/PasswordFinish$BusinessLogicEventsSender;", "analyticsLogger", "Lru/yoomoney/sdk/auth/password/finish/PasswordFinish$AnalyticsLogger;", "(Lru/yoomoney/sdk/auth/password/finish/PasswordFinish$BusinessLogicEventsSender;Lru/yoomoney/sdk/auth/password/finish/PasswordFinish$AnalyticsLogger;)V", "invoke", "Lkotlin/Triple;", "Lru/yoomoney/sdk/auth/password/finish/PasswordFinish$State;", "Lru/yoomoney/sdk/march/Command;", "Lru/yoomoney/sdk/auth/password/finish/PasswordFinish$Action;", "Lru/yoomoney/sdk/auth/password/finish/PasswordFinish$Effect;", "state", "action", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class PasswordFinishBusinessLogic implements PasswordFinish.BusinessLogic {

    @Nullable
    private final PasswordFinish.AnalyticsLogger analyticsLogger;

    public PasswordFinishBusinessLogic(@NotNull PasswordFinish.BusinessLogicEventsSender businessLogicEventsSender, @Nullable PasswordFinish.AnalyticsLogger analyticsLogger) {
        Intrinsics.m151744j(businessLogicEventsSender, "businessLogicEventsSender");
        this.analyticsLogger = analyticsLogger;
        businessLogicEventsSender.send();
    }

    @Override // ru.yoomoney.sdk.auth.password.finish.PasswordFinish.BusinessLogic, kotlin.jvm.functions.Function2
    @NotNull
    public Triple<PasswordFinish.State, Command<?, PasswordFinish.Action>, PasswordFinish.Effect> invoke(@NotNull PasswordFinish.State state, @NotNull PasswordFinish.Action action) {
        Intrinsics.m151744j(state, "state");
        Intrinsics.m151744j(action, "action");
        PasswordFinish.AnalyticsLogger analyticsLogger = this.analyticsLogger;
        if (analyticsLogger != null) {
            analyticsLogger.invoke(state, action);
        }
        PasswordFinish.State.Content content = PasswordFinish.State.Content.INSTANCE;
        if (Intrinsics.m151739e(state, content)) {
            if (Intrinsics.m151739e(action, PasswordFinish.Action.Login.INSTANCE)) {
                return TripleBuildersKt.m167277b(PasswordFinish.State.Login.INSTANCE, PasswordFinish.Effect.ShowLogin.INSTANCE);
            }
        } else {
            if (!Intrinsics.m151739e(state, PasswordFinish.State.Login.INSTANCE)) {
                throw new NoWhenBranchMatchedException();
            }
            if (action instanceof PasswordFinish.Action.CloseWithResult) {
                return TripleBuildersKt.m167277b(state, new PasswordFinish.Effect.FinishWithResult(((PasswordFinish.Action.CloseWithResult) action).getData()));
            }
            if (Intrinsics.m151739e(action, PasswordFinish.Action.CancelLogin.INSTANCE)) {
                return TripleBuildersKt.m167276a(content);
            }
        }
        return TripleBuildersKt.m167276a(state);
    }
}
