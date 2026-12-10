package ru.yoomoney.sdk.auth.nickname.impl;

import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Triple;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import ru.yoomoney.sdk.auth.api.Result;
import ru.yoomoney.sdk.auth.api.account.model.UserAccount;
import ru.yoomoney.sdk.auth.nickname.Nickname;
import ru.yoomoney.sdk.auth.nickname.commands.SetNicknameCommand;
import ru.yoomoney.sdk.march.Command;
import ru.yoomoney.sdk.march.TripleBuildersKt;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(m150670d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0004J9\u0010\u0005\u001a\"\u0012\u0004\u0012\u00020\u0007\u0012\u0010\u0012\u000e\u0012\u0002\b\u0003\u0012\u0004\u0012\u00020\t\u0018\u00010\b\u0012\u0006\u0012\u0004\u0018\u00010\n0\u00062\u0006\u0010\u000b\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\tH\u0096\u0002R\u0010\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\r"}, m150671d2 = {"Lru/yoomoney/sdk/auth/nickname/impl/NicknameBusinessLogic;", "Lru/yoomoney/sdk/auth/nickname/Nickname$BusinessLogic;", "analyticsLogger", "Lru/yoomoney/sdk/auth/nickname/Nickname$AnalyticsLogger;", "(Lru/yoomoney/sdk/auth/nickname/Nickname$AnalyticsLogger;)V", "invoke", "Lkotlin/Triple;", "Lru/yoomoney/sdk/auth/nickname/Nickname$State;", "Lru/yoomoney/sdk/march/Command;", "Lru/yoomoney/sdk/auth/nickname/Nickname$Action;", "Lru/yoomoney/sdk/auth/nickname/Nickname$Effect;", "state", "action", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class NicknameBusinessLogic implements Nickname.BusinessLogic {

    @Nullable
    private final Nickname.AnalyticsLogger analyticsLogger;

    /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.nickname.impl.NicknameBusinessLogic$a */
    /* JADX INFO: loaded from: classes4.dex */
    public /* synthetic */ class C26516a extends FunctionReferenceImpl implements Function1<Result<? extends UserAccount>, Nickname.Action> {

        /* JADX INFO: renamed from: a */
        public static final C26516a f189076a = new C26516a();

        public C26516a() {
            super(1, NicknameBusinessLogicKt.class, "setNicknameTransform", "setNicknameTransform(Lru/yoomoney/sdk/auth/api/Result;)Lru/yoomoney/sdk/auth/nickname/Nickname$Action;", 1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            Result p2 = (Result) obj;
            Intrinsics.m151744j(p2, "p0");
            return NicknameBusinessLogicKt.setNicknameTransform(p2);
        }
    }

    public NicknameBusinessLogic(@Nullable Nickname.AnalyticsLogger analyticsLogger) {
        this.analyticsLogger = analyticsLogger;
    }

    @Override // ru.yoomoney.sdk.auth.nickname.Nickname.BusinessLogic, kotlin.jvm.functions.Function2
    @NotNull
    public Triple<Nickname.State, Command<?, Nickname.Action>, Nickname.Effect> invoke(@NotNull Nickname.State state, @NotNull Nickname.Action action) {
        Nickname.State.Content content;
        Object showError;
        Intrinsics.m151744j(state, "state");
        Intrinsics.m151744j(action, "action");
        Nickname.AnalyticsLogger analyticsLogger = this.analyticsLogger;
        if (analyticsLogger != null) {
            analyticsLogger.invoke(state, action);
        }
        if (!(state instanceof Nickname.State.Content)) {
            if (!(state instanceof Nickname.State.Progress)) {
                throw new NoWhenBranchMatchedException();
            }
            if (action instanceof Nickname.Action.SetNicknameSuccess) {
                content = new Nickname.State.Content(((Nickname.State.Progress) state).getNewNickname());
                showError = new Nickname.Effect.Finish(((Nickname.Action.SetNicknameSuccess) action).getUserAccount());
            } else if (action instanceof Nickname.Action.SetNicknameFail) {
                content = new Nickname.State.Content(((Nickname.State.Progress) state).getNewNickname());
                showError = new Nickname.Effect.ShowError(((Nickname.Action.SetNicknameFail) action).getFailure());
            }
            return TripleBuildersKt.m167277b(content, showError);
        }
        if (action instanceof Nickname.Action.NicknameChanged) {
            state = ((Nickname.State.Content) state).copy(((Nickname.Action.NicknameChanged) action).getNickname());
        } else if (action instanceof Nickname.Action.Submit) {
            Nickname.State.Content content2 = (Nickname.State.Content) state;
            return TripleBuildersKt.m167278c(new Nickname.State.Progress(content2.getNewNickname()), new SetNicknameCommand(((Nickname.Action.Submit) action).getAccessToken(), content2.getNewNickname(), C26516a.f189076a));
        }
        return TripleBuildersKt.m167276a(state);
    }
}
