package ru.yoomoney.sdk.auth.password.create.p453di;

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
import ru.yoomoney.sdk.auth.RemoteConfig;
import ru.yoomoney.sdk.auth.analytics.AnalyticsLogger;
import ru.yoomoney.sdk.auth.api.account.passwordChange.PasswordChangeRepository;
import ru.yoomoney.sdk.auth.api.passwordRecovery.PasswordRecoveryRepository;
import ru.yoomoney.sdk.auth.api.serverTime.ServerTimeRepository;
import ru.yoomoney.sdk.auth.password.create.PasswordCreate;
import ru.yoomoney.sdk.auth.password.create.PasswordCreateFragment;
import ru.yoomoney.sdk.auth.password.create.commands.PasswordChangeSetPasswordCommandExecutor;
import ru.yoomoney.sdk.auth.password.create.commands.PasswordRecoverySetPasswordCommandExecutor;
import ru.yoomoney.sdk.auth.password.create.impl.AccountPasswordCreateCommandProcessor;
import ru.yoomoney.sdk.auth.password.create.impl.PasswordCreateAnalyticsLogger;
import ru.yoomoney.sdk.auth.password.create.impl.PasswordCreateBusinessLogic;
import ru.yoomoney.sdk.auth.router.ProcessMapper;
import ru.yoomoney.sdk.auth.router.Router;
import ru.yoomoney.sdk.auth.utils.ResourceMapper;
import ru.yoomoney.sdk.march.CodeKt;
import ru.yoomoney.sdk.march.Command;
import ru.yoomoney.sdk.march.TripleBuildersKt;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(m150670d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0001\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002JP\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00110\u00102\u0006\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015H\u0007¨\u0006\u0016"}, m150671d2 = {"Lru/yoomoney/sdk/auth/password/create/di/AccountPasswordCreateModule;", "", "()V", "providePasswordCreateFragment", "Landroidx/fragment/app/Fragment;", "passwordChangeRepository", "Lru/yoomoney/sdk/auth/api/account/passwordChange/PasswordChangeRepository;", "passwordRecoveryRepository", "Lru/yoomoney/sdk/auth/api/passwordRecovery/PasswordRecoveryRepository;", "router", "Lru/yoomoney/sdk/auth/router/Router;", "processMapper", "Lru/yoomoney/sdk/auth/router/ProcessMapper;", "resourceMapper", "Lru/yoomoney/sdk/auth/utils/ResourceMapper;", "lazyRemoteConfig", "Lkotlin/Lazy;", "Lru/yoomoney/sdk/auth/RemoteConfig;", "serverTimeRepository", "Lru/yoomoney/sdk/auth/api/serverTime/ServerTimeRepository;", "analyticsLogger", "Lru/yoomoney/sdk/auth/analytics/AnalyticsLogger;", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
@Module
public final class AccountPasswordCreateModule {

    /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.password.create.di.AccountPasswordCreateModule$a */
    /* JADX INFO: loaded from: classes6.dex */
    public /* synthetic */ class C26607a extends FunctionReferenceImpl implements Function2<Command<?, ? extends PasswordCreate.Action>, Continuation<? super PasswordCreate.Action>, Object>, SuspendFunction {
        public C26607a(AccountPasswordCreateCommandProcessor accountPasswordCreateCommandProcessor) {
            super(2, accountPasswordCreateCommandProcessor, AccountPasswordCreateCommandProcessor.class, "invoke", "invoke(Lru/yoomoney/sdk/march/Command;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AccountPasswordCreateCommandProcessor) this.receiver).invoke((Command) obj, (Continuation) obj2);
        }
    }

    @Provides
    @NotNull
    @ClassKey
    @IntoMap
    public final Fragment providePasswordCreateFragment(@NotNull PasswordChangeRepository passwordChangeRepository, @NotNull PasswordRecoveryRepository passwordRecoveryRepository, @NotNull Router router, @NotNull ProcessMapper processMapper, @NotNull ResourceMapper resourceMapper, @NotNull Lazy<RemoteConfig> lazyRemoteConfig, @NotNull ServerTimeRepository serverTimeRepository, @Nullable AnalyticsLogger analyticsLogger) {
        Intrinsics.m151744j(passwordChangeRepository, "passwordChangeRepository");
        Intrinsics.m151744j(passwordRecoveryRepository, "passwordRecoveryRepository");
        Intrinsics.m151744j(router, "router");
        Intrinsics.m151744j(processMapper, "processMapper");
        Intrinsics.m151744j(resourceMapper, "resourceMapper");
        Intrinsics.m151744j(lazyRemoteConfig, "lazyRemoteConfig");
        Intrinsics.m151744j(serverTimeRepository, "serverTimeRepository");
        return new PasswordCreateFragment((RemoteConfig) lazyRemoteConfig.getValue(), CodeKt.m167210f("AccountPasswordCreate", TripleBuildersKt.m167276a(new PasswordCreate.State.FillingPassword(null, null, false, false, false, 31, null)), new PasswordCreateBusinessLogic(serverTimeRepository, analyticsLogger != null ? new PasswordCreateAnalyticsLogger(analyticsLogger) : null), new C26607a(new AccountPasswordCreateCommandProcessor(new PasswordChangeSetPasswordCommandExecutor(passwordChangeRepository), new PasswordRecoverySetPasswordCommandExecutor(passwordRecoveryRepository)))), router, processMapper, resourceMapper);
    }
}
