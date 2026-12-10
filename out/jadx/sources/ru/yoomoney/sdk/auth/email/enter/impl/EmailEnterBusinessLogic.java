package ru.yoomoney.sdk.auth.email.enter.impl;

import androidx.core.util.PatternsCompat;
import java.util.regex.Pattern;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Triple;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import ru.yoomoney.sdk.auth.api.ProcessType;
import ru.yoomoney.sdk.auth.api.Result;
import ru.yoomoney.sdk.auth.api.account.emailChange.method.EmailChangeSetEmailResponse;
import ru.yoomoney.sdk.auth.api.enrollment.method.EnrollmentSetEmailResponse;
import ru.yoomoney.sdk.auth.api.migration.method.MigrationSetEmailResponse;
import ru.yoomoney.sdk.auth.api.serverTime.ServerTimeRepository;
import ru.yoomoney.sdk.auth.email.enter.EmailEnter;
import ru.yoomoney.sdk.auth.email.enter.commands.ChangeEmailSetEmailCommand;
import ru.yoomoney.sdk.auth.email.enter.commands.EnrollmentSetEmailCommand;
import ru.yoomoney.sdk.auth.email.enter.commands.MigrationSetEmailCommand;
import ru.yoomoney.sdk.march.Command;
import ru.yoomoney.sdk.march.TripleBuildersKt;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(m150670d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006J9\u0010\u0007\u001a\"\u0012\u0004\u0012\u00020\t\u0012\u0010\u0012\u000e\u0012\u0002\b\u0003\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n\u0012\u0006\u0012\u0004\u0018\u00010\f0\b2\u0006\u0010\r\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\u000bH\u0096\u0002J\u0010\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012H\u0002J8\u0010\u0013\u001a\"\u0012\u0004\u0012\u00020\t\u0012\u0010\u0012\u000e\u0012\u0002\b\u0003\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n\u0012\u0006\u0012\u0004\u0018\u00010\f0\b2\u0006\u0010\r\u001a\u00020\u00142\u0006\u0010\u000e\u001a\u00020\u000bH\u0002J8\u0010\u0015\u001a\"\u0012\u0004\u0012\u00020\t\u0012\u0010\u0012\u000e\u0012\u0002\b\u0003\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n\u0012\u0006\u0012\u0004\u0018\u00010\f0\b2\u0006\u0010\r\u001a\u00020\u00162\u0006\u0010\u000e\u001a\u00020\u000bH\u0002J\"\u0010\u0017\u001a\f\u0012\u0002\b\u0003\u0012\u0004\u0012\u00020\u000b0\n2\u0006\u0010\r\u001a\u00020\u00142\u0006\u0010\u000e\u001a\u00020\u0018H\u0002R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0019"}, m150671d2 = {"Lru/yoomoney/sdk/auth/email/enter/impl/EmailEnterBusinessLogic;", "Lru/yoomoney/sdk/auth/email/enter/EmailEnter$BusinessLogic;", "serverTimeRepository", "Lru/yoomoney/sdk/auth/api/serverTime/ServerTimeRepository;", "analyticsLogger", "Lru/yoomoney/sdk/auth/email/enter/EmailEnter$AnalyticsLogger;", "(Lru/yoomoney/sdk/auth/api/serverTime/ServerTimeRepository;Lru/yoomoney/sdk/auth/email/enter/EmailEnter$AnalyticsLogger;)V", "invoke", "Lkotlin/Triple;", "Lru/yoomoney/sdk/auth/email/enter/EmailEnter$State;", "Lru/yoomoney/sdk/march/Command;", "Lru/yoomoney/sdk/auth/email/enter/EmailEnter$Action;", "Lru/yoomoney/sdk/auth/email/enter/EmailEnter$Effect;", "state", "action", "isValidEmail", "", "email", "", "processStateContentAction", "Lru/yoomoney/sdk/auth/email/enter/EmailEnter$State$Content;", "processStateProgressAction", "Lru/yoomoney/sdk/auth/email/enter/EmailEnter$State$Progress;", "setEmailCommand", "Lru/yoomoney/sdk/auth/email/enter/EmailEnter$Action$SendEmail;", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class EmailEnterBusinessLogic implements EmailEnter.BusinessLogic {

    @Nullable
    private final EmailEnter.AnalyticsLogger analyticsLogger;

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
            iArr[ProcessType.CHANGE_EMAIL.ordinal()] = 3;
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.email.enter.impl.EmailEnterBusinessLogic$a */
    public /* synthetic */ class C26404a extends FunctionReferenceImpl implements Function1<Result<? extends EnrollmentSetEmailResponse>, EmailEnter.Action> {

        /* JADX INFO: renamed from: a */
        public static final C26404a f188924a = new C26404a();

        public C26404a() {
            super(1, EmailEnterBusinessLogicKt.class, "enrollmentTransformSendEmail", "enrollmentTransformSendEmail(Lru/yoomoney/sdk/auth/api/Result;)Lru/yoomoney/sdk/auth/email/enter/EmailEnter$Action;", 1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            Result p2 = (Result) obj;
            Intrinsics.m151744j(p2, "p0");
            return EmailEnterBusinessLogicKt.enrollmentTransformSendEmail(p2);
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.email.enter.impl.EmailEnterBusinessLogic$b */
    /* JADX INFO: loaded from: classes10.dex */
    public /* synthetic */ class C26405b extends FunctionReferenceImpl implements Function1<Result<? extends MigrationSetEmailResponse>, EmailEnter.Action> {

        /* JADX INFO: renamed from: a */
        public static final C26405b f188925a = new C26405b();

        public C26405b() {
            super(1, EmailEnterBusinessLogicKt.class, "migrationTransformSendEmail", "migrationTransformSendEmail(Lru/yoomoney/sdk/auth/api/Result;)Lru/yoomoney/sdk/auth/email/enter/EmailEnter$Action;", 1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            Result p2 = (Result) obj;
            Intrinsics.m151744j(p2, "p0");
            return EmailEnterBusinessLogicKt.migrationTransformSendEmail(p2);
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.email.enter.impl.EmailEnterBusinessLogic$c */
    /* JADX INFO: loaded from: classes14.dex */
    public /* synthetic */ class C26406c extends FunctionReferenceImpl implements Function1<Result<? extends EmailChangeSetEmailResponse>, EmailEnter.Action> {

        /* JADX INFO: renamed from: a */
        public static final C26406c f188926a = new C26406c();

        public C26406c() {
            super(1, EmailEnterBusinessLogicKt.class, "changeEmailTransformSendEmail", "changeEmailTransformSendEmail(Lru/yoomoney/sdk/auth/api/Result;)Lru/yoomoney/sdk/auth/email/enter/EmailEnter$Action;", 1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            Result p2 = (Result) obj;
            Intrinsics.m151744j(p2, "p0");
            return EmailEnterBusinessLogicKt.changeEmailTransformSendEmail(p2);
        }
    }

    public EmailEnterBusinessLogic(@NotNull ServerTimeRepository serverTimeRepository, @Nullable EmailEnter.AnalyticsLogger analyticsLogger) {
        Intrinsics.m151744j(serverTimeRepository, "serverTimeRepository");
        this.serverTimeRepository = serverTimeRepository;
        this.analyticsLogger = analyticsLogger;
    }

    private final boolean isValidEmail(String email) {
        if (email.length() >= 6) {
            Pattern EMAIL_ADDRESS = PatternsCompat.f35880j;
            Intrinsics.m151743i(EMAIL_ADDRESS, "EMAIL_ADDRESS");
            if (new Regex(EMAIL_ADDRESS).m157911i(email)) {
                return true;
            }
        }
        return false;
    }

    private final Triple<EmailEnter.State, Command<?, EmailEnter.Action>, EmailEnter.Effect> processStateContentAction(EmailEnter.State.Content state, EmailEnter.Action action) {
        Object obj;
        boolean zIsChecked;
        int i3;
        Object obj2;
        String email;
        boolean zIsValidEmail;
        if (!(action instanceof EmailEnter.Action.EmailChanged)) {
            if (!(action instanceof EmailEnter.Action.OffersChecked)) {
                if (action instanceof EmailEnter.Action.SendEmail) {
                    EmailEnter.Action.SendEmail sendEmail = (EmailEnter.Action.SendEmail) action;
                    if (sendEmail.getExpireAt().isAfter(this.serverTimeRepository.getCurrentDateTime())) {
                        return TripleBuildersKt.m167278c(new EmailEnter.State.Progress(state), setEmailCommand(state, sendEmail));
                    }
                    obj = EmailEnter.Effect.ShowExpireDialog.INSTANCE;
                } else if (action instanceof EmailEnter.Action.RestartProcess) {
                    obj = EmailEnter.Effect.ResetProcess.INSTANCE;
                }
                return TripleBuildersKt.m167277b(state, obj);
            }
            zIsChecked = ((EmailEnter.Action.OffersChecked) action).isChecked();
            i3 = 11;
            obj2 = null;
            email = null;
            zIsValidEmail = false;
            return TripleBuildersKt.m167276a(state);
        }
        EmailEnter.Action.EmailChanged emailChanged = (EmailEnter.Action.EmailChanged) action;
        email = emailChanged.getEmail();
        zIsValidEmail = isValidEmail(emailChanged.getEmail());
        i3 = 12;
        obj2 = null;
        zIsChecked = false;
        state = EmailEnter.State.Content.copy$default(state, email, zIsValidEmail, zIsChecked, null, i3, obj2);
        return TripleBuildersKt.m167276a(state);
    }

    private final Triple<EmailEnter.State, Command<?, EmailEnter.Action>, EmailEnter.Effect> processStateProgressAction(EmailEnter.State.Progress state, EmailEnter.Action action) {
        EmailEnter.State.Content content;
        Object showFailure;
        if (action instanceof EmailEnter.Action.SendEmailSuccess) {
            content = state.getContent();
            showFailure = new EmailEnter.Effect.ShowNextStep(((EmailEnter.Action.SendEmailSuccess) action).getProcess());
        } else {
            if (!(action instanceof EmailEnter.Action.SendEmailFailure)) {
                return TripleBuildersKt.m167276a(state);
            }
            content = state.getContent();
            showFailure = new EmailEnter.Effect.ShowFailure(((EmailEnter.Action.SendEmailFailure) action).getFailure());
        }
        return TripleBuildersKt.m167277b(content, showFailure);
    }

    private final Command<?, EmailEnter.Action> setEmailCommand(EmailEnter.State.Content state, EmailEnter.Action.SendEmail action) {
        int i3 = WhenMappings.$EnumSwitchMapping$0[action.getProcessType().ordinal()];
        if (i3 == 1) {
            return new EnrollmentSetEmailCommand(state.getEmail(), action.getProcessId(), C26404a.f188924a);
        }
        if (i3 == 2) {
            return new MigrationSetEmailCommand(state.getEmail(), action.getProcessId(), C26405b.f188925a);
        }
        if (i3 == 3) {
            return new ChangeEmailSetEmailCommand(state.getEmail(), action.getProcessId(), C26406c.f188926a);
        }
        throw new IllegalArgumentException("no command for process " + this);
    }

    @Override // ru.yoomoney.sdk.auth.email.enter.EmailEnter.BusinessLogic, kotlin.jvm.functions.Function2
    @NotNull
    public Triple<EmailEnter.State, Command<?, EmailEnter.Action>, EmailEnter.Effect> invoke(@NotNull EmailEnter.State state, @NotNull EmailEnter.Action action) {
        Intrinsics.m151744j(state, "state");
        Intrinsics.m151744j(action, "action");
        EmailEnter.AnalyticsLogger analyticsLogger = this.analyticsLogger;
        if (analyticsLogger != null) {
            analyticsLogger.invoke(state, action);
        }
        if (state instanceof EmailEnter.State.Content) {
            return processStateContentAction((EmailEnter.State.Content) state, action);
        }
        if (state instanceof EmailEnter.State.Progress) {
            return processStateProgressAction((EmailEnter.State.Progress) state, action);
        }
        throw new NoWhenBranchMatchedException();
    }
}
