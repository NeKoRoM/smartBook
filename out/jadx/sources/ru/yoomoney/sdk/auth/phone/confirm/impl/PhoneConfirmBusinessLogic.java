package ru.yoomoney.sdk.auth.phone.confirm.impl;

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
import ru.yoomoney.sdk.auth.api.account.emailChange.method.EmailChangeConfirmPhoneForgotResponse;
import ru.yoomoney.sdk.auth.api.account.emailChange.method.EmailChangeConfirmPhoneResendResponse;
import ru.yoomoney.sdk.auth.api.account.emailChange.method.EmailChangeConfirmPhoneResponse;
import ru.yoomoney.sdk.auth.api.account.passwordChange.method.PasswordChangeConfirmPhoneForgotResponse;
import ru.yoomoney.sdk.auth.api.account.passwordChange.method.PasswordChangeConfirmPhoneResendResponse;
import ru.yoomoney.sdk.auth.api.account.passwordChange.method.PasswordChangeConfirmPhoneResponse;
import ru.yoomoney.sdk.auth.api.account.phoneChange.method.PhoneChangeConfirmPhoneForgotResponse;
import ru.yoomoney.sdk.auth.api.account.phoneChange.method.PhoneChangeConfirmPhoneResendResponse;
import ru.yoomoney.sdk.auth.api.account.phoneChange.method.PhoneChangeConfirmPhoneResponse;
import ru.yoomoney.sdk.auth.api.enrollment.method.EnrollmentConfirmPhoneResendResponse;
import ru.yoomoney.sdk.auth.api.enrollment.method.EnrollmentConfirmPhoneResponse;
import ru.yoomoney.sdk.auth.api.login.method.LoginConfirmPhoneResendResponse;
import ru.yoomoney.sdk.auth.api.login.method.LoginConfirmPhoneResponse;
import ru.yoomoney.sdk.auth.api.migration.method.MigrationConfirmPhoneResendResponse;
import ru.yoomoney.sdk.auth.api.migration.method.MigrationConfirmPhoneResponse;
import ru.yoomoney.sdk.auth.api.passwordRecovery.method.PasswordRecoveryConfirmPhoneResendResponse;
import ru.yoomoney.sdk.auth.api.passwordRecovery.method.PasswordRecoveryConfirmPhoneResponse;
import ru.yoomoney.sdk.auth.api.serverTime.ServerTimeRepository;
import ru.yoomoney.sdk.auth.phone.confirm.PhoneConfirm;
import ru.yoomoney.sdk.auth.phone.confirm.commands.ChangeEmailConfirmPhoneCommand;
import ru.yoomoney.sdk.auth.phone.confirm.commands.ChangeEmailConfirmPhoneForgotCommand;
import ru.yoomoney.sdk.auth.phone.confirm.commands.ChangeEmailConfirmPhoneResendCommand;
import ru.yoomoney.sdk.auth.phone.confirm.commands.ChangePasswordConfirmPhoneCommand;
import ru.yoomoney.sdk.auth.phone.confirm.commands.ChangePasswordConfirmPhoneForgotCommand;
import ru.yoomoney.sdk.auth.phone.confirm.commands.ChangePasswordConfirmPhoneResendCommand;
import ru.yoomoney.sdk.auth.phone.confirm.commands.ChangePhoneConfirmPhoneCommand;
import ru.yoomoney.sdk.auth.phone.confirm.commands.ChangePhoneConfirmPhoneForgotCommand;
import ru.yoomoney.sdk.auth.phone.confirm.commands.ChangePhoneConfirmPhoneResendCommand;
import ru.yoomoney.sdk.auth.phone.confirm.commands.EnrollmentConfirmPhoneCommand;
import ru.yoomoney.sdk.auth.phone.confirm.commands.EnrollmentConfirmPhoneResendCommand;
import ru.yoomoney.sdk.auth.phone.confirm.commands.LoginConfirmPhoneCommand;
import ru.yoomoney.sdk.auth.phone.confirm.commands.LoginConfirmPhoneResendCommand;
import ru.yoomoney.sdk.auth.phone.confirm.commands.MigrationConfirmPhoneCommand;
import ru.yoomoney.sdk.auth.phone.confirm.commands.MigrationConfirmPhoneResendCommand;
import ru.yoomoney.sdk.auth.phone.confirm.commands.PasswordRecoveryConfirmPhoneCommand;
import ru.yoomoney.sdk.auth.phone.confirm.commands.PasswordRecoveryConfirmPhoneResendCommand;
import ru.yoomoney.sdk.march.Command;
import ru.yoomoney.sdk.march.TripleBuildersKt;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(m150670d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006J\u001a\u0010\u0007\u001a\f\u0012\u0002\b\u0003\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010\n\u001a\u00020\u000bH\u0002J\u001a\u0010\f\u001a\f\u0012\u0002\b\u0003\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010\n\u001a\u00020\rH\u0002J\u001a\u0010\u000e\u001a\f\u0012\u0002\b\u0003\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010\n\u001a\u00020\u000fH\u0002J9\u0010\u0010\u001a\"\u0012\u0004\u0012\u00020\u0012\u0012\u0010\u0012\u000e\u0012\u0002\b\u0003\u0012\u0004\u0012\u00020\t\u0018\u00010\b\u0012\u0006\u0012\u0004\u0018\u00010\u00130\u00112\u0006\u0010\u0014\u001a\u00020\u00122\u0006\u0010\n\u001a\u00020\tH\u0096\u0002J8\u0010\u0015\u001a\"\u0012\u0004\u0012\u00020\u0012\u0012\u0010\u0012\u000e\u0012\u0002\b\u0003\u0012\u0004\u0012\u00020\t\u0018\u00010\b\u0012\u0006\u0012\u0004\u0018\u00010\u00130\u00112\u0006\u0010\u0014\u001a\u00020\u00162\u0006\u0010\n\u001a\u00020\tH\u0002J8\u0010\u0017\u001a\"\u0012\u0004\u0012\u00020\u0012\u0012\u0010\u0012\u000e\u0012\u0002\b\u0003\u0012\u0004\u0012\u00020\t\u0018\u00010\b\u0012\u0006\u0012\u0004\u0018\u00010\u00130\u00112\u0006\u0010\u0014\u001a\u00020\u00182\u0006\u0010\n\u001a\u00020\tH\u0002R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0019"}, m150671d2 = {"Lru/yoomoney/sdk/auth/phone/confirm/impl/PhoneConfirmBusinessLogic;", "Lru/yoomoney/sdk/auth/phone/confirm/PhoneConfirm$BusinessLogic;", "serverTimeRepository", "Lru/yoomoney/sdk/auth/api/serverTime/ServerTimeRepository;", "analyticsLogger", "Lru/yoomoney/sdk/auth/phone/confirm/PhoneConfirm$AnalyticsLogger;", "(Lru/yoomoney/sdk/auth/api/serverTime/ServerTimeRepository;Lru/yoomoney/sdk/auth/phone/confirm/PhoneConfirm$AnalyticsLogger;)V", "confirmPhoneCommand", "Lru/yoomoney/sdk/march/Command;", "Lru/yoomoney/sdk/auth/phone/confirm/PhoneConfirm$Action;", "action", "Lru/yoomoney/sdk/auth/phone/confirm/PhoneConfirm$Action$CodeChanged;", "confirmPhoneForgotCommand", "Lru/yoomoney/sdk/auth/phone/confirm/PhoneConfirm$Action$Forgot;", "confirmPhoneResendCommand", "Lru/yoomoney/sdk/auth/phone/confirm/PhoneConfirm$Action$Retry;", "invoke", "Lkotlin/Triple;", "Lru/yoomoney/sdk/auth/phone/confirm/PhoneConfirm$State;", "Lru/yoomoney/sdk/auth/phone/confirm/PhoneConfirm$Effect;", "state", "processStateContentAction", "Lru/yoomoney/sdk/auth/phone/confirm/PhoneConfirm$State$Content;", "processStateProgressAction", "Lru/yoomoney/sdk/auth/phone/confirm/PhoneConfirm$State$Progress;", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class PhoneConfirmBusinessLogic implements PhoneConfirm.BusinessLogic {

    @Nullable
    private final PhoneConfirm.AnalyticsLogger analyticsLogger;

    @NotNull
    private final ServerTimeRepository serverTimeRepository;

    /* JADX INFO: loaded from: classes.dex */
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

    /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.phone.confirm.impl.PhoneConfirmBusinessLogic$a */
    /* JADX INFO: loaded from: classes11.dex */
    public /* synthetic */ class C26683a extends FunctionReferenceImpl implements Function1<Result<? extends LoginConfirmPhoneResponse>, PhoneConfirm.Action> {

        /* JADX INFO: renamed from: a */
        public static final C26683a f189371a = new C26683a();

        public C26683a() {
            super(1, PhoneConfirmBusinessLogicKt.class, "loginTransformConfirmPhone", "loginTransformConfirmPhone(Lru/yoomoney/sdk/auth/api/Result;)Lru/yoomoney/sdk/auth/phone/confirm/PhoneConfirm$Action;", 1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            Result p2 = (Result) obj;
            Intrinsics.m151744j(p2, "p0");
            return PhoneConfirmBusinessLogicKt.loginTransformConfirmPhone(p2);
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.phone.confirm.impl.PhoneConfirmBusinessLogic$b */
    /* JADX INFO: loaded from: classes4.dex */
    public /* synthetic */ class C26684b extends FunctionReferenceImpl implements Function1<Result<? extends EnrollmentConfirmPhoneResponse>, PhoneConfirm.Action> {

        /* JADX INFO: renamed from: a */
        public static final C26684b f189372a = new C26684b();

        public C26684b() {
            super(1, PhoneConfirmBusinessLogicKt.class, "enrollmentTransformConfirmPhone", "enrollmentTransformConfirmPhone(Lru/yoomoney/sdk/auth/api/Result;)Lru/yoomoney/sdk/auth/phone/confirm/PhoneConfirm$Action;", 1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            Result p2 = (Result) obj;
            Intrinsics.m151744j(p2, "p0");
            return PhoneConfirmBusinessLogicKt.enrollmentTransformConfirmPhone(p2);
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.phone.confirm.impl.PhoneConfirmBusinessLogic$c */
    /* JADX INFO: loaded from: classes7.dex */
    public /* synthetic */ class C26685c extends FunctionReferenceImpl implements Function1<Result<? extends MigrationConfirmPhoneResponse>, PhoneConfirm.Action> {

        /* JADX INFO: renamed from: a */
        public static final C26685c f189373a = new C26685c();

        public C26685c() {
            super(1, PhoneConfirmBusinessLogicKt.class, "migrationTransformConfirmPhone", "migrationTransformConfirmPhone(Lru/yoomoney/sdk/auth/api/Result;)Lru/yoomoney/sdk/auth/phone/confirm/PhoneConfirm$Action;", 1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            Result p2 = (Result) obj;
            Intrinsics.m151744j(p2, "p0");
            return PhoneConfirmBusinessLogicKt.migrationTransformConfirmPhone(p2);
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.phone.confirm.impl.PhoneConfirmBusinessLogic$d */
    /* JADX INFO: loaded from: classes8.dex */
    public /* synthetic */ class C26686d extends FunctionReferenceImpl implements Function1<Result<? extends EmailChangeConfirmPhoneResponse>, PhoneConfirm.Action> {

        /* JADX INFO: renamed from: a */
        public static final C26686d f189374a = new C26686d();

        public C26686d() {
            super(1, PhoneConfirmBusinessLogicKt.class, "changeEmailTransformConfirmPhone", "changeEmailTransformConfirmPhone(Lru/yoomoney/sdk/auth/api/Result;)Lru/yoomoney/sdk/auth/phone/confirm/PhoneConfirm$Action;", 1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            Result p2 = (Result) obj;
            Intrinsics.m151744j(p2, "p0");
            return PhoneConfirmBusinessLogicKt.changeEmailTransformConfirmPhone(p2);
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.phone.confirm.impl.PhoneConfirmBusinessLogic$e */
    /* JADX INFO: loaded from: classes14.dex */
    public /* synthetic */ class C26687e extends FunctionReferenceImpl implements Function1<Result<? extends PhoneChangeConfirmPhoneResponse>, PhoneConfirm.Action> {

        /* JADX INFO: renamed from: a */
        public static final C26687e f189375a = new C26687e();

        public C26687e() {
            super(1, PhoneConfirmBusinessLogicKt.class, "changePhoneTransformConfirmPhone", "changePhoneTransformConfirmPhone(Lru/yoomoney/sdk/auth/api/Result;)Lru/yoomoney/sdk/auth/phone/confirm/PhoneConfirm$Action;", 1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            Result p2 = (Result) obj;
            Intrinsics.m151744j(p2, "p0");
            return PhoneConfirmBusinessLogicKt.changePhoneTransformConfirmPhone(p2);
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.phone.confirm.impl.PhoneConfirmBusinessLogic$f */
    /* JADX INFO: loaded from: classes.dex */
    public /* synthetic */ class C26688f extends FunctionReferenceImpl implements Function1<Result<? extends PasswordChangeConfirmPhoneResponse>, PhoneConfirm.Action> {

        /* JADX INFO: renamed from: a */
        public static final C26688f f189376a = new C26688f();

        public C26688f() {
            super(1, PhoneConfirmBusinessLogicKt.class, "changePasswordTransformConfirmPhone", "changePasswordTransformConfirmPhone(Lru/yoomoney/sdk/auth/api/Result;)Lru/yoomoney/sdk/auth/phone/confirm/PhoneConfirm$Action;", 1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            Result p2 = (Result) obj;
            Intrinsics.m151744j(p2, "p0");
            return PhoneConfirmBusinessLogicKt.changePasswordTransformConfirmPhone(p2);
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.phone.confirm.impl.PhoneConfirmBusinessLogic$g */
    public /* synthetic */ class C26689g extends FunctionReferenceImpl implements Function1<Result<? extends PasswordRecoveryConfirmPhoneResponse>, PhoneConfirm.Action> {

        /* JADX INFO: renamed from: a */
        public static final C26689g f189377a = new C26689g();

        public C26689g() {
            super(1, PhoneConfirmBusinessLogicKt.class, "passwordRecoveryTransformConfirmPhone", "passwordRecoveryTransformConfirmPhone(Lru/yoomoney/sdk/auth/api/Result;)Lru/yoomoney/sdk/auth/phone/confirm/PhoneConfirm$Action;", 1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            Result p2 = (Result) obj;
            Intrinsics.m151744j(p2, "p0");
            return PhoneConfirmBusinessLogicKt.passwordRecoveryTransformConfirmPhone(p2);
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.phone.confirm.impl.PhoneConfirmBusinessLogic$h */
    /* JADX INFO: loaded from: classes10.dex */
    public /* synthetic */ class C26690h extends FunctionReferenceImpl implements Function1<Result<? extends EmailChangeConfirmPhoneForgotResponse>, PhoneConfirm.Action> {

        /* JADX INFO: renamed from: a */
        public static final C26690h f189378a = new C26690h();

        public C26690h() {
            super(1, PhoneConfirmBusinessLogicKt.class, "changeEmailTransformConfirmPhoneForgot", "changeEmailTransformConfirmPhoneForgot(Lru/yoomoney/sdk/auth/api/Result;)Lru/yoomoney/sdk/auth/phone/confirm/PhoneConfirm$Action;", 1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            Result p2 = (Result) obj;
            Intrinsics.m151744j(p2, "p0");
            return PhoneConfirmBusinessLogicKt.changeEmailTransformConfirmPhoneForgot(p2);
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.phone.confirm.impl.PhoneConfirmBusinessLogic$i */
    /* JADX INFO: loaded from: classes6.dex */
    public /* synthetic */ class C26691i extends FunctionReferenceImpl implements Function1<Result<? extends PhoneChangeConfirmPhoneForgotResponse>, PhoneConfirm.Action> {

        /* JADX INFO: renamed from: a */
        public static final C26691i f189379a = new C26691i();

        public C26691i() {
            super(1, PhoneConfirmBusinessLogicKt.class, "changePhoneTransformConfirmPhoneForgot", "changePhoneTransformConfirmPhoneForgot(Lru/yoomoney/sdk/auth/api/Result;)Lru/yoomoney/sdk/auth/phone/confirm/PhoneConfirm$Action;", 1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            Result p2 = (Result) obj;
            Intrinsics.m151744j(p2, "p0");
            return PhoneConfirmBusinessLogicKt.changePhoneTransformConfirmPhoneForgot(p2);
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.phone.confirm.impl.PhoneConfirmBusinessLogic$j */
    /* JADX INFO: loaded from: classes9.dex */
    public /* synthetic */ class C26692j extends FunctionReferenceImpl implements Function1<Result<? extends PasswordChangeConfirmPhoneForgotResponse>, PhoneConfirm.Action> {

        /* JADX INFO: renamed from: a */
        public static final C26692j f189380a = new C26692j();

        public C26692j() {
            super(1, PhoneConfirmBusinessLogicKt.class, "changePasswordTransformConfirmPhoneForgot", "changePasswordTransformConfirmPhoneForgot(Lru/yoomoney/sdk/auth/api/Result;)Lru/yoomoney/sdk/auth/phone/confirm/PhoneConfirm$Action;", 1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            Result p2 = (Result) obj;
            Intrinsics.m151744j(p2, "p0");
            return PhoneConfirmBusinessLogicKt.changePasswordTransformConfirmPhoneForgot(p2);
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.phone.confirm.impl.PhoneConfirmBusinessLogic$k */
    /* JADX INFO: loaded from: classes13.dex */
    public /* synthetic */ class C26693k extends FunctionReferenceImpl implements Function1<Result<? extends LoginConfirmPhoneResendResponse>, PhoneConfirm.Action> {

        /* JADX INFO: renamed from: a */
        public static final C26693k f189381a = new C26693k();

        public C26693k() {
            super(1, PhoneConfirmBusinessLogicKt.class, "loginTransformConfirmPhoneResend", "loginTransformConfirmPhoneResend(Lru/yoomoney/sdk/auth/api/Result;)Lru/yoomoney/sdk/auth/phone/confirm/PhoneConfirm$Action;", 1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            Result p2 = (Result) obj;
            Intrinsics.m151744j(p2, "p0");
            return PhoneConfirmBusinessLogicKt.loginTransformConfirmPhoneResend(p2);
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.phone.confirm.impl.PhoneConfirmBusinessLogic$l */
    /* JADX INFO: loaded from: classes11.dex */
    public /* synthetic */ class C26694l extends FunctionReferenceImpl implements Function1<Result<? extends EnrollmentConfirmPhoneResendResponse>, PhoneConfirm.Action> {

        /* JADX INFO: renamed from: a */
        public static final C26694l f189382a = new C26694l();

        public C26694l() {
            super(1, PhoneConfirmBusinessLogicKt.class, "enrollmentTransformConfirmPhoneResend", "enrollmentTransformConfirmPhoneResend(Lru/yoomoney/sdk/auth/api/Result;)Lru/yoomoney/sdk/auth/phone/confirm/PhoneConfirm$Action;", 1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            Result p2 = (Result) obj;
            Intrinsics.m151744j(p2, "p0");
            return PhoneConfirmBusinessLogicKt.enrollmentTransformConfirmPhoneResend(p2);
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.phone.confirm.impl.PhoneConfirmBusinessLogic$m */
    /* JADX INFO: loaded from: classes4.dex */
    public /* synthetic */ class C26695m extends FunctionReferenceImpl implements Function1<Result<? extends MigrationConfirmPhoneResendResponse>, PhoneConfirm.Action> {

        /* JADX INFO: renamed from: a */
        public static final C26695m f189383a = new C26695m();

        public C26695m() {
            super(1, PhoneConfirmBusinessLogicKt.class, "migrationTransformConfirmPhoneResend", "migrationTransformConfirmPhoneResend(Lru/yoomoney/sdk/auth/api/Result;)Lru/yoomoney/sdk/auth/phone/confirm/PhoneConfirm$Action;", 1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            Result p2 = (Result) obj;
            Intrinsics.m151744j(p2, "p0");
            return PhoneConfirmBusinessLogicKt.migrationTransformConfirmPhoneResend(p2);
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.phone.confirm.impl.PhoneConfirmBusinessLogic$n */
    /* JADX INFO: loaded from: classes7.dex */
    public /* synthetic */ class C26696n extends FunctionReferenceImpl implements Function1<Result<? extends EmailChangeConfirmPhoneResendResponse>, PhoneConfirm.Action> {

        /* JADX INFO: renamed from: a */
        public static final C26696n f189384a = new C26696n();

        public C26696n() {
            super(1, PhoneConfirmBusinessLogicKt.class, "changeEmailTransformConfirmPhoneResend", "changeEmailTransformConfirmPhoneResend(Lru/yoomoney/sdk/auth/api/Result;)Lru/yoomoney/sdk/auth/phone/confirm/PhoneConfirm$Action;", 1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            Result p2 = (Result) obj;
            Intrinsics.m151744j(p2, "p0");
            return PhoneConfirmBusinessLogicKt.changeEmailTransformConfirmPhoneResend(p2);
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.phone.confirm.impl.PhoneConfirmBusinessLogic$o */
    /* JADX INFO: loaded from: classes8.dex */
    public /* synthetic */ class C26697o extends FunctionReferenceImpl implements Function1<Result<? extends PhoneChangeConfirmPhoneResendResponse>, PhoneConfirm.Action> {

        /* JADX INFO: renamed from: a */
        public static final C26697o f189385a = new C26697o();

        public C26697o() {
            super(1, PhoneConfirmBusinessLogicKt.class, "changePhoneTransformConfirmPhoneResend", "changePhoneTransformConfirmPhoneResend(Lru/yoomoney/sdk/auth/api/Result;)Lru/yoomoney/sdk/auth/phone/confirm/PhoneConfirm$Action;", 1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            Result p2 = (Result) obj;
            Intrinsics.m151744j(p2, "p0");
            return PhoneConfirmBusinessLogicKt.changePhoneTransformConfirmPhoneResend(p2);
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.phone.confirm.impl.PhoneConfirmBusinessLogic$p */
    /* JADX INFO: loaded from: classes14.dex */
    public /* synthetic */ class C26698p extends FunctionReferenceImpl implements Function1<Result<? extends PasswordRecoveryConfirmPhoneResendResponse>, PhoneConfirm.Action> {

        /* JADX INFO: renamed from: a */
        public static final C26698p f189386a = new C26698p();

        public C26698p() {
            super(1, PhoneConfirmBusinessLogicKt.class, "passwordRecoveryTransformConfirmPhoneResend", "passwordRecoveryTransformConfirmPhoneResend(Lru/yoomoney/sdk/auth/api/Result;)Lru/yoomoney/sdk/auth/phone/confirm/PhoneConfirm$Action;", 1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            Result p2 = (Result) obj;
            Intrinsics.m151744j(p2, "p0");
            return PhoneConfirmBusinessLogicKt.passwordRecoveryTransformConfirmPhoneResend(p2);
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.phone.confirm.impl.PhoneConfirmBusinessLogic$q */
    /* JADX INFO: loaded from: classes.dex */
    public /* synthetic */ class C26699q extends FunctionReferenceImpl implements Function1<Result<? extends PasswordChangeConfirmPhoneResendResponse>, PhoneConfirm.Action> {

        /* JADX INFO: renamed from: a */
        public static final C26699q f189387a = new C26699q();

        public C26699q() {
            super(1, PhoneConfirmBusinessLogicKt.class, "changePasswordTransformConfirmPhoneResend", "changePasswordTransformConfirmPhoneResend(Lru/yoomoney/sdk/auth/api/Result;)Lru/yoomoney/sdk/auth/phone/confirm/PhoneConfirm$Action;", 1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            Result p2 = (Result) obj;
            Intrinsics.m151744j(p2, "p0");
            return PhoneConfirmBusinessLogicKt.changePasswordTransformConfirmPhoneResend(p2);
        }
    }

    public PhoneConfirmBusinessLogic(@NotNull ServerTimeRepository serverTimeRepository, @Nullable PhoneConfirm.AnalyticsLogger analyticsLogger) {
        Intrinsics.m151744j(serverTimeRepository, "serverTimeRepository");
        this.serverTimeRepository = serverTimeRepository;
        this.analyticsLogger = analyticsLogger;
    }

    private final Command<?, PhoneConfirm.Action> confirmPhoneCommand(PhoneConfirm.Action.CodeChanged action) {
        switch (WhenMappings.$EnumSwitchMapping$0[action.getProcessType().ordinal()]) {
            case 1:
                return new LoginConfirmPhoneCommand(action.getValue(), action.getProcessId(), C26683a.f189371a);
            case 2:
                return new EnrollmentConfirmPhoneCommand(action.getValue(), action.getProcessId(), C26684b.f189372a);
            case 3:
                return new MigrationConfirmPhoneCommand(action.getValue(), action.getProcessId(), C26685c.f189373a);
            case 4:
                return new ChangeEmailConfirmPhoneCommand(action.getValue(), action.getProcessId(), C26686d.f189374a);
            case 5:
                return new ChangePhoneConfirmPhoneCommand(action.getValue(), action.getProcessId(), C26687e.f189375a);
            case 6:
                return new ChangePasswordConfirmPhoneCommand(action.getValue(), action.getProcessId(), C26688f.f189376a);
            case 7:
                return new PasswordRecoveryConfirmPhoneCommand(action.getValue(), action.getProcessId(), C26689g.f189377a);
            default:
                throw new IllegalArgumentException("no command for process " + this);
        }
    }

    private final Command<?, PhoneConfirm.Action> confirmPhoneForgotCommand(PhoneConfirm.Action.Forgot action) {
        int i3 = WhenMappings.$EnumSwitchMapping$0[action.getProcessType().ordinal()];
        if (i3 == 4) {
            return new ChangeEmailConfirmPhoneForgotCommand(action.getProcessId(), C26690h.f189378a);
        }
        if (i3 == 5) {
            return new ChangePhoneConfirmPhoneForgotCommand(action.getProcessId(), C26691i.f189379a);
        }
        if (i3 == 6) {
            return new ChangePasswordConfirmPhoneForgotCommand(action.getProcessId(), C26692j.f189380a);
        }
        throw new IllegalArgumentException("no command for process " + this);
    }

    private final Command<?, PhoneConfirm.Action> confirmPhoneResendCommand(PhoneConfirm.Action.Retry action) {
        switch (WhenMappings.$EnumSwitchMapping$0[action.getProcessType().ordinal()]) {
            case 1:
                return new LoginConfirmPhoneResendCommand(action.getProcessId(), C26693k.f189381a);
            case 2:
                return new EnrollmentConfirmPhoneResendCommand(action.getProcessId(), C26694l.f189382a);
            case 3:
                return new MigrationConfirmPhoneResendCommand(action.getProcessId(), C26695m.f189383a);
            case 4:
                return new ChangeEmailConfirmPhoneResendCommand(action.getProcessId(), C26696n.f189384a);
            case 5:
                return new ChangePhoneConfirmPhoneResendCommand(action.getProcessId(), C26697o.f189385a);
            case 6:
                return new ChangePasswordConfirmPhoneResendCommand(action.getProcessId(), C26699q.f189387a);
            case 7:
                return new PasswordRecoveryConfirmPhoneResendCommand(action.getProcessId(), C26698p.f189386a);
            default:
                throw new IllegalArgumentException("no command for process " + this);
        }
    }

    private final Triple<PhoneConfirm.State, Command<?, PhoneConfirm.Action>, PhoneConfirm.Effect> processStateContentAction(PhoneConfirm.State.Content state, PhoneConfirm.Action action) {
        Object obj;
        PhoneConfirm.State.Progress progress;
        Command<?, PhoneConfirm.Action> commandConfirmPhoneForgotCommand;
        if (action instanceof PhoneConfirm.Action.CodeChanged) {
            PhoneConfirm.Action.CodeChanged codeChanged = (PhoneConfirm.Action.CodeChanged) action;
            if (codeChanged.getValue().length() != codeChanged.getSecretLength()) {
                state = PhoneConfirm.State.Content.copy$default(state, codeChanged.getValue(), false, null, codeChanged.getValue().length() <= 0 ? state.getError() : null, 6, null);
                return TripleBuildersKt.m167276a(state);
            }
            if (!codeChanged.getExpireAt().isAfter(this.serverTimeRepository.getCurrentDateTime())) {
                obj = PhoneConfirm.Effect.ShowExpireDialog.INSTANCE;
                return TripleBuildersKt.m167277b(state, obj);
            }
            progress = new PhoneConfirm.State.Progress(codeChanged.getValue(), state.isEnabledRetryAction());
            commandConfirmPhoneForgotCommand = confirmPhoneCommand(codeChanged);
            return TripleBuildersKt.m167278c(progress, commandConfirmPhoneForgotCommand);
        }
        if (!(action instanceof PhoneConfirm.Action.RestartProcess)) {
            if (!(action instanceof PhoneConfirm.Action.Retry)) {
                if (action instanceof PhoneConfirm.Action.StopTimer) {
                    state = PhoneConfirm.State.Content.copy$default(state, null, true, null, null, 13, null);
                } else if (action instanceof PhoneConfirm.Action.Forgot) {
                    progress = new PhoneConfirm.State.Progress(state.getConfirmCode(), false, 2, null);
                    commandConfirmPhoneForgotCommand = confirmPhoneForgotCommand((PhoneConfirm.Action.Forgot) action);
                } else if (action instanceof PhoneConfirm.Action.ShowHelp) {
                    obj = PhoneConfirm.Effect.ShowHelp.INSTANCE;
                }
                return TripleBuildersKt.m167276a(state);
            }
            progress = new PhoneConfirm.State.Progress(state.getConfirmCode(), state.isEnabledRetryAction());
            commandConfirmPhoneForgotCommand = confirmPhoneResendCommand((PhoneConfirm.Action.Retry) action);
            return TripleBuildersKt.m167278c(progress, commandConfirmPhoneForgotCommand);
        }
        obj = PhoneConfirm.Effect.ResetProcess.INSTANCE;
        return TripleBuildersKt.m167277b(state, obj);
    }

    private final Triple<PhoneConfirm.State, Command<?, PhoneConfirm.Action>, PhoneConfirm.Effect> processStateProgressAction(PhoneConfirm.State.Progress state, PhoneConfirm.Action action) {
        PhoneConfirm.State.Content content;
        Object showNextStep;
        if (action instanceof PhoneConfirm.Action.ConfirmPhoneSuccess) {
            content = new PhoneConfirm.State.Content(state.getConfirmCode(), state.isEnabledRetryAction(), null, null, 12, null);
            showNextStep = new PhoneConfirm.Effect.ShowNextStep(((PhoneConfirm.Action.ConfirmPhoneSuccess) action).getProcess());
        } else {
            if (action instanceof PhoneConfirm.Action.ConfirmPhoneFail) {
                return TripleBuildersKt.m167276a(new PhoneConfirm.State.Content("", state.isEnabledRetryAction(), null, ((PhoneConfirm.Action.ConfirmPhoneFail) action).getError(), 4, null));
            }
            if (!(action instanceof PhoneConfirm.Action.TechnicalError)) {
                if (action instanceof PhoneConfirm.Action.StopTimer) {
                    state = PhoneConfirm.State.Progress.copy$default(state, null, true, 1, null);
                } else if (action instanceof PhoneConfirm.Action.AcquireAuthorizationSuccess) {
                    content = new PhoneConfirm.State.Content(state.getConfirmCode(), state.isEnabledRetryAction(), null, null, 12, null);
                    showNextStep = new PhoneConfirm.Effect.ShowNextStep(((PhoneConfirm.Action.AcquireAuthorizationSuccess) action).getProcess());
                } else if (action instanceof PhoneConfirm.Action.ForgotPhoneSuccess) {
                    content = new PhoneConfirm.State.Content(state.getConfirmCode(), state.isEnabledRetryAction(), null, null, 12, null);
                    showNextStep = new PhoneConfirm.Effect.ShowNextStep(((PhoneConfirm.Action.ForgotPhoneSuccess) action).getProcess());
                } else if (action instanceof PhoneConfirm.Action.ShowHelp) {
                    return TripleBuildersKt.m167277b(state, PhoneConfirm.Effect.ShowHelp.INSTANCE);
                }
                return TripleBuildersKt.m167276a(state);
            }
            content = new PhoneConfirm.State.Content(state.getConfirmCode(), state.isEnabledRetryAction(), null, null, 12, null);
            showNextStep = new PhoneConfirm.Effect.ShowFailure(((PhoneConfirm.Action.TechnicalError) action).getFailure());
        }
        return TripleBuildersKt.m167277b(content, showNextStep);
    }

    @Override // ru.yoomoney.sdk.auth.phone.confirm.PhoneConfirm.BusinessLogic, kotlin.jvm.functions.Function2
    @NotNull
    public Triple<PhoneConfirm.State, Command<?, PhoneConfirm.Action>, PhoneConfirm.Effect> invoke(@NotNull PhoneConfirm.State state, @NotNull PhoneConfirm.Action action) {
        Intrinsics.m151744j(state, "state");
        Intrinsics.m151744j(action, "action");
        PhoneConfirm.AnalyticsLogger analyticsLogger = this.analyticsLogger;
        if (analyticsLogger != null) {
            analyticsLogger.invoke(state, action);
        }
        if (state instanceof PhoneConfirm.State.Content) {
            return processStateContentAction((PhoneConfirm.State.Content) state, action);
        }
        if (state instanceof PhoneConfirm.State.Progress) {
            return processStateProgressAction((PhoneConfirm.State.Progress) state, action);
        }
        throw new NoWhenBranchMatchedException();
    }
}
