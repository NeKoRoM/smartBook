package ru.yoomoney.sdk.auth.api.login.impl;

import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Triple;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import ru.yoomoney.sdk.auth.api.Result;
import ru.yoomoney.sdk.auth.api.login.LoginEnter;
import ru.yoomoney.sdk.auth.api.login.commands.EnterIdentifierCommand;
import ru.yoomoney.sdk.auth.api.login.method.LoginEnterIdentifierResponse;
import ru.yoomoney.sdk.auth.api.serverTime.ServerTimeRepository;
import ru.yoomoney.sdk.march.Command;
import ru.yoomoney.sdk.march.TripleBuildersKt;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(m150670d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006J9\u0010\u0007\u001a\"\u0012\u0004\u0012\u00020\t\u0012\u0010\u0012\u000e\u0012\u0002\b\u0003\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n\u0012\u0006\u0012\u0004\u0018\u00010\f0\b2\u0006\u0010\r\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\u000bH\u0096\u0002R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000f"}, m150671d2 = {"Lru/yoomoney/sdk/auth/api/login/impl/LoginEnterBusinessLogic;", "Lru/yoomoney/sdk/auth/api/login/LoginEnter$BusinessLogic;", "serverTimeRepository", "Lru/yoomoney/sdk/auth/api/serverTime/ServerTimeRepository;", "loginEnterAnalyticsLogger", "Lru/yoomoney/sdk/auth/api/login/impl/LoginEnterAnalyticsLogger;", "(Lru/yoomoney/sdk/auth/api/serverTime/ServerTimeRepository;Lru/yoomoney/sdk/auth/api/login/impl/LoginEnterAnalyticsLogger;)V", "invoke", "Lkotlin/Triple;", "Lru/yoomoney/sdk/auth/api/login/LoginEnter$State;", "Lru/yoomoney/sdk/march/Command;", "Lru/yoomoney/sdk/auth/api/login/LoginEnter$Action;", "Lru/yoomoney/sdk/auth/api/login/LoginEnter$Effect;", "state", "action", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class LoginEnterBusinessLogic implements LoginEnter.BusinessLogic {

    @Nullable
    private final LoginEnterAnalyticsLogger loginEnterAnalyticsLogger;

    @NotNull
    private final ServerTimeRepository serverTimeRepository;

    /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.api.login.impl.LoginEnterBusinessLogic$a */
    /* JADX INFO: loaded from: classes13.dex */
    public /* synthetic */ class C26252a extends FunctionReferenceImpl implements Function1<Result<? extends LoginEnterIdentifierResponse>, LoginEnter.Action> {

        /* JADX INFO: renamed from: a */
        public static final C26252a f188608a = new C26252a();

        public C26252a() {
            super(1, LoginEnterBusinessLogicKt.class, "transformEnterIdentifier", "transformEnterIdentifier(Lru/yoomoney/sdk/auth/api/Result;)Lru/yoomoney/sdk/auth/api/login/LoginEnter$Action;", 1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            Result p2 = (Result) obj;
            Intrinsics.m151744j(p2, "p0");
            return LoginEnterBusinessLogicKt.transformEnterIdentifier(p2);
        }
    }

    public LoginEnterBusinessLogic(@NotNull ServerTimeRepository serverTimeRepository, @Nullable LoginEnterAnalyticsLogger loginEnterAnalyticsLogger) {
        Intrinsics.m151744j(serverTimeRepository, "serverTimeRepository");
        this.serverTimeRepository = serverTimeRepository;
        this.loginEnterAnalyticsLogger = loginEnterAnalyticsLogger;
    }

    @Override // ru.yoomoney.sdk.auth.api.login.LoginEnter.BusinessLogic, kotlin.jvm.functions.Function2
    @NotNull
    public Triple<LoginEnter.State, Command<?, LoginEnter.Action>, LoginEnter.Effect> invoke(@NotNull LoginEnter.State state, @NotNull LoginEnter.Action action) {
        Object content;
        Object obj;
        Intrinsics.m151744j(state, "state");
        Intrinsics.m151744j(action, "action");
        LoginEnterAnalyticsLogger loginEnterAnalyticsLogger = this.loginEnterAnalyticsLogger;
        if (loginEnterAnalyticsLogger != null) {
            loginEnterAnalyticsLogger.invoke(state, action);
        }
        if (!(state instanceof LoginEnter.State.Content)) {
            if (state instanceof LoginEnter.State.Progress) {
                if (action instanceof LoginEnter.Action.EnterIdentifierSuccess) {
                    return TripleBuildersKt.m167277b(new LoginEnter.State.Content(((LoginEnter.State.Progress) state).getValue()), new LoginEnter.Effect.ShowNextStep(((LoginEnter.Action.EnterIdentifierSuccess) action).getProcess()));
                }
                if (action instanceof LoginEnter.Action.LoginEnterFailure) {
                    LoginEnter.State.Progress progress = (LoginEnter.State.Progress) state;
                    return TripleBuildersKt.m167277b(new LoginEnter.State.Content(progress.getValue()), new LoginEnter.Effect.ShowFailure(((LoginEnter.Action.LoginEnterFailure) action).getFailure(), progress.getValue()));
                }
            } else {
                if (!(state instanceof LoginEnter.State.LoginInformationDialog)) {
                    throw new NoWhenBranchMatchedException();
                }
                if (action instanceof LoginEnter.Action.CloseLoginInformationDialog) {
                    content = new LoginEnter.State.Content(((LoginEnter.State.LoginInformationDialog) state).getValue());
                    return TripleBuildersKt.m167276a(content);
                }
            }
            return TripleBuildersKt.m167276a(state);
        }
        if (action instanceof LoginEnter.Action.ShowLoginInformationDialog) {
            content = new LoginEnter.State.LoginInformationDialog(((LoginEnter.State.Content) state).getValue());
            return TripleBuildersKt.m167276a(content);
        }
        if (!(action instanceof LoginEnter.Action.LoginChanged)) {
            if (action instanceof LoginEnter.Action.Submit) {
                LoginEnter.Action.Submit submit = (LoginEnter.Action.Submit) action;
                if (submit.getExpireAt().isAfter(this.serverTimeRepository.getCurrentDateTime())) {
                    LoginEnter.State.Content content2 = (LoginEnter.State.Content) state;
                    return TripleBuildersKt.m167278c(new LoginEnter.State.Progress(content2.getValue()), new EnterIdentifierCommand(content2.getValue(), submit.getProcessId(), C26252a.f188608a));
                }
                obj = LoginEnter.Effect.ShowExpireDialog.INSTANCE;
            } else if (action instanceof LoginEnter.Action.RestartProcess) {
                obj = LoginEnter.Effect.ResetProcess.INSTANCE;
            } else if (action instanceof LoginEnter.Action.ShowMigrationDescriptionScreen) {
                obj = LoginEnter.Effect.OpenMigrationDescriptionScreen.INSTANCE;
            }
            return TripleBuildersKt.m167277b(state, obj);
        }
        state = ((LoginEnter.State.Content) state).copy(((LoginEnter.Action.LoginChanged) action).getValue());
        return TripleBuildersKt.m167276a(state);
    }
}
