package ru.yoomoney.sdk.auth.phone.enter.impl;

import java.io.IOException;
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
import ru.yoomoney.sdk.auth.api.account.phoneChange.method.PhoneChangeSetPhoneResponse;
import ru.yoomoney.sdk.auth.api.enrollment.method.EnrollmentSetPhoneResponse;
import ru.yoomoney.sdk.auth.api.migration.method.MigrationSetPhoneResponse;
import ru.yoomoney.sdk.auth.api.model.CountryCallingCode;
import ru.yoomoney.sdk.auth.api.passwordRecovery.method.PasswordRecoveryEnterPhoneResponse;
import ru.yoomoney.sdk.auth.api.serverTime.ServerTimeRepository;
import ru.yoomoney.sdk.auth.phone.enter.PhoneEnter;
import ru.yoomoney.sdk.auth.phone.enter.commands.EnrollmentSetPhoneCommand;
import ru.yoomoney.sdk.auth.phone.enter.commands.MigrationSetPhoneCommand;
import ru.yoomoney.sdk.auth.phone.enter.commands.PasswordRecoverySetPhoneCommand;
import ru.yoomoney.sdk.auth.phone.enter.commands.PhoneChangeSetPhoneCommand;
import ru.yoomoney.sdk.march.Command;
import ru.yoomoney.sdk.march.TripleBuildersKt;

