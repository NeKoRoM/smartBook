package ru.yoomoney.sdk.auth.loading.p448di;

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
import ru.yoomoney.sdk.auth.Config;
import ru.yoomoney.sdk.auth.ConfigKt;
import ru.yoomoney.sdk.auth.OauthParams;
import ru.yoomoney.sdk.auth.RemoteConfig;
import ru.yoomoney.sdk.auth.ResultData;
import ru.yoomoney.sdk.auth.api.Origin;
import ru.yoomoney.sdk.auth.api.enrollment.EnrollmentRepository;
import ru.yoomoney.sdk.auth.api.login.LoginRepository;
import ru.yoomoney.sdk.auth.api.migration.MigrationRepository;
import ru.yoomoney.sdk.auth.api.serverTime.ServerTimeRepository;
import ru.yoomoney.sdk.auth.loading.AuthLoading;
import ru.yoomoney.sdk.auth.loading.AuthLoadingFragment;
import ru.yoomoney.sdk.auth.loading.commands.EnrollmentCommandExecutor;
import ru.yoomoney.sdk.auth.loading.commands.EnrollmentSetPhoneCommandExecutor;
import ru.yoomoney.sdk.auth.loading.commands.EnterIdentifierCommandExecutor;
import ru.yoomoney.sdk.auth.loading.commands.EnterOauthCodeSberCommandExecutor;
import ru.yoomoney.sdk.auth.loading.commands.EnterOauthCodeVkCommandExecutor;
import ru.yoomoney.sdk.auth.loading.commands.LoginCommandExecutor;
import ru.yoomoney.sdk.auth.loading.commands.LoginSberCommandExecutor;
import ru.yoomoney.sdk.auth.loading.commands.LoginVkCommandExecutor;
import ru.yoomoney.sdk.auth.loading.commands.MigrationCommandExecutor;
import ru.yoomoney.sdk.auth.loading.impl.AuthLoadingBusinessLogic;
import ru.yoomoney.sdk.auth.loading.impl.AuthLoadingCommandProcessor;
import ru.yoomoney.sdk.auth.router.ProcessMapper;
import ru.yoomoney.sdk.auth.router.Router;
import ru.yoomoney.sdk.auth.utils.ResourceMapper;
import ru.yoomoney.sdk.march.CodeKt;
import ru.yoomoney.sdk.march.Command;
import ru.yoomoney.sdk.march.TripleBuildersKt;
import ru.yoomoney.sdk.yooprofiler.YooProfiler;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(m150670d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0001\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002Jl\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u00192\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u001b0\bH\u0007¨\u0006\u001c"}, m150671d2 = {"Lru/yoomoney/sdk/auth/loading/di/AuthLoadingModule;", "", "()V", "providesAuthLoadingFragment", "Landroidx/fragment/app/Fragment;", "resultData", "Lru/yoomoney/sdk/auth/ResultData;", "lazyConfig", "Lkotlin/Lazy;", "Lru/yoomoney/sdk/auth/Config;", "enrollmentRepository", "Lru/yoomoney/sdk/auth/api/enrollment/EnrollmentRepository;", "loginRepository", "Lru/yoomoney/sdk/auth/api/login/LoginRepository;", "migrationRepository", "Lru/yoomoney/sdk/auth/api/migration/MigrationRepository;", "router", "Lru/yoomoney/sdk/auth/router/Router;", "processMapper", "Lru/yoomoney/sdk/auth/router/ProcessMapper;", "profiler", "Lru/yoomoney/sdk/yooprofiler/YooProfiler;", "resourceMapper", "Lru/yoomoney/sdk/auth/utils/ResourceMapper;", "serverTimeRepository", "Lru/yoomoney/sdk/auth/api/serverTime/ServerTimeRepository;", "lazyRemoteConfig", "Lru/yoomoney/sdk/auth/RemoteConfig;", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
@Module
public final class AuthLoadingModule {

    /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.loading.di.AuthLoadingModule$a */
    /* JADX INFO: loaded from: classes4.dex */
    public /* synthetic */ class C26491a extends FunctionReferenceImpl implements Function2<Command<?, ? extends AuthLoading.Action>, Continuation<? super AuthLoading.Action>, Object>, SuspendFunction {
        public C26491a(AuthLoadingCommandProcessor authLoadingCommandProcessor) {
            super(2, authLoadingCommandProcessor, AuthLoadingCommandProcessor.class, "invoke", "invoke(Lru/yoomoney/sdk/march/Command;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AuthLoadingCommandProcessor) this.receiver).invoke((Command) obj, (Continuation) obj2);
        }
    }

    @Provides
    @NotNull
    @ClassKey
    @IntoMap
    public final Fragment providesAuthLoadingFragment(@NotNull ResultData resultData, @NotNull Lazy<Config> lazyConfig, @NotNull EnrollmentRepository enrollmentRepository, @NotNull LoginRepository loginRepository, @NotNull MigrationRepository migrationRepository, @NotNull Router router, @NotNull ProcessMapper processMapper, @NotNull YooProfiler profiler, @NotNull ResourceMapper resourceMapper, @NotNull ServerTimeRepository serverTimeRepository, @NotNull Lazy<RemoteConfig> lazyRemoteConfig) {
        Intrinsics.m151744j(resultData, "resultData");
        Intrinsics.m151744j(lazyConfig, "lazyConfig");
        Intrinsics.m151744j(enrollmentRepository, "enrollmentRepository");
        Intrinsics.m151744j(loginRepository, "loginRepository");
        Intrinsics.m151744j(migrationRepository, "migrationRepository");
        Intrinsics.m151744j(router, "router");
        Intrinsics.m151744j(processMapper, "processMapper");
        Intrinsics.m151744j(profiler, "profiler");
        Intrinsics.m151744j(resourceMapper, "resourceMapper");
        Intrinsics.m151744j(serverTimeRepository, "serverTimeRepository");
        Intrinsics.m151744j(lazyRemoteConfig, "lazyRemoteConfig");
        EnrollmentCommandExecutor enrollmentCommandExecutor = new EnrollmentCommandExecutor(ConfigKt.toApiOrigin(((Config) lazyConfig.getValue()).getOrigin()), ((Config) lazyConfig.getValue()).getPhoneIdentifier(), enrollmentRepository, serverTimeRepository, profiler, resultData);
        LoginCommandExecutor loginCommandExecutor = new LoginCommandExecutor(ConfigKt.toApiOrigin(((Config) lazyConfig.getValue()).getOrigin()), ((Config) lazyConfig.getValue()).getPhoneIdentifier(), loginRepository, serverTimeRepository, profiler, resultData);
        MigrationCommandExecutor migrationCommandExecutor = new MigrationCommandExecutor(ConfigKt.toApiOrigin(((Config) lazyConfig.getValue()).getOrigin()), migrationRepository, serverTimeRepository, profiler, resultData);
        EnrollmentSetPhoneCommandExecutor enrollmentSetPhoneCommandExecutor = new EnrollmentSetPhoneCommandExecutor(enrollmentRepository);
        EnterIdentifierCommandExecutor enterIdentifierCommandExecutor = new EnterIdentifierCommandExecutor(loginRepository);
        Origin apiOrigin = ConfigKt.toApiOrigin(((Config) lazyConfig.getValue()).getOrigin());
        OauthParams oauthParams = ((Config) lazyConfig.getValue()).getOauthParams();
        LoginSberCommandExecutor loginSberCommandExecutor = new LoginSberCommandExecutor(apiOrigin, loginRepository, serverTimeRepository, profiler, resultData, oauthParams != null ? oauthParams.getPackageName() : null);
        Origin apiOrigin2 = ConfigKt.toApiOrigin(((Config) lazyConfig.getValue()).getOrigin());
        OauthParams oauthParams2 = ((Config) lazyConfig.getValue()).getOauthParams();
        return new AuthLoadingFragment(CodeKt.m167210f("AuthLoading", TripleBuildersKt.m167276a(AuthLoading.State.Progress.INSTANCE), new AuthLoadingBusinessLogic(((Config) lazyConfig.getValue()).getProcessType()), new C26491a(new AuthLoadingCommandProcessor(enrollmentCommandExecutor, loginCommandExecutor, migrationCommandExecutor, enrollmentSetPhoneCommandExecutor, enterIdentifierCommandExecutor, loginSberCommandExecutor, new LoginVkCommandExecutor(apiOrigin2, loginRepository, serverTimeRepository, profiler, resultData, oauthParams2 != null ? oauthParams2.getPackageName() : null), new EnterOauthCodeSberCommandExecutor(loginRepository), new EnterOauthCodeVkCommandExecutor(loginRepository)))), (Config) lazyConfig.getValue(), router, processMapper, resourceMapper, (RemoteConfig) lazyRemoteConfig.getValue());
    }
}
