package ru.yoomoney.sdk.auth.email.confirm.impl;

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
import ru.yoomoney.sdk.auth.api.account.emailChange.method.EmailChangeConfirmEmailForgotResponse;
import ru.yoomoney.sdk.auth.api.account.emailChange.method.EmailChangeConfirmEmailResendResponse;
import ru.yoomoney.sdk.auth.api.account.emailChange.method.EmailChangeConfirmEmailResponse;
import ru.yoomoney.sdk.auth.api.account.passwordChange.method.PasswordChangeConfirmEmailForgotResponse;
import ru.yoomoney.sdk.auth.api.account.passwordChange.method.PasswordChangeConfirmEmailResendResponse;
import ru.yoomoney.sdk.auth.api.account.passwordChange.method.PasswordChangeConfirmEmailResponse;
import ru.yoomoney.sdk.auth.api.enrollment.method.EnrollmentConfirmEmailResendResponse;
import ru.yoomoney.sdk.auth.api.enrollment.method.EnrollmentConfirmEmailResponse;
import ru.yoomoney.sdk.auth.api.login.method.LoginConfirmEmailResendResponse;
import ru.yoomoney.sdk.auth.api.login.method.LoginConfirmEmailResponse;
import ru.yoomoney.sdk.auth.api.migration.method.MigrationConfirmEmailResendResponse;
import ru.yoomoney.sdk.auth.api.migration.method.MigrationConfirmEmailResponse;
import ru.yoomoney.sdk.auth.api.passwordRecovery.method.PasswordRecoveryConfirmEmailResendResponse;
import ru.yoomoney.sdk.auth.api.passwordRecovery.method.PasswordRecoveryConfirmEmailResponse;
import ru.yoomoney.sdk.auth.api.serverTime.ServerTimeRepository;
import ru.yoomoney.sdk.auth.email.confirm.EmailConfirm;
import ru.yoomoney.sdk.auth.email.confirm.commands.ChangeEmailConfirmEmailCommand;
import ru.yoomoney.sdk.auth.email.confirm.commands.ChangeEmailConfirmEmailForgotCommand;
import ru.yoomoney.sdk.auth.email.confirm.commands.ChangeEmailConfirmEmailResendCommand;
import ru.yoomoney.sdk.auth.email.confirm.commands.ChangePasswordConfirmEmailCommand;
import ru.yoomoney.sdk.auth.email.confirm.commands.ChangePasswordConfirmEmailForgotCommand;
import ru.yoomoney.sdk.auth.email.confirm.commands.ChangePasswordConfirmEmailResendCommand;
import ru.yoomoney.sdk.auth.email.confirm.commands.EnrollmentConfirmEmailCommand;
import ru.yoomoney.sdk.auth.email.confirm.commands.EnrollmentConfirmEmailResendCommand;
import ru.yoomoney.sdk.auth.email.confirm.commands.LoginConfirmEmailCommand;
import ru.yoomoney.sdk.auth.email.confirm.commands.LoginConfirmEmailResendCommand;
import ru.yoomoney.sdk.auth.email.confirm.commands.MigrationConfirmEmailCommand;
import ru.yoomoney.sdk.auth.email.confirm.commands.MigrationConfirmEmailResendCommand;
import ru.yoomoney.sdk.auth.email.confirm.commands.PasswordRecoveryConfirmEmailCommand;
import ru.yoomoney.sdk.auth.email.confirm.commands.PasswordRecoveryConfirmEmailResendCommand;
import ru.yoomoney.sdk.march.Command;
import ru.yoomoney.sdk.march.TripleBuildersKt;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(m150670d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006J\"\u0010\u0007\u001a\f\u0012\u0002\b\u0003\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH\u0002J\u001a\u0010\u000e\u001a\f\u0012\u0002\b\u0003\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010\f\u001a\u00020\u000fH\u0002J\u001a\u0010\u0010\u001a\f\u0012\u0002\b\u0003\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010\f\u001a\u00020\u0011H\u0002J9\u0010\u0012\u001a\"\u0012\u0004\u0012\u00020\u0014\u0012\u0010\u0012\u000e\u0012\u0002\b\u0003\u0012\u0004\u0012\u00020\t\u0018\u00010\b\u0012\u0006\u0012\u0004\u0018\u00010\u00150\u00132\u0006\u0010\n\u001a\u00020\u00142\u0006\u0010\f\u001a\u00020\tH\u0096\u0002J8\u0010\u0016\u001a\"\u0012\u0004\u0012\u00020\u0014\u0012\u0010\u0012\u000e\u0012\u0002\b\u0003\u0012\u0004\u0012\u00020\t\u0018\u00010\b\u0012\u0006\u0012\u0004\u0018\u00010\u00150\u00132\u0006\u0010\n\u001a\u00020\u00172\u0006\u0010\f\u001a\u00020\tH\u0002J8\u0010\u0018\u001a\"\u0012\u0004\u0012\u00020\u0014\u0012\u0010\u0012\u000e\u0012\u0002\b\u0003\u0012\u0004\u0012\u00020\t\u0018\u00010\b\u0012\u0006\u0012\u0004\u0018\u00010\u00150\u00132\u0006\u0010\n\u001a\u00020\u00192\u0006\u0010\f\u001a\u00020\tH\u0002J8\u0010\u001a\u001a\"\u0012\u0004\u0012\u00020\u0014\u0012\u0010\u0012\u000e\u0012\u0002\b\u0003\u0012\u0004\u0012\u00020\t\u0018\u00010\b\u0012\u0006\u0012\u0004\u0018\u00010\u00150\u00132\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\tH\u0002R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001b"}, m150671d2 = {"Lru/yoomoney/sdk/auth/email/confirm/impl/EmailConfirmBusinessLogic;", "Lru/yoomoney/sdk/auth/email/confirm/EmailConfirm$BusinessLogic;", "serverTimeRepository", "Lru/yoomoney/sdk/auth/api/serverTime/ServerTimeRepository;", "analyticsLogger", "Lru/yoomoney/sdk/auth/email/confirm/EmailConfirm$AnalyticsLogger;", "(Lru/yoomoney/sdk/auth/api/serverTime/ServerTimeRepository;Lru/yoomoney/sdk/auth/email/confirm/EmailConfirm$AnalyticsLogger;)V", "confirmEmailCommand", "Lru/yoomoney/sdk/march/Command;", "Lru/yoomoney/sdk/auth/email/confirm/EmailConfirm$Action;", "state", "Lru/yoomoney/sdk/auth/email/confirm/EmailConfirm$State$Valid;", "action", "Lru/yoomoney/sdk/auth/email/confirm/EmailConfirm$Action$Submit;", "confirmEmailForgotCommand", "Lru/yoomoney/sdk/auth/email/confirm/EmailConfirm$Action$Forgot;", "confirmEmailResendCommand", "Lru/yoomoney/sdk/auth/email/confirm/EmailConfirm$Action$Retry;", "invoke", "Lkotlin/Triple;", "Lru/yoomoney/sdk/auth/email/confirm/EmailConfirm$State;", "Lru/yoomoney/sdk/auth/email/confirm/EmailConfirm$Effect;", "processStateInvalidAction", "Lru/yoomoney/sdk/auth/email/confirm/EmailConfirm$State$Invalid;", "processStateProgressAction", "Lru/yoomoney/sdk/auth/email/confirm/EmailConfirm$State$Progress;", "processStateValidAction", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class EmailConfirmBusinessLogic implements EmailConfirm.BusinessLogic {

    @Nullable
    private final EmailConfirm.AnalyticsLogger analyticsLogger;

    @NotNull
    private final ServerTimeRepository serverTimeRepository;

    /* JADX INFO: loaded from: classes9.dex */
    @Metadata(m150672k = 3, m150673mv = {1, 7, 1}, m150675xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[ProcessType.values().length];
            iArr[ProcessType.LOGIN.ordinal()] = 1;
            iArr[ProcessType.ENROLLMENT.ordinal()] = 2;
            iArr[ProcessType.MIGRATION.ordinal()] = 3;
            iArr[ProcessType.CHANGE_EMAIL.ordinal()] = 4;
            iArr[ProcessType.CHANGE_PHONE.ordinal()] = 5;
            iArr[ProcessType.CHANGE_PASSWORD.ordinal()] = 6;
            iArr[ProcessType.PASSWORD_RECOVERY.ordinal()] = 7;
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.email.confirm.impl.EmailConfirmBusinessLogic$a */
    /* JADX INFO: loaded from: classes4.dex */
    public /* synthetic */ class C26371a extends FunctionReferenceImpl implements Function1<Result<? extends LoginConfirmEmailResponse>, EmailConfirm.Action> {

        /* JADX INFO: renamed from: a */
        public static final C26371a f188882a = new C26371a();

        public C26371a() {
            super(1, EmailConfirmBusinessLogicKt.class, "loginTransformConfirmEmail", "loginTransformConfirmEmail(Lru/yoomoney/sdk/auth/api/Result;)Lru/yoomoney/sdk/auth/email/confirm/EmailConfirm$Action;", 1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            Result p2 = (Result) obj;
            Intrinsics.m151744j(p2, "p0");
            return EmailConfirmBusinessLogicKt.loginTransformConfirmEmail(p2);
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.email.confirm.impl.EmailConfirmBusinessLogic$b */
    /* JADX INFO: loaded from: classes11.dex */
    public /* synthetic */ class C26372b extends FunctionReferenceImpl implements Function1<Result<? extends EnrollmentConfirmEmailResponse>, EmailConfirm.Action> {

        /* JADX INFO: renamed from: a */
        public static final C26372b f188883a = new C26372b();

        public C26372b() {
            super(1, EmailConfirmBusinessLogicKt.class, "enrollmentTransformConfirmEmail", "enrollmentTransformConfirmEmail(Lru/yoomoney/sdk/auth/api/Result;)Lru/yoomoney/sdk/auth/email/confirm/EmailConfirm$Action;", 1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            Result p2 = (Result) obj;
            Intrinsics.m151744j(p2, "p0");
            return EmailConfirmBusinessLogicKt.enrollmentTransformConfirmEmail(p2);
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.email.confirm.impl.EmailConfirmBusinessLogic$c */
    /* JADX INFO: loaded from: classes3.dex */
    public /* synthetic */ class C26373c extends FunctionReferenceImpl implements Function1<Result<? extends MigrationConfirmEmailResponse>, EmailConfirm.Action> {

        /* JADX INFO: renamed from: a */
        public static final C26373c f188884a = new C26373c();

        public C26373c() {
            super(1, EmailConfirmBusinessLogicKt.class, "migrationTransformConfirmEmail", "migrationTransformConfirmEmail(Lru/yoomoney/sdk/auth/api/Result;)Lru/yoomoney/sdk/auth/email/confirm/EmailConfirm$Action;", 1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            Result p2 = (Result) obj;
            Intrinsics.m151744j(p2, "p0");
            return EmailConfirmBusinessLogicKt.migrationTransformConfirmEmail(p2);
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.email.confirm.impl.EmailConfirmBusinessLogic$d */
    /* JADX INFO: loaded from: classes5.dex */
    public /* synthetic */ class C26374d extends FunctionReferenceImpl implements Function1<Result<? extends EmailChangeConfirmEmailResponse>, EmailConfirm.Action> {

        /* JADX INFO: renamed from: a */
        public static final C26374d f188885a = new C26374d();

        public C26374d() {
            super(1, EmailConfirmBusinessLogicKt.class, "changeEmailTransformConfirmEmail", "changeEmailTransformConfirmEmail(Lru/yoomoney/sdk/auth/api/Result;)Lru/yoomoney/sdk/auth/email/confirm/EmailConfirm$Action;", 1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            Result p2 = (Result) obj;
            Intrinsics.m151744j(p2, "p0");
            return EmailConfirmBusinessLogicKt.changeEmailTransformConfirmEmail(p2);
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.email.confirm.impl.EmailConfirmBusinessLogic$e */
    /* JADX INFO: loaded from: classes9.dex */
    public /* synthetic */ class C26375e extends FunctionReferenceImpl implements Function1<Result<? extends PasswordChangeConfirmEmailResponse>, EmailConfirm.Action> {

        /* JADX INFO: renamed from: a */
        public static final C26375e f188886a = new C26375e();

        public C26375e() {
            super(1, EmailConfirmBusinessLogicKt.class, "changePasswordTransformConfirmEmail", "changePasswordTransformConfirmEmail(Lru/yoomoney/sdk/auth/api/Result;)Lru/yoomoney/sdk/auth/email/confirm/EmailConfirm$Action;", 1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            Result p2 = (Result) obj;
            Intrinsics.m151744j(p2, "p0");
            return EmailConfirmBusinessLogicKt.changePasswordTransformConfirmEmail(p2);
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.email.confirm.impl.EmailConfirmBusinessLogic$f */
    public /* synthetic */ class C26376f extends FunctionReferenceImpl implements Function1<Result<? extends PasswordRecoveryConfirmEmailResponse>, EmailConfirm.Action> {

        /* JADX INFO: renamed from: a */
        public static final C26376f f188887a = new C26376f();

        public C26376f() {
            super(1, EmailConfirmBusinessLogicKt.class, "passwordRecoveryTransformConfirmEmail", "passwordRecoveryTransformConfirmEmail(Lru/yoomoney/sdk/auth/api/Result;)Lru/yoomoney/sdk/auth/email/confirm/EmailConfirm$Action;", 1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            Result p2 = (Result) obj;
            Intrinsics.m151744j(p2, "p0");
            return EmailConfirmBusinessLogicKt.passwordRecoveryTransformConfirmEmail(p2);
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.email.confirm.impl.EmailConfirmBusinessLogic$g */
    /* JADX INFO: loaded from: classes6.dex */
    public /* synthetic */ class C26377g extends FunctionReferenceImpl implements Function1<Result<? extends EmailChangeConfirmEmailForgotResponse>, EmailConfirm.Action> {

        /* JADX INFO: renamed from: a */
        public static final C26377g f188888a = new C26377g();

        public C26377g() {
            super(1, EmailConfirmBusinessLogicKt.class, "changeEmailTransformConfirmEmailForgot", "changeEmailTransformConfirmEmailForgot(Lru/yoomoney/sdk/auth/api/Result;)Lru/yoomoney/sdk/auth/email/confirm/EmailConfirm$Action;", 1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            Result p2 = (Result) obj;
            Intrinsics.m151744j(p2, "p0");
            return EmailConfirmBusinessLogicKt.changeEmailTransformConfirmEmailForgot(p2);
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.email.confirm.impl.EmailConfirmBusinessLogic$h */
    /* JADX INFO: loaded from: classes7.dex */
    public /* synthetic */ class C26378h extends FunctionReferenceImpl implements Function1<Result<? extends PasswordChangeConfirmEmailForgotResponse>, EmailConfirm.Action> {

        /* JADX INFO: renamed from: a */
        public static final C26378h f188889a = new C26378h();

        public C26378h() {
            super(1, EmailConfirmBusinessLogicKt.class, "changePasswordTransformConfirmEmailForgot", "changePasswordTransformConfirmEmailForgot(Lru/yoomoney/sdk/auth/api/Result;)Lru/yoomoney/sdk/auth/email/confirm/EmailConfirm$Action;", 1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            Result p2 = (Result) obj;
            Intrinsics.m151744j(p2, "p0");
            return EmailConfirmBusinessLogicKt.changePasswordTransformConfirmEmailForgot(p2);
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.email.confirm.impl.EmailConfirmBusinessLogic$i */
    /* JADX INFO: loaded from: classes10.dex */
    public /* synthetic */ class C26379i extends FunctionReferenceImpl implements Function1<Result<? extends LoginConfirmEmailResendResponse>, EmailConfirm.Action> {

        /* JADX INFO: renamed from: a */
        public static final C26379i f188890a = new C26379i();

        public C26379i() {
            super(1, EmailConfirmBusinessLogicKt.class, "loginTransformConfirmEmailResend", "loginTransformConfirmEmailResend(Lru/yoomoney/sdk/auth/api/Result;)Lru/yoomoney/sdk/auth/email/confirm/EmailConfirm$Action;", 1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            Result p2 = (Result) obj;
            Intrinsics.m151744j(p2, "p0");
            return EmailConfirmBusinessLogicKt.loginTransformConfirmEmailResend(p2);
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.email.confirm.impl.EmailConfirmBusinessLogic$j */
    /* JADX INFO: loaded from: classes.dex */
    public /* synthetic */ class C26380j extends FunctionReferenceImpl implements Function1<Result<? extends EnrollmentConfirmEmailResendResponse>, EmailConfirm.Action> {

        /* JADX INFO: renamed from: a */
        public static final C26380j f188891a = new C26380j();

        public C26380j() {
            super(1, EmailConfirmBusinessLogicKt.class, "enrollmentTransformConfirmEmailResend", "enrollmentTransformConfirmEmailResend(Lru/yoomoney/sdk/auth/api/Result;)Lru/yoomoney/sdk/auth/email/confirm/EmailConfirm$Action;", 1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            Result p2 = (Result) obj;
            Intrinsics.m151744j(p2, "p0");
            return EmailConfirmBusinessLogicKt.enrollmentTransformConfirmEmailResend(p2);
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.email.confirm.impl.EmailConfirmBusinessLogic$k */
    /* JADX INFO: loaded from: classes14.dex */
    public /* synthetic */ class C26381k extends FunctionReferenceImpl implements Function1<Result<? extends MigrationConfirmEmailResendResponse>, EmailConfirm.Action> {

        /* JADX INFO: renamed from: a */
        public static final C26381k f188892a = new C26381k();

        public C26381k() {
            super(1, EmailConfirmBusinessLogicKt.class, "migrationTransformConfirmEmailResend", "migrationTransformConfirmEmailResend(Lru/yoomoney/sdk/auth/api/Result;)Lru/yoomoney/sdk/auth/email/confirm/EmailConfirm$Action;", 1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            Result p2 = (Result) obj;
            Intrinsics.m151744j(p2, "p0");
            return EmailConfirmBusinessLogicKt.migrationTransformConfirmEmailResend(p2);
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.email.confirm.impl.EmailConfirmBusinessLogic$l */
    /* JADX INFO: loaded from: classes4.dex */
    public /* synthetic */ class C26382l extends FunctionReferenceImpl implements Function1<Result<? extends EmailChangeConfirmEmailResendResponse>, EmailConfirm.Action> {

        /* JADX INFO: renamed from: a */
        public static final C26382l f188893a = new C26382l();

        public C26382l() {
            super(1, EmailConfirmBusinessLogicKt.class, "changeEmailTransformConfirmEmailResend", "changeEmailTransformConfirmEmailResend(Lru/yoomoney/sdk/auth/api/Result;)Lru/yoomoney/sdk/auth/email/confirm/EmailConfirm$Action;", 1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            Result p2 = (Result) obj;
            Intrinsics.m151744j(p2, "p0");
            return EmailConfirmBusinessLogicKt.changeEmailTransformConfirmEmailResend(p2);
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.email.confirm.impl.EmailConfirmBusinessLogic$m */
    /* JADX INFO: loaded from: classes11.dex */
    public /* synthetic */ class C26383m extends FunctionReferenceImpl implements Function1<Result<? extends PasswordRecoveryConfirmEmailResendResponse>, EmailConfirm.Action> {

        /* JADX INFO: renamed from: a */
        public static final C26383m f188894a = new C26383m();

        public C26383m() {
            super(1, EmailConfirmBusinessLogicKt.class, "passwordRecoveryTransformConfirmEmailResend", "passwordRecoveryTransformConfirmEmailResend(Lru/yoomoney/sdk/auth/api/Result;)Lru/yoomoney/sdk/auth/email/confirm/EmailConfirm$Action;", 1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            Result p2 = (Result) obj;
            Intrinsics.m151744j(p2, "p0");
            return EmailConfirmBusinessLogicKt.passwordRecoveryTransformConfirmEmailResend(p2);
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.email.confirm.impl.EmailConfirmBusinessLogic$n */
    /* JADX INFO: loaded from: classes3.dex */
    public /* synthetic */ class C26384n extends FunctionReferenceImpl implements Function1<Result<? extends PasswordChangeConfirmEmailResendResponse>, EmailConfirm.Action> {

        /* JADX INFO: renamed from: a */
        public static final C26384n f188895a = new C26384n();

        public C26384n() {
            super(1, EmailConfirmBusinessLogicKt.class, "changePasswordTransformConfirmEmailResend", "changePasswordTransformConfirmEmailResend(Lru/yoomoney/sdk/auth/api/Result;)Lru/yoomoney/sdk/auth/email/confirm/EmailConfirm$Action;", 1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            Result p2 = (Result) obj;
            Intrinsics.m151744j(p2, "p0");
            return EmailConfirmBusinessLogicKt.changePasswordTransformConfirmEmailResend(p2);
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.email.confirm.impl.EmailConfirmBusinessLogic$o */
    /* JADX INFO: loaded from: classes5.dex */
    public /* synthetic */ class C26385o extends FunctionReferenceImpl implements Function1<Result<? extends EmailChangeConfirmEmailForgotResponse>, EmailConfirm.Action> {

        /* JADX INFO: renamed from: a */
        public static final C26385o f188896a = new C26385o();

        public C26385o() {
            super(1, EmailConfirmBusinessLogicKt.class, "changeEmailTransformConfirmEmailForgot", "changeEmailTransformConfirmEmailForgot(Lru/yoomoney/sdk/auth/api/Result;)Lru/yoomoney/sdk/auth/email/confirm/EmailConfirm$Action;", 1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            Result p2 = (Result) obj;
            Intrinsics.m151744j(p2, "p0");
            return EmailConfirmBusinessLogicKt.changeEmailTransformConfirmEmailForgot(p2);
        }
    }

    public EmailConfirmBusinessLogic(@NotNull ServerTimeRepository serverTimeRepository, @Nullable EmailConfirm.AnalyticsLogger analyticsLogger) {
        Intrinsics.m151744j(serverTimeRepository, "serverTimeRepository");
        this.serverTimeRepository = serverTimeRepository;
        this.analyticsLogger = analyticsLogger;
    }

    private final Command<?, EmailConfirm.Action> confirmEmailCommand(EmailConfirm.State.Valid state, EmailConfirm.Action.Submit action) {
        switch (WhenMappings.$EnumSwitchMapping$0[action.getProcessType().ordinal()]) {
            case 1:
                return new LoginConfirmEmailCommand(state.getCode(), action.getProcessId(), C26371a.f188882a);
            case 2:
                return new EnrollmentConfirmEmailCommand(state.getCode(), action.getProcessId(), C26372b.f188883a);
            case 3:
                return new MigrationConfirmEmailCommand(state.getCode(), action.getProcessId(), C26373c.f188884a);
            case 4:
                return new ChangeEmailConfirmEmailCommand(state.getCode(), action.getProcessId(), C26374d.f188885a);
            case 5:
                throw new UnsupportedOperationException("ChangePhoneProcess has not step ConfirmEmail");
            case 6:
                return new ChangePasswordConfirmEmailCommand(state.getCode(), action.getProcessId(), C26375e.f188886a);
            case 7:
                return new PasswordRecoveryConfirmEmailCommand(state.getCode(), action.getProcessId(), C26376f.f188887a);
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    private final Command<?, EmailConfirm.Action> confirmEmailForgotCommand(EmailConfirm.Action.Forgot action) {
        int i3 = WhenMappings.$EnumSwitchMapping$0[action.getProcessType().ordinal()];
        if (i3 == 4) {
            return new ChangeEmailConfirmEmailForgotCommand(action.getProcessId(), C26377g.f188888a);
        }
        if (i3 == 6) {
            return new ChangePasswordConfirmEmailForgotCommand(action.getProcessId(), C26378h.f188889a);
        }
        throw new IllegalArgumentException("no command for process " + this);
    }

    private final Command<?, EmailConfirm.Action> confirmEmailResendCommand(EmailConfirm.Action.Retry action) {
        switch (WhenMappings.$EnumSwitchMapping$0[action.getProcessType().ordinal()]) {
            case 1:
                return new LoginConfirmEmailResendCommand(action.getProcessId(), C26379i.f188890a);
            case 2:
                return new EnrollmentConfirmEmailResendCommand(action.getProcessId(), C26380j.f188891a);
            case 3:
                return new MigrationConfirmEmailResendCommand(action.getProcessId(), C26381k.f188892a);
            case 4:
                return new ChangeEmailConfirmEmailResendCommand(action.getProcessId(), C26382l.f188893a);
            case 5:
                throw new UnsupportedOperationException("ChangePhoneProcess has not step ConfirmEmailResend");
            case 6:
                return new ChangePasswordConfirmEmailResendCommand(action.getProcessId(), C26384n.f188895a);
            case 7:
                return new PasswordRecoveryConfirmEmailResendCommand(action.getProcessId(), C26383m.f188894a);
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    private final Triple<EmailConfirm.State, Command<?, EmailConfirm.Action>, EmailConfirm.Effect> processStateInvalidAction(EmailConfirm.State.Invalid state, EmailConfirm.Action action) {
        if (action instanceof EmailConfirm.Action.CodeChanged) {
            EmailConfirm.Action.CodeChanged codeChanged = (EmailConfirm.Action.CodeChanged) action;
            return TripleBuildersKt.m167276a(codeChanged.getCode().length() >= codeChanged.getSecretLength() ? new EmailConfirm.State.Valid(codeChanged.getCode(), null, state.getNextResendFrom(), state.isEnabledRetry(), codeChanged.getSecretLength()) : EmailConfirm.State.Invalid.copy$default(state, codeChanged.getCode(), null, null, false, 0, 28, null));
        }
        if (action instanceof EmailConfirm.Action.Retry) {
            return TripleBuildersKt.m167278c(new EmailConfirm.State.Progress(state.getCode(), state.getNextResendFrom(), state.isEnabledRetry(), state.getSecretLength()), confirmEmailResendCommand((EmailConfirm.Action.Retry) action));
        }
        if (action instanceof EmailConfirm.Action.StopTimer) {
            return TripleBuildersKt.m167276a(EmailConfirm.State.Invalid.copy$default(state, null, null, null, true, 0, 23, null));
        }
        if (action instanceof EmailConfirm.Action.Forgot) {
            return TripleBuildersKt.m167278c(new EmailConfirm.State.Progress(state.getCode(), state.getNextResendFrom(), state.isEnabledRetry(), state.getSecretLength()), new ChangeEmailConfirmEmailForgotCommand(((EmailConfirm.Action.Forgot) action).getProcessId(), C26385o.f188896a));
        }
        return action instanceof EmailConfirm.Action.ShowHelp ? TripleBuildersKt.m167277b(state, EmailConfirm.Effect.ShowHelp.INSTANCE) : TripleBuildersKt.m167276a(state);
    }

    private final Triple<EmailConfirm.State, Command<?, EmailConfirm.Action>, EmailConfirm.Effect> processStateProgressAction(EmailConfirm.State.Progress state, EmailConfirm.Action action) {
        EmailConfirm.State.Valid valid;
        Object showNextStep;
        if (action instanceof EmailConfirm.Action.ConfirmEmailSuccess) {
            valid = new EmailConfirm.State.Valid(state.getCode(), null, state.getNextResendFrom(), state.isEnabledRetry(), state.getSecretLength(), 2, null);
            showNextStep = new EmailConfirm.Effect.ShowNextStep(((EmailConfirm.Action.ConfirmEmailSuccess) action).getProcess());
        } else {
            if (action instanceof EmailConfirm.Action.ConfirmEmailFail) {
                return TripleBuildersKt.m167276a(new EmailConfirm.State.Invalid(state.getCode(), ((EmailConfirm.Action.ConfirmEmailFail) action).getError(), state.getNextResendFrom(), state.isEnabledRetry(), state.getSecretLength()));
            }
            if (action instanceof EmailConfirm.Action.ConfirmEmailTechnicalError) {
                if (state.getCode().length() < state.getSecretLength()) {
                    return TripleBuildersKt.m167277b(new EmailConfirm.State.Invalid(state.getCode(), null, state.getNextResendFrom(), state.isEnabledRetry(), state.getSecretLength(), 2, null), new EmailConfirm.Effect.ShowFailure(((EmailConfirm.Action.ConfirmEmailTechnicalError) action).getFailure()));
                }
                valid = new EmailConfirm.State.Valid(state.getCode(), null, state.getNextResendFrom(), state.isEnabledRetry(), state.getSecretLength(), 2, null);
                showNextStep = new EmailConfirm.Effect.ShowFailure(((EmailConfirm.Action.ConfirmEmailTechnicalError) action).getFailure());
            } else {
                if (!(action instanceof EmailConfirm.Action.ForgotEmailSuccess)) {
                    return action instanceof EmailConfirm.Action.ShowHelp ? TripleBuildersKt.m167277b(state, EmailConfirm.Effect.ShowHelp.INSTANCE) : TripleBuildersKt.m167276a(state);
                }
                valid = new EmailConfirm.State.Valid(state.getCode(), null, state.getNextResendFrom(), state.isEnabledRetry(), 0, 18, null);
                showNextStep = new EmailConfirm.Effect.ShowNextStep(((EmailConfirm.Action.ForgotEmailSuccess) action).getProcess());
            }
        }
        return TripleBuildersKt.m167277b(valid, showNextStep);
    }

    private final Triple<EmailConfirm.State, Command<?, EmailConfirm.Action>, EmailConfirm.Effect> processStateValidAction(EmailConfirm.State.Valid state, EmailConfirm.Action action) {
        Object obj;
        EmailConfirm.State.Progress progress;
        Command<?, EmailConfirm.Action> commandConfirmEmailForgotCommand;
        Object objCopy$default;
        if (!(action instanceof EmailConfirm.Action.CodeChanged)) {
            if (action instanceof EmailConfirm.Action.Submit) {
                EmailConfirm.Action.Submit submit = (EmailConfirm.Action.Submit) action;
                if (!submit.getExpireAt().isAfter(this.serverTimeRepository.getCurrentDateTime())) {
                    obj = EmailConfirm.Effect.ShowExpireDialog.INSTANCE;
                    return TripleBuildersKt.m167277b(state, obj);
                }
                progress = new EmailConfirm.State.Progress(state.getCode(), state.getNextResendFrom(), state.isEnabledRetry(), state.getSecretLength());
                commandConfirmEmailForgotCommand = confirmEmailCommand(state, submit);
                return TripleBuildersKt.m167278c(progress, commandConfirmEmailForgotCommand);
            }
            if (!(action instanceof EmailConfirm.Action.RestartProcess)) {
                if (action instanceof EmailConfirm.Action.Retry) {
                    progress = new EmailConfirm.State.Progress(state.getCode(), state.getNextResendFrom(), state.isEnabledRetry(), state.getSecretLength());
                    commandConfirmEmailForgotCommand = confirmEmailResendCommand((EmailConfirm.Action.Retry) action);
                } else if (action instanceof EmailConfirm.Action.StopTimer) {
                    objCopy$default = EmailConfirm.State.Valid.copy$default(state, null, null, null, true, 0, 23, null);
                } else if (action instanceof EmailConfirm.Action.Forgot) {
                    progress = new EmailConfirm.State.Progress(state.getCode(), state.getNextResendFrom(), state.isEnabledRetry(), state.getSecretLength());
                    commandConfirmEmailForgotCommand = confirmEmailForgotCommand((EmailConfirm.Action.Forgot) action);
                } else {
                    objCopy$default = state;
                    if (action instanceof EmailConfirm.Action.ShowHelp) {
                        obj = EmailConfirm.Effect.ShowHelp.INSTANCE;
                    }
                }
                return TripleBuildersKt.m167278c(progress, commandConfirmEmailForgotCommand);
            }
            obj = EmailConfirm.Effect.ResetProcess.INSTANCE;
            return TripleBuildersKt.m167277b(state, obj);
        }
        EmailConfirm.Action.CodeChanged codeChanged = (EmailConfirm.Action.CodeChanged) action;
        objCopy$default = codeChanged.getCode().length() >= codeChanged.getSecretLength() ? EmailConfirm.State.Valid.copy$default(state, codeChanged.getCode(), null, null, false, 0, 28, null) : new EmailConfirm.State.Invalid(codeChanged.getCode(), null, state.getNextResendFrom(), state.isEnabledRetry(), codeChanged.getSecretLength());
        return TripleBuildersKt.m167276a(objCopy$default);
    }

    @Override // ru.yoomoney.sdk.auth.email.confirm.EmailConfirm.BusinessLogic, kotlin.jvm.functions.Function2
    @NotNull
    public Triple<EmailConfirm.State, Command<?, EmailConfirm.Action>, EmailConfirm.Effect> invoke(@NotNull EmailConfirm.State state, @NotNull EmailConfirm.Action action) {
        Intrinsics.m151744j(state, "state");
        Intrinsics.m151744j(action, "action");
        EmailConfirm.AnalyticsLogger analyticsLogger = this.analyticsLogger;
        if (analyticsLogger != null) {
            analyticsLogger.invoke(state, action);
        }
        if (state instanceof EmailConfirm.State.Invalid) {
            return processStateInvalidAction((EmailConfirm.State.Invalid) state, action);
        }
        if (state instanceof EmailConfirm.State.Valid) {
            return processStateValidAction((EmailConfirm.State.Valid) state, action);
        }
        if (state instanceof EmailConfirm.State.Progress) {
            return processStateProgressAction((EmailConfirm.State.Progress) state, action);
        }
        throw new NoWhenBranchMatchedException();
    }
}
