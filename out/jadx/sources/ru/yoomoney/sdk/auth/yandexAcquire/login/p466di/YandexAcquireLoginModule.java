package ru.yoomoney.sdk.auth.yandexAcquire.login.p466di;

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
import ru.yoomoney.sdk.auth.api.login.LoginRepository;
import ru.yoomoney.sdk.auth.router.ProcessMapper;
import ru.yoomoney.sdk.auth.router.Router;
import ru.yoomoney.sdk.auth.utils.ResourceMapper;
import ru.yoomoney.sdk.auth.yandexAcquire.login.YandexAcquireLogin;
import ru.yoomoney.sdk.auth.yandexAcquire.login.YandexAcquireLoginFragment;
import ru.yoomoney.sdk.auth.yandexAcquire.login.commands.LoginCommandExecutor;
import ru.yoomoney.sdk.auth.yandexAcquire.login.impl.YandexAcquireLoginBusinessLogic;
import ru.yoomoney.sdk.auth.yandexAcquire.login.impl.YandexAcquireLoginCommandProcessor;
import ru.yoomoney.sdk.march.CodeKt;
import ru.yoomoney.sdk.march.Command;
import ru.yoomoney.sdk.march.TripleBuildersKt;
import ru.yoomoney.sdk.yooprofiler.YooProfiler;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(m150670d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0001\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J>\u0010\u0003\u001a\u00020\u00042\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011H\u0007¨\u0006\u0012"}, m150671d2 = {"Lru/yoomoney/sdk/auth/yandexAcquire/login/di/YandexAcquireLoginModule;", "", "()V", "provideYandexAcquireLoginFragment", "Landroidx/fragment/app/Fragment;", "lazyConfig", "Lkotlin/Lazy;", "Lru/yoomoney/sdk/auth/Config;", "loginRepository", "Lru/yoomoney/sdk/auth/api/login/LoginRepository;", "profiler", "Lru/yoomoney/sdk/yooprofiler/YooProfiler;", "router", "Lru/yoomoney/sdk/auth/router/Router;", "processMapper", "Lru/yoomoney/sdk/auth/router/ProcessMapper;", "resourceMapper", "Lru/yoomoney/sdk/auth/utils/ResourceMapper;", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
@Module
public final class YandexAcquireLoginModule {

    /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.yandexAcquire.login.di.YandexAcquireLoginModule$a */
    /* JADX INFO: loaded from: classes14.dex */
    public /* synthetic */ class C26903a extends FunctionReferenceImpl implements Function2<Command<?, ? extends YandexAcquireLogin.Action>, Continuation<? super YandexAcquireLogin.Action>, Object>, SuspendFunction {
        public C26903a(YandexAcquireLoginCommandProcessor yandexAcquireLoginCommandProcessor) {
            super(2, yandexAcquireLoginCommandProcessor, YandexAcquireLoginCommandProcessor.class, "invoke", "invoke(Lru/yoomoney/sdk/march/Command;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((YandexAcquireLoginCommandProcessor) this.receiver).invoke((Command) obj, (Continuation) obj2);
        }
    }

    @Provides
    @NotNull
    @ClassKey
    @IntoMap
    public final Fragment provideYandexAcquireLoginFragment(@NotNull Lazy<Config> lazyConfig, @NotNull LoginRepository loginRepository, @NotNull YooProfiler profiler, @NotNull Router router, @NotNull ProcessMapper processMapper, @NotNull ResourceMapper resourceMapper) {
        Intrinsics.m151744j(lazyConfig, "lazyConfig");
        Intrinsics.m151744j(loginRepository, "loginRepository");
        Intrinsics.m151744j(profiler, "profiler");
        Intrinsics.m151744j(router, "router");
        Intrinsics.m151744j(processMapper, "processMapper");
        Intrinsics.m151744j(resourceMapper, "resourceMapper");
        return new YandexAcquireLoginFragment(CodeKt.m167210f("yandexAcquireLogin", TripleBuildersKt.m167276a(YandexAcquireLogin.State.Content.INSTANCE), new YandexAcquireLoginBusinessLogic(), new C26903a(new YandexAcquireLoginCommandProcessor(new LoginCommandExecutor(ConfigKt.toApiOrigin(((Config) lazyConfig.getValue()).getOrigin()), loginRepository, profiler)))), router, processMapper, resourceMapper);
    }
}
