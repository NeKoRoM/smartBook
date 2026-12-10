package ru.yoomoney.sdk.auth.phone.confirm.p456di;

import androidx.fragment.app.Fragment;
import dagger.Module;
import dagger.Provides;
import dagger.multibindings.ClassKey;
import dagger.multibindings.IntoMap;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendFunction;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import ru.yoomoney.sdk.auth.Config;
import ru.yoomoney.sdk.auth.ResultData;
import ru.yoomoney.sdk.auth.analytics.AnalyticsLogger;
import ru.yoomoney.sdk.auth.api.enrollment.EnrollmentRepository;
import ru.yoomoney.sdk.auth.api.login.LoginRepository;
import ru.yoomoney.sdk.auth.api.migration.MigrationRepository;
import ru.yoomoney.sdk.auth.api.passwordRecovery.PasswordRecoveryRepository;
import ru.yoomoney.sdk.auth.api.serverTime.ServerTimeRepository;
import ru.yoomoney.sdk.auth.phone.confirm.PhoneConfirm;
import ru.yoomoney.sdk.auth.phone.confirm.PhoneConfirmFragment;
import ru.yoomoney.sdk.auth.phone.confirm.commands.EnrollmentConfirmPhoneCommandExecutor;
import ru.yoomoney.sdk.auth.phone.confirm.commands.EnrollmentConfirmPhoneResendCommandExecutor;
import ru.yoomoney.sdk.auth.phone.confirm.commands.LoginConfirmPhoneCommandExecutor;
import ru.yoomoney.sdk.auth.phone.confirm.commands.LoginConfirmPhoneResendCommandExecutor;
import ru.yoomoney.sdk.auth.phone.confirm.commands.MigrationConfirmPhoneCommandExecutor;
import ru.yoomoney.sdk.auth.phone.confirm.commands.MigrationConfirmPhoneResendCommandExecutor;
import ru.yoomoney.sdk.auth.phone.confirm.commands.PasswordRecoveryConfirmPhoneCommandExecutor;
import ru.yoomoney.sdk.auth.phone.confirm.commands.PasswordRecoveryConfirmPhoneResendCommandExecutor;
import ru.yoomoney.sdk.auth.phone.confirm.impl.AuthPhoneConfirmCommandProcessor;
import ru.yoomoney.sdk.auth.phone.confirm.impl.PhoneConfirmAnalyticsLogger;
import ru.yoomoney.sdk.auth.phone.confirm.impl.PhoneConfirmBusinessLogic;
import ru.yoomoney.sdk.auth.router.ProcessMapper;
import ru.yoomoney.sdk.auth.router.Router;
import ru.yoomoney.sdk.auth.utils.ResourceMapper;
import ru.yoomoney.sdk.march.CodeKt;
import ru.yoomoney.sdk.march.Command;
import ru.yoomoney.sdk.march.TripleBuildersKt;

