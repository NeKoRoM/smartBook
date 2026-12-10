package ru.yoomoney.sdk.auth.finishing.success.p447di;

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
import ru.yoomoney.sdk.auth.api.account.AccountRepository;
import ru.yoomoney.sdk.auth.api.enrollment.EnrollmentRepository;
import ru.yoomoney.sdk.auth.api.login.LoginRepository;
import ru.yoomoney.sdk.auth.api.migration.MigrationRepository;
import ru.yoomoney.sdk.auth.finishing.success.AuthFinishingSuccess;
import ru.yoomoney.sdk.auth.finishing.success.AuthFinishingSuccessFragment;
import ru.yoomoney.sdk.auth.finishing.success.commands.AccountCommandExecutor;
import ru.yoomoney.sdk.auth.finishing.success.commands.EnrollmentAcquireAuthorizationCommandExecutor;
import ru.yoomoney.sdk.auth.finishing.success.commands.LoginAcquireAuthorizationCommandExecutor;
import ru.yoomoney.sdk.auth.finishing.success.commands.MigrationAcquireAuthorizationCommandExecutor;
import ru.yoomoney.sdk.auth.finishing.success.impl.AuthFinishingAnalyticsLogger;
import ru.yoomoney.sdk.auth.finishing.success.impl.AuthFinishingSuccessBusinessLogic;
import ru.yoomoney.sdk.auth.finishing.success.impl.AuthFinishingSuccessCommandProcessor;
import ru.yoomoney.sdk.auth.router.ProcessMapper;
import ru.yoomoney.sdk.auth.router.Router;
import ru.yoomoney.sdk.auth.utils.ResourceMapper;
import ru.yoomoney.sdk.march.CodeKt;
import ru.yoomoney.sdk.march.Command;
import ru.yoomoney.sdk.march.TripleBuildersKt;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(m150670d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0001\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J`\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00110\u00102\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019H\u0007¨\u0006\u001a"}, m150671d2 = {"Lru/yoomoney/sdk/auth/finishing/success/di/AuthFinishingSuccessModule;", "", "()V", "providesAuthLoadingFragment", "Landroidx/fragment/app/Fragment;", "loginRepository", "Lru/yoomoney/sdk/auth/api/login/LoginRepository;", "enrollmentRepository", "Lru/yoomoney/sdk/auth/api/enrollment/EnrollmentRepository;", "migrationRepository", "Lru/yoomoney/sdk/auth/api/migration/MigrationRepository;", "accountRepository", "Lru/yoomoney/sdk/auth/api/account/AccountRepository;", "router", "Lru/yoomoney/sdk/auth/router/Router;", "config", "Lkotlin/Lazy;", "Lru/yoomoney/sdk/auth/Config;", "resultData", "Lru/yoomoney/sdk/auth/ResultData;", "processMapper", "Lru/yoomoney/sdk/auth/router/ProcessMapper;", "resourceMapper", "Lru/yoomoney/sdk/auth/utils/ResourceMapper;", "analyticsLogger", "Lru/yoomoney/sdk/auth/analytics/AnalyticsLogger;", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
@Module
public final class AuthFinishingSuccessModule {

    /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.finishing.success.di.AuthFinishingSuccessModule$a */
    /* JADX INFO: loaded from: classes11.dex */
    public /* synthetic */ class C26463a extends FunctionReferenceImpl implements Function2<Command<?, ? extends AuthFinishingSuccess.Action>, Continuation<? super AuthFinishingSuccess.Action>, Object>, SuspendFunction {
        public C26463a(AuthFinishingSuccessCommandProcessor authFinishingSuccessCommandProcessor) {
            super(2, authFinishingSuccessCommandProcessor, AuthFinishingSuccessCommandProcessor.class, "invoke", "invoke(Lru/yoomoney/sdk/march/Command;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AuthFinishingSuccessCommandProcessor) this.receiver).invoke((Command) obj, (Continuation) obj2);
        }
    }

    @Provides
    @NotNull
    @ClassKey
    @IntoMap
    public final Fragment providesAuthLoadingFragment(@NotNull LoginRepository loginRepository, @NotNull EnrollmentRepository enrollmentRepository, @NotNull MigrationRepository migrationRepository, @NotNull AccountRepository accountRepository, @NotNull Router router, @NotNull Lazy<Config> config, @NotNull ResultData resultData, @NotNull ProcessMapper processMapper, @NotNull ResourceMapper resourceMapper, @Nullable AnalyticsLogger analyticsLogger) {
        Intrinsics.m151744j(loginRepository, "loginRepository");
        Intrinsics.m151744j(enrollmentRepository, "enrollmentRepository");
        Intrinsics.m151744j(migrationRepository, "migrationRepository");
        Intrinsics.m151744j(accountRepository, "accountRepository");
        Intrinsics.m151744j(router, "router");
        Intrinsics.m151744j(config, "config");
        Intrinsics.m151744j(resultData, "resultData");
        Intrinsics.m151744j(processMapper, "processMapper");
        Intrinsics.m151744j(resourceMapper, "resourceMapper");
        return new AuthFinishingSuccessFragment(CodeKt.m167210f("authFinishing", TripleBuildersKt.m167276a(AuthFinishingSuccess.State.Progress.INSTANCE), new AuthFinishingSuccessBusinessLogic(analyticsLogger != null ? new AuthFinishingAnalyticsLogger(analyticsLogger) : null), new C26463a(new AuthFinishingSuccessCommandProcessor(new AccountCommandExecutor(accountRepository), new LoginAcquireAuthorizationCommandExecutor(loginRepository), new EnrollmentAcquireAuthorizationCommandExecutor(enrollmentRepository, (Config) config.getValue(), resultData), new MigrationAcquireAuthorizationCommandExecutor(migrationRepository)))), router, processMapper, resourceMapper);
    }
}
