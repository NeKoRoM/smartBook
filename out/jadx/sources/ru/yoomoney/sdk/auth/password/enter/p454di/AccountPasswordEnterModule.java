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
import ru.yoomoney.sdk.auth.Config;
import ru.yoomoney.sdk.auth.ConfigKt;
import ru.yoomoney.sdk.auth.api.account.emailChange.EmailChangeRepository;
import ru.yoomoney.sdk.auth.api.account.passwordChange.PasswordChangeRepository;
import ru.yoomoney.sdk.auth.api.passwordRecovery.PasswordRecoveryRepository;
import ru.yoomoney.sdk.auth.api.serverTime.ServerTimeRepository;
import ru.yoomoney.sdk.auth.password.enter.PasswordEnter;
import ru.yoomoney.sdk.auth.password.enter.PasswordEnterFragment;
import ru.yoomoney.sdk.auth.password.enter.commands.ChangeEmailEnterPasswordCommandExecutor;
import ru.yoomoney.sdk.auth.password.enter.commands.ChangePasswordEnterPasswordCommandExecutor;
import ru.yoomoney.sdk.auth.password.enter.commands.PasswordRecoveryCommandExecutor;
import ru.yoomoney.sdk.auth.password.enter.impl.AccountPasswordEnterCommandProcessor;
import ru.yoomoney.sdk.auth.password.enter.impl.PasswordEnterBusinessLogic;
import ru.yoomoney.sdk.auth.router.ProcessMapper;
import ru.yoomoney.sdk.auth.router.Router;
import ru.yoomoney.sdk.auth.utils.ResourceMapper;
import ru.yoomoney.sdk.march.CodeKt;
import ru.yoomoney.sdk.march.Command;
import ru.yoomoney.sdk.march.TripleBuildersKt;
import ru.yoomoney.sdk.yooprofiler.YooProfiler;

/* JADX INFO: loaded from: classes12.dex */
@Metadata(m150670d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0001\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002JV\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0017H\u0007¨\u0006\u0018"}, m150671d2 = {"Lru/yoomoney/sdk/auth/password/enter/di/AccountPasswordEnterModule;", "", "()V", "providePasswordEnterFragment", "Landroidx/fragment/app/Fragment;", "emailChangeRepository", "Lru/yoomoney/sdk/auth/api/account/emailChange/EmailChangeRepository;", "passwordChangeRepository", "Lru/yoomoney/sdk/auth/api/account/passwordChange/PasswordChangeRepository;", "passwordRecoveryRepository", "Lru/yoomoney/sdk/auth/api/passwordRecovery/PasswordRecoveryRepository;", "router", "Lru/yoomoney/sdk/auth/router/Router;", "lazyConfig", "Lkotlin/Lazy;", "Lru/yoomoney/sdk/auth/Config;", "processMapper", "Lru/yoomoney/sdk/auth/router/ProcessMapper;", "resourceMapper", "Lru/yoomoney/sdk/auth/utils/ResourceMapper;", "serverTimeRepository", "Lru/yoomoney/sdk/auth/api/serverTime/ServerTimeRepository;", "profiler", "Lru/yoomoney/sdk/yooprofiler/YooProfiler;", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
@Module
public final class AccountPasswordEnterModule {

    /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.password.enter.di.AccountPasswordEnterModule$a */
    /* JADX INFO: loaded from: classes4.dex */
    public /* synthetic */ class C26630a extends FunctionReferenceImpl implements Function2<Command<?, ? extends PasswordEnter.Action>, Continuation<? super PasswordEnter.Action>, Object>, SuspendFunction {
        public C26630a(AccountPasswordEnterCommandProcessor accountPasswordEnterCommandProcessor) {
            super(2, accountPasswordEnterCommandProcessor, AccountPasswordEnterCommandProcessor.class, "invoke", "invoke(Lru/yoomoney/sdk/march/Command;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AccountPasswordEnterCommandProcessor) this.receiver).invoke((Command) obj, (Continuation) obj2);
        }
    }

    @Provides
    @NotNull
    @ClassKey
    @IntoMap
    public final Fragment providePasswordEnterFragment(@NotNull EmailChangeRepository emailChangeRepository, @NotNull PasswordChangeRepository passwordChangeRepository, @NotNull PasswordRecoveryRepository passwordRecoveryRepository, @NotNull Router router, @NotNull Lazy<Config> lazyConfig, @NotNull ProcessMapper processMapper, @NotNull ResourceMapper resourceMapper, @NotNull ServerTimeRepository serverTimeRepository, @NotNull YooProfiler profiler) {
        Intrinsics.m151744j(emailChangeRepository, "emailChangeRepository");
        Intrinsics.m151744j(passwordChangeRepository, "passwordChangeRepository");
        Intrinsics.m151744j(passwordRecoveryRepository, "passwordRecoveryRepository");
        Intrinsics.m151744j(router, "router");
        Intrinsics.m151744j(lazyConfig, "lazyConfig");
        Intrinsics.m151744j(processMapper, "processMapper");
        Intrinsics.m151744j(resourceMapper, "resourceMapper");
        Intrinsics.m151744j(serverTimeRepository, "serverTimeRepository");
        Intrinsics.m151744j(profiler, "profiler");
        ChangeEmailEnterPasswordCommandExecutor changeEmailEnterPasswordCommandExecutor = new ChangeEmailEnterPasswordCommandExecutor(emailChangeRepository);
        PasswordRecoveryCommandExecutor passwordRecoveryCommandExecutor = new PasswordRecoveryCommandExecutor(ConfigKt.toApiOrigin(((Config) lazyConfig.getValue()).getOrigin()), passwordRecoveryRepository, serverTimeRepository, profiler);
        ChangeEmailEnterPasswordCommandExecutor changeEmailEnterPasswordCommandExecutor2 = new ChangeEmailEnterPasswordCommandExecutor(emailChangeRepository);
        return new PasswordEnterFragment(CodeKt.m167210f("AccountPasswordEnter", TripleBuildersKt.m167276a(new PasswordEnter.State.Content(null, null, 3, null)), new PasswordEnterBusinessLogic(serverTimeRepository, null), new C26630a(new AccountPasswordEnterCommandProcessor(changeEmailEnterPasswordCommandExecutor, new ChangePasswordEnterPasswordCommandExecutor(passwordChangeRepository), changeEmailEnterPasswordCommandExecutor2, passwordRecoveryCommandExecutor))), (Config) lazyConfig.getValue(), router, processMapper, resourceMapper);
    }
}