/* JADX INFO: loaded from: classes12.dex */
@Metadata(m150670d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0001\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002Jh\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u001bH\u0007¨\u0006\u001c"}, m150671d2 = {"Lru/yoomoney/sdk/auth/phone/confirm/di/AuthPhoneConfirmModule;", "", "()V", "providePhoneConfirmFragment", "Landroidx/fragment/app/Fragment;", "loginRepository", "Lru/yoomoney/sdk/auth/api/login/LoginRepository;", "enrollmentRepository", "Lru/yoomoney/sdk/auth/api/enrollment/EnrollmentRepository;", "migrationRepository", "Lru/yoomoney/sdk/auth/api/migration/MigrationRepository;", "passwordRecoveryRepository", "Lru/yoomoney/sdk/auth/api/passwordRecovery/PasswordRecoveryRepository;", "lazyConfig", "Lkotlin/Lazy;", "Lru/yoomoney/sdk/auth/Config;", "router", "Lru/yoomoney/sdk/auth/router/Router;", "processMapper", "Lru/yoomoney/sdk/auth/router/ProcessMapper;", "resourceMapper", "Lru/yoomoney/sdk/auth/utils/ResourceMapper;", "resultData", "Lru/yoomoney/sdk/auth/ResultData;", "serverTimeRepository", "Lru/yoomoney/sdk/auth/api/serverTime/ServerTimeRepository;", "analyticsLogger", "Lru/yoomoney/sdk/auth/analytics/AnalyticsLogger;", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
@Module
public final class AuthPhoneConfirmModule {

    /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.phone.confirm.di.AuthPhoneConfirmModule$a */
    /* JADX INFO: loaded from: classes7.dex */
    public /* synthetic */ class C26682a extends FunctionReferenceImpl implements Function2<Command<?, ? extends PhoneConfirm.Action>, Continuation<? super PhoneConfirm.Action>, Object>, SuspendFunction {
        public C26682a(AuthPhoneConfirmCommandProcessor authPhoneConfirmCommandProcessor) {
            super(2, authPhoneConfirmCommandProcessor, AuthPhoneConfirmCommandProcessor.class, "invoke", "invoke(Lru/yoomoney/sdk/march/Command;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AuthPhoneConfirmCommandProcessor) this.receiver).invoke((Command) obj, (Continuation) obj2);
        }
    }

    @Provides
    @NotNull
    @ClassKey
    @IntoMap
    public final Fragment providePhoneConfirmFragment(@NotNull LoginRepository loginRepository, @NotNull EnrollmentRepository enrollmentRepository, @NotNull MigrationRepository migrationRepository, @NotNull PasswordRecoveryRepository passwordRecoveryRepository, @NotNull Lazy<Config> lazyConfig, @NotNull Router router, @NotNull ProcessMapper processMapper, @NotNull ResourceMapper resourceMapper, @NotNull ResultData resultData, @NotNull ServerTimeRepository serverTimeRepository, @Nullable AnalyticsLogger analyticsLogger) {
        Intrinsics.m151744j(loginRepository, "loginRepository");
        Intrinsics.m151744j(enrollmentRepository, "enrollmentRepository");
        Intrinsics.m151744j(migrationRepository, "migrationRepository");
        Intrinsics.m151744j(passwordRecoveryRepository, "passwordRecoveryRepository");
        Intrinsics.m151744j(lazyConfig, "lazyConfig");
        Intrinsics.m151744j(router, "router");
        Intrinsics.m151744j(processMapper, "processMapper");
        Intrinsics.m151744j(resourceMapper, "resourceMapper");
        Intrinsics.m151744j(resultData, "resultData");
        Intrinsics.m151744j(serverTimeRepository, "serverTimeRepository");
        EnrollmentConfirmPhoneCommandExecutor enrollmentConfirmPhoneCommandExecutor = new EnrollmentConfirmPhoneCommandExecutor(enrollmentRepository);
        EnrollmentConfirmPhoneResendCommandExecutor enrollmentConfirmPhoneResendCommandExecutor = new EnrollmentConfirmPhoneResendCommandExecutor(enrollmentRepository);
        return new PhoneConfirmFragment(CodeKt.m167210f("AuthPhoneConfirm", TripleBuildersKt.m167276a(new PhoneConfirm.State.Content(null, false, null, null, 15, null)), new PhoneConfirmBusinessLogic(serverTimeRepository, analyticsLogger != null ? new PhoneConfirmAnalyticsLogger(analyticsLogger) : null), new C26682a(new AuthPhoneConfirmCommandProcessor(new LoginConfirmPhoneCommandExecutor(loginRepository), new LoginConfirmPhoneResendCommandExecutor(loginRepository), enrollmentConfirmPhoneCommandExecutor, enrollmentConfirmPhoneResendCommandExecutor, new MigrationConfirmPhoneCommandExecutor(migrationRepository), new MigrationConfirmPhoneResendCommandExecutor(migrationRepository), new PasswordRecoveryConfirmPhoneCommandExecutor(passwordRecoveryRepository), new PasswordRecoveryConfirmPhoneResendCommandExecutor(passwordRecoveryRepository)))), lazyConfig, resultData, router, processMapper, resourceMapper, serverTimeRepository);
    }
}
