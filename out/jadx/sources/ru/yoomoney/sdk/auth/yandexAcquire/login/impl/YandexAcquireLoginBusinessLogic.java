package ru.yoomoney.sdk.auth.yandexAcquire.login.impl;

import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Triple;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import ru.yoomoney.sdk.auth.api.Result;
import ru.yoomoney.sdk.auth.api.login.method.LoginResponse;
import ru.yoomoney.sdk.auth.yandexAcquire.login.YandexAcquireLogin;
import ru.yoomoney.sdk.auth.yandexAcquire.login.commands.LoginCommand;
import ru.yoomoney.sdk.march.Command;
import ru.yoomoney.sdk.march.TripleBuildersKt;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(m150670d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J9\u0010\u0003\u001a\"\u0012\u0004\u0012\u00020\u0005\u0012\u0010\u0012\u000e\u0012\u0002\b\u0003\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006\u0012\u0006\u0012\u0004\u0018\u00010\b0\u00042\u0006\u0010\t\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u0007H\u0096\u0002¨\u0006\u000b"}, m150671d2 = {"Lru/yoomoney/sdk/auth/yandexAcquire/login/impl/YandexAcquireLoginBusinessLogic;", "Lru/yoomoney/sdk/auth/yandexAcquire/login/YandexAcquireLogin$BusinessLogic;", "()V", "invoke", "Lkotlin/Triple;", "Lru/yoomoney/sdk/auth/yandexAcquire/login/YandexAcquireLogin$State;", "Lru/yoomoney/sdk/march/Command;", "Lru/yoomoney/sdk/auth/yandexAcquire/login/YandexAcquireLogin$Action;", "Lru/yoomoney/sdk/auth/yandexAcquire/login/YandexAcquireLogin$Effect;", "state", "action", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class YandexAcquireLoginBusinessLogic implements YandexAcquireLogin.BusinessLogic {

    /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.yandexAcquire.login.impl.YandexAcquireLoginBusinessLogic$a */
    /* JADX INFO: loaded from: classes9.dex */
    public /* synthetic */ class C26905a extends FunctionReferenceImpl implements Function1<Result<? extends LoginResponse>, YandexAcquireLogin.Action> {

        /* JADX INFO: renamed from: a */
        public static final C26905a f189632a = new C26905a();

        public C26905a() {
            super(1, YandexAcquireLoginBusinessLogicKt.class, "transformLogin", "transformLogin(Lru/yoomoney/sdk/auth/api/Result;)Lru/yoomoney/sdk/auth/yandexAcquire/login/YandexAcquireLogin$Action;", 1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            Result p2 = (Result) obj;
            Intrinsics.m151744j(p2, "p0");
            return YandexAcquireLoginBusinessLogicKt.transformLogin(p2);
        }
    }

    @Override // ru.yoomoney.sdk.auth.yandexAcquire.login.YandexAcquireLogin.BusinessLogic, kotlin.jvm.functions.Function2
    @NotNull
    public Triple<YandexAcquireLogin.State, Command<?, YandexAcquireLogin.Action>, YandexAcquireLogin.Effect> invoke(@NotNull YandexAcquireLogin.State state, @NotNull YandexAcquireLogin.Action action) {
        Object showFailure;
        Intrinsics.m151744j(state, "state");
        Intrinsics.m151744j(action, "action");
        YandexAcquireLogin.State.Content content = YandexAcquireLogin.State.Content.INSTANCE;
        if (!Intrinsics.m151739e(state, content)) {
            if (!Intrinsics.m151739e(state, YandexAcquireLogin.State.Progress.INSTANCE)) {
                throw new NoWhenBranchMatchedException();
            }
            if (action instanceof YandexAcquireLogin.Action.LoginSuccess) {
                showFailure = new YandexAcquireLogin.Effect.ShowNextStep(((YandexAcquireLogin.Action.LoginSuccess) action).getProcess());
            } else if (action instanceof YandexAcquireLogin.Action.Fail) {
                showFailure = new YandexAcquireLogin.Effect.ShowFailure(((YandexAcquireLogin.Action.Fail) action).getFailure());
            }
            return TripleBuildersKt.m167277b(content, showFailure);
        }
        if (action instanceof YandexAcquireLogin.Action.Confirm) {
            return TripleBuildersKt.m167278c(YandexAcquireLogin.State.Progress.INSTANCE, new LoginCommand(C26905a.f189632a));
        }
        return TripleBuildersKt.m167276a(state);
    }
}
