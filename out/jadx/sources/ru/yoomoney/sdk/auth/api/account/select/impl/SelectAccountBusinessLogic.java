package ru.yoomoney.sdk.auth.api.account.select.impl;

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
import ru.yoomoney.sdk.auth.api.account.select.SelectAccount;
import ru.yoomoney.sdk.auth.api.account.select.commands.ChooseAccountCommand;
import ru.yoomoney.sdk.auth.api.account.select.commands.EnrollmentCommand;
import ru.yoomoney.sdk.auth.api.account.select.commands.EnrollmentLoginCommand;
import ru.yoomoney.sdk.auth.api.account.select.commands.PasswordRecoveryChooseAccountCommand;
import ru.yoomoney.sdk.auth.api.enrollment.method.EnrollmentSuggestAccountContinueResponse;
import ru.yoomoney.sdk.auth.api.login.method.LoginChooseAccountResponse;
import ru.yoomoney.sdk.auth.api.login.method.LoginResponse;
import ru.yoomoney.sdk.auth.api.passwordRecovery.method.PasswordRecoveryChooseAccountResponse;
import ru.yoomoney.sdk.auth.api.serverTime.ServerTimeRepository;
import ru.yoomoney.sdk.march.Command;
import ru.yoomoney.sdk.march.TripleBuildersKt;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(m150670d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006J9\u0010\u0007\u001a\"\u0012\u0004\u0012\u00020\t\u0012\u0010\u0012\u000e\u0012\u0002\b\u0003\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n\u0012\u0006\u0012\u0004\u0018\u00010\f0\b2\u0006\u0010\r\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\u000bH\u0096\u0002J\u001a\u0010\u000f\u001a\f\u0012\u0002\b\u0003\u0012\u0004\u0012\u00020\u000b0\n2\u0006\u0010\u000e\u001a\u00020\u0010H\u0002R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0011"}, m150671d2 = {"Lru/yoomoney/sdk/auth/api/account/select/impl/SelectAccountBusinessLogic;", "Lru/yoomoney/sdk/auth/api/account/select/SelectAccount$BusinessLogic;", "serverTimeRepository", "Lru/yoomoney/sdk/auth/api/serverTime/ServerTimeRepository;", "analyticsLogger", "Lru/yoomoney/sdk/auth/api/account/select/SelectAccount$AnalyticsLogger;", "(Lru/yoomoney/sdk/auth/api/serverTime/ServerTimeRepository;Lru/yoomoney/sdk/auth/api/account/select/SelectAccount$AnalyticsLogger;)V", "invoke", "Lkotlin/Triple;", "Lru/yoomoney/sdk/auth/api/account/select/SelectAccount$State;", "Lru/yoomoney/sdk/march/Command;", "Lru/yoomoney/sdk/auth/api/account/select/SelectAccount$Action;", "Lru/yoomoney/sdk/auth/api/account/select/SelectAccount$Effect;", "state", "action", "selectAccountCommand", "Lru/yoomoney/sdk/auth/api/account/select/SelectAccount$Action$SelectAccount;", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class SelectAccountBusinessLogic implements SelectAccount.BusinessLogic {

    @Nullable
    private final SelectAccount.AnalyticsLogger analyticsLogger;

    @NotNull
    private final ServerTimeRepository serverTimeRepository;

    /* JADX INFO: loaded from: classes12.dex */
    @Metadata(m150672k = 3, m150673mv = {1, 7, 1}, m150675xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[ProcessType.values().length];
            iArr[ProcessType.ENROLLMENT.ordinal()] = 1;
            iArr[ProcessType.LOGIN.ordinal()] = 2;
            iArr[ProcessType.PASSWORD_RECOVERY.ordinal()] = 3;
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.api.account.select.impl.SelectAccountBusinessLogic$a */
    /* JADX INFO: loaded from: classes10.dex */
    public /* synthetic */ class C26186a extends FunctionReferenceImpl implements Function1<Result<? extends EnrollmentSuggestAccountContinueResponse>, SelectAccount.Action> {

        /* JADX INFO: renamed from: a */
        public static final C26186a f188329a = new C26186a();

        public C26186a() {
            super(1, SelectAccountBusinessLogicKt.class, "enrollmentTransform", "enrollmentTransform(Lru/yoomoney/sdk/auth/api/Result;)Lru/yoomoney/sdk/auth/api/account/select/SelectAccount$Action;", 1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            Result p2 = (Result) obj;
            Intrinsics.m151744j(p2, "p0");
            return SelectAccountBusinessLogicKt.enrollmentTransform(p2);
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.api.account.select.impl.SelectAccountBusinessLogic$b */
    /* JADX INFO: loaded from: classes5.dex */
    public /* synthetic */ class C26187b extends FunctionReferenceImpl implements Function1<Result<? extends LoginResponse>, SelectAccount.Action> {

        /* JADX INFO: renamed from: a */
        public static final C26187b f188330a = new C26187b();

        public C26187b() {
            super(1, SelectAccountBusinessLogicKt.class, "loginTransform", "loginTransform(Lru/yoomoney/sdk/auth/api/Result;)Lru/yoomoney/sdk/auth/api/account/select/SelectAccount$Action;", 1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            Result p2 = (Result) obj;
            Intrinsics.m151744j(p2, "p0");
            return SelectAccountBusinessLogicKt.loginTransform(p2);
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.api.account.select.impl.SelectAccountBusinessLogic$c */
    /* JADX INFO: loaded from: classes12.dex */
    public /* synthetic */ class C26188c extends FunctionReferenceImpl implements Function1<Result<? extends LoginChooseAccountResponse>, SelectAccount.Action> {

        /* JADX INFO: renamed from: a */
        public static final C26188c f188331a = new C26188c();

        public C26188c() {
            super(1, SelectAccountBusinessLogicKt.class, "chooseAccountTransform", "chooseAccountTransform(Lru/yoomoney/sdk/auth/api/Result;)Lru/yoomoney/sdk/auth/api/account/select/SelectAccount$Action;", 1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            Result p2 = (Result) obj;
            Intrinsics.m151744j(p2, "p0");
            return SelectAccountBusinessLogicKt.chooseAccountTransform(p2);
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.api.account.select.impl.SelectAccountBusinessLogic$d */
    /* JADX INFO: loaded from: classes14.dex */
    public /* synthetic */ class C26189d extends FunctionReferenceImpl implements Function1<Result<? extends PasswordRecoveryChooseAccountResponse>, SelectAccount.Action> {

        /* JADX INFO: renamed from: a */
        public static final C26189d f188332a = new C26189d();

        public C26189d() {
            super(1, SelectAccountBusinessLogicKt.class, "passwordRecoveryChooseAccountTransform", "passwordRecoveryChooseAccountTransform(Lru/yoomoney/sdk/auth/api/Result;)Lru/yoomoney/sdk/auth/api/account/select/SelectAccount$Action;", 1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            Result p2 = (Result) obj;
            Intrinsics.m151744j(p2, "p0");
            return SelectAccountBusinessLogicKt.passwordRecoveryChooseAccountTransform(p2);
        }
    }

    public SelectAccountBusinessLogic(@NotNull ServerTimeRepository serverTimeRepository, @Nullable SelectAccount.AnalyticsLogger analyticsLogger) {
        Intrinsics.m151744j(serverTimeRepository, "serverTimeRepository");
        this.serverTimeRepository = serverTimeRepository;
        this.analyticsLogger = analyticsLogger;
    }

    private final Command<?, SelectAccount.Action> selectAccountCommand(SelectAccount.Action.SelectAccount action) {
        int i3 = WhenMappings.$EnumSwitchMapping$0[action.getProcessType().ordinal()];
        if (i3 == 1) {
            return new EnrollmentLoginCommand(action.getUid(), action.getProcessId(), C26187b.f188330a);
        }
        if (i3 == 2) {
            return new ChooseAccountCommand(action.getUid(), action.getProcessId(), C26188c.f188331a);
        }
        if (i3 == 3) {
            return new PasswordRecoveryChooseAccountCommand(action.getUid(), action.getProcessId(), C26189d.f188332a);
        }
        throw new IllegalArgumentException("no command for process " + this);
    }

    @Override // ru.yoomoney.sdk.auth.api.account.select.SelectAccount.BusinessLogic, kotlin.jvm.functions.Function2
    @NotNull
    public Triple<SelectAccount.State, Command<?, SelectAccount.Action>, SelectAccount.Effect> invoke(@NotNull SelectAccount.State state, @NotNull SelectAccount.Action action) {
        Object showPasswordRecoveryStep;
        Object obj;
        Intrinsics.m151744j(state, "state");
        Intrinsics.m151744j(action, "action");
        SelectAccount.AnalyticsLogger analyticsLogger = this.analyticsLogger;
        if (analyticsLogger != null) {
            analyticsLogger.invoke(state, action);
        }
        if (!(state instanceof SelectAccount.State.Content)) {
            throw new NoWhenBranchMatchedException();
        }
        if (!(action instanceof SelectAccount.Action.CreateNewAccount)) {
            if (action instanceof SelectAccount.Action.SelectAccount) {
                SelectAccount.Action.SelectAccount selectAccount = (SelectAccount.Action.SelectAccount) action;
                if (selectAccount.getExpireAt().isAfter(this.serverTimeRepository.getCurrentDateTime())) {
                    return TripleBuildersKt.m167278c(state, selectAccountCommand(selectAccount));
                }
            } else {
                if (!(action instanceof SelectAccount.Action.RestartProcess)) {
                    if (action instanceof SelectAccount.Action.SelectAccountSuccess) {
                        showPasswordRecoveryStep = new SelectAccount.Effect.ShowLoginStep(((SelectAccount.Action.SelectAccountSuccess) action).getLoginProcess());
                    } else if (action instanceof SelectAccount.Action.EnrollmentSuccess) {
                        showPasswordRecoveryStep = new SelectAccount.Effect.ShowEnrollmentStep(((SelectAccount.Action.EnrollmentSuccess) action).getEnrollmentProcess());
                    } else if (action instanceof SelectAccount.Action.ShowFailure) {
                        showPasswordRecoveryStep = new SelectAccount.Effect.ShowFailure(((SelectAccount.Action.ShowFailure) action).getFailure());
                    } else if (action instanceof SelectAccount.Action.MigrateAccount) {
                        SelectAccount.Action.MigrateAccount migrateAccount = (SelectAccount.Action.MigrateAccount) action;
                        showPasswordRecoveryStep = new SelectAccount.Effect.ShowMigrationStep(migrateAccount.getUid(), migrateAccount.getProcessType(), migrateAccount.getProcessId(), migrateAccount.getExpireAt());
                    } else {
                        if (!(action instanceof SelectAccount.Action.PasswordRecoverySelectAccountSuccess)) {
                            return TripleBuildersKt.m167276a(state);
                        }
                        showPasswordRecoveryStep = new SelectAccount.Effect.ShowPasswordRecoveryStep(((SelectAccount.Action.PasswordRecoverySelectAccountSuccess) action).getPasswordRecoveryProcess());
                    }
                    return TripleBuildersKt.m167277b(state, showPasswordRecoveryStep);
                }
                obj = SelectAccount.Effect.ResetProcess.INSTANCE;
            }
            return TripleBuildersKt.m167277b(state, obj);
        }
        SelectAccount.Action.CreateNewAccount createNewAccount = (SelectAccount.Action.CreateNewAccount) action;
        if (createNewAccount.getExpireAt().isAfter(this.serverTimeRepository.getCurrentDateTime())) {
            return TripleBuildersKt.m167278c(state, new EnrollmentCommand(createNewAccount.getProcessId(), C26186a.f188329a));
        }
        obj = SelectAccount.Effect.ShowExpireDialog.INSTANCE;
        return TripleBuildersKt.m167277b(state, obj);
    }
}