/* JADX INFO: loaded from: classes12.dex */
@Metadata(m150670d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006J9\u0010\u0007\u001a\"\u0012\u0004\u0012\u00020\t\u0012\u0010\u0012\u000e\u0012\u0002\b\u0003\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n\u0012\u0006\u0012\u0004\u0018\u00010\f0\b2\u0006\u0010\r\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\u000bH\u0096\u0002J8\u0010\u000f\u001a\"\u0012\u0004\u0012\u00020\t\u0012\u0010\u0012\u000e\u0012\u0002\b\u0003\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n\u0012\u0006\u0012\u0004\u0018\u00010\f0\b2\u0006\u0010\r\u001a\u00020\u00102\u0006\u0010\u000e\u001a\u00020\u000bH\u0002J8\u0010\u0011\u001a\"\u0012\u0004\u0012\u00020\t\u0012\u0010\u0012\u000e\u0012\u0002\b\u0003\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n\u0012\u0006\u0012\u0004\u0018\u00010\f0\b2\u0006\u0010\r\u001a\u00020\u00122\u0006\u0010\u000e\u001a\u00020\u000bH\u0002J\"\u0010\u0013\u001a\f\u0012\u0002\b\u0003\u0012\u0004\u0012\u00020\u000b0\n2\u0006\u0010\r\u001a\u00020\u00122\u0006\u0010\u000e\u001a\u00020\u0014H\u0002R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0015"}, m150671d2 = {"Lru/yoomoney/sdk/auth/phone/enter/impl/PhoneEnterBusinessLogic;", "Lru/yoomoney/sdk/auth/phone/enter/PhoneEnter$BusinessLogic;", "serverTimeRepository", "Lru/yoomoney/sdk/auth/api/serverTime/ServerTimeRepository;", "analyticsLogger", "Lru/yoomoney/sdk/auth/phone/enter/PhoneEnter$AnalyticsLogger;", "(Lru/yoomoney/sdk/auth/api/serverTime/ServerTimeRepository;Lru/yoomoney/sdk/auth/phone/enter/PhoneEnter$AnalyticsLogger;)V", "invoke", "Lkotlin/Triple;", "Lru/yoomoney/sdk/auth/phone/enter/PhoneEnter$State;", "Lru/yoomoney/sdk/march/Command;", "Lru/yoomoney/sdk/auth/phone/enter/PhoneEnter$Action;", "Lru/yoomoney/sdk/auth/phone/enter/PhoneEnter$Effect;", "state", "action", "processStateConfirmPhoneAction", "Lru/yoomoney/sdk/auth/phone/enter/PhoneEnter$State$ConfirmPhone;", "processStateContentAction", "Lru/yoomoney/sdk/auth/phone/enter/PhoneEnter$State$Content;", "setPhoneCommand", "Lru/yoomoney/sdk/auth/phone/enter/PhoneEnter$Action$ConfirmPhone;", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class PhoneEnterBusinessLogic implements PhoneEnter.BusinessLogic {

    @Nullable
    private final PhoneEnter.AnalyticsLogger analyticsLogger;

    @NotNull
    private final ServerTimeRepository serverTimeRepository;

    /* JADX INFO: loaded from: classes14.dex */
    @Metadata(m150672k = 3, m150673mv = {1, 7, 1}, m150675xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[ProcessType.values().length];
            iArr[ProcessType.ENROLLMENT.ordinal()] = 1;
            iArr[ProcessType.MIGRATION.ordinal()] = 2;
            iArr[ProcessType.CHANGE_PHONE.ordinal()] = 3;
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.phone.enter.impl.PhoneEnterBusinessLogic$a */
    /* JADX INFO: loaded from: classes10.dex */
    public /* synthetic */ class C26732a extends FunctionReferenceImpl implements Function1<Result<? extends EnrollmentSetPhoneResponse>, PhoneEnter.Action> {

        /* JADX INFO: renamed from: a */
        public static final C26732a f189436a = new C26732a();

        public C26732a() {
            super(1, PhoneEnterBusinessLogicKt.class, "enrollmentSetPhoneTransform", "enrollmentSetPhoneTransform(Lru/yoomoney/sdk/auth/api/Result;)Lru/yoomoney/sdk/auth/phone/enter/PhoneEnter$Action;", 1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            Result p2 = (Result) obj;
            Intrinsics.m151744j(p2, "p0");
            return PhoneEnterBusinessLogicKt.enrollmentSetPhoneTransform(p2);
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.phone.enter.impl.PhoneEnterBusinessLogic$b */
    /* JADX INFO: loaded from: classes11.dex */
    public /* synthetic */ class C26733b extends FunctionReferenceImpl implements Function1<Result<? extends MigrationSetPhoneResponse>, PhoneEnter.Action> {

        /* JADX INFO: renamed from: a */
        public static final C26733b f189437a = new C26733b();

        public C26733b() {
            super(1, PhoneEnterBusinessLogicKt.class, "migrationSetPhoneTransform", "migrationSetPhoneTransform(Lru/yoomoney/sdk/auth/api/Result;)Lru/yoomoney/sdk/auth/phone/enter/PhoneEnter$Action;", 1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            Result p2 = (Result) obj;
            Intrinsics.m151744j(p2, "p0");
            return PhoneEnterBusinessLogicKt.migrationSetPhoneTransform(p2);
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.phone.enter.impl.PhoneEnterBusinessLogic$c */
    /* JADX INFO: loaded from: classes6.dex */
    public /* synthetic */ class C26734c extends FunctionReferenceImpl implements Function1<Result<? extends PhoneChangeSetPhoneResponse>, PhoneEnter.Action> {

        /* JADX INFO: renamed from: a */
        public static final C26734c f189438a = new C26734c();

        public C26734c() {
            super(1, PhoneEnterBusinessLogicKt.class, "phoneChangeSetPhoneTransform", "phoneChangeSetPhoneTransform(Lru/yoomoney/sdk/auth/api/Result;)Lru/yoomoney/sdk/auth/phone/enter/PhoneEnter$Action;", 1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            Result p2 = (Result) obj;
            Intrinsics.m151744j(p2, "p0");
            return PhoneEnterBusinessLogicKt.phoneChangeSetPhoneTransform(p2);
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.phone.enter.impl.PhoneEnterBusinessLogic$d */
    /* JADX INFO: loaded from: classes14.dex */
    public /* synthetic */ class C26735d extends FunctionReferenceImpl implements Function1<Result<? extends PasswordRecoveryEnterPhoneResponse>, PhoneEnter.Action> {

        /* JADX INFO: renamed from: a */
        public static final C26735d f189439a = new C26735d();

        public C26735d() {
            super(1, PhoneEnterBusinessLogicKt.class, "passwordRecoverySetPhoneTransform", "passwordRecoverySetPhoneTransform(Lru/yoomoney/sdk/auth/api/Result;)Lru/yoomoney/sdk/auth/phone/enter/PhoneEnter$Action;", 1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            Result p2 = (Result) obj;
            Intrinsics.m151744j(p2, "p0");
            return PhoneEnterBusinessLogicKt.passwordRecoverySetPhoneTransform(p2);
        }
    }

    public PhoneEnterBusinessLogic(@NotNull ServerTimeRepository serverTimeRepository, @Nullable PhoneEnter.AnalyticsLogger analyticsLogger) {
        Intrinsics.m151744j(serverTimeRepository, "serverTimeRepository");
        this.serverTimeRepository = serverTimeRepository;
        this.analyticsLogger = analyticsLogger;
    }

    private final Triple<PhoneEnter.State, Command<?, PhoneEnter.Action>, PhoneEnter.Effect> processStateConfirmPhoneAction(PhoneEnter.State.ConfirmPhone state, PhoneEnter.Action action) {
        PhoneEnter.State.Content content;
        Object showError;
        if (action instanceof PhoneEnter.Action.PhoneSetSuccess) {
            content = new PhoneEnter.State.Content(state.getSelectedCountry(), true, state.getOffersIsChecked());
            showError = new PhoneEnter.Effect.ShowNextStep(((PhoneEnter.Action.PhoneSetSuccess) action).getProcess());
        } else {
            if (!(action instanceof PhoneEnter.Action.ShowFailure)) {
                return TripleBuildersKt.m167276a(state);
            }
            content = new PhoneEnter.State.Content(state.getSelectedCountry(), true, state.getOffersIsChecked());
            showError = new PhoneEnter.Effect.ShowError(((PhoneEnter.Action.ShowFailure) action).getFailure());
        }
        return TripleBuildersKt.m167277b(content, showError);
    }

    private final Triple<PhoneEnter.State, Command<?, PhoneEnter.Action>, PhoneEnter.Effect> processStateContentAction(PhoneEnter.State.Content state, PhoneEnter.Action action) {
        Object obj;
        CountryCallingCode selectedCountry;
        int i3;
        Object obj2;
        boolean zIsValid;
        if (!(action instanceof PhoneEnter.Action.PhoneValidated)) {
            if (action instanceof PhoneEnter.Action.ShowCountries) {
                return TripleBuildersKt.m167277b(new PhoneEnter.State.Dialog(state), new PhoneEnter.Effect.ShowCountries(state.getSelectedCountry()));
            }
            if (!(action instanceof PhoneEnter.Action.ConfirmPhone)) {
                if (action instanceof PhoneEnter.Action.SelectCountry) {
                    selectedCountry = ((PhoneEnter.Action.SelectCountry) action).getSelectedCountry();
                    i3 = 6;
                    obj2 = null;
                    zIsValid = false;
                } else if (action instanceof PhoneEnter.Action.RestartProcess) {
                    obj = PhoneEnter.Effect.ResetProcess.INSTANCE;
                } else if (action instanceof PhoneEnter.Action.OpenAbout) {
                    obj = PhoneEnter.Effect.ShowAbout.INSTANCE;
                } else if (action instanceof PhoneEnter.Action.OpenIdentificationInfo) {
                    obj = PhoneEnter.Effect.ShowIdentificationInfo.INSTANCE;
                }
                return TripleBuildersKt.m167276a(state);
            }
            PhoneEnter.Action.ConfirmPhone confirmPhone = (PhoneEnter.Action.ConfirmPhone) action;
            if (confirmPhone.getExpireAt().isAfter(this.serverTimeRepository.getCurrentDateTime())) {
                return TripleBuildersKt.m167278c(new PhoneEnter.State.ConfirmPhone(confirmPhone.getPhone(), state.getSelectedCountry(), state.getOffersIsChecked()), setPhoneCommand(state, confirmPhone));
            }
            obj = PhoneEnter.Effect.ShowExpireDialog.INSTANCE;
            return TripleBuildersKt.m167277b(state, obj);
        }
        zIsValid = ((PhoneEnter.Action.PhoneValidated) action).isValid();
        i3 = 5;
        obj2 = null;
        selectedCountry = null;
        state = PhoneEnter.State.Content.copy$default(state, selectedCountry, zIsValid, false, i3, obj2);
        return TripleBuildersKt.m167276a(state);
    }

    private final Command<?, PhoneEnter.Action> setPhoneCommand(PhoneEnter.State.Content state, PhoneEnter.Action.ConfirmPhone action) throws IOException {
        Command<?, PhoneEnter.Action> enrollmentSetPhoneCommand;
        String phone = action.getPhone();
        StringBuilder sb = new StringBuilder();
        int length = phone.length();
        for (int i3 = 0; i3 < length; i3++) {
            char cCharAt = phone.charAt(i3);
            if (Character.isDigit(cCharAt) || cCharAt == '+') {
                sb.append(cCharAt);
            }
        }
        String string = sb.toString();
        Intrinsics.m151743i(string, "filterTo(StringBuilder(), predicate).toString()");
        int i4 = WhenMappings.$EnumSwitchMapping$0[action.getProcessType().ordinal()];
        if (i4 == 1) {
            enrollmentSetPhoneCommand = new EnrollmentSetPhoneCommand<>(action.getProcessId(), state.getSelectedCountry(), string, C26732a.f189436a);
        } else if (i4 == 2) {
            enrollmentSetPhoneCommand = new MigrationSetPhoneCommand<>(action.getProcessId(), state.getSelectedCountry(), string, C26733b.f189437a);
        } else {
            if (i4 != 3) {
                return new PasswordRecoverySetPhoneCommand(action.getProcessId(), action.getPhone(), C26735d.f189439a);
            }
            enrollmentSetPhoneCommand = new PhoneChangeSetPhoneCommand<>(action.getProcessId(), state.getSelectedCountry(), string, C26734c.f189438a);
        }
        return enrollmentSetPhoneCommand;
    }

    @Override // ru.yoomoney.sdk.auth.phone.enter.PhoneEnter.BusinessLogic, kotlin.jvm.functions.Function2
    @NotNull
    public Triple<PhoneEnter.State, Command<?, PhoneEnter.Action>, PhoneEnter.Effect> invoke(@NotNull PhoneEnter.State state, @NotNull PhoneEnter.Action action) {
        Intrinsics.m151744j(state, "state");
        Intrinsics.m151744j(action, "action");
        PhoneEnter.AnalyticsLogger analyticsLogger = this.analyticsLogger;
        if (analyticsLogger != null) {
            analyticsLogger.invoke(state, action);
        }
        if (state instanceof PhoneEnter.State.PreLoad) {
            if (action instanceof PhoneEnter.Action.LoadData) {
                PhoneEnter.Action.LoadData loadData = (PhoneEnter.Action.LoadData) action;
                if (loadData.getResultDataPhone() == null && loadData.getPredefinedPhone() != null) {
                    return TripleBuildersKt.m167277b(new PhoneEnter.State.Content(loadData.getSelectedCountry(), false, false, 6, null), new PhoneEnter.Effect.FillEditText(loadData.getPredefinedPhone()));
                }
                state = new PhoneEnter.State.Content(loadData.getSelectedCountry(), false, false, 6, null);
            }
        } else {
            if (state instanceof PhoneEnter.State.Content) {
                return processStateContentAction((PhoneEnter.State.Content) state, action);
            }
            if (state instanceof PhoneEnter.State.ConfirmPhone) {
                return processStateConfirmPhoneAction((PhoneEnter.State.ConfirmPhone) state, action);
            }
            if (!(state instanceof PhoneEnter.State.Dialog)) {
                throw new NoWhenBranchMatchedException();
            }
            if (action instanceof PhoneEnter.Action.SelectCountry) {
                state = PhoneEnter.State.Content.copy$default(((PhoneEnter.State.Dialog) state).getContent(), ((PhoneEnter.Action.SelectCountry) action).getSelectedCountry(), false, false, 4, null);
            } else if (action instanceof PhoneEnter.Action.CloseDialog) {
                state = ((PhoneEnter.State.Dialog) state).getContent();
            }
        }
        return TripleBuildersKt.m167276a(state);
    }
}
