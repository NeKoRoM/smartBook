package ru.yoomoney.sdk.auth.loading.impl;

import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Triple;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import ru.yoomoney.sdk.auth.Config;
import ru.yoomoney.sdk.auth.api.Result;
import ru.yoomoney.sdk.auth.api.account.socialAccount.model.OauthCodeParameters;
import ru.yoomoney.sdk.auth.api.account.socialAccount.model.OauthServiceProvider;
import ru.yoomoney.sdk.auth.api.account.socialAccount.model.VkOauthCodeParameters;
import ru.yoomoney.sdk.auth.api.enrollment.method.EnrollmentSetPhoneResponse;
import ru.yoomoney.sdk.auth.api.login.method.LoginEnterIdentifierResponse;
import ru.yoomoney.sdk.auth.api.login.method.LoginEnterOauthCodeResponse;
import ru.yoomoney.sdk.auth.api.login.method.LoginResponse;
import ru.yoomoney.sdk.auth.api.login.model.LoginProcessEnterOauthCode;
import ru.yoomoney.sdk.auth.api.migration.method.MigrationResponse;
import ru.yoomoney.sdk.auth.loading.AuthLoading;
import ru.yoomoney.sdk.auth.loading.commands.EnrollmentCommand;
import ru.yoomoney.sdk.auth.loading.commands.EnrollmentCommandResult;
import ru.yoomoney.sdk.auth.loading.commands.EnrollmentSetPhoneCommand;
import ru.yoomoney.sdk.auth.loading.commands.EnterIdentifierCommand;
import ru.yoomoney.sdk.auth.loading.commands.EnterOauthCodeSberCommand;
import ru.yoomoney.sdk.auth.loading.commands.EnterOauthCodeVkCommand;
import ru.yoomoney.sdk.auth.loading.commands.LoginCommand;
import ru.yoomoney.sdk.auth.loading.commands.LoginCommandResult;
import ru.yoomoney.sdk.auth.loading.commands.LoginSberCommand;
import ru.yoomoney.sdk.auth.loading.commands.LoginVkCommand;
import ru.yoomoney.sdk.auth.loading.commands.MigrationCommand;
import ru.yoomoney.sdk.march.Command;
import ru.yoomoney.sdk.march.TripleBuildersKt;

