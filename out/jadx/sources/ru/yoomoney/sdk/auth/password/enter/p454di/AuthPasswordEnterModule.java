package ru.yoomoney.sdk.auth.password.enter.p454di;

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
import ru.yoomoney.sdk.auth.ConfigKt;
import ru.yoomoney.sdk.auth.analytics.AnalyticsLogger;
import ru.yoomoney.sdk.auth.api.login.LoginRepository;
import ru.yoomoney.sdk.auth.api.passwordRecovery.PasswordRecoveryRepository;
import ru.yoomoney.sdk.auth.api.serverTime.ServerTimeRepository;
import ru.yoomoney.sdk.auth.password.enter.PasswordEnter;
import ru.yoomoney.sdk.auth.password.enter.PasswordEnterFragment;
import ru.yoomoney.sdk.auth.password.enter.commands.LoginEnterPasswordCommandExecutor;
import ru.yoomoney.sdk.auth.password.enter.commands.PasswordRecoveryCommandExecutor;
import ru.yoomoney.sdk.auth.password.enter.impl.AuthPasswordEnterCommandProcessor;
import ru.yoomoney.sdk.auth.password.enter.impl.PasswordEnterAnalyticsLogger;
import ru.yoomoney.sdk.auth.password.enter.impl.PasswordEnterBusinessLogic;
import ru.yoomoney.sdk.auth.router.ProcessMapper;
import ru.yoomoney.sdk.auth.router.Router;
import ru.yoomoney.sdk.auth.utils.ResourceMapper;
import ru.yoomoney.sdk.march.CodeKt;
import ru.yoomoney.sdk.march.Command;
import ru.yoomoney.sdk.march.TripleBuildersKt;
import ru.yoomoney.sdk.yooprofiler.YooProfiler;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(m150670d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0001\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002JX\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u00152\u0006\u0010\u0016\u001a\u00020\u0017H\u0007¨\u0006\u0018"}, m150671d2 = {"Lru/yoomoney/sdk/auth/password/enter/di/AuthPasswordEnterModule;", "", "()V", "providePasswordEnterFragment", "Landroidx/fragment/app/Fragment;", "router", "Lru/yoomoney/sdk/auth/router/Router;", "processMapper", "Lru/yoomoney/sdk/auth/router/ProcessMapper;", "lazyConfig", "Lkotlin/Lazy;", "Lru/yoomoney/sdk/auth/Config;", "loginRepository", "Lru/yoomoney/sdk/auth/api/login/LoginRepository;", "passwordRecoveryRepository", "Lru/yoomoney/sdk/auth/api/passwordRecovery/PasswordRecoveryRepository;", "resourceMapper", "Lru/yoomoney/sdk/auth/utils/ResourceMapper;", "serverTimeRepository", "Lru/yoomoney/sdk/auth/api/serverTime/ServerTimeRepository;", "analyticsLogger", "Lru/yoomoney/sdk/auth/analytics/AnalyticsLogger;", "profiler", "Lru/yoomoney/sdk/yooprofiler/YooProfiler;", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
@Module
public final class AuthPasswordEnterModule {

    /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.password.enter.di.AuthPasswordEnterModule$a */
    /* JADX INFO: loaded from: classes6.dex */
    public /* synthetic */ class C26631a extends FunctionReferenceImpl implements Function2<Command<?, ? extends PasswordEnter.Action>, Continuation<? super PasswordEnter.Action>, Object>, SuspendFunction {
        public C26631a(AuthPasswordEnterCommandProcessor authPasswordEnterCommandProcessor) {
            super(2, authPasswordEnterCommandProcessor, AuthPasswordEnterCommandProcessor.class, "invoke", "invoke(Lru/yoomoney/sdk/march/Command;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AuthPasswordEnterCommandProcessor) this.receiver).invoke((Command) obj, (Continuation) obj2);
        }
    }

    @Provides
    @NotNull
    @ClassKey
    @IntoMap
    public final Fragment providePasswordEnterFragment(@NotNull Router router, @NotNull ProcessMapper processMapper, @NotNull Lazy<Config> lazyConfig, @NotNull LoginRepository loginRepository, @NotNull PasswordRecoveryRepository passwordRecoveryRepository, @NotNull ResourceMapper resourceMapper, @NotNull ServerTimeRepository serverTimeRepository, @Nullable AnalyticsLogger analyticsLogger, @NotNull YooProfiler profiler) {
        Intrinsics.m151744j(router, "router");
        Intrinsics.m151744j(processMapper, "processMapper");
        Intrinsics.m151744j(lazyConfig, "lazyConfig");
        Intrinsics.m151744j(loginRepository, "loginRepository");
        Intrinsics.m151744j(passwordRecoveryRepository, "passwordRecoveryRepository");
        Intrinsics.m151744j(resourceMapper, "resourceMapper");
        Intrinsics.m151744j(serverTimeRepository, "serverTimeRepository");
        Intrinsics.m151744j(profiler, "profiler");
        return new PasswordEnterFragment(CodeKt.m167210f("AuthPasswordEnter", TripleBuildersKt.m167276a(new PasswordEnter.State.Content(null, null, 3, null)), new PasswordEnterBusinessLogic(serverTimeRepository, analyticsLogger != null ? new PasswordEnterAnalyticsLogger(analyticsLogger) : null), new C26631a(new AuthPasswordEnterCommandProcessor(new LoginEnterPasswordCommandExecutor(loginRepository), new PasswordRecoveryCommandExecutor(ConfigKt.toApiOrigin(((Config) lazyConfig.getValue()).getOrigin()), passwordRecoveryRepository, serverTimeRepository, profiler)))), (Config) lazyConfig.getValue(), router, processMapper, resourceMapper);
    }
}
