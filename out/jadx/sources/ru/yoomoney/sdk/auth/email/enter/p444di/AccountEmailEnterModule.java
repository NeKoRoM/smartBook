package ru.yoomoney.sdk.auth.email.enter.p444di;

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
import ru.yoomoney.sdk.auth.RemoteConfig;
import ru.yoomoney.sdk.auth.ResultData;
import ru.yoomoney.sdk.auth.api.account.emailChange.EmailChangeRepository;
import ru.yoomoney.sdk.auth.api.serverTime.ServerTimeRepository;
import ru.yoomoney.sdk.auth.email.enter.EmailEnter;
import ru.yoomoney.sdk.auth.email.enter.EmailEnterFragment;
import ru.yoomoney.sdk.auth.email.enter.commands.ChangeEmailSetEmailCommandExecutor;
import ru.yoomoney.sdk.auth.email.enter.impl.AccountEmailEnterCommandProcessor;
import ru.yoomoney.sdk.auth.email.enter.impl.EmailEnterBusinessLogic;
import ru.yoomoney.sdk.auth.router.ProcessMapper;
import ru.yoomoney.sdk.auth.router.Router;
import ru.yoomoney.sdk.auth.utils.ResourceMapper;
import ru.yoomoney.sdk.march.CodeKt;
import ru.yoomoney.sdk.march.Command;
import ru.yoomoney.sdk.march.TripleBuildersKt;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(m150670d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0001\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002JT\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00110\u00102\u0006\u0010\u0012\u001a\u00020\u00132\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00150\u0010H\u0007¨\u0006\u0016"}, m150671d2 = {"Lru/yoomoney/sdk/auth/email/enter/di/AccountEmailEnterModule;", "", "()V", "provideEnterEmailFragment", "Landroidx/fragment/app/Fragment;", "emailChangeRepository", "Lru/yoomoney/sdk/auth/api/account/emailChange/EmailChangeRepository;", "router", "Lru/yoomoney/sdk/auth/router/Router;", "processMapper", "Lru/yoomoney/sdk/auth/router/ProcessMapper;", "resourceMapper", "Lru/yoomoney/sdk/auth/utils/ResourceMapper;", "resultData", "Lru/yoomoney/sdk/auth/ResultData;", "lazyRemoteConfig", "Lkotlin/Lazy;", "Lru/yoomoney/sdk/auth/RemoteConfig;", "serverTimeRepository", "Lru/yoomoney/sdk/auth/api/serverTime/ServerTimeRepository;", "lazyConfig", "Lru/yoomoney/sdk/auth/Config;", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
@Module
public final class AccountEmailEnterModule {

    /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.email.enter.di.AccountEmailEnterModule$a */
    /* JADX INFO: loaded from: classes10.dex */
    public /* synthetic */ class C26402a extends FunctionReferenceImpl implements Function2<Command<?, ? extends EmailEnter.Action>, Continuation<? super EmailEnter.Action>, Object>, SuspendFunction {
        public C26402a(AccountEmailEnterCommandProcessor accountEmailEnterCommandProcessor) {
            super(2, accountEmailEnterCommandProcessor, AccountEmailEnterCommandProcessor.class, "invoke", "invoke(Lru/yoomoney/sdk/march/Command;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AccountEmailEnterCommandProcessor) this.receiver).invoke((Command) obj, (Continuation) obj2);
        }
    }

    @Provides
    @NotNull
    @ClassKey
    @IntoMap
    public final Fragment provideEnterEmailFragment(@NotNull EmailChangeRepository emailChangeRepository, @NotNull Router router, @NotNull ProcessMapper processMapper, @NotNull ResourceMapper resourceMapper, @NotNull ResultData resultData, @NotNull Lazy<RemoteConfig> lazyRemoteConfig, @NotNull ServerTimeRepository serverTimeRepository, @NotNull Lazy<Config> lazyConfig) {
        Intrinsics.m151744j(emailChangeRepository, "emailChangeRepository");
        Intrinsics.m151744j(router, "router");
        Intrinsics.m151744j(processMapper, "processMapper");
        Intrinsics.m151744j(resourceMapper, "resourceMapper");
        Intrinsics.m151744j(resultData, "resultData");
        Intrinsics.m151744j(lazyRemoteConfig, "lazyRemoteConfig");
        Intrinsics.m151744j(serverTimeRepository, "serverTimeRepository");
        Intrinsics.m151744j(lazyConfig, "lazyConfig");
        return new EmailEnterFragment(CodeKt.m167210f("accountEmailEnter", TripleBuildersKt.m167276a(new EmailEnter.State.Content(null, false, false, null, 15, null)), new EmailEnterBusinessLogic(serverTimeRepository, null), new C26402a(new AccountEmailEnterCommandProcessor(new ChangeEmailSetEmailCommandExecutor(emailChangeRepository)))), router, processMapper, resourceMapper, resultData, (RemoteConfig) lazyRemoteConfig.getValue(), (Config) lazyConfig.getValue());
    }
}