/* JADX INFO: loaded from: classes12.dex */
@Metadata(m150670d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\b\u0000\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J8\u0010\u0005\u001a\"\u0012\u0004\u0012\u00020\u0007\u0012\u0010\u0012\u000e\u0012\u0002\b\u0003\u0012\u0004\u0012\u00020\t\u0018\u00010\b\u0012\u0006\u0012\u0004\u0018\u00010\n0\u00062\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\tH\u0002J0\u0010\u000e\u001a\"\u0012\u0004\u0012\u00020\u0007\u0012\u0010\u0012\u000e\u0012\u0002\b\u0003\u0012\u0004\u0012\u00020\t\u0018\u00010\b\u0012\u0006\u0012\u0004\u0018\u00010\n0\u00062\u0006\u0010\r\u001a\u00020\u000fH\u0002J8\u0010\u0010\u001a\"\u0012\u0004\u0012\u00020\u0007\u0012\u0010\u0012\u000e\u0012\u0002\b\u0003\u0012\u0004\u0012\u00020\t\u0018\u00010\b\u0012\u0006\u0012\u0004\u0018\u00010\n0\u00062\u0006\u0010\u000b\u001a\u00020\u00112\u0006\u0010\r\u001a\u00020\tH\u0002J8\u0010\u0012\u001a\"\u0012\u0004\u0012\u00020\u0007\u0012\u0010\u0012\u000e\u0012\u0002\b\u0003\u0012\u0004\u0012\u00020\t\u0018\u00010\b\u0012\u0006\u0012\u0004\u0018\u00010\n0\u00062\u0006\u0010\u000b\u001a\u00020\u00132\u0006\u0010\r\u001a\u00020\tH\u0002J8\u0010\u0014\u001a\"\u0012\u0004\u0012\u00020\u0007\u0012\u0010\u0012\u000e\u0012\u0002\b\u0003\u0012\u0004\u0012\u00020\t\u0018\u00010\b\u0012\u0006\u0012\u0004\u0018\u00010\n0\u00062\u0006\u0010\u000b\u001a\u00020\u00152\u0006\u0010\r\u001a\u00020\tH\u0002J9\u0010\u0016\u001a\"\u0012\u0004\u0012\u00020\u0007\u0012\u0010\u0012\u000e\u0012\u0002\b\u0003\u0012\u0004\u0012\u00020\t\u0018\u00010\b\u0012\u0006\u0012\u0004\u0018\u00010\n0\u00062\u0006\u0010\u000b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\tH\u0096\u0002J0\u0010\u0017\u001a\"\u0012\u0004\u0012\u00020\u0007\u0012\u0010\u0012\u000e\u0012\u0002\b\u0003\u0012\u0004\u0012\u00020\t\u0018\u00010\b\u0012\u0006\u0012\u0004\u0018\u00010\n0\u00062\u0006\u0010\u0018\u001a\u00020\u0019H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001a"}, m150671d2 = {"Lru/yoomoney/sdk/auth/loading/impl/AuthLoadingBusinessLogic;", "Lru/yoomoney/sdk/auth/loading/AuthLoading$BusinessLogic;", "processType", "Lru/yoomoney/sdk/auth/Config$ProcessType;", "(Lru/yoomoney/sdk/auth/Config$ProcessType;)V", "handleErrorState", "Lkotlin/Triple;", "Lru/yoomoney/sdk/auth/loading/AuthLoading$State;", "Lru/yoomoney/sdk/march/Command;", "Lru/yoomoney/sdk/auth/loading/AuthLoading$Action;", "Lru/yoomoney/sdk/auth/loading/AuthLoading$Effect;", "state", "Lru/yoomoney/sdk/auth/loading/AuthLoading$State$Error;", "action", "handleLoginSuccessAction", "Lru/yoomoney/sdk/auth/loading/AuthLoading$Action$LoginSuccess;", "handleProgressState", "Lru/yoomoney/sdk/auth/loading/AuthLoading$State$Progress;", "handleSberIdAuthState", "Lru/yoomoney/sdk/auth/loading/AuthLoading$State$SberIdAuth;", "handleVkIdAuthState", "Lru/yoomoney/sdk/auth/loading/AuthLoading$State$VkIdAuth;", "invoke", "prepareLoadActionState", "isForcedEnrollment", "", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class AuthLoadingBusinessLogic implements AuthLoading.BusinessLogic {

    @NotNull
    private final Config.ProcessType processType;

    /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.loading.impl.AuthLoadingBusinessLogic$a */
    /* JADX INFO: loaded from: classes13.dex */
    public /* synthetic */ class C26492a extends FunctionReferenceImpl implements Function1<Result<? extends EnrollmentSetPhoneResponse>, AuthLoading.Action> {

        /* JADX INFO: renamed from: a */
        public static final C26492a f189051a = new C26492a();

        public C26492a() {
            super(1, AuthLoadingBusinessLogicKt.class, "transformEnrollmentSetPhone", "transformEnrollmentSetPhone(Lru/yoomoney/sdk/auth/api/Result;)Lru/yoomoney/sdk/auth/loading/AuthLoading$Action;", 1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            Result p2 = (Result) obj;
            Intrinsics.m151744j(p2, "p0");
            return AuthLoadingBusinessLogicKt.transformEnrollmentSetPhone(p2);
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.loading.impl.AuthLoadingBusinessLogic$b */
    /* JADX INFO: loaded from: classes14.dex */
    public /* synthetic */ class C26493b extends FunctionReferenceImpl implements Function1<Result<? extends LoginEnterIdentifierResponse>, AuthLoading.Action> {

        /* JADX INFO: renamed from: a */
        public static final C26493b f189052a = new C26493b();

        public C26493b() {
            super(1, AuthLoadingBusinessLogicKt.class, "transformEnterIdentifier", "transformEnterIdentifier(Lru/yoomoney/sdk/auth/api/Result;)Lru/yoomoney/sdk/auth/loading/AuthLoading$Action;", 1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            Result p2 = (Result) obj;
            Intrinsics.m151744j(p2, "p0");
            return AuthLoadingBusinessLogicKt.transformEnterIdentifier(p2);
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.loading.impl.AuthLoadingBusinessLogic$c */
    /* JADX INFO: loaded from: classes5.dex */
    public /* synthetic */ class C26494c extends FunctionReferenceImpl implements Function1<Result<? extends LoginEnterOauthCodeResponse>, AuthLoading.Action> {

        /* JADX INFO: renamed from: a */
        public static final C26494c f189053a = new C26494c();

        public C26494c() {
            super(1, AuthLoadingBusinessLogicKt.class, "transformEnterOauthSber", "transformEnterOauthSber(Lru/yoomoney/sdk/auth/api/Result;)Lru/yoomoney/sdk/auth/loading/AuthLoading$Action;", 1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            Result p2 = (Result) obj;
            Intrinsics.m151744j(p2, "p0");
            return AuthLoadingBusinessLogicKt.transformEnterOauthSber(p2);
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.loading.impl.AuthLoadingBusinessLogic$d */
    /* JADX INFO: loaded from: classes4.dex */
    public /* synthetic */ class C26495d extends FunctionReferenceImpl implements Function1<Result<? extends LoginEnterOauthCodeResponse>, AuthLoading.Action> {

        /* JADX INFO: renamed from: a */
        public static final C26495d f189054a = new C26495d();

        public C26495d() {
            super(1, AuthLoadingBusinessLogicKt.class, "transformEnterOauthVk", "transformEnterOauthVk(Lru/yoomoney/sdk/auth/api/Result;)Lru/yoomoney/sdk/auth/loading/AuthLoading$Action;", 1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            Result p2 = (Result) obj;
            Intrinsics.m151744j(p2, "p0");
            return AuthLoadingBusinessLogicKt.transformEnterOauthVk(p2);
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.loading.impl.AuthLoadingBusinessLogic$e */
    /* JADX INFO: loaded from: classes6.dex */
    public /* synthetic */ class C26496e extends FunctionReferenceImpl implements Function1<EnrollmentCommandResult, AuthLoading.Action> {

        /* JADX INFO: renamed from: a */
        public static final C26496e f189055a = new C26496e();

        public C26496e() {
            super(1, AuthLoadingBusinessLogicKt.class, "transformEnrollment", "transformEnrollment(Lru/yoomoney/sdk/auth/loading/commands/EnrollmentCommandResult;)Lru/yoomoney/sdk/auth/loading/AuthLoading$Action;", 1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            EnrollmentCommandResult p2 = (EnrollmentCommandResult) obj;
            Intrinsics.m151744j(p2, "p0");
            return AuthLoadingBusinessLogicKt.transformEnrollment(p2);
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.loading.impl.AuthLoadingBusinessLogic$f */
    /* JADX INFO: loaded from: classes13.dex */
    public /* synthetic */ class C26497f extends FunctionReferenceImpl implements Function1<LoginCommandResult, AuthLoading.Action> {

        /* JADX INFO: renamed from: a */
        public static final C26497f f189056a = new C26497f();

        public C26497f() {
            super(1, AuthLoadingBusinessLogicKt.class, "transformLogin", "transformLogin(Lru/yoomoney/sdk/auth/loading/commands/LoginCommandResult;)Lru/yoomoney/sdk/auth/loading/AuthLoading$Action;", 1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            LoginCommandResult p2 = (LoginCommandResult) obj;
            Intrinsics.m151744j(p2, "p0");
            return AuthLoadingBusinessLogicKt.transformLogin(p2);
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.loading.impl.AuthLoadingBusinessLogic$g */
    /* JADX INFO: loaded from: classes14.dex */
    public /* synthetic */ class C26498g extends FunctionReferenceImpl implements Function1<Result<? extends MigrationResponse>, AuthLoading.Action> {

        /* JADX INFO: renamed from: a */
        public static final C26498g f189057a = new C26498g();

        public C26498g() {
            super(1, AuthLoadingBusinessLogicKt.class, "transformMigration", "transformMigration(Lru/yoomoney/sdk/auth/api/Result;)Lru/yoomoney/sdk/auth/loading/AuthLoading$Action;", 1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            Result p2 = (Result) obj;
            Intrinsics.m151744j(p2, "p0");
            return AuthLoadingBusinessLogicKt.transformMigration(p2);
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.loading.impl.AuthLoadingBusinessLogic$h */
    /* JADX INFO: loaded from: classes5.dex */
    public /* synthetic */ class C26499h extends FunctionReferenceImpl implements Function1<Result<? extends LoginResponse>, AuthLoading.Action> {

        /* JADX INFO: renamed from: a */
        public static final C26499h f189058a = new C26499h();

        public C26499h() {
            super(1, AuthLoadingBusinessLogicKt.class, "transformLoginSber", "transformLoginSber(Lru/yoomoney/sdk/auth/api/Result;)Lru/yoomoney/sdk/auth/loading/AuthLoading$Action;", 1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            Result p2 = (Result) obj;
            Intrinsics.m151744j(p2, "p0");
            return AuthLoadingBusinessLogicKt.transformLoginSber(p2);
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.loading.impl.AuthLoadingBusinessLogic$i */
    /* JADX INFO: loaded from: classes9.dex */
    public /* synthetic */ class C26500i extends FunctionReferenceImpl implements Function1<Result<? extends LoginResponse>, AuthLoading.Action> {

        /* JADX INFO: renamed from: a */
        public static final C26500i f189059a = new C26500i();

        public C26500i() {
            super(1, AuthLoadingBusinessLogicKt.class, "transformLoginVk", "transformLoginVk(Lru/yoomoney/sdk/auth/api/Result;)Lru/yoomoney/sdk/auth/loading/AuthLoading$Action;", 1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            Result p2 = (Result) obj;
            Intrinsics.m151744j(p2, "p0");
            return AuthLoadingBusinessLogicKt.transformLoginVk(p2);
        }
    }

    public AuthLoadingBusinessLogic(@NotNull Config.ProcessType processType) {
        Intrinsics.m151744j(processType, "processType");
        this.processType = processType;
    }

    private final Triple<AuthLoading.State, Command<?, AuthLoading.Action>, AuthLoading.Effect> handleErrorState(AuthLoading.State.Error state, AuthLoading.Action action) {
        if (action instanceof AuthLoading.Action.Load) {
            return prepareLoadActionState(((AuthLoading.Action.Load) action).isForcedEnrollment());
        }
        return action instanceof AuthLoading.Action.Finish ? TripleBuildersKt.m167277b(state, AuthLoading.Effect.Close.INSTANCE) : TripleBuildersKt.m167276a(state);
    }

    private final Triple<AuthLoading.State, Command<?, AuthLoading.Action>, AuthLoading.Effect> handleLoginSuccessAction(AuthLoading.Action.LoginSuccess action) {
        Object vkIdAuth;
        if ((action.getProcess() instanceof LoginProcessEnterOauthCode) && ((LoginProcessEnterOauthCode) action.getProcess()).getOauthService() == OauthServiceProvider.SBER) {
            vkIdAuth = new AuthLoading.State.SberIdAuth((LoginProcessEnterOauthCode) action.getProcess());
        } else {
            if (!(action.getProcess() instanceof LoginProcessEnterOauthCode) || ((LoginProcessEnterOauthCode) action.getProcess()).getOauthService() != OauthServiceProvider.VK) {
                return TripleBuildersKt.m167277b(AuthLoading.State.Progress.INSTANCE, new AuthLoading.Effect.ShowLogin(action.getProcess()));
            }
            vkIdAuth = new AuthLoading.State.VkIdAuth((LoginProcessEnterOauthCode) action.getProcess());
        }
        return TripleBuildersKt.m167276a(vkIdAuth);
    }

    private final Triple<AuthLoading.State, Command<?, AuthLoading.Action>, AuthLoading.Effect> handleProgressState(AuthLoading.State.Progress state, AuthLoading.Action action) {
        AuthLoading.State.Progress progress;
        Object showEnrollment;
        AuthLoading.State.Progress progress2;
        Command enterIdentifierCommand;
        if (action instanceof AuthLoading.Action.Load) {
            return prepareLoadActionState(((AuthLoading.Action.Load) action).isForcedEnrollment());
        }
        if (action instanceof AuthLoading.Action.EnrollmentSuccess) {
            progress = AuthLoading.State.Progress.INSTANCE;
            showEnrollment = new AuthLoading.Effect.ShowEnrollment(((AuthLoading.Action.EnrollmentSuccess) action).getProcess());
        } else {
            if (action instanceof AuthLoading.Action.LoginSuccess) {
                return handleLoginSuccessAction((AuthLoading.Action.LoginSuccess) action);
            }
            if (!(action instanceof AuthLoading.Action.MigrationSuccess)) {
                if (action instanceof AuthLoading.Action.ExecuteEnrollmentSetPhone) {
                    progress2 = AuthLoading.State.Progress.INSTANCE;
                    AuthLoading.Action.ExecuteEnrollmentSetPhone executeEnrollmentSetPhone = (AuthLoading.Action.ExecuteEnrollmentSetPhone) action;
                    enterIdentifierCommand = new EnrollmentSetPhoneCommand(executeEnrollmentSetPhone.getProcess().getId(), executeEnrollmentSetPhone.getPhoneIdentifier(), C26492a.f189051a);
                } else if (action instanceof AuthLoading.Action.ExecuteEnterIdentifier) {
                    progress2 = AuthLoading.State.Progress.INSTANCE;
                    AuthLoading.Action.ExecuteEnterIdentifier executeEnterIdentifier = (AuthLoading.Action.ExecuteEnterIdentifier) action;
                    enterIdentifierCommand = new EnterIdentifierCommand(executeEnterIdentifier.getPhoneIdentifier().getPhone(), executeEnterIdentifier.getProcess().getId(), C26493b.f189052a);
                } else if (action instanceof AuthLoading.Action.EnterIdentifierSuccess) {
                    progress = AuthLoading.State.Progress.INSTANCE;
                    showEnrollment = new AuthLoading.Effect.ShowLogin(((AuthLoading.Action.EnterIdentifierSuccess) action).getProcess());
                } else {
                    if (!(action instanceof AuthLoading.Action.EnrollmentSetPhoneSuccess)) {
                        Object error = state;
                        if (action instanceof AuthLoading.Action.Fail) {
                            error = new AuthLoading.State.Error(((AuthLoading.Action.Fail) action).getFailure());
                        }
                        return TripleBuildersKt.m167276a(error);
                    }
                    progress = AuthLoading.State.Progress.INSTANCE;
                    showEnrollment = new AuthLoading.Effect.ShowEnrollment(((AuthLoading.Action.EnrollmentSetPhoneSuccess) action).getProcess());
                }
                return TripleBuildersKt.m167278c(progress2, enterIdentifierCommand);
            }
            progress = AuthLoading.State.Progress.INSTANCE;
            showEnrollment = new AuthLoading.Effect.ShowMigration(((AuthLoading.Action.MigrationSuccess) action).getProcess());
        }
        return TripleBuildersKt.m167277b(progress, showEnrollment);
    }

    private final Triple<AuthLoading.State, Command<?, AuthLoading.Action>, AuthLoading.Effect> handleSberIdAuthState(AuthLoading.State.SberIdAuth state, AuthLoading.Action action) {
        if (!(action instanceof AuthLoading.Action.HandleSberIdResponse)) {
            return TripleBuildersKt.m167276a(state);
        }
        AuthLoading.Action.HandleSberIdResponse handleSberIdResponse = (AuthLoading.Action.HandleSberIdResponse) action;
        return TripleBuildersKt.m167278c(AuthLoading.State.Progress.INSTANCE, new EnterOauthCodeSberCommand(state.getProcess().getId(), handleSberIdResponse.getUri(), handleSberIdResponse.getReturnUrl(), C26494c.f189053a));
    }

    private final Triple<AuthLoading.State, Command<?, AuthLoading.Action>, AuthLoading.Effect> handleVkIdAuthState(AuthLoading.State.VkIdAuth state, AuthLoading.Action action) {
        if (!(action instanceof AuthLoading.Action.HandleVkIdResponse)) {
            return TripleBuildersKt.m167276a(state);
        }
        AuthLoading.State.Progress progress = AuthLoading.State.Progress.INSTANCE;
        String id = state.getProcess().getId();
        AuthLoading.Action.HandleVkIdResponse handleVkIdResponse = (AuthLoading.Action.HandleVkIdResponse) action;
        String token = handleVkIdResponse.getToken();
        OauthCodeParameters oauthCodeParameters = state.getProcess().getOauthCodeParameters();
        Intrinsics.m151742h(oauthCodeParameters, "null cannot be cast to non-null type ru.yoomoney.sdk.auth.api.account.socialAccount.model.VkOauthCodeParameters");
        return TripleBuildersKt.m167278c(progress, new EnterOauthCodeVkCommand(id, token, ((VkOauthCodeParameters) oauthCodeParameters).getState(), handleVkIdResponse.getRedirectUrl(), handleVkIdResponse.getUuid(), C26495d.f189054a));
    }

    private final Triple<AuthLoading.State, Command<?, AuthLoading.Action>, AuthLoading.Effect> prepareLoadActionState(boolean isForcedEnrollment) {
        AuthLoading.State.Progress progress;
        Command enrollmentCommand;
        Config.ProcessType processType = this.processType;
        if (processType == Config.ProcessType.ENROLLMENT || isForcedEnrollment) {
            progress = AuthLoading.State.Progress.INSTANCE;
            enrollmentCommand = new EnrollmentCommand(C26496e.f189055a);
        } else if (processType == Config.ProcessType.LOGIN) {
            progress = AuthLoading.State.Progress.INSTANCE;
            enrollmentCommand = new LoginCommand(C26497f.f189056a);
        } else if (processType == Config.ProcessType.MIGRATION) {
            progress = AuthLoading.State.Progress.INSTANCE;
            enrollmentCommand = new MigrationCommand(C26498g.f189057a);
        } else if (processType == Config.ProcessType.LOGIN_SBER) {
            progress = AuthLoading.State.Progress.INSTANCE;
            enrollmentCommand = new LoginSberCommand(C26499h.f189058a);
        } else {
            if (processType != Config.ProcessType.LOGIN_VK) {
                throw new IllegalArgumentException("process type is not supported = " + this.processType);
            }
            progress = AuthLoading.State.Progress.INSTANCE;
            enrollmentCommand = new LoginVkCommand(C26500i.f189059a);
        }
        return TripleBuildersKt.m167278c(progress, enrollmentCommand);
    }

    @Override // ru.yoomoney.sdk.auth.loading.AuthLoading.BusinessLogic, kotlin.jvm.functions.Function2
    @NotNull
    public Triple<AuthLoading.State, Command<?, AuthLoading.Action>, AuthLoading.Effect> invoke(@NotNull AuthLoading.State state, @NotNull AuthLoading.Action action) {
        Intrinsics.m151744j(state, "state");
        Intrinsics.m151744j(action, "action");
        if (state instanceof AuthLoading.State.Progress) {
            return handleProgressState((AuthLoading.State.Progress) state, action);
        }
        if (state instanceof AuthLoading.State.Error) {
            return handleErrorState((AuthLoading.State.Error) state, action);
        }
        if (state instanceof AuthLoading.State.SberIdAuth) {
            return handleSberIdAuthState((AuthLoading.State.SberIdAuth) state, action);
        }
        if (state instanceof AuthLoading.State.VkIdAuth) {
            return handleVkIdAuthState((AuthLoading.State.VkIdAuth) state, action);
        }
        throw new NoWhenBranchMatchedException();
    }
}
