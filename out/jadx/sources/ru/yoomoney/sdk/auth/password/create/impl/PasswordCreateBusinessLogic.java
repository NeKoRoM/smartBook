package ru.yoomoney.sdk.auth.password.create.impl;

import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Triple;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import ru.yoomoney.sdk.auth.api.ProcessType;
import ru.yoomoney.sdk.auth.api.Result;
import ru.yoomoney.sdk.auth.api.account.passwordChange.method.PasswordChangeSetPasswordResponse;
import ru.yoomoney.sdk.auth.api.enrollment.method.EnrollmentSetPasswordResponse;
import ru.yoomoney.sdk.auth.api.migration.method.MigrationSetPasswordResponse;
import ru.yoomoney.sdk.auth.api.passwordRecovery.method.PasswordRecoverySetPasswordResponse;
import ru.yoomoney.sdk.auth.api.serverTime.ServerTimeRepository;
import ru.yoomoney.sdk.auth.password.create.PasswordCreate;
import ru.yoomoney.sdk.auth.password.create.commands.EnrollmentSetPasswordCommand;
import ru.yoomoney.sdk.auth.password.create.commands.MigrationSetPasswordCommand;
import ru.yoomoney.sdk.auth.password.create.commands.PasswordChangeSetPasswordCommand;
import ru.yoomoney.sdk.auth.password.create.commands.PasswordRecoverySetPasswordCommand;
import ru.yoomoney.sdk.march.Command;
import ru.yoomoney.sdk.march.TripleBuildersKt;

