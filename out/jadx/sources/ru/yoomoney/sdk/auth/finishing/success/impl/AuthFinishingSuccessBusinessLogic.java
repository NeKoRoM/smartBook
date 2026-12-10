package ru.yoomoney.sdk.auth.finishing.success.impl;

import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Triple;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import ru.yoomoney.sdk.auth.api.ProcessType;
import ru.yoomoney.sdk.auth.api.Result;
import ru.yoomoney.sdk.auth.api.enrollment.method.EnrollmentAcquireAuthorizationResponse;
import ru.yoomoney.sdk.auth.api.login.method.LoginAcquireAuthorizationResponse;
import ru.yoomoney.sdk.auth.api.migration.method.MigrationAcquireAuthorizationResponse;
import ru.yoomoney.sdk.auth.finishing.success.AuthFinishingSuccess;
import ru.yoomoney.sdk.auth.finishing.success.commands.AccountCommand;
import ru.yoomoney.sdk.auth.finishing.success.commands.EnrollmentAcquireAuthorizationCommand;
import ru.yoomoney.sdk.auth.finishing.success.commands.LoginAcquireAuthorizationCommand;
import ru.yoomoney.sdk.auth.finishing.success.commands.MigrationAcquireAuthorizationCommand;
import ru.yoomoney.sdk.auth.finishing.success.domain.AccountCommandResult;
import ru.yoomoney.sdk.march.Command;
import ru.yoomoney.sdk.march.TripleBuildersKt;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(m150670d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0004J\u001a\u0010\u0005\u001a\f\u0012\u0002\b\u0003\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\b\u001a\u00020\tH\u0002J9\u0010\n\u001a\"\u0012\u0004\u0012\u00020\f\u0012\u0010\u0012\u000e\u0012\u0002\b\u0003\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006\u0012\u0006\u0012\u0004\u0018\u00010\r0\u000b2\u0006\u0010\u000e\u001a\u00020\f2\u0006\u0010\b\u001a\u00020\u0007H\u0096\u0002R\u0010\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000f"}, m150671d2 = {"Lru/yoomoney/sdk/auth/finishing/success/impl/AuthFinishingSuccessBusinessLogic;", "Lru/yoomoney/sdk/auth/finishing/success/AuthFinishingSuccess$BusinessLogic;", "analyticsLogger", "Lru/yoomoney/sdk/auth/finishing/success/impl/AuthFinishingAnalyticsLogger;", "(Lru/yoomoney/sdk/auth/finishing/success/impl/AuthFinishingAnalyticsLogger;)V", "acquireAuthorizationCommand", "Lru/yoomoney/sdk/march/Command;", "Lru/yoomoney/sdk/auth/finishing/success/AuthFinishingSuccess$Action;", "action", "Lru/yoomoney/sdk/auth/finishing/success/AuthFinishingSuccess$Action$LoadAcquire;", "invoke", "Lkotlin/Triple;", "Lru/yoomoney/sdk/auth/finishing/success/AuthFinishingSuccess$State;", "Lru/yoomoney/sdk/auth/finishing/success/AuthFinishingSuccess$Effect;", "state", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class AuthFinishingSuccessBusinessLogic implements AuthFinishingSuccess.BusinessLogic {

    @Nullable
    private final AuthFinishingAnalyticsLogger analyticsLogger;

    /* JADX INFO: loaded from: classes.dex */
    @Metadata(m150672k = 3, m150673mv = {1, 7, 1}, m150675xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[ProcessType.values().length];
            iArr[ProcessType.MIGRATION.ordinal()] = 1;
            iArr[ProcessType.LOGIN.ordinal()] = 2;
            iArr[ProcessType.ENROLLMENT.ordinal()] = 3;
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.finishing.success.impl.AuthFinishingSuccessBusinessLogic$a */
    /* JADX INFO: loaded from: classes11.dex */
    public /* synthetic */ class C26464a extends FunctionReferenceImpl implements Function1<Result<? extends MigrationAcquireAuthorizationResponse>, AuthFinishingSuccess.Action> {

        /* JADX INFO: renamed from: a */
        public static final C26464a f188984a = new C26464a();

        public C26464a() {
            super(1, AuthFinishingSuccessBusinessLogicKt.class, "migrationTransformAcquireAuthorization", "migrationTransformAcquireAuthorization(Lru/yoomoney/sdk/auth/api/Result;)Lru/yoomoney/sdk/auth/finishing/success/AuthFinishingSuccess$Action;", 1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            Result p2 = (Result) obj;
            Intrinsics.m151744j(p2, "p0");
            return AuthFinishingSuccessBusinessLogicKt.migrationTransformAcquireAuthorization(p2);
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.finishing.success.impl.AuthFinishingSuccessBusinessLogic$b */
    /* JADX INFO: loaded from: classes6.dex */
    public /* synthetic */ class C26465b extends FunctionReferenceImpl implements Function1<Result<? extends LoginAcquireAuthorizationResponse>, AuthFinishingSuccess.Action> {

        /* JADX INFO: renamed from: a */
        public static final C26465b f188985a = new C26465b();

        public C26465b() {
            super(1, AuthFinishingSuccessBusinessLogicKt.class, "loginTransformAcquireAuthorization", "loginTransformAcquireAuthorization(Lru/yoomoney/sdk/auth/api/Result;)Lru/yoomoney/sdk/auth/finishing/success/AuthFinishingSuccess$Action;", 1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            Result p2 = (Result) obj;
            Intrinsics.m151744j(p2, "p0");
            return AuthFinishingSuccessBusinessLogicKt.loginTransformAcquireAuthorization(p2);
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.finishing.success.impl.AuthFinishingSuccessBusinessLogic$c */
    /* JADX INFO: loaded from: classes.dex */
    public /* synthetic */ class C26466c extends FunctionReferenceImpl implements Function1<Result<? extends EnrollmentAcquireAuthorizationResponse>, AuthFinishingSuccess.Action> {

        /* JADX INFO: renamed from: a */
        public static final C26466c f188986a = new C26466c();

        public C26466c() {
            super(1, AuthFinishingSuccessBusinessLogicKt.class, "enrollmentTransformAcquireAuthorization", "enrollmentTransformAcquireAuthorization(Lru/yoomoney/sdk/auth/api/Result;)Lru/yoomoney/sdk/auth/finishing/success/AuthFinishingSuccess$Action;", 1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            Result p2 = (Result) obj;
            Intrinsics.m151744j(p2, "p0");
            return AuthFinishingSuccessBusinessLogicKt.enrollmentTransformAcquireAuthorization(p2);
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.finishing.success.impl.AuthFinishingSuccessBusinessLogic$d */
    /* JADX INFO: loaded from: classes7.dex */
    public /* synthetic */ class C26467d extends FunctionReferenceImpl implements Function1<AccountCommandResult, AuthFinishingSuccess.Action> {

        /* JADX INFO: renamed from: a */
        public static final C26467d f188987a = new C26467d();

        public C26467d() {
            super(1, AuthFinishingSuccessBusinessLogicKt.class, "accountTransform", "accountTransform(Lru/yoomoney/sdk/auth/finishing/success/domain/AccountCommandResult;)Lru/yoomoney/sdk/auth/finishing/success/AuthFinishingSuccess$Action;", 1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            AccountCommandResult p2 = (AccountCommandResult) obj;
            Intrinsics.m151744j(p2, "p0");
            return AuthFinishingSuccessBusinessLogicKt.accountTransform(p2);
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.finishing.success.impl.AuthFinishingSuccessBusinessLogic$e */
    /* JADX INFO: loaded from: classes8.dex */
    public /* synthetic */ class C26468e extends FunctionReferenceImpl implements Function1<AccountCommandResult, AuthFinishingSuccess.Action> {

        /* JADX INFO: renamed from: a */
        public static final C26468e f188988a = new C26468e();

        public C26468e() {
            super(1, AuthFinishingSuccessBusinessLogicKt.class, "accountTransform", "accountTransform(Lru/yoomoney/sdk/auth/finishing/success/domain/AccountCommandResult;)Lru/yoomoney/sdk/auth/finishing/success/AuthFinishingSuccess$Action;", 1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            AccountCommandResult p2 = (AccountCommandResult) obj;
            Intrinsics.m151744j(p2, "p0");
            return AuthFinishingSuccessBusinessLogicKt.accountTransform(p2);
        }
    }

    public AuthFinishingSuccessBusinessLogic(@Nullable AuthFinishingAnalyticsLogger authFinishingAnalyticsLogger) {
        this.analyticsLogger = authFinishingAnalyticsLogger;
    }

    private final Command<?, AuthFinishingSuccess.Action> acquireAuthorizationCommand(AuthFinishingSuccess.Action.LoadAcquire action) {
        int i3 = WhenMappings.$EnumSwitchMapping$0[action.getProcessType().ordinal()];
        if (i3 == 1) {
            return new MigrationAcquireAuthorizationCommand(action.getProcessId(), C26464a.f188984a);
        }
        if (i3 == 2) {
            return new LoginAcquireAuthorizationCommand(action.getProcessId(), C26465b.f188985a);
        }
        if (i3 == 3) {
            return new EnrollmentAcquireAuthorizationCommand(action.getProcessId(), C26466c.f188986a);
        }
        throw new IllegalArgumentException("no command for process " + this);
    }

    /* JADX WARN: Code restructure failed: missing block: B:36:0x00b1, code lost:
    
        if ((r6 instanceof ru.yoomoney.sdk.auth.finishing.success.AuthFinishingSuccess.Action.LoadAcquire) != false) goto L47;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x00da, code lost:
    
        if ((r6 instanceof ru.yoomoney.sdk.auth.finishing.success.AuthFinishingSuccess.Action.LoadAcquire) != false) goto L47;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x00dc, code lost:
    
        r5 = ru.yoomoney.sdk.auth.finishing.success.AuthFinishingSuccess.State.Progress.INSTANCE;
     */
    @Override // ru.yoomoney.sdk.auth.finishing.success.AuthFinishingSuccess.BusinessLogic, kotlin.jvm.functions.Function2
    @NotNull
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Triple<AuthFinishingSuccess.State, Command<?, AuthFinishingSuccess.Action>, AuthFinishingSuccess.Effect> invoke(@NotNull AuthFinishingSuccess.State state, @NotNull AuthFinishingSuccess.Action action) {
        AccountCommand accountCommand;
        Object showNextStep;
        Intrinsics.m151744j(state, "state");
        Intrinsics.m151744j(action, "action");
        AuthFinishingAnalyticsLogger authFinishingAnalyticsLogger = this.analyticsLogger;
        if (authFinishingAnalyticsLogger != null) {
            authFinishingAnalyticsLogger.invoke(state, action);
        }
        if (!(state instanceof AuthFinishingSuccess.State.Progress)) {
            if (!(state instanceof AuthFinishingSuccess.State.Content)) {
                if (state instanceof AuthFinishingSuccess.State.ErrorAccount) {
                    if (action instanceof AuthFinishingSuccess.Action.LoadAccount) {
                        state = AuthFinishingSuccess.State.Progress.INSTANCE;
                        AuthFinishingSuccess.Action.LoadAccount loadAccount = (AuthFinishingSuccess.Action.LoadAccount) action;
                        accountCommand = new AccountCommand(loadAccount.getProcessType(), loadAccount.getAccessToken(), loadAccount.getBindSocialAccountResult(), C26468e.f188988a);
                        return TripleBuildersKt.m167278c(state, accountCommand);
                    }
                } else if (!(state instanceof AuthFinishingSuccess.State.ErrorAcquire)) {
                    throw new NoWhenBranchMatchedException();
                }
                return TripleBuildersKt.m167276a(state);
            }
            return TripleBuildersKt.m167278c(state, acquireAuthorizationCommand((AuthFinishingSuccess.Action.LoadAcquire) action));
        }
        if (!(action instanceof AuthFinishingSuccess.Action.LoadAppInfo)) {
            if (!(action instanceof AuthFinishingSuccess.Action.LoadAcquire)) {
                if (!(action instanceof AuthFinishingSuccess.Action.FailAcquire)) {
                    if (action instanceof AuthFinishingSuccess.Action.LoadAccount) {
                        AuthFinishingSuccess.Action.LoadAccount loadAccount2 = (AuthFinishingSuccess.Action.LoadAccount) action;
                        accountCommand = new AccountCommand(loadAccount2.getProcessType(), loadAccount2.getAccessToken(), loadAccount2.getBindSocialAccountResult(), C26467d.f188987a);
                        return TripleBuildersKt.m167278c(state, accountCommand);
                    }
                    if (action instanceof AuthFinishingSuccess.Action.SuccessAccount) {
                        AuthFinishingSuccess.Action.SuccessAccount successAccount = (AuthFinishingSuccess.Action.SuccessAccount) action;
                        showNextStep = new AuthFinishingSuccess.Effect.Finish(successAccount.getAccessToken(), successAccount.getUserAccount());
                    } else if (action instanceof AuthFinishingSuccess.Action.FailAccount) {
                        AuthFinishingSuccess.Action.FailAccount failAccount = (AuthFinishingSuccess.Action.FailAccount) action;
                        state = new AuthFinishingSuccess.State.ErrorAccount(failAccount.getAccessToken(), failAccount.getFailure());
                    } else {
                        if (!(action instanceof AuthFinishingSuccess.Action.NextStep)) {
                            throw new NoWhenBranchMatchedException();
                        }
                        showNextStep = new AuthFinishingSuccess.Effect.ShowNextStep(((AuthFinishingSuccess.Action.NextStep) action).getProcess());
                    }
                    return TripleBuildersKt.m167277b(state, showNextStep);
                }
                state = new AuthFinishingSuccess.State.ErrorAcquire(((AuthFinishingSuccess.Action.FailAcquire) action).getFailure());
            }
            return TripleBuildersKt.m167278c(state, acquireAuthorizationCommand((AuthFinishingSuccess.Action.LoadAcquire) action));
        }
        state = new AuthFinishingSuccess.State.Content(((AuthFinishingSuccess.Action.LoadAppInfo) action).getApplicationInfo());
        return TripleBuildersKt.m167276a(state);
    }
}
