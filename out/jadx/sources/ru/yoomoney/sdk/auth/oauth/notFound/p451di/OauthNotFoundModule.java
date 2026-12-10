package ru.yoomoney.sdk.auth.oauth.notFound.p451di;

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
import ru.yoomoney.sdk.auth.RemoteConfig;
import ru.yoomoney.sdk.auth.ResultData;
import ru.yoomoney.sdk.auth.api.enrollment.EnrollmentRepository;
import ru.yoomoney.sdk.auth.api.login.LoginRepository;
import ru.yoomoney.sdk.auth.api.serverTime.ServerTimeRepository;
import ru.yoomoney.sdk.auth.oauth.notFound.OauthNotFound;
import ru.yoomoney.sdk.auth.oauth.notFound.OauthNotFoundFragment;
import ru.yoomoney.sdk.auth.oauth.notFound.commands.EnrollmentCommandExecutor;
import ru.yoomoney.sdk.auth.oauth.notFound.commands.LoginCommandExecutor;
import ru.yoomoney.sdk.auth.oauth.notFound.impl.OauthNotFoundBusinessLogic;
import ru.yoomoney.sdk.auth.oauth.notFound.impl.OauthNotFoundCommandProcessor;
import ru.yoomoney.sdk.auth.router.ProcessMapper;
import ru.yoomoney.sdk.auth.router.Router;
import ru.yoomoney.sdk.auth.utils.ResourceMapper;
import ru.yoomoney.sdk.march.CodeKt;
import ru.yoomoney.sdk.march.Command;
import ru.yoomoney.sdk.march.TripleBuildersKt;
import ru.yoomoney.sdk.yooprofiler.YooProfiler;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(m150670d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0001\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002Jd\u0010\u0003\u001a\u00020\u00042\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00172\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00190\u0006H\u0007¨\u0006\u001a"}, m150671d2 = {"Lru/yoomoney/sdk/auth/oauth/notFound/di/OauthNotFoundModule;", "", "()V", "provideOauthNotFoundFragment", "Landroidx/fragment/app/Fragment;", "lazyConfig", "Lkotlin/Lazy;", "Lru/yoomoney/sdk/auth/Config;", "enrollmentRepository", "Lru/yoomoney/sdk/auth/api/enrollment/EnrollmentRepository;", "loginRepository", "Lru/yoomoney/sdk/auth/api/login/LoginRepository;", "router", "Lru/yoomoney/sdk/auth/router/Router;", "processMapper", "Lru/yoomoney/sdk/auth/router/ProcessMapper;", "resourceMapper", "Lru/yoomoney/sdk/auth/utils/ResourceMapper;", "serverTimeRepository", "Lru/yoomoney/sdk/auth/api/serverTime/ServerTimeRepository;", "profiler", "Lru/yoomoney/sdk/yooprofiler/YooProfiler;", "resultData", "Lru/yoomoney/sdk/auth/ResultData;", "lazyRemoteConfig", "Lru/yoomoney/sdk/auth/RemoteConfig;", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
@Module
public final class OauthNotFoundModule {

    /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.oauth.notFound.di.OauthNotFoundModule$a */
    /* JADX INFO: loaded from: classes6.dex */
    public /* synthetic */ class C26534a extends FunctionReferenceImpl implements Function2<Command<?, ? extends OauthNotFound.Action>, Continuation<? super OauthNotFound.Action>, Object>, SuspendFunction {
        public C26534a(OauthNotFoundCommandProcessor oauthNotFoundCommandProcessor) {
            super(2, oauthNotFoundCommandProcessor, OauthNotFoundCommandProcessor.class, "invoke", "invoke(Lru/yoomoney/sdk/march/Command;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((OauthNotFoundCommandProcessor) this.receiver).invoke((Command) obj, (Continuation) obj2);
        }
    }

    @Provides
    @NotNull
    @ClassKey
    @IntoMap
    public final Fragment provideOauthNotFoundFragment(@NotNull Lazy<Config> lazyConfig, @NotNull EnrollmentRepository enrollmentRepository, @NotNull LoginRepository loginRepository, @NotNull Router router, @NotNull ProcessMapper processMapper, @NotNull ResourceMapper resourceMapper, @NotNull ServerTimeRepository serverTimeRepository, @NotNull YooProfiler profiler, @NotNull ResultData resultData, @NotNull Lazy<RemoteConfig> lazyRemoteConfig) {
        Intrinsics.m151744j(lazyConfig, "lazyConfig");
        Intrinsics.m151744j(enrollmentRepository, "enrollmentRepository");
        Intrinsics.m151744j(loginRepository, "loginRepository");
        Intrinsics.m151744j(router, "router");
        Intrinsics.m151744j(processMapper, "processMapper");
        Intrinsics.m151744j(resourceMapper, "resourceMapper");
        Intrinsics.m151744j(serverTimeRepository, "serverTimeRepository");
        Intrinsics.m151744j(profiler, "profiler");
        Intrinsics.m151744j(resultData, "resultData");
        Intrinsics.m151744j(lazyRemoteConfig, "lazyRemoteConfig");
        return new OauthNotFoundFragment((RemoteConfig) lazyRemoteConfig.getValue(), CodeKt.m167210f("oauthNotFound", TripleBuildersKt.m167276a(OauthNotFound.State.Content.INSTANCE), new OauthNotFoundBusinessLogic(), new C26534a(new OauthNotFoundCommandProcessor(new EnrollmentCommandExecutor(enrollmentRepository, serverTimeRepository, profiler, resultData), new LoginCommandExecutor(ConfigKt.toApiOrigin(((Config) lazyConfig.getValue()).getOrigin()), loginRepository, serverTimeRepository, profiler, resultData)))), router, processMapper, resourceMapper);
    }
}