/* JADX INFO: loaded from: classes14.dex */
@Metadata(m150670d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006J9\u0010\t\u001a\"\u0012\u0004\u0012\u00020\u000b\u0012\u0010\u0012\u000e\u0012\u0002\b\u0003\u0012\u0004\u0012\u00020\r\u0018\u00010\f\u0012\u0006\u0012\u0004\u0018\u00010\u000e0\n2\u0006\u0010\u000f\u001a\u00020\u000b2\u0006\u0010\u0010\u001a\u00020\rH\u0096\u0002J\u0018\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0014H\u0002J\u0010\u0010\u0016\u001a\u00020\u00122\u0006\u0010\u0017\u001a\u00020\u0014H\u0002J\u0010\u0010\u0018\u001a\u00020\u00122\u0006\u0010\u0017\u001a\u00020\u0014H\u0002J\u0010\u0010\u0019\u001a\u00020\u00122\u0006\u0010\u0017\u001a\u00020\u0014H\u0002J\u0018\u0010\u001a\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0014H\u0002J8\u0010\u001b\u001a\"\u0012\u0004\u0012\u00020\u000b\u0012\u0010\u0012\u000e\u0012\u0002\b\u0003\u0012\u0004\u0012\u00020\r\u0018\u00010\f\u0012\u0006\u0012\u0004\u0018\u00010\u000e0\n2\u0006\u0010\u000f\u001a\u00020\u001c2\u0006\u0010\u0010\u001a\u00020\rH\u0002J8\u0010\u001d\u001a\"\u0012\u0004\u0012\u00020\u000b\u0012\u0010\u0012\u000e\u0012\u0002\b\u0003\u0012\u0004\u0012\u00020\r\u0018\u00010\f\u0012\u0006\u0012\u0004\u0018\u00010\u000e0\n2\u0006\u0010\u000f\u001a\u00020\u001e2\u0006\u0010\u0010\u001a\u00020\rH\u0002J\"\u0010\u001f\u001a\f\u0012\u0002\b\u0003\u0012\u0004\u0012\u00020\r0\f2\u0006\u0010\u000f\u001a\u00020\u001c2\u0006\u0010\u0010\u001a\u00020 H\u0002J8\u0010!\u001a\"\u0012\u0004\u0012\u00020\u000b\u0012\u0010\u0012\u000e\u0012\u0002\b\u0003\u0012\u0004\u0012\u00020\r\u0018\u00010\f\u0012\u0006\u0012\u0004\u0018\u00010\u000e0\n2\u0006\u0010\u000f\u001a\u00020\u001c2\u0006\u0010\u0010\u001a\u00020 H\u0002JH\u0010\"\u001a\"\u0012\u0004\u0012\u00020\u000b\u0012\u0010\u0012\u000e\u0012\u0002\b\u0003\u0012\u0004\u0012\u00020\r\u0018\u00010\f\u0012\u0006\u0012\u0004\u0018\u00010\u000e0\n2\u0006\u0010\u000f\u001a\u00020\u001c2\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00142\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0002R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006#"}, m150671d2 = {"Lru/yoomoney/sdk/auth/password/create/impl/PasswordCreateBusinessLogic;", "Lru/yoomoney/sdk/auth/password/create/PasswordCreate$BusinessLogic;", "serverTimeRepository", "Lru/yoomoney/sdk/auth/api/serverTime/ServerTimeRepository;", "analyticsLogger", "Lru/yoomoney/sdk/auth/password/create/PasswordCreate$AnalyticsLogger;", "(Lru/yoomoney/sdk/auth/api/serverTime/ServerTimeRepository;Lru/yoomoney/sdk/auth/password/create/PasswordCreate$AnalyticsLogger;)V", "regexValidSymbols", "Lkotlin/text/Regex;", "invoke", "Lkotlin/Triple;", "Lru/yoomoney/sdk/auth/password/create/PasswordCreate$State;", "Lru/yoomoney/sdk/march/Command;", "Lru/yoomoney/sdk/auth/password/create/PasswordCreate$Action;", "Lru/yoomoney/sdk/auth/password/create/PasswordCreate$Effect;", "state", "action", "isValid", "", "firstPassword", "", "secondPassword", "isValidLength", "value", "isValidLetters", "isValidNumbersContains", "isValidSecondPassword", "processStateFillingPasswordAction", "Lru/yoomoney/sdk/auth/password/create/PasswordCreate$State$FillingPassword;", "processStateProgressAction", "Lru/yoomoney/sdk/auth/password/create/PasswordCreate$State$Progress;", "setPasswordCommand", "Lru/yoomoney/sdk/auth/password/create/PasswordCreate$Action$Submit;", "submitIfStateValidated", "validateState", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class PasswordCreateBusinessLogic implements PasswordCreate.BusinessLogic {

    @Nullable
    private final PasswordCreate.AnalyticsLogger analyticsLogger;

    @NotNull
    private final Regex regexValidSymbols;

    @NotNull
    private final ServerTimeRepository serverTimeRepository;

    /* JADX INFO: loaded from: classes5.dex */
    @Metadata(m150672k = 3, m150673mv = {1, 7, 1}, m150675xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[ProcessType.values().length];
            iArr[ProcessType.ENROLLMENT.ordinal()] = 1;
            iArr[ProcessType.CHANGE_PASSWORD.ordinal()] = 2;
            iArr[ProcessType.MIGRATION.ordinal()] = 3;
            iArr[ProcessType.PASSWORD_RECOVERY.ordinal()] = 4;
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.password.create.impl.PasswordCreateBusinessLogic$a */
    /* JADX INFO: loaded from: classes10.dex */
    public /* synthetic */ class C26609a extends FunctionReferenceImpl implements Function1<Result<? extends EnrollmentSetPasswordResponse>, PasswordCreate.Action> {

        /* JADX INFO: renamed from: a */
        public static final C26609a f189219a = new C26609a();

        public C26609a() {
            super(1, PasswordCreateBusinessLogicKt.class, "enrollmentTransformSetPassword", "enrollmentTransformSetPassword(Lru/yoomoney/sdk/auth/api/Result;)Lru/yoomoney/sdk/auth/password/create/PasswordCreate$Action;", 1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            Result p2 = (Result) obj;
            Intrinsics.m151744j(p2, "p0");
            return PasswordCreateBusinessLogicKt.enrollmentTransformSetPassword(p2);
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.password.create.impl.PasswordCreateBusinessLogic$b */
    /* JADX INFO: loaded from: classes6.dex */
    public /* synthetic */ class C26610b extends FunctionReferenceImpl implements Function1<Result<? extends PasswordChangeSetPasswordResponse>, PasswordCreate.Action> {

        /* JADX INFO: renamed from: a */
        public static final C26610b f189220a = new C26610b();

        public C26610b() {
            super(1, PasswordCreateBusinessLogicKt.class, "passwordChangeTransformSetPassword", "passwordChangeTransformSetPassword(Lru/yoomoney/sdk/auth/api/Result;)Lru/yoomoney/sdk/auth/password/create/PasswordCreate$Action;", 1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            Result p2 = (Result) obj;
            Intrinsics.m151744j(p2, "p0");
            return PasswordCreateBusinessLogicKt.passwordChangeTransformSetPassword(p2);
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.password.create.impl.PasswordCreateBusinessLogic$c */
    /* JADX INFO: loaded from: classes11.dex */
    public /* synthetic */ class C26611c extends FunctionReferenceImpl implements Function1<Result<? extends MigrationSetPasswordResponse>, PasswordCreate.Action> {

        /* JADX INFO: renamed from: a */
        public static final C26611c f189221a = new C26611c();

        public C26611c() {
            super(1, PasswordCreateBusinessLogicKt.class, "migrationTransformSetPassword", "migrationTransformSetPassword(Lru/yoomoney/sdk/auth/api/Result;)Lru/yoomoney/sdk/auth/password/create/PasswordCreate$Action;", 1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            Result p2 = (Result) obj;
            Intrinsics.m151744j(p2, "p0");
            return PasswordCreateBusinessLogicKt.migrationTransformSetPassword(p2);
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.password.create.impl.PasswordCreateBusinessLogic$d */
    /* JADX INFO: loaded from: classes13.dex */
    public /* synthetic */ class C26612d extends FunctionReferenceImpl implements Function1<Result<? extends PasswordRecoverySetPasswordResponse>, PasswordCreate.Action> {

        /* JADX INFO: renamed from: a */
        public static final C26612d f189222a = new C26612d();

        public C26612d() {
            super(1, PasswordCreateBusinessLogicKt.class, "passwordRecoveryTransformSetPassword", "passwordRecoveryTransformSetPassword(Lru/yoomoney/sdk/auth/api/Result;)Lru/yoomoney/sdk/auth/password/create/PasswordCreate$Action;", 1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            Result p2 = (Result) obj;
            Intrinsics.m151744j(p2, "p0");
            return PasswordCreateBusinessLogicKt.passwordRecoveryTransformSetPassword(p2);
        }
    }

    public PasswordCreateBusinessLogic(@NotNull ServerTimeRepository serverTimeRepository, @Nullable PasswordCreate.AnalyticsLogger analyticsLogger) {
        Intrinsics.m151744j(serverTimeRepository, "serverTimeRepository");
        this.serverTimeRepository = serverTimeRepository;
        this.analyticsLogger = analyticsLogger;
        this.regexValidSymbols = new Regex("^[A-Za-z0-9`@#$%^&*()_=+!\\\\\\[\\]{}:;\"|,.]+$");
    }

    private final boolean isValid(String firstPassword, String secondPassword) {
        return isValidLetters(firstPassword) && isValidLength(firstPassword) && isValidNumbersContains(firstPassword) && isValidSecondPassword(firstPassword, secondPassword);
    }

    private final boolean isValidLength(String value) {
        int length = StringsKt.m158044o1(value).toString().length();
        return 8 <= length && length < 31;
    }

    private final boolean isValidLetters(String value) {
        for (int i3 = 0; i3 < value.length(); i3++) {
            if (Character.isUpperCase(value.charAt(i3))) {
                for (int i4 = 0; i4 < value.length(); i4++) {
                    if (Character.isLowerCase(value.charAt(i4))) {
                        return this.regexValidSymbols.m157911i(value);
                    }
                }
                return false;
            }
        }
        return false;
    }

    private final boolean isValidNumbersContains(String value) {
        for (int i3 = 0; i3 < value.length(); i3++) {
            if (Character.isDigit(value.charAt(i3))) {
                return true;
            }
        }
        return false;
    }

    private final boolean isValidSecondPassword(String firstPassword, String secondPassword) {
        return Intrinsics.m151739e(firstPassword, secondPassword) && secondPassword.length() > 0;
    }

    private final Triple<PasswordCreate.State, Command<?, PasswordCreate.Action>, PasswordCreate.Effect> processStateFillingPasswordAction(PasswordCreate.State.FillingPassword state, PasswordCreate.Action action) {
        String value;
        int i3;
        Object obj;
        String value2;
        if (action instanceof PasswordCreate.Action.FirstPasswordChanged) {
            value2 = ((PasswordCreate.Action.FirstPasswordChanged) action).getValue();
            i3 = 4;
            obj = null;
            value = null;
        } else {
            if (!(action instanceof PasswordCreate.Action.SecondPasswordChanged)) {
                if (action instanceof PasswordCreate.Action.Submit) {
                    return submitIfStateValidated(state, (PasswordCreate.Action.Submit) action);
                }
                return action instanceof PasswordCreate.Action.RestartProcess ? TripleBuildersKt.m167277b(state, PasswordCreate.Effect.ResetProcess.INSTANCE) : TripleBuildersKt.m167276a(state);
            }
            value = ((PasswordCreate.Action.SecondPasswordChanged) action).getValue();
            i3 = 2;
            obj = null;
            value2 = null;
        }
        return validateState$default(this, state, value2, value, i3, obj);
    }

    private final Triple<PasswordCreate.State, Command<?, PasswordCreate.Action>, PasswordCreate.Effect> processStateProgressAction(PasswordCreate.State.Progress state, PasswordCreate.Action action) {
        PasswordCreate.State.FillingPassword fillingPassword;
        Object showNextStep;
        if (action instanceof PasswordCreate.Action.SetPasswordSuccess) {
            fillingPassword = new PasswordCreate.State.FillingPassword(state.getFirstPassword(), state.getSecondPassword(), false, false, false, 28, null);
            showNextStep = new PasswordCreate.Effect.ShowNextStep(((PasswordCreate.Action.SetPasswordSuccess) action).getProcess());
        } else if (action instanceof PasswordCreate.Action.SetPasswordFail) {
            fillingPassword = new PasswordCreate.State.FillingPassword(state.getFirstPassword(), state.getSecondPassword(), false, false, false, 28, null);
            showNextStep = new PasswordCreate.Effect.ShowError(((PasswordCreate.Action.SetPasswordFail) action).getError());
        } else if (action instanceof PasswordCreate.Action.PasswordCreateFailure) {
            fillingPassword = new PasswordCreate.State.FillingPassword(state.getFirstPassword(), state.getSecondPassword(), false, false, false, 28, null);
            showNextStep = new PasswordCreate.Effect.ShowFailure(((PasswordCreate.Action.PasswordCreateFailure) action).getFailure());
        } else {
            if (!(action instanceof PasswordCreate.Action.AcquireAuthorizationSuccess)) {
                return TripleBuildersKt.m167276a(state);
            }
            fillingPassword = new PasswordCreate.State.FillingPassword(state.getFirstPassword(), state.getSecondPassword(), false, false, false, 28, null);
            showNextStep = new PasswordCreate.Effect.ShowNextStep(((PasswordCreate.Action.AcquireAuthorizationSuccess) action).getProcess());
        }
        return TripleBuildersKt.m167277b(fillingPassword, showNextStep);
    }

    private final Command<?, PasswordCreate.Action> setPasswordCommand(PasswordCreate.State.FillingPassword state, PasswordCreate.Action.Submit action) {
        int i3 = WhenMappings.$EnumSwitchMapping$0[action.getProcessType().ordinal()];
        if (i3 == 1) {
            return new EnrollmentSetPasswordCommand(state.getFirstPassword(), action.getProcessId(), C26609a.f189219a);
        }
        if (i3 == 2) {
            return new PasswordChangeSetPasswordCommand(state.getFirstPassword(), action.getProcessId(), C26610b.f189220a);
        }
        if (i3 == 3) {
            return new MigrationSetPasswordCommand(state.getFirstPassword(), action.getProcessId(), C26611c.f189221a);
        }
        if (i3 == 4) {
            return new PasswordRecoverySetPasswordCommand(state.getFirstPassword(), action.getProcessId(), C26612d.f189222a);
        }
        throw new IllegalArgumentException("no command for process " + this);
    }

    private final Triple<PasswordCreate.State, Command<?, PasswordCreate.Action>, PasswordCreate.Effect> submitIfStateValidated(PasswordCreate.State.FillingPassword state, PasswordCreate.Action.Submit action) {
        Object showValidations;
        if (!action.getExpireAt().isAfter(this.serverTimeRepository.getCurrentDateTime())) {
            showValidations = PasswordCreate.Effect.ShowExpireDialog.INSTANCE;
        } else {
            if (isValid(state.getFirstPassword(), state.getSecondPassword())) {
                return TripleBuildersKt.m167278c(new PasswordCreate.State.Progress(state.getFirstPassword(), state.getSecondPassword()), setPasswordCommand(state, action));
            }
            showValidations = new PasswordCreate.Effect.ShowValidations(isValidLetters(state.getFirstPassword()) && isValidLength(state.getFirstPassword()) && isValidNumbersContains(state.getFirstPassword()), isValidSecondPassword(state.getFirstPassword(), state.getSecondPassword()));
        }
        return TripleBuildersKt.m167277b(state, showValidations);
    }

    private final Triple<PasswordCreate.State, Command<?, PasswordCreate.Action>, PasswordCreate.Effect> validateState(PasswordCreate.State.FillingPassword state, String firstPassword, String secondPassword) {
        String firstPassword2 = firstPassword == null ? state.getFirstPassword() : firstPassword;
        if (secondPassword == null) {
            secondPassword = state.getSecondPassword();
        }
        String str = secondPassword;
        boolean zIsValidLetters = isValidLetters(firstPassword == null ? state.getFirstPassword() : firstPassword);
        boolean zIsValidLength = isValidLength(firstPassword == null ? state.getFirstPassword() : firstPassword);
        if (firstPassword == null) {
            firstPassword = state.getFirstPassword();
        }
        return TripleBuildersKt.m167276a(state.copy(firstPassword2, str, zIsValidLetters, zIsValidLength, isValidNumbersContains(firstPassword)));
    }

    public static /* synthetic */ Triple validateState$default(PasswordCreateBusinessLogic passwordCreateBusinessLogic, PasswordCreate.State.FillingPassword fillingPassword, String str, String str2, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            str = null;
        }
        if ((i3 & 4) != 0) {
            str2 = null;
        }
        return passwordCreateBusinessLogic.validateState(fillingPassword, str, str2);
    }

    @Override // ru.yoomoney.sdk.auth.password.create.PasswordCreate.BusinessLogic, kotlin.jvm.functions.Function2
    @NotNull
    public Triple<PasswordCreate.State, Command<?, PasswordCreate.Action>, PasswordCreate.Effect> invoke(@NotNull PasswordCreate.State state, @NotNull PasswordCreate.Action action) {
        Intrinsics.m151744j(state, "state");
        Intrinsics.m151744j(action, "action");
        PasswordCreate.AnalyticsLogger analyticsLogger = this.analyticsLogger;
        if (analyticsLogger != null) {
            analyticsLogger.invoke(state, action);
        }
        if (state instanceof PasswordCreate.State.FillingPassword) {
            return processStateFillingPasswordAction((PasswordCreate.State.FillingPassword) state, action);
        }
        if (state instanceof PasswordCreate.State.Progress) {
            return processStateProgressAction((PasswordCreate.State.Progress) state, action);
        }
        throw new NoWhenBranchMatchedException();
    }
}
